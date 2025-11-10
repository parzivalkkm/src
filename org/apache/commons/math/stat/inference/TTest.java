// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TTest.java

package org.apache.commons.math.stat.inference;

import org.apache.commons.math.MathException;
import org.apache.commons.math.stat.descriptive.StatisticalSummary;

public interface TTest
{

    public abstract double pairedT(double ad[], double ad1[])
        throws IllegalArgumentException, MathException;

    public abstract double pairedTTest(double ad[], double ad1[])
        throws IllegalArgumentException, MathException;

    public abstract boolean pairedTTest(double ad[], double ad1[], double d)
        throws IllegalArgumentException, MathException;

    public abstract double t(double d, double ad[])
        throws IllegalArgumentException;

    public abstract double t(double d, StatisticalSummary statisticalsummary)
        throws IllegalArgumentException;

    public abstract double homoscedasticT(double ad[], double ad1[])
        throws IllegalArgumentException;

    public abstract double t(double ad[], double ad1[])
        throws IllegalArgumentException;

    public abstract double t(StatisticalSummary statisticalsummary, StatisticalSummary statisticalsummary1)
        throws IllegalArgumentException;

    public abstract double homoscedasticT(StatisticalSummary statisticalsummary, StatisticalSummary statisticalsummary1)
        throws IllegalArgumentException;

    public abstract double tTest(double d, double ad[])
        throws IllegalArgumentException, MathException;

    public abstract boolean tTest(double d, double ad[], double d1)
        throws IllegalArgumentException, MathException;

    public abstract double tTest(double d, StatisticalSummary statisticalsummary)
        throws IllegalArgumentException, MathException;

    public abstract boolean tTest(double d, StatisticalSummary statisticalsummary, double d1)
        throws IllegalArgumentException, MathException;

    public abstract double tTest(double ad[], double ad1[])
        throws IllegalArgumentException, MathException;

    public abstract double homoscedasticTTest(double ad[], double ad1[])
        throws IllegalArgumentException, MathException;

    public abstract boolean tTest(double ad[], double ad1[], double d)
        throws IllegalArgumentException, MathException;

    public abstract boolean homoscedasticTTest(double ad[], double ad1[], double d)
        throws IllegalArgumentException, MathException;

    public abstract double tTest(StatisticalSummary statisticalsummary, StatisticalSummary statisticalsummary1)
        throws IllegalArgumentException, MathException;

    public abstract double homoscedasticTTest(StatisticalSummary statisticalsummary, StatisticalSummary statisticalsummary1)
        throws IllegalArgumentException, MathException;

    public abstract boolean tTest(StatisticalSummary statisticalsummary, StatisticalSummary statisticalsummary1, double d)
        throws IllegalArgumentException, MathException;
}
