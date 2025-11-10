// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Kurtosis.java

package org.apache.commons.math.stat.descriptive.moment;

import java.io.Serializable;
import org.apache.commons.math.MathRuntimeException;
import org.apache.commons.math.stat.descriptive.*;

// Referenced classes of package org.apache.commons.math.stat.descriptive.moment:
//            FourthMoment, Variance, SecondMoment

public class Kurtosis extends AbstractStorelessUnivariateStatistic
    implements Serializable
{

    public Kurtosis()
    {
        incMoment = true;
        moment = new FourthMoment();
    }

    public Kurtosis(FourthMoment m4)
    {
        incMoment = false;
        moment = m4;
    }

    public Kurtosis(Kurtosis original)
    {
        copy(original, this);
    }

    public void increment(double d)
    {
        if(incMoment)
            moment.increment(d);
        else
            throw MathRuntimeException.createIllegalStateException("statistics constructed from external moments cannot be incremented", new Object[0]);
    }

    public double getResult()
    {
        double kurtosis = (0.0D / 0.0D);
        if(moment.getN() > 3L)
        {
            double variance = moment.m2 / (double)(moment.n - 1L);
            if(moment.n <= 3L || variance < 9.9999999999999998E-020D)
            {
                kurtosis = 0.0D;
            } else
            {
                double n = moment.n;
                kurtosis = (n * (n + 1.0D) * moment.m4 - 3D * moment.m2 * moment.m2 * (n - 1.0D)) / ((n - 1.0D) * (n - 2D) * (n - 3D) * variance * variance);
            }
        }
        return kurtosis;
    }

    public void clear()
    {
        if(incMoment)
            moment.clear();
        else
            throw MathRuntimeException.createIllegalStateException("statistics constructed from external moments cannot be cleared", new Object[0]);
    }

    public long getN()
    {
        return moment.getN();
    }

    public double evaluate(double values[], int begin, int length)
    {
        double kurt = (0.0D / 0.0D);
        if(test(values, begin, length) && length > 3)
        {
            Variance variance = new Variance();
            variance.incrementAll(values, begin, length);
            double mean = variance.moment.m1;
            double stdDev = Math.sqrt(variance.getResult());
            double accum3 = 0.0D;
            for(int i = begin; i < begin + length; i++)
                accum3 += Math.pow(values[i] - mean, 4D);

            accum3 /= Math.pow(stdDev, 4D);
            double n0 = length;
            double coefficientOne = (n0 * (n0 + 1.0D)) / ((n0 - 1.0D) * (n0 - 2D) * (n0 - 3D));
            double termTwo = (3D * Math.pow(n0 - 1.0D, 2D)) / ((n0 - 2D) * (n0 - 3D));
            kurt = coefficientOne * accum3 - termTwo;
        }
        return kurt;
    }

    public Kurtosis copy()
    {
        Kurtosis result = new Kurtosis();
        copy(this, result);
        return result;
    }

    public static void copy(Kurtosis source, Kurtosis dest)
    {
        dest.moment = source.moment.copy();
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

    private static final long serialVersionUID = 0x26a468dc400966b7L;
    protected FourthMoment moment;
    protected boolean incMoment;
}
