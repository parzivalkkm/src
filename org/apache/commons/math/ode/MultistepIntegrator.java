// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MultistepIntegrator.java

package org.apache.commons.math.ode;

import org.apache.commons.math.MathRuntimeException;
import org.apache.commons.math.linear.Array2DRowRealMatrix;
import org.apache.commons.math.linear.RealMatrix;
import org.apache.commons.math.ode.nonstiff.AdaptiveStepsizeIntegrator;
import org.apache.commons.math.ode.nonstiff.DormandPrince853Integrator;
import org.apache.commons.math.ode.sampling.StepHandler;
import org.apache.commons.math.ode.sampling.StepInterpolator;

// Referenced classes of package org.apache.commons.math.ode:
//            DerivativeException, IntegratorException, FirstOrderIntegrator, ODEIntegrator, 
//            FirstOrderDifferentialEquations

public abstract class MultistepIntegrator extends AdaptiveStepsizeIntegrator
{
    private class CountingDifferentialEquations
        implements FirstOrderDifferentialEquations
    {

        public void computeDerivatives(double t, double y[], double dot[])
            throws DerivativeException
        {
            MultistepIntegrator.this.computeDerivatives(t, y, dot);
        }

        public int getDimension()
        {
            return dimension;
        }

        private final int dimension;
        final MultistepIntegrator this$0;

        public CountingDifferentialEquations(int dimension)
        {
            this$0 = MultistepIntegrator.this;
            super();
            this.dimension = dimension;
        }
    }

    private static class InitializationCompletedMarkerException extends DerivativeException
    {

        private static final long serialVersionUID = 0xc7053f63d00d6413L;

        public InitializationCompletedMarkerException()
        {
            super((Throwable)null);
        }
    }

    private class NordsieckInitializer
        implements StepHandler
    {

        public void handleStep(StepInterpolator interpolator, boolean isLast)
            throws DerivativeException
        {
            double prev = interpolator.getPreviousTime();
            double curr = interpolator.getCurrentTime();
            stepStart = prev;
            stepSize = (curr - prev) / (double)(nSteps + 1);
            interpolator.setInterpolatedTime(prev);
            scaled = (double[])interpolator.getInterpolatedDerivatives().clone();
            for(int j = 0; j < n; j++)
                scaled[j] *= stepSize;

            double multistep[][] = new double[nSteps][];
            for(int i = 1; i <= nSteps; i++)
            {
                interpolator.setInterpolatedTime(prev + stepSize * (double)i);
                double msI[] = (double[])interpolator.getInterpolatedDerivatives().clone();
                for(int j = 0; j < n; j++)
                    msI[j] *= stepSize;

                multistep[i - 1] = msI;
            }

            nordsieck = initializeHighOrderDerivatives(scaled, multistep);
            throw new InitializationCompletedMarkerException();
        }

        public boolean requiresDenseOutput()
        {
            return true;
        }

        public void reset()
        {
        }

        private final int n;
        final MultistepIntegrator this$0;

        public NordsieckInitializer(int n)
        {
            this$0 = MultistepIntegrator.this;
            super();
            this.n = n;
        }
    }

    public static interface NordsieckTransformer
    {

        public abstract RealMatrix initializeHighOrderDerivatives(double ad[], double ad1[][]);
    }


    protected MultistepIntegrator(String name, int nSteps, int order, double minStep, double maxStep, 
            double scalAbsoluteTolerance, double scalRelativeTolerance)
    {
        super(name, minStep, maxStep, scalAbsoluteTolerance, scalRelativeTolerance);
        if(nSteps <= 0)
        {
            throw MathRuntimeException.createIllegalArgumentException("{0} method needs at least one previous point", new Object[] {
                name
            });
        } else
        {
            starter = new DormandPrince853Integrator(minStep, maxStep, scalAbsoluteTolerance, scalRelativeTolerance);
            this.nSteps = nSteps;
            exp = -1D / (double)order;
            setSafety(0.90000000000000002D);
            setMinReduction(0.20000000000000001D);
            setMaxGrowth(Math.pow(2D, -exp));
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
        setMaxGrowth(Math.pow(2D, -exp));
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
        throws DerivativeException, IntegratorException
    {
        starter.clearEventHandlers();
        starter.clearStepHandlers();
        starter.addStepHandler(new NordsieckInitializer(y0.length));
        try
        {
            starter.integrate(new CountingDifferentialEquations(y0.length), t0, y0, t, new double[y0.length]);
        }
        catch(DerivativeException de)
        {
            if(!(de instanceof InitializationCompletedMarkerException))
                throw de;
        }
        starter.clearStepHandlers();
    }

    protected abstract Array2DRowRealMatrix initializeHighOrderDerivatives(double ad[], double ad1[][]);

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
        return Math.min(maxGrowth, Math.max(minReduction, safety * Math.pow(error, exp)));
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
