// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SimpleValueChecker.java

package org.apache.commons.math3.optimization;

import org.apache.commons.math3.exception.NotStrictlyPositiveException;
import org.apache.commons.math3.util.FastMath;

// Referenced classes of package org.apache.commons.math3.optimization:
//            AbstractConvergenceChecker, PointValuePair

/**
 * @deprecated Class SimpleValueChecker is deprecated
 */

public class SimpleValueChecker extends AbstractConvergenceChecker
{

    /**
     * @deprecated Method SimpleValueChecker is deprecated
     */

    public SimpleValueChecker()
    {
        maxIterationCount = -1;
    }

    public SimpleValueChecker(double relativeThreshold, double absoluteThreshold)
    {
        super(relativeThreshold, absoluteThreshold);
        maxIterationCount = -1;
    }

    public SimpleValueChecker(double relativeThreshold, double absoluteThreshold, int maxIter)
    {
        super(relativeThreshold, absoluteThreshold);
        if(maxIter <= 0)
        {
            throw new NotStrictlyPositiveException(Integer.valueOf(maxIter));
        } else
        {
            maxIterationCount = maxIter;
            return;
        }
    }

    public boolean converged(int iteration, PointValuePair previous, PointValuePair current)
    {
        if(maxIterationCount != -1 && iteration >= maxIterationCount)
        {
            return true;
        } else
        {
            double p = ((Double)previous.getValue()).doubleValue();
            double c = ((Double)current.getValue()).doubleValue();
            double difference = FastMath.abs(p - c);
            double size = FastMath.max(FastMath.abs(p), FastMath.abs(c));
            return difference <= size * getRelativeThreshold() || difference <= getAbsoluteThreshold();
        }
    }

    public volatile boolean converged(int x0, Object x1, Object x2)
    {
        return converged(x0, (PointValuePair)x1, (PointValuePair)x2);
    }

    private static final int ITERATION_CHECK_DISABLED = -1;
    private final int maxIterationCount;
}
