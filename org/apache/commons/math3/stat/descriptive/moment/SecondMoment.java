// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SecondMoment.java

package org.apache.commons.math3.stat.descriptive.moment;

import java.io.Serializable;
import org.apache.commons.math3.exception.NullArgumentException;
import org.apache.commons.math3.stat.descriptive.StorelessUnivariateStatistic;
import org.apache.commons.math3.stat.descriptive.UnivariateStatistic;
import org.apache.commons.math3.util.MathUtils;

// Referenced classes of package org.apache.commons.math3.stat.descriptive.moment:
//            FirstMoment

public class SecondMoment extends FirstMoment
    implements Serializable
{

    public SecondMoment()
    {
        m2 = (0.0D / 0.0D);
    }

    public SecondMoment(SecondMoment original)
        throws NullArgumentException
    {
        super(original);
        m2 = original.m2;
    }

    public void increment(double d)
    {
        if(n < 1L)
            m1 = m2 = 0.0D;
        super.increment(d);
        m2 += ((double)n - 1.0D) * dev * nDev;
    }

    public void clear()
    {
        super.clear();
        m2 = (0.0D / 0.0D);
    }

    public double getResult()
    {
        return m2;
    }

    public SecondMoment copy()
    {
        SecondMoment result = new SecondMoment();
        copy(this, result);
        return result;
    }

    public static void copy(SecondMoment source, SecondMoment dest)
        throws NullArgumentException
    {
        MathUtils.checkNotNull(source);
        MathUtils.checkNotNull(dest);
        FirstMoment.copy(source, dest);
        dest.m2 = source.m2;
    }

    public volatile FirstMoment copy()
    {
        return copy();
    }

    public volatile long getN()
    {
        return super.getN();
    }

    public volatile StorelessUnivariateStatistic copy()
    {
        return copy();
    }

    public volatile UnivariateStatistic copy()
    {
        return copy();
    }

    private static final long serialVersionUID = 0x36b63ac1b1c5c95dL;
    protected double m2;
}
