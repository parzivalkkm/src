// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SimpleVectorValueChecker.java

package org.apache.commons.math3.optimization;

import org.apache.commons.math3.exception.NotStrictlyPositiveException;
import org.apache.commons.math3.util.FastMath;

// Referenced classes of package org.apache.commons.math3.optimization:
//            AbstractConvergenceChecker, PointVectorValuePair

/**
 * @deprecated Class SimpleVectorValueChecker is deprecated
 */

public class SimpleVectorValueChecker extends AbstractConvergenceChecker
{

    /**
     * @deprecated Method SimpleVectorValueChecker is deprecated
     */

    public SimpleVectorValueChecker()
    {
        maxIterationCount = -1;
    }

    public SimpleVectorValueChecker(double relativeThreshold, double absoluteThreshold)
    {
        super(relativeThreshold, absoluteThreshold);
        maxIterationCount = -1;
    }

    public SimpleVectorValueChecker(double relativeThreshold, double absoluteThreshold, int maxIter)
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

    public boolean converged(int iteration, PointVectorValuePair previous, PointVectorValuePair current)
    {
        if(maxIterationCount != -1 && iteration >= maxIterationCount)
            return true;
        double p[] = previous.getValueRef();
        double c[] = current.getValueRef();
        for(int i = 0; i < p.length; i++)
        {
            double pi = p[i];
            double ci = c[i];
            double difference = FastMath.abs(pi - ci);
            double size = FastMath.max(FastMath.abs(pi), FastMath.abs(ci));
            if(difference > size * getRelativeThreshold() && difference > getAbsoluteThreshold())
                return false;
        }

        return true;
    }

    public volatile boolean converged(int x0, Object x1, Object x2)
    {
        return converged(x0, (PointVectorValuePair)x1, (PointVectorValuePair)x2);
    }

    private static final int ITERATION_CHECK_DISABLED = -1;
    private final int maxIterationCount;
}
