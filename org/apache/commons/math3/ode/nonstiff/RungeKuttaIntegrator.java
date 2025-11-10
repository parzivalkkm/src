// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RungeKuttaIntegrator.java

package org.apache.commons.math3.ode.nonstiff;

import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.ode.*;
import org.apache.commons.math3.util.FastMath;

// Referenced classes of package org.apache.commons.math3.ode.nonstiff:
//            RungeKuttaStepInterpolator

public abstract class RungeKuttaIntegrator extends AbstractIntegrator
{

    protected RungeKuttaIntegrator(String name, double c[], double a[][], double b[], RungeKuttaStepInterpolator prototype, double step)
    {
        super(name);
        this.c = c;
        this.a = a;
        this.b = b;
        this.prototype = prototype;
        this.step = FastMath.abs(step);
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
        double yDotK[][] = new double[stages][];
        for(int i = 0; i < stages; i++)
            yDotK[i] = new double[y0.length];

        double yTmp[] = (double[])y0.clone();
        double yDotTmp[] = new double[y0.length];
        RungeKuttaStepInterpolator interpolator = (RungeKuttaStepInterpolator)prototype.copy();
        interpolator.reinitialize(this, yTmp, yDotK, forward, equations.getPrimaryMapper(), equations.getSecondaryMappers());
        interpolator.storeTime(equations.getTime());
        stepStart = equations.getTime();
        if(forward)
        {
            if(stepStart + step >= t)
                stepSize = t - stepStart;
            else
                stepSize = step;
        } else
        if(stepStart - step <= t)
            stepSize = t - stepStart;
        else
            stepSize = -step;
        initIntegration(equations.getTime(), y0, t);
        isLastStep = false;
        do
        {
            interpolator.shift();
            computeDerivatives(stepStart, y, yDotK[0]);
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

            interpolator.storeTime(stepStart + stepSize);
            System.arraycopy(yTmp, 0, y, 0, y0.length);
            System.arraycopy(yDotK[stages - 1], 0, yDotTmp, 0, y0.length);
            stepStart = acceptStep(interpolator, y, yDotTmp, t);
            if(!isLastStep)
            {
                interpolator.storeTime(stepStart);
                double nextT = stepStart + stepSize;
                boolean nextIsLast = forward ? nextT >= t : nextT <= t;
                if(nextIsLast)
                    stepSize = t - stepStart;
            }
        } while(!isLastStep);
        equations.setTime(stepStart);
        equations.setCompleteState(y);
        stepStart = (0.0D / 0.0D);
        stepSize = (0.0D / 0.0D);
    }

    public double[] singleStep(FirstOrderDifferentialEquations equations, double t0, double y0[], double t)
    {
        double y[] = (double[])y0.clone();
        int stages = c.length + 1;
        double yDotK[][] = new double[stages][];
        for(int i = 0; i < stages; i++)
            yDotK[i] = new double[y0.length];

        double yTmp[] = (double[])y0.clone();
        double h = t - t0;
        equations.computeDerivatives(t0, y, yDotK[0]);
        for(int k = 1; k < stages; k++)
        {
            for(int j = 0; j < y0.length; j++)
            {
                double sum = a[k - 1][0] * yDotK[0][j];
                for(int l = 1; l < k; l++)
                    sum += a[k - 1][l] * yDotK[l][j];

                yTmp[j] = y[j] + h * sum;
            }

            equations.computeDerivatives(t0 + c[k - 1] * h, yTmp, yDotK[k]);
        }

        for(int j = 0; j < y0.length; j++)
        {
            double sum = b[0] * yDotK[0][j];
            for(int l = 1; l < stages; l++)
                sum += b[l] * yDotK[l][j];

            y[j] += h * sum;
        }

        return y;
    }

    private final double c[];
    private final double a[][];
    private final double b[];
    private final RungeKuttaStepInterpolator prototype;
    private final double step;
}
