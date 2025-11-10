// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SimplePointChecker.java

package org.apache.commons.math3.optimization;

import org.apache.commons.math3.exception.NotStrictlyPositiveException;
import org.apache.commons.math3.util.FastMath;
import org.apache.commons.math3.util.Pair;

// Referenced classes of package org.apache.commons.math3.optimization:
//            AbstractConvergenceChecker

/**
 * @deprecated Class SimplePointChecker is deprecated
 */

public class SimplePointChecker extends AbstractConvergenceChecker
{

    /**
     * @deprecated Method SimplePointChecker is deprecated
     */

    public SimplePointChecker()
    {
        maxIterationCount = -1;
    }

    public SimplePointChecker(double relativeThreshold, double absoluteThreshold)
    {
        super(relativeThreshold, absoluteThreshold);
        maxIterationCount = -1;
    }

    public SimplePointChecker(double relativeThreshold, double absoluteThreshold, int maxIter)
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

    public boolean converged(int iteration, Pair previous, Pair current)
    {
        if(maxIterationCount != -1 && iteration >= maxIterationCount)
            return true;
        double p[] = (double[])previous.getKey();
        double c[] = (double[])current.getKey();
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
        return converged(x0, (Pair)x1, (Pair)x2);
    }

    private static final int ITERATION_CHECK_DISABLED = -1;
    private final int maxIterationCount;
}
