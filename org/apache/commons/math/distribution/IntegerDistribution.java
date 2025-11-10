// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IntegerDistribution.java

package org.apache.commons.math.distribution;

import org.apache.commons.math.MathException;

// Referenced classes of package org.apache.commons.math.distribution:
//            DiscreteDistribution

public interface IntegerDistribution
    extends DiscreteDistribution
{

    public abstract double probability(int i);

    public abstract double cumulativeProbability(int i)
        throws MathException;

    public abstract double cumulativeProbability(int i, int j)
        throws MathException;

    public abstract int inverseCumulativeProbability(double d)
        throws MathException;
}
