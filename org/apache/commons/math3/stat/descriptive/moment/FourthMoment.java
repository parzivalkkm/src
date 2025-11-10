// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FourthMoment.java

package org.apache.commons.math3.stat.descriptive.moment;

import java.io.Serializable;
import org.apache.commons.math3.exception.NullArgumentException;
import org.apache.commons.math3.stat.descriptive.StorelessUnivariateStatistic;
import org.apache.commons.math3.stat.descriptive.UnivariateStatistic;
import org.apache.commons.math3.util.MathUtils;

// Referenced classes of package org.apache.commons.math3.stat.descriptive.moment:
//            ThirdMoment, SecondMoment, FirstMoment

class FourthMoment extends ThirdMoment
    implements Serializable
{

    public FourthMoment()
    {
        m4 = (0.0D / 0.0D);
    }

    public FourthMoment(FourthMoment original)
        throws NullArgumentException
    {
        copy(original, this);
    }

    public void increment(double d)
    {
        if(n < 1L)
        {
            m4 = 0.0D;
            m3 = 0.0D;
            m2 = 0.0D;
            m1 = 0.0D;
        }
        double prevM3 = m3;
        double prevM2 = m2;
        super.increment(d);
        double n0 = n;
        m4 = (m4 - 4D * nDev * prevM3) + 6D * nDevSq * prevM2 + (n0 * n0 - 3D * (n0 - 1.0D)) * (nDevSq * nDevSq * (n0 - 1.0D) * n0);
    }

    public double getResult()
    {
        return m4;
    }

    public void clear()
    {
        super.clear();
        m4 = (0.0D / 0.0D);
    }

    public FourthMoment copy()
    {
        FourthMoment result = new FourthMoment();
        copy(this, result);
        return result;
    }

    public static void copy(FourthMoment source, FourthMoment dest)
        throws NullArgumentException
    {
        MathUtils.checkNotNull(source);
        MathUtils.checkNotNull(dest);
        ThirdMoment.copy(source, dest);
        dest.m4 = source.m4;
    }

    public volatile ThirdMoment copy()
    {
        return copy();
    }

    public volatile SecondMoment copy()
    {
        return copy();
    }

    public volatile FirstMoment copy()
    {
        return copy();
    }

    public volatile StorelessUnivariateStatistic copy()
    {
        return copy();
    }

    public volatile UnivariateStatistic copy()
    {
        return copy();
    }

    private static final long serialVersionUID = 0x421d181229c5c4ebL;
    private double m4;
}
