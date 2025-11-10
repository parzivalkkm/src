// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Sum.java

package org.apache.commons.math.stat.descriptive.summary;

import java.io.Serializable;
import org.apache.commons.math.stat.descriptive.*;

public class Sum extends AbstractStorelessUnivariateStatistic
    implements Serializable
{

    public Sum()
    {
        n = 0L;
        value = (0.0D / 0.0D);
    }

    public Sum(Sum original)
    {
        copy(original, this);
    }

    public void increment(double d)
    {
        if(n == 0L)
            value = d;
        else
            value += d;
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
        value = (0.0D / 0.0D);
        n = 0L;
    }

    public double evaluate(double values[], int begin, int length)
    {
        double sum = (0.0D / 0.0D);
        if(test(values, begin, length))
        {
            sum = 0.0D;
            for(int i = begin; i < begin + length; i++)
                sum += values[i];

        }
        return sum;
    }

    public double evaluate(double values[], double weights[], int begin, int length)
    {
        double sum = (0.0D / 0.0D);
        if(test(values, weights, begin, length))
        {
            sum = 0.0D;
            for(int i = begin; i < begin + length; i++)
                sum += values[i] * weights[i];

        }
        return sum;
    }

    public double evaluate(double values[], double weights[])
    {
        return evaluate(values, weights, 0, values.length);
    }

    public Sum copy()
    {
        Sum result = new Sum();
        copy(this, result);
        return result;
    }

    public static void copy(Sum source, Sum dest)
    {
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

    private static final long serialVersionUID = 0x8dc2a8738931a344L;
    private long n;
    private double value;
}
