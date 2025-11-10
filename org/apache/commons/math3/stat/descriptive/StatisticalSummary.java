// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StatisticalSummary.java

package org.apache.commons.math3.stat.descriptive;


public interface StatisticalSummary
{

    public abstract double getMean();

    public abstract double getVariance();

    public abstract double getStandardDeviation();

    public abstract double getMax();

    public abstract double getMin();

    public abstract long getN();

    public abstract double getSum();
}
