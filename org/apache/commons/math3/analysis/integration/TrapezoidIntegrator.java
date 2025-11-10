// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TrapezoidIntegrator.java

package org.apache.commons.math3.analysis.integration;

import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.util.FastMath;
import org.apache.commons.math3.util.Incrementor;

// Referenced classes of package org.apache.commons.math3.analysis.integration:
//            BaseAbstractUnivariateIntegrator

public class TrapezoidIntegrator extends BaseAbstractUnivariateIntegrator
{

    public TrapezoidIntegrator(double relativeAccuracy, double absoluteAccuracy, int minimalIterationCount, int maximalIterationCount)
        throws NotStrictlyPositiveException, NumberIsTooSmallException, NumberIsTooLargeException
    {
        super(relativeAccuracy, absoluteAccuracy, minimalIterationCount, maximalIterationCount);
        if(maximalIterationCount > 64)
            throw new NumberIsTooLargeException(Integer.valueOf(maximalIterationCount), Integer.valueOf(64), false);
        else
            return;
    }

    public TrapezoidIntegrator(int minimalIterationCount, int maximalIterationCount)
        throws NotStrictlyPositiveException, NumberIsTooSmallException, NumberIsTooLargeException
    {
        super(minimalIterationCount, maximalIterationCount);
        if(maximalIterationCount > 64)
            throw new NumberIsTooLargeException(Integer.valueOf(maximalIterationCount), Integer.valueOf(64), false);
        else
            return;
    }

    public TrapezoidIntegrator()
    {
        super(3, 64);
    }

    double stage(BaseAbstractUnivariateIntegrator baseIntegrator, int n)
        throws TooManyEvaluationsException
    {
        if(n == 0)
        {
            double max = baseIntegrator.getMax();
            double min = baseIntegrator.getMin();
            s = 0.5D * (max - min) * (baseIntegrator.computeObjectiveValue(min) + baseIntegrator.computeObjectiveValue(max));
            return s;
        }
        long np = 1L << n - 1;
        double sum = 0.0D;
        double max = baseIntegrator.getMax();
        double min = baseIntegrator.getMin();
        double spacing = (max - min) / (double)np;
        double x = min + 0.5D * spacing;
        for(long i = 0L; i < np; i++)
        {
            sum += baseIntegrator.computeObjectiveValue(x);
            x += spacing;
        }

        s = 0.5D * (s + sum * spacing);
        return s;
    }

    protected double doIntegrate()
        throws MathIllegalArgumentException, TooManyEvaluationsException, MaxCountExceededException
    {
        double oldt = stage(this, 0);
        iterations.incrementCount();
        do
        {
            int i = iterations.getCount();
            double t = stage(this, i);
            if(i >= getMinimalIterationCount())
            {
                double delta = FastMath.abs(t - oldt);
                double rLimit = getRelativeAccuracy() * (FastMath.abs(oldt) + FastMath.abs(t)) * 0.5D;
                if(delta <= rLimit || delta <= getAbsoluteAccuracy())
                    return t;
            }
            oldt = t;
            iterations.incrementCount();
        } while(true);
    }

    public static final int TRAPEZOID_MAX_ITERATIONS_COUNT = 64;
    private double s;
}
