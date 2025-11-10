// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MidPointIntegrator.java

package org.apache.commons.math3.analysis.integration;

import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.util.FastMath;
import org.apache.commons.math3.util.Incrementor;

// Referenced classes of package org.apache.commons.math3.analysis.integration:
//            BaseAbstractUnivariateIntegrator

public class MidPointIntegrator extends BaseAbstractUnivariateIntegrator
{

    public MidPointIntegrator(double relativeAccuracy, double absoluteAccuracy, int minimalIterationCount, int maximalIterationCount)
        throws NotStrictlyPositiveException, NumberIsTooSmallException, NumberIsTooLargeException
    {
        super(relativeAccuracy, absoluteAccuracy, minimalIterationCount, maximalIterationCount);
        if(maximalIterationCount > 64)
            throw new NumberIsTooLargeException(Integer.valueOf(maximalIterationCount), Integer.valueOf(64), false);
        else
            return;
    }

    public MidPointIntegrator(int minimalIterationCount, int maximalIterationCount)
        throws NotStrictlyPositiveException, NumberIsTooSmallException, NumberIsTooLargeException
    {
        super(minimalIterationCount, maximalIterationCount);
        if(maximalIterationCount > 64)
            throw new NumberIsTooLargeException(Integer.valueOf(maximalIterationCount), Integer.valueOf(64), false);
        else
            return;
    }

    public MidPointIntegrator()
    {
        super(3, 64);
    }

    private double stage(int n, double previousStageResult, double min, double diffMaxMin)
        throws TooManyEvaluationsException
    {
        long np = 1L << n - 1;
        double sum = 0.0D;
        double spacing = diffMaxMin / (double)np;
        double x = min + 0.5D * spacing;
        for(long i = 0L; i < np; i++)
        {
            sum += computeObjectiveValue(x);
            x += spacing;
        }

        return 0.5D * (previousStageResult + sum * spacing);
    }

    protected double doIntegrate()
        throws MathIllegalArgumentException, TooManyEvaluationsException, MaxCountExceededException
    {
        double min = getMin();
        double diff = getMax() - min;
        double midPoint = min + 0.5D * diff;
        double oldt = diff * computeObjectiveValue(midPoint);
        do
        {
            iterations.incrementCount();
            int i = iterations.getCount();
            double t = stage(i, oldt, min, diff);
            if(i >= getMinimalIterationCount())
            {
                double delta = FastMath.abs(t - oldt);
                double rLimit = getRelativeAccuracy() * (FastMath.abs(oldt) + FastMath.abs(t)) * 0.5D;
                if(delta <= rLimit || delta <= getAbsoluteAccuracy())
                    return t;
            }
            oldt = t;
        } while(true);
    }

    public static final int MIDPOINT_MAX_ITERATIONS_COUNT = 64;
}
