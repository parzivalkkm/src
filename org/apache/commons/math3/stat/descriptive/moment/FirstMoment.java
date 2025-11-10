// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FirstMoment.java

package org.apache.commons.math3.stat.descriptive.moment;

import java.io.Serializable;
import org.apache.commons.math3.exception.NullArgumentException;
import org.apache.commons.math3.stat.descriptive.*;
import org.apache.commons.math3.util.MathUtils;

class FirstMoment extends AbstractStorelessUnivariateStatistic
    implements Serializable
{

    public FirstMoment()
    {
        n = 0L;
        m1 = (0.0D / 0.0D);
        dev = (0.0D / 0.0D);
        nDev = (0.0D / 0.0D);
    }

    public FirstMoment(FirstMoment original)
        throws NullArgumentException
    {
        copy(original, this);
    }

    public void increment(double d)
    {
        if(n == 0L)
            m1 = 0.0D;
        n++;
        double n0 = n;
        dev = d - m1;
        nDev = dev / n0;
        m1 += nDev;
    }

    public void clear()
    {
        m1 = (0.0D / 0.0D);
        n = 0L;
        dev = (0.0D / 0.0D);
        nDev = (0.0D / 0.0D);
    }

    public double getResult()
    {
        return m1;
    }

    public long getN()
    {
        return n;
    }

    public FirstMoment copy()
    {
        FirstMoment result = new FirstMoment();
        copy(this, result);
        return result;
    }

    public static void copy(FirstMoment source, FirstMoment dest)
        throws NullArgumentException
    {
        MathUtils.checkNotNull(source);
        MathUtils.checkNotNull(dest);
        dest.setData(source.getDataRef());
        dest.n = source.n;
        dest.m1 = source.m1;
        dest.dev = source.dev;
        dest.nDev = source.nDev;
    }

    public volatile StorelessUnivariateStatistic copy()
    {
        return copy();
    }

    public volatile UnivariateStatistic copy()
    {
        return copy();
    }

    private static final long serialVersionUID = 0x54d4de90ab41fa69L;
    protected long n;
    protected double m1;
    protected double dev;
    protected double nDev;
}
