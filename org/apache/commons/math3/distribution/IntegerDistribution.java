// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IntegerDistribution.java

package org.apache.commons.math3.distribution;

import org.apache.commons.math3.exception.NumberIsTooLargeException;
import org.apache.commons.math3.exception.OutOfRangeException;

public interface IntegerDistribution
{

    public abstract double probability(int i);

    public abstract double cumulativeProbability(int i);

    public abstract double cumulativeProbability(int i, int j)
        throws NumberIsTooLargeException;

    public abstract int inverseCumulativeProbability(double d)
        throws OutOfRangeException;

    public abstract double getNumericalMean();

    public abstract double getNumericalVariance();

    public abstract int getSupportLowerBound();

    public abstract int getSupportUpperBound();

    public abstract boolean isSupportConnected();

    public abstract void reseedRandomGenerator(long l);

    public abstract int sample();

    public abstract int[] sample(int i);
}
