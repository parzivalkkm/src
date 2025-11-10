// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ConvergingAlgorithmImpl.java

package org.apache.commons.math;


// Referenced classes of package org.apache.commons.math:
//            ConvergingAlgorithm

public abstract class ConvergingAlgorithmImpl
    implements ConvergingAlgorithm
{

    protected ConvergingAlgorithmImpl(int defaultMaximalIterationCount, double defaultAbsoluteAccuracy)
    {
        this.defaultAbsoluteAccuracy = defaultAbsoluteAccuracy;
        defaultRelativeAccuracy = 1E-014D;
        absoluteAccuracy = defaultAbsoluteAccuracy;
        relativeAccuracy = defaultRelativeAccuracy;
        this.defaultMaximalIterationCount = defaultMaximalIterationCount;
        maximalIterationCount = defaultMaximalIterationCount;
        iterationCount = 0;
    }

    public int getIterationCount()
    {
        return iterationCount;
    }

    public void setAbsoluteAccuracy(double accuracy)
    {
        absoluteAccuracy = accuracy;
    }

    public double getAbsoluteAccuracy()
    {
        return absoluteAccuracy;
    }

    public void resetAbsoluteAccuracy()
    {
        absoluteAccuracy = defaultAbsoluteAccuracy;
    }

    public void setMaximalIterationCount(int count)
    {
        maximalIterationCount = count;
    }

    public int getMaximalIterationCount()
    {
        return maximalIterationCount;
    }

    public void resetMaximalIterationCount()
    {
        maximalIterationCount = defaultMaximalIterationCount;
    }

    public void setRelativeAccuracy(double accuracy)
    {
        relativeAccuracy = accuracy;
    }

    public double getRelativeAccuracy()
    {
        return relativeAccuracy;
    }

    public void resetRelativeAccuracy()
    {
        relativeAccuracy = defaultRelativeAccuracy;
    }

    protected double absoluteAccuracy;
    protected double relativeAccuracy;
    protected int maximalIterationCount;
    protected double defaultAbsoluteAccuracy;
    protected double defaultRelativeAccuracy;
    protected int defaultMaximalIterationCount;
    protected int iterationCount;
}
