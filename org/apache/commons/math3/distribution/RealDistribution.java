// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RealDistribution.java

package org.apache.commons.math3.distribution;

import org.apache.commons.math3.exception.NumberIsTooLargeException;
import org.apache.commons.math3.exception.OutOfRangeException;

public interface RealDistribution
{

    public abstract double probability(double d);

    public abstract double density(double d);

    public abstract double cumulativeProbability(double d);

    /**
     * @deprecated Method cumulativeProbability is deprecated
     */

    public abstract double cumulativeProbability(double d, double d1)
        throws NumberIsTooLargeException;

    public abstract double inverseCumulativeProbability(double d)
        throws OutOfRangeException;

    public abstract double getNumericalMean();

    public abstract double getNumericalVariance();

    public abstract double getSupportLowerBound();

    public abstract double getSupportUpperBound();

    /**
     * @deprecated Method isSupportLowerBoundInclusive is deprecated
     */

    public abstract boolean isSupportLowerBoundInclusive();

    /**
     * @deprecated Method isSupportUpperBoundInclusive is deprecated
     */

    public abstract boolean isSupportUpperBoundInclusive();

    public abstract boolean isSupportConnected();

    public abstract void reseedRandomGenerator(long l);

    public abstract double sample();

    public abstract double[] sample(int i);
}
