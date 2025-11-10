// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MultistepIntegrator.java

package org.apache.commons.math3.ode;

import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.linear.Array2DRowRealMatrix;
import org.apache.commons.math3.ode.nonstiff.AdaptiveStepsizeIntegrator;
import org.apache.commons.math3.ode.nonstiff.DormandPrince853Integrator;
import org.apache.commons.math3.ode.sampling.StepHandler;
import org.apache.commons.math3.ode.sampling.StepInterpolator;
import org.apache.commons.math3.util.FastMath;
import org.apache.commons.math3.util.Incrementor;

// Referenced classes of package org.apache.commons.math3.ode:
//            AbstractIntegrator, FirstOrderIntegrator, ODEIntegrator, ExpandableStatefulODE, 
//            EquationsMapper, FirstOrderDifferentialEquations

public abstract class MultistepIntegrator extends AdaptiveStepsizeIntegrator
{
    private static class InitializationCompletedMarkerException extends RuntimeException
    {

        private static final long serialVersionUID = 0xe56fcd67c50a7f2eL;

        public InitializationCompletedMarkerException()
        {
            super((Throwable)null);
        }
    }

    private class NordsieckInitializer
        implements StepHandler
    {

        public void handleStep(StepInterpolator interpolator, boolean isLast)
            throws MaxCountExceededException
        {
            double prev = interpolator.getPreviousTime();
            double curr = interpolator.getCurrentTime();
            ExpandableStatefulODE expandable;
            EquationsMapper primary;
            int index;
            EquationsMapper arr$[];
            int len$;
            if(count == 0)
            {
                interpolator.setInterpolatedTime(prev);
                t[0] = prev;
                expandable = getExpandable();
                primary = expandable.getPrimaryMapper();
                primary.insertEquationData(interpolator.getInterpolatedState(), y[count]);
                primary.insertEquationData(interpolator.getInterpolatedDerivatives(), yDot[count]);
                index = 0;
                arr$ = expandable.getSecondaryMappers();
                len$ = arr$.length;
                for(int i$ = 0; i$ < len$; i$++)
                {
                    EquationsMapper secondary = arr$[i$];
                    secondary.insertEquationData(interpolator.getInterpolatedSecondaryState(index), y[count]);
                    secondary.insertEquationData(interpolator.getInterpolatedSecondaryDerivatives(index), yDot[count]);
                    index++;
                }

            }
            count++;
            interpolator.setInterpolatedTime(curr);
            t[count] = curr;
            expandable = getExpandable();
            primary = expandable.getPrimaryMapper();
            primary.insertEquationData(interpolator.getInterpolatedState(), y[count]);
            primary.insertEquationData(interpolator.getInterpolatedDerivatives(), yDot[count]);
            index = 0;
            arr$ = expandable.getSecondaryMappers();
            len$ = arr$.length;
            for(int i$ = 0; i$ < len$; i$++)
            {
                EquationsMapper secondary = arr$[i$];
                secondary.insertEquationData(interpolator.getInterpolatedSecondaryState(index), y[count]);
                secondary.insertEquationData(interpolator.getInterpolatedSecondaryDerivatives(index), yDot[count]);
                index++;
            }

            if(count == t.length - 1)
            {
                stepStart = t[0];
                stepSize = (t[t.length - 1] - t[0]) / (double)(t.length - 1);
                scaled = (double[])yDot[0].clone();
                for(int j = 0; j < scaled.length; j++)
                    scaled[j] *= stepSize;

                nordsieck = initializeHighOrderDerivatives(stepSize, t, y, yDot);
                throw new InitializationCompletedMarkerException();
            } else
            {
                return;
            }
        }

        public void init(double d, double ad[], double d1)
        {
        }

        private int count;
        private final double t[];
        private final double y[][];
        private final double yDot[][];
        final MultistepIntegrator this$0;

        public NordsieckInitializer(int nSteps, int n)
        {
            this$0 = MultistepIntegrator.this;
            super();
            count = 0;
            t = new double[nSteps];
            y = new double[nSteps][n];
            yDot = new double[nSteps][n];
        }
    }

    public static interface NordsieckTransformer
    {

        public abstract Array2DRowRealMatrix initializeHighOrderDerivatives(double d, double ad[], double ad1[][], double ad2[][]);
    }


    protected MultistepIntegrator(String name, int nSteps, int order, double minStep, double maxStep, 
            double scalAbsoluteTolerance, double scalRelativeTolerance)
        throws NumberIsTooSmallException
    {
        super(name, minStep, maxStep, scalAbsoluteTolerance, scalRelativeTolerance);
        if(nSteps < 2)
        {
            throw new NumberIsTooSmallException(LocalizedFormats.INTEGRATION_METHOD_NEEDS_AT_LEAST_TWO_PREVIOUS_POINTS, Integer.valueOf(nSteps), Integer.valueOf(2), true);
        } else
        {
            starter = new DormandPrince853Integrator(minStep, maxStep, scalAbsoluteTolerance, scalRelativeTolerance);
            this.nSteps = nSteps;
            exp = -1D / (double)order;
            setSafety(0.90000000000000002D);
            setMinReduction(0.20000000000000001D);
            setMaxGrowth(FastMath.pow(2D, -exp));
            return;
        }
    }

    protected MultistepIntegrator(String name, int nSteps, int order, double minStep, double maxStep, 
            double vecAbsoluteTolerance[], double vecRelativeTolerance[])
    {
        super(name, minStep, maxStep, vecAbsoluteTolerance, vecRelativeTolerance);
        starter = new DormandPrince853Integrator(minStep, maxStep, vecAbsoluteTolerance, vecRelativeTolerance);
        this.nSteps = nSteps;
        exp = -1D / (double)order;
        setSafety(0.90000000000000002D);
        setMinReduction(0.20000000000000001D);
        setMaxGrowth(FastMath.pow(2D, -exp));
    }

    public ODEIntegrator getStarterIntegrator()
    {
        return starter;
    }

    public void setStarterIntegrator(FirstOrderIntegrator starterIntegrator)
    {
        starter = starterIntegrator;
    }

    protected void start(double t0, double y0[], double t)
        throws DimensionMismatchException, NumberIsTooSmallException, MaxCountExceededException, NoBracketingException
    {
        starter.clearEventHandlers();
        starter.clearStepHandlers();
        starter.addStepHandler(new NordsieckInitializer(nSteps, y0.length));
        try
        {
            if(starter instanceof AbstractIntegrator)
                ((AbstractIntegrator)starter).integrate(getExpandable(), t);
            else
                starter.integrate(new FirstOrderDifferentialEquations() {

                    public int getDimension()
                    {
                        return getExpandable().getTotalDimension();
                    }

                    public void computeDerivatives(double t, double y[], double yDot[])
                    {
                        getExpandable().computeDerivatives(t, y, yDot);
                    }

                    final MultistepIntegrator this$0;

            
            {
                this$0 = MultistepIntegrator.this;
                super();
            }
                }
, t0, y0, t, new double[y0.length]);
        }
        catch(InitializationCompletedMarkerException icme)
        {
            getEvaluationsCounter().incrementCount(starter.getEvaluations());
        }
        starter.clearStepHandlers();
    }

    protected abstract Array2DRowRealMatrix initializeHighOrderDerivatives(double d, double ad[], double ad1[][], double ad2[][]);

    public double getMinReduction()
    {
        return minReduction;
    }

    public void setMinReduction(double minReduction)
    {
        this.minReduction = minReduction;
    }

    public double getMaxGrowth()
    {
        return maxGrowth;
    }

    public void setMaxGrowth(double maxGrowth)
    {
        this.maxGrowth = maxGrowth;
    }

    public double getSafety()
    {
        return safety;
    }

    public void setSafety(double safety)
    {
        this.safety = safety;
    }

    protected double computeStepGrowShrinkFactor(double error)
    {
        return FastMath.min(maxGrowth, FastMath.max(minReduction, safety * FastMath.pow(error, exp)));
    }

    protected double scaled[];
    protected Array2DRowRealMatrix nordsieck;
    private FirstOrderIntegrator starter;
    private final int nSteps;
    private double exp;
    private double safety;
    private double minReduction;
    private double maxGrowth;
}
