// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StatisticalMultivariateSummary.java

package org.apache.commons.math3.stat.descriptive;

import org.apache.commons.math3.linear.RealMatrix;

public interface StatisticalMultivariateSummary
{

    public abstract int getDimension();

    public abstract double[] getMean();

    public abstract RealMatrix getCovariance();

    public abstract double[] getStandardDeviation();

    public abstract double[] getMax();

    public abstract double[] getMin();

    public abstract long getN();

    public abstract double[] getGeometricMean();

    public abstract double[] getSum();

    public abstract double[] getSumSq();

    public abstract double[] getSumLog();
}
