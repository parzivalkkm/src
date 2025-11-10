// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Skewness.java

package org.apache.commons.math3.stat.descriptive.moment;

import java.io.Serializable;
import org.apache.commons.math3.exception.MathIllegalArgumentException;
import org.apache.commons.math3.exception.NullArgumentException;
import org.apache.commons.math3.stat.descriptive.*;
import org.apache.commons.math3.util.FastMath;
import org.apache.commons.math3.util.MathUtils;

// Referenced classes of package org.apache.commons.math3.stat.descriptive.moment:
//            ThirdMoment, Mean

public class Skewness extends AbstractStorelessUnivariateStatistic
    implements Serializable
{

    public Skewness()
    {
        moment = null;
        incMoment = true;
        moment = new ThirdMoment();
    }

    public Skewness(ThirdMoment m3)
    {
        moment = null;
        incMoment = false;
        moment = m3;
    }

    public Skewness(Skewness original)
        throws NullArgumentException
    {
        moment = null;
        copy(original, this);
    }

    public void increment(double d)
    {
        if(incMoment)
            moment.increment(d);
    }

    public double getResult()
    {
        if(moment.n < 3L)
            return (0.0D / 0.0D);
        double variance = moment.m2 / (double)(moment.n - 1L);
        if(variance < 9.9999999999999998E-020D)
        {
            return 0.0D;
        } else
        {
            double n0 = moment.getN();
            return (n0 * moment.m3) / ((n0 - 1.0D) * (n0 - 2D) * FastMath.sqrt(variance) * variance);
        }
    }

    public long getN()
    {
        return moment.getN();
    }

    public void clear()
    {
        if(incMoment)
            moment.clear();
    }

    public double evaluate(double values[], int begin, int length)
        throws MathIllegalArgumentException
    {
        double skew = (0.0D / 0.0D);
        if(test(values, begin, length) && length > 2)
        {
            Mean mean = new Mean();
            double m = mean.evaluate(values, begin, length);
            double accum = 0.0D;
            double accum2 = 0.0D;
            for(int i = begin; i < begin + length; i++)
            {
                double d = values[i] - m;
                accum += d * d;
                accum2 += d;
            }

            double variance = (accum - (accum2 * accum2) / (double)length) / (double)(length - 1);
            double accum3 = 0.0D;
            for(int i = begin; i < begin + length; i++)
            {
                double d = values[i] - m;
                accum3 += d * d * d;
            }

            accum3 /= variance * FastMath.sqrt(variance);
            double n0 = length;
            skew = (n0 / ((n0 - 1.0D) * (n0 - 2D))) * accum3;
        }
        return skew;
    }

    public Skewness copy()
    {
        Skewness result = new Skewness();
        copy(this, result);
        return result;
    }

    public static void copy(Skewness source, Skewness dest)
        throws NullArgumentException
    {
        MathUtils.checkNotNull(source);
        MathUtils.checkNotNull(dest);
        dest.setData(source.getDataRef());
        dest.moment = new ThirdMoment(source.moment.copy());
        dest.incMoment = source.incMoment;
    }

    public volatile StorelessUnivariateStatistic copy()
    {
        return copy();
    }

    public volatile UnivariateStatistic copy()
    {
        return copy();
    }

    private static final long serialVersionUID = 0x628eddd741837198L;
    protected ThirdMoment moment;
    protected boolean incMoment;
}
