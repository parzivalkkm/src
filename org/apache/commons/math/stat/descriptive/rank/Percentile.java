// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Percentile.java

package org.apache.commons.math.stat.descriptive.rank;

import java.io.Serializable;
import java.util.Arrays;
import org.apache.commons.math.MathRuntimeException;
import org.apache.commons.math.stat.descriptive.AbstractUnivariateStatistic;
import org.apache.commons.math.stat.descriptive.UnivariateStatistic;

public class Percentile extends AbstractUnivariateStatistic
    implements Serializable
{

    public Percentile()
    {
        this(50D);
    }

    public Percentile(double p)
    {
        quantile = 0.0D;
        setQuantile(p);
    }

    public Percentile(Percentile original)
    {
        quantile = 0.0D;
        copy(original, this);
    }

    public double evaluate(double values[], double p)
    {
        test(values, 0, 0);
        return evaluate(values, 0, values.length, p);
    }

    public double evaluate(double values[], int start, int length)
    {
        return evaluate(values, start, length, quantile);
    }

    public double evaluate(double values[], int begin, int length, double p)
    {
        test(values, begin, length);
        if(p > 100D || p <= 0.0D)
            throw MathRuntimeException.createIllegalArgumentException("out of bounds quantile value: {0}, must be in (0, 100]", new Object[] {
                Double.valueOf(p)
            });
        if(length == 0)
            return (0.0D / 0.0D);
        if(length == 1)
            return values[begin];
        double n = length;
        double pos = (p * (n + 1.0D)) / 100D;
        double fpos = Math.floor(pos);
        int intPos = (int)fpos;
        double dif = pos - fpos;
        double sorted[] = new double[length];
        System.arraycopy(values, begin, sorted, 0, length);
        Arrays.sort(sorted);
        if(pos < 1.0D)
            return sorted[0];
        if(pos >= n)
        {
            return sorted[length - 1];
        } else
        {
            double lower = sorted[intPos - 1];
            double upper = sorted[intPos];
            return lower + dif * (upper - lower);
        }
    }

    public double getQuantile()
    {
        return quantile;
    }

    public void setQuantile(double p)
    {
        if(p <= 0.0D || p > 100D)
        {
            throw MathRuntimeException.createIllegalArgumentException("out of bounds quantile value: {0}, must be in (0, 100]", new Object[] {
                Double.valueOf(p)
            });
        } else
        {
            quantile = p;
            return;
        }
    }

    public Percentile copy()
    {
        Percentile result = new Percentile();
        copy(this, result);
        return result;
    }

    public static void copy(Percentile source, Percentile dest)
    {
        dest.quantile = source.quantile;
    }

    public volatile UnivariateStatistic copy()
    {
        return copy();
    }

    private static final long serialVersionUID = 0x8fb63979d51ebad0L;
    private double quantile;
}
