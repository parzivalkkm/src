// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UnivariateStatistic.java

package org.apache.commons.math3.stat.descriptive;

import org.apache.commons.math3.exception.MathIllegalArgumentException;
import org.apache.commons.math3.util.MathArrays;

public interface UnivariateStatistic
    extends org.apache.commons.math3.util.MathArrays.Function
{

    public abstract double evaluate(double ad[])
        throws MathIllegalArgumentException;

    public abstract double evaluate(double ad[], int i, int j)
        throws MathIllegalArgumentException;

    public abstract UnivariateStatistic copy();
}
