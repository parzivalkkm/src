// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Max.java

package org.apache.commons.math3.stat.descriptive.rank;

import java.io.Serializable;
import org.apache.commons.math3.exception.MathIllegalArgumentException;
import org.apache.commons.math3.exception.NullArgumentException;
import org.apache.commons.math3.stat.descriptive.*;
import org.apache.commons.math3.util.MathUtils;

public class Max extends AbstractStorelessUnivariateStatistic
    implements Serializable
{

    public Max()
    {
        n = 0L;
        value = (0.0D / 0.0D);
    }

    public Max(Max original)
        throws NullArgumentException
    {
        copy(original, this);
    }

    public void increment(double d)
    {
        if(d > value || Double.isNaN(value))
            value = d;
        n++;
    }

    public void clear()
    {
        value = (0.0D / 0.0D);
        n = 0L;
    }

    public double getResult()
    {
        return value;
    }

    public long getN()
    {
        return n;
    }

    public double evaluate(double values[], int begin, int length)
        throws MathIllegalArgumentException
    {
        double max = (0.0D / 0.0D);
        if(test(values, begin, length))
        {
            max = values[begin];
            for(int i = begin; i < begin + length; i++)
                if(!Double.isNaN(values[i]))
                    max = max <= values[i] ? values[i] : max;

        }
        return max;
    }

    public Max copy()
    {
        Max result = new Max();
        copy(this, result);
        return result;
    }

    public static void copy(Max source, Max dest)
        throws NullArgumentException
    {
        MathUtils.checkNotNull(source);
        MathUtils.checkNotNull(dest);
        dest.setData(source.getDataRef());
        dest.n = source.n;
        dest.value = source.value;
    }

    public volatile StorelessUnivariateStatistic copy()
    {
        return copy();
    }

    public volatile UnivariateStatistic copy()
    {
        return copy();
    }

    private static final long serialVersionUID = 0xb2604f0a23c3f25fL;
    private long n;
    private double value;
}
