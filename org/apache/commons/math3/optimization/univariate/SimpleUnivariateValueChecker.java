// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SimpleUnivariateValueChecker.java

package org.apache.commons.math3.optimization.univariate;

import org.apache.commons.math3.exception.NotStrictlyPositiveException;
import org.apache.commons.math3.optimization.AbstractConvergenceChecker;
import org.apache.commons.math3.util.FastMath;

// Referenced classes of package org.apache.commons.math3.optimization.univariate:
//            UnivariatePointValuePair

/**
 * @deprecated Class SimpleUnivariateValueChecker is deprecated
 */

public class SimpleUnivariateValueChecker extends AbstractConvergenceChecker
{

    /**
     * @deprecated Method SimpleUnivariateValueChecker is deprecated
     */

    public SimpleUnivariateValueChecker()
    {
        maxIterationCount = -1;
    }

    public SimpleUnivariateValueChecker(double relativeThreshold, double absoluteThreshold)
    {
        super(relativeThreshold, absoluteThreshold);
        maxIterationCount = -1;
    }

    public SimpleUnivariateValueChecker(double relativeThreshold, double absoluteThreshold, int maxIter)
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

    public boolean converged(int iteration, UnivariatePointValuePair previous, UnivariatePointValuePair current)
    {
        if(maxIterationCount != -1 && iteration >= maxIterationCount)
        {
            return true;
        } else
        {
            double p = previous.getValue();
            double c = current.getValue();
            double difference = FastMath.abs(p - c);
            double size = FastMath.max(FastMath.abs(p), FastMath.abs(c));
            return difference <= size * getRelativeThreshold() || difference <= getAbsoluteThreshold();
        }
    }

    public volatile boolean converged(int x0, Object x1, Object x2)
    {
        return converged(x0, (UnivariatePointValuePair)x1, (UnivariatePointValuePair)x2);
    }

    private static final int ITERATION_CHECK_DISABLED = -1;
    private final int maxIterationCount;
}
