// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GeometricMean.java

package org.apache.commons.math.stat.descriptive.moment;

import java.io.Serializable;
import org.apache.commons.math.MathRuntimeException;
import org.apache.commons.math.stat.descriptive.*;
import org.apache.commons.math.stat.descriptive.summary.SumOfLogs;

public class GeometricMean extends AbstractStorelessUnivariateStatistic
    implements Serializable
{

    public GeometricMean()
    {
        sumOfLogs = new SumOfLogs();
    }

    public GeometricMean(GeometricMean original)
    {
        copy(original, this);
    }

    public GeometricMean(SumOfLogs sumOfLogs)
    {
        this.sumOfLogs = sumOfLogs;
    }

    public GeometricMean copy()
    {
        GeometricMean result = new GeometricMean();
        copy(this, result);
        return result;
    }

    public void increment(double d)
    {
        sumOfLogs.increment(d);
    }

    public double getResult()
    {
        if(sumOfLogs.getN() > 0L)
            return Math.exp(sumOfLogs.getResult() / (double)sumOfLogs.getN());
        else
            return (0.0D / 0.0D);
    }

    public void clear()
    {
        sumOfLogs.clear();
    }

    public double evaluate(double values[], int begin, int length)
    {
        return Math.exp(sumOfLogs.evaluate(values, begin, length) / (double)length);
    }

    public long getN()
    {
        return sumOfLogs.getN();
    }

    public void setSumLogImpl(StorelessUnivariateStatistic sumLogImpl)
    {
        checkEmpty();
        sumOfLogs = sumLogImpl;
    }

    public StorelessUnivariateStatistic getSumLogImpl()
    {
        return sumOfLogs;
    }

    public static void copy(GeometricMean source, GeometricMean dest)
    {
        dest.sumOfLogs = source.sumOfLogs.copy();
    }

    private void checkEmpty()
    {
        if(getN() > 0L)
            throw MathRuntimeException.createIllegalStateException("{0} values have been added before statistic is configured", new Object[] {
                Long.valueOf(getN())
            });
        else
            return;
    }

    public volatile StorelessUnivariateStatistic copy()
    {
        return copy();
    }

    public volatile UnivariateStatistic copy()
    {
        return copy();
    }

    private static final long serialVersionUID = 0x8e7f4befb94c9983L;
    private StorelessUnivariateStatistic sumOfLogs;
}
