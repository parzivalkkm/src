// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractConvergenceChecker.java

package org.apache.commons.math3.optim;


// Referenced classes of package org.apache.commons.math3.optim:
//            ConvergenceChecker

public abstract class AbstractConvergenceChecker
    implements ConvergenceChecker
{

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

    private final double relativeThreshold;
    private final double absoluteThreshold;
}
