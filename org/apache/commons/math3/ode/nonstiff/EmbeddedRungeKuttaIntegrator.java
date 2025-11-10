// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EmbeddedRungeKuttaIntegrator.java

package org.apache.commons.math3.ode.nonstiff;

import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.ode.ExpandableStatefulODE;
import org.apache.commons.math3.util.FastMath;

// Referenced classes of package org.apache.commons.math3.ode.nonstiff:
//            AdaptiveStepsizeIntegrator, RungeKuttaStepInterpolator

public abstract class EmbeddedRungeKuttaIntegrator extends AdaptiveStepsizeIntegrator
{

    protected EmbeddedRungeKuttaIntegrator(String name, boolean fsal, double c[], double a[][], double b[], RungeKuttaStepInterpolator prototype, double minStep, double maxStep, double scalAbsoluteTolerance, double scalRelativeTolerance)
    {
        super(name, minStep, maxStep, scalAbsoluteTolerance, scalRelativeTolerance);
        this.fsal = fsal;
        this.c = c;
        this.a = a;
        this.b = b;
        this.prototype = prototype;
        exp = -1D / (double)getOrder();
        setSafety(0.90000000000000002D);
        setMinReduction(0.20000000000000001D);
        setMaxGrowth(10D);
    }

    protected EmbeddedRungeKuttaIntegrator(String name, boolean fsal, double c[], double a[][], double b[], RungeKuttaStepInterpolator prototype, double minStep, double maxStep, double vecAbsoluteTolerance[], double vecRelativeTolerance[])
    {
        super(name, minStep, maxStep, vecAbsoluteTolerance, vecRelativeTolerance);
        this.fsal = fsal;
        this.c = c;
        this.a = a;
        this.b = b;
        this.prototype = prototype;
        exp = -1D / (double)getOrder();
        setSafety(0.90000000000000002D);
        setMinReduction(0.20000000000000001D);
        setMaxGrowth(10D);
    }

    public abstract int getOrder();

    public double getSafety()
    {
        return safety;
    }

    public void setSafety(double safety)
    {
        this.safety = safety;
    }

    public void integrate(ExpandableStatefulODE equations, double t)
        throws NumberIsTooSmallException, DimensionMismatchException, MaxCountExceededException, NoBracketingException
    {
        sanityChecks(equations, t);
        setEquations(equations);
        boolean forward = t > equations.getTime();
        double y0[] = equations.getCompleteState();
        double y[] = (double[])y0.clone();
        int stages = c.length + 1;
        double yDotK[][] = new double[stages][y.length];
        double yTmp[] = (double[])y0.clone();
        double yDotTmp[] = new double[y.length];
        RungeKuttaStepInterpolator interpolator = (RungeKuttaStepInterpolator)prototype.copy();
        interpolator.reinitialize(this, yTmp, yDotK, forward, equations.getPrimaryMapper(), equations.getSecondaryMappers());
        interpolator.storeTime(equations.getTime());
        stepStart = equations.getTime();
        double hNew = 0.0D;
        boolean firstTime = true;
        initIntegration(equations.getTime(), y0, t);
        isLastStep = false;
        do
        {
            interpolator.shift();
            double error = 10D;
            do
            {
                if(error < 1.0D)
                    break;
                if(firstTime || !fsal)
                    computeDerivatives(stepStart, y, yDotK[0]);
                if(firstTime)
                {
                    double scale[] = new double[mainSetDimension];
                    if(vecAbsoluteTolerance == null)
                    {
                        for(int i = 0; i < scale.length; i++)
                            scale[i] = scalAbsoluteTolerance + scalRelativeTolerance * FastMath.abs(y[i]);

                    } else
                    {
                        for(int i = 0; i < scale.length; i++)
                            scale[i] = vecAbsoluteTolerance[i] + vecRelativeTolerance[i] * FastMath.abs(y[i]);

                    }
                    hNew = initializeStep(forward, getOrder(), scale, stepStart, y, yDotK[0], yTmp, yDotK[1]);
                    firstTime = false;
                }
                stepSize = hNew;
                if(forward)
                {
                    if(stepStart + stepSize >= t)
                        stepSize = t - stepStart;
                } else
                if(stepStart + stepSize <= t)
                    stepSize = t - stepStart;
                for(int k = 1; k < stages; k++)
                {
                    for(int j = 0; j < y0.length; j++)
                    {
                        double sum = a[k - 1][0] * yDotK[0][j];
                        for(int l = 1; l < k; l++)
                            sum += a[k - 1][l] * yDotK[l][j];

                        yTmp[j] = y[j] + stepSize * sum;
                    }

                    computeDerivatives(stepStart + c[k - 1] * stepSize, yTmp, yDotK[k]);
                }

                for(int j = 0; j < y0.length; j++)
                {
                    double sum = b[0] * yDotK[0][j];
                    for(int l = 1; l < stages; l++)
                        sum += b[l] * yDotK[l][j];

                    yTmp[j] = y[j] + stepSize * sum;
                }

                error = estimateError(yDotK, y, yTmp, stepSize);
                if(error >= 1.0D)
                {
                    double factor = FastMath.min(maxGrowth, FastMath.max(minReduction, safety * FastMath.pow(error, exp)));
                    hNew = filterStep(stepSize * factor, forward, false);
                }
            } while(true);
            interpolator.storeTime(stepStart + stepSize);
            System.arraycopy(yTmp, 0, y, 0, y0.length);
            System.arraycopy(yDotK[stages - 1], 0, yDotTmp, 0, y0.length);
            stepStart = acceptStep(interpolator, y, yDotTmp, t);
            System.arraycopy(y, 0, yTmp, 0, y.length);
            if(!isLastStep)
            {
                interpolator.storeTime(stepStart);
                if(fsal)
                    System.arraycopy(yDotTmp, 0, yDotK[0], 0, y0.length);
                double factor = FastMath.min(maxGrowth, FastMath.max(minReduction, safety * FastMath.pow(error, exp)));
                double scaledH = stepSize * factor;
                double nextT = stepStart + scaledH;
                boolean nextIsLast = forward ? nextT >= t : nextT <= t;
                hNew = filterStep(scaledH, forward, nextIsLast);
                double filteredNextT = stepStart + hNew;
                boolean filteredNextIsLast = forward ? filteredNextT >= t : filteredNextT <= t;
                if(filteredNextIsLast)
                    hNew = t - stepStart;
            }
        } while(!isLastStep);
        equations.setTime(stepStart);
        equations.setCompleteState(y);
        resetInternalState();
    }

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

    protected abstract double estimateError(double ad[][], double ad1[], double ad2[], double d);

    private final boolean fsal;
    private final double c[];
    private final double a[][];
    private final double b[];
    private final RungeKuttaStepInterpolator prototype;
    private final double exp;
    private double safety;
    private double minReduction;
    private double maxGrowth;
}
