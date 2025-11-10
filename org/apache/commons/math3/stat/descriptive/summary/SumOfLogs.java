// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SumOfLogs.java

package org.apache.commons.math3.stat.descriptive.summary;

import java.io.Serializable;
import org.apache.commons.math3.exception.MathIllegalArgumentException;
import org.apache.commons.math3.exception.NullArgumentException;
import org.apache.commons.math3.stat.descriptive.*;
import org.apache.commons.math3.util.FastMath;
import org.apache.commons.math3.util.MathUtils;

public class SumOfLogs extends AbstractStorelessUnivariateStatistic
    implements Serializable
{

    public SumOfLogs()
    {
        value = 0.0D;
        n = 0;
    }

    public SumOfLogs(SumOfLogs original)
        throws NullArgumentException
    {
        copy(original, this);
    }

    public void increment(double d)
    {
        value += FastMath.log(d);
        n++;
    }

    public double getResult()
    {
        return value;
    }

    public long getN()
    {
        return (long)n;
    }

    public void clear()
    {
        value = 0.0D;
        n = 0;
    }

    public double evaluate(double values[], int begin, int length)
        throws MathIllegalArgumentException
    {
        double sumLog = (0.0D / 0.0D);
        if(test(values, begin, length, true))
        {
            sumLog = 0.0D;
            for(int i = begin; i < begin + length; i++)
                sumLog += FastMath.log(values[i]);

        }
        return sumLog;
    }

    public SumOfLogs copy()
    {
        SumOfLogs result = new SumOfLogs();
        copy(this, result);
        return result;
    }

    public static void copy(SumOfLogs source, SumOfLogs dest)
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

    private static final long serialVersionUID = 0xfadd38eee6d58935L;
    private int n;
    private double value;
}
