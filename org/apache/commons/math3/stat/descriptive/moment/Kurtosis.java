// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Kurtosis.java

package org.apache.commons.math3.stat.descriptive.moment;

import java.io.Serializable;
import org.apache.commons.math3.exception.MathIllegalArgumentException;
import org.apache.commons.math3.exception.NullArgumentException;
import org.apache.commons.math3.stat.descriptive.*;
import org.apache.commons.math3.util.FastMath;
import org.apache.commons.math3.util.MathUtils;

// Referenced classes of package org.apache.commons.math3.stat.descriptive.moment:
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
        throws NullArgumentException
    {
        copy(original, this);
    }

    public void increment(double d)
    {
        if(incMoment)
            moment.increment(d);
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
                kurtosis = (n * (n + 1.0D) * moment.getResult() - 3D * moment.m2 * moment.m2 * (n - 1.0D)) / ((n - 1.0D) * (n - 2D) * (n - 3D) * variance * variance);
            }
        }
        return kurtosis;
    }

    public void clear()
    {
        if(incMoment)
            moment.clear();
    }

    public long getN()
    {
        return moment.getN();
    }

    public double evaluate(double values[], int begin, int length)
        throws MathIllegalArgumentException
    {
        double kurt = (0.0D / 0.0D);
        if(test(values, begin, length) && length > 3)
        {
            Variance variance = new Variance();
            variance.incrementAll(values, begin, length);
            double mean = variance.moment.m1;
            double stdDev = FastMath.sqrt(variance.getResult());
            double accum3 = 0.0D;
            for(int i = begin; i < begin + length; i++)
                accum3 += FastMath.pow(values[i] - mean, 4D);

            accum3 /= FastMath.pow(stdDev, 4D);
            double n0 = length;
            double coefficientOne = (n0 * (n0 + 1.0D)) / ((n0 - 1.0D) * (n0 - 2D) * (n0 - 3D));
            double termTwo = (3D * FastMath.pow(n0 - 1.0D, 2D)) / ((n0 - 2D) * (n0 - 3D));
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
        throws NullArgumentException
    {
        MathUtils.checkNotNull(source);
        MathUtils.checkNotNull(dest);
        dest.setData(source.getDataRef());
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
