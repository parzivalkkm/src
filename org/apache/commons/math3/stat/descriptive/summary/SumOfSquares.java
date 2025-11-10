// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SumOfSquares.java

package org.apache.commons.math3.stat.descriptive.summary;

import java.io.Serializable;
import org.apache.commons.math3.exception.MathIllegalArgumentException;
import org.apache.commons.math3.exception.NullArgumentException;
import org.apache.commons.math3.stat.descriptive.*;
import org.apache.commons.math3.util.MathUtils;

public class SumOfSquares extends AbstractStorelessUnivariateStatistic
    implements Serializable
{

    public SumOfSquares()
    {
        n = 0L;
        value = 0.0D;
    }

    public SumOfSquares(SumOfSquares original)
        throws NullArgumentException
    {
        copy(original, this);
    }

    public void increment(double d)
    {
        value += d * d;
        n++;
    }

    public double getResult()
    {
        return value;
    }

    public long getN()
    {
        return n;
    }

    public void clear()
    {
        value = 0.0D;
        n = 0L;
    }

    public double evaluate(double values[], int begin, int length)
        throws MathIllegalArgumentException
    {
        double sumSq = (0.0D / 0.0D);
        if(test(values, begin, length, true))
        {
            sumSq = 0.0D;
            for(int i = begin; i < begin + length; i++)
                sumSq += values[i] * values[i];

        }
        return sumSq;
    }

    public SumOfSquares copy()
    {
        SumOfSquares result = new SumOfSquares();
        copy(this, result);
        return result;
    }

    public static void copy(SumOfSquares source, SumOfSquares dest)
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

    private static final long serialVersionUID = 0x144677da4b12b638L;
    private long n;
    private double value;
}
