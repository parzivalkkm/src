// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StorelessUnivariateStatistic.java

package org.apache.commons.math3.stat.descriptive;

import org.apache.commons.math3.exception.MathIllegalArgumentException;

// Referenced classes of package org.apache.commons.math3.stat.descriptive:
//            UnivariateStatistic

public interface StorelessUnivariateStatistic
    extends UnivariateStatistic
{

    public abstract void increment(double d);

    public abstract void incrementAll(double ad[])
        throws MathIllegalArgumentException;

    public abstract void incrementAll(double ad[], int i, int j)
        throws MathIllegalArgumentException;

    public abstract double getResult();

    public abstract long getN();

    public abstract void clear();

    public abstract StorelessUnivariateStatistic copy();
}
