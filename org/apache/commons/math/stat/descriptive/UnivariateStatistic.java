// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UnivariateStatistic.java

package org.apache.commons.math.stat.descriptive;


public interface UnivariateStatistic
{

    public abstract double evaluate(double ad[]);

    public abstract double evaluate(double ad[], int i, int j);

    public abstract UnivariateStatistic copy();
}
