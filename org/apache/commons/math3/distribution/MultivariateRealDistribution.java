// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MultivariateRealDistribution.java

package org.apache.commons.math3.distribution;

import org.apache.commons.math3.exception.NotStrictlyPositiveException;

public interface MultivariateRealDistribution
{

    public abstract double density(double ad[]);

    public abstract void reseedRandomGenerator(long l);

    public abstract int getDimension();

    public abstract double[] sample();

    public abstract double[][] sample(int i)
        throws NotStrictlyPositiveException;
}
