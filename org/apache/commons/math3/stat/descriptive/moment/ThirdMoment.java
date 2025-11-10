// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ThirdMoment.java

package org.apache.commons.math3.stat.descriptive.moment;

import java.io.Serializable;
import org.apache.commons.math3.exception.NullArgumentException;
import org.apache.commons.math3.stat.descriptive.StorelessUnivariateStatistic;
import org.apache.commons.math3.stat.descriptive.UnivariateStatistic;
import org.apache.commons.math3.util.MathUtils;

// Referenced classes of package org.apache.commons.math3.stat.descriptive.moment:
//            SecondMoment, FirstMoment

class ThirdMoment extends SecondMoment
    implements Serializable
{

    public ThirdMoment()
    {
        m3 = (0.0D / 0.0D);
        nDevSq = (0.0D / 0.0D);
    }

    public ThirdMoment(ThirdMoment original)
        throws NullArgumentException
    {
        copy(original, this);
    }

    public void increment(double d)
    {
        if(n < 1L)
            m3 = m2 = m1 = 0.0D;
        double prevM2 = m2;
        super.increment(d);
        nDevSq = nDev * nDev;
        double n0 = n;
        m3 = (m3 - 3D * nDev * prevM2) + (n0 - 1.0D) * (n0 - 2D) * nDevSq * dev;
    }

    public double getResult()
    {
        return m3;
    }

    public void clear()
    {
        super.clear();
        m3 = (0.0D / 0.0D);
        nDevSq = (0.0D / 0.0D);
    }

    public ThirdMoment copy()
    {
        ThirdMoment result = new ThirdMoment();
        copy(this, result);
        return result;
    }

    public static void copy(ThirdMoment source, ThirdMoment dest)
        throws NullArgumentException
    {
        MathUtils.checkNotNull(source);
        MathUtils.checkNotNull(dest);
        SecondMoment.copy(source, dest);
        dest.m3 = source.m3;
        dest.nDevSq = source.nDevSq;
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

    private static final long serialVersionUID = 0x937e5ae4ddfe7329L;
    protected double m3;
    protected double nDevSq;
}
