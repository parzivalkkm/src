// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StandardDeviation.java

package org.apache.commons.math.stat.descriptive.moment;

import java.io.Serializable;
import org.apache.commons.math.stat.descriptive.*;

// Referenced classes of package org.apache.commons.math.stat.descriptive.moment:
//            Variance, SecondMoment

public class StandardDeviation extends AbstractStorelessUnivariateStatistic
    implements Serializable
{

    public StandardDeviation()
    {
        variance = null;
        variance = new Variance();
    }

    public StandardDeviation(SecondMoment m2)
    {
        variance = null;
        variance = new Variance(m2);
    }

    public StandardDeviation(StandardDeviation original)
    {
        variance = null;
        copy(original, this);
    }

    public StandardDeviation(boolean isBiasCorrected)
    {
        variance = null;
        variance = new Variance(isBiasCorrected);
    }

    public StandardDeviation(boolean isBiasCorrected, SecondMoment m2)
    {
        variance = null;
        variance = new Variance(isBiasCorrected, m2);
    }

    public void increment(double d)
    {
        variance.increment(d);
    }

    public long getN()
    {
        return variance.getN();
    }

    public double getResult()
    {
        return Math.sqrt(variance.getResult());
    }

    public void clear()
    {
        variance.clear();
    }

    public double evaluate(double values[])
    {
        return Math.sqrt(variance.evaluate(values));
    }

    public double evaluate(double values[], int begin, int length)
    {
        return Math.sqrt(variance.evaluate(values, begin, length));
    }

    public double evaluate(double values[], double mean, int begin, int length)
    {
        return Math.sqrt(variance.evaluate(values, mean, begin, length));
    }

    public double evaluate(double values[], double mean)
    {
        return Math.sqrt(variance.evaluate(values, mean));
    }

    public boolean isBiasCorrected()
    {
        return variance.isBiasCorrected();
    }

    public void setBiasCorrected(boolean isBiasCorrected)
    {
        variance.setBiasCorrected(isBiasCorrected);
    }

    public StandardDeviation copy()
    {
        StandardDeviation result = new StandardDeviation();
        copy(this, result);
        return result;
    }

    public static void copy(StandardDeviation source, StandardDeviation dest)
    {
        dest.variance = source.variance.copy();
    }

    public volatile StorelessUnivariateStatistic copy()
    {
        return copy();
    }

    public volatile UnivariateStatistic copy()
    {
        return copy();
    }

    private static final long serialVersionUID = 0x4f807d2658822864L;
    private Variance variance;
}
