// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SimpsonIntegrator.java

package org.apache.commons.math3.analysis.integration;

import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.util.FastMath;
import org.apache.commons.math3.util.Incrementor;

// Referenced classes of package org.apache.commons.math3.analysis.integration:
//            BaseAbstractUnivariateIntegrator, TrapezoidIntegrator

public class SimpsonIntegrator extends BaseAbstractUnivariateIntegrator
{

    public SimpsonIntegrator(double relativeAccuracy, double absoluteAccuracy, int minimalIterationCount, int maximalIterationCount)
        throws NotStrictlyPositiveException, NumberIsTooSmallException, NumberIsTooLargeException
    {
        super(relativeAccuracy, absoluteAccuracy, minimalIterationCount, maximalIterationCount);
        if(maximalIterationCount > 64)
            throw new NumberIsTooLargeException(Integer.valueOf(maximalIterationCount), Integer.valueOf(64), false);
        else
            return;
    }

    public SimpsonIntegrator(int minimalIterationCount, int maximalIterationCount)
        throws NotStrictlyPositiveException, NumberIsTooSmallException, NumberIsTooLargeException
    {
        super(minimalIterationCount, maximalIterationCount);
        if(maximalIterationCount > 64)
            throw new NumberIsTooLargeException(Integer.valueOf(maximalIterationCount), Integer.valueOf(64), false);
        else
            return;
    }

    public SimpsonIntegrator()
    {
        super(3, 64);
    }

    protected double doIntegrate()
        throws TooManyEvaluationsException, MaxCountExceededException
    {
        TrapezoidIntegrator qtrap = new TrapezoidIntegrator();
        if(getMinimalIterationCount() == 1)
            return (4D * qtrap.stage(this, 1) - qtrap.stage(this, 0)) / 3D;
        double olds = 0.0D;
        double oldt = qtrap.stage(this, 0);
        do
        {
            double t = qtrap.stage(this, iterations.getCount());
            iterations.incrementCount();
            double s = (4D * t - oldt) / 3D;
            if(iterations.getCount() >= getMinimalIterationCount())
            {
                double delta = FastMath.abs(s - olds);
                double rLimit = getRelativeAccuracy() * (FastMath.abs(olds) + FastMath.abs(s)) * 0.5D;
                if(delta <= rLimit || delta <= getAbsoluteAccuracy())
                    return s;
            }
            olds = s;
            oldt = t;
        } while(true);
    }

    public static final int SIMPSON_MAX_ITERATIONS_COUNT = 64;
}
