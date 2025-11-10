// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractConvergenceChecker.java

package org.apache.commons.math3.optimization;

import org.apache.commons.math3.util.Precision;

// Referenced classes of package org.apache.commons.math3.optimization:
//            ConvergenceChecker

/**
 * @deprecated Class AbstractConvergenceChecker is deprecated
 */

public abstract class AbstractConvergenceChecker
    implements ConvergenceChecker
{

    /**
     * @deprecated Method AbstractConvergenceChecker is deprecated
     */

    public AbstractConvergenceChecker()
    {
        relativeThreshold = DEFAULT_RELATIVE_THRESHOLD;
        absoluteThreshold = DEFAULT_ABSOLUTE_THRESHOLD;
    }

    public AbstractConvergenceChecker(double relativeThreshold, double absoluteThreshold)
    {
        this.relativeThreshold = relativeThreshold;
        this.absoluteThreshold = absoluteThreshold;
    }

    public double getRelativeThreshold()
    {
        return relativeThreshold;
    }

    public double getAbsoluteThreshold()
    {
        return absoluteThreshold;
    }

    public abstract boolean converged(int i, Object obj, Object obj1);

    /**
     * @deprecated Field DEFAULT_RELATIVE_THRESHOLD is deprecated
     */
    private static final double DEFAULT_RELATIVE_THRESHOLD;
    /**
     * @deprecated Field DEFAULT_ABSOLUTE_THRESHOLD is deprecated
     */
    private static final double DEFAULT_ABSOLUTE_THRESHOLD;
    private final double relativeThreshold;
    private final double absoluteThreshold;

    static 
    {
        DEFAULT_RELATIVE_THRESHOLD = 100D * Precision.EPSILON;
        DEFAULT_ABSOLUTE_THRESHOLD = 100D * Precision.SAFE_MIN;
    }
}
