// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Variance.java

package org.apache.commons.math3.stat.descriptive.moment;

import java.io.Serializable;
import org.apache.commons.math3.exception.MathIllegalArgumentException;
import org.apache.commons.math3.exception.NullArgumentException;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.stat.descriptive.*;
import org.apache.commons.math3.util.MathUtils;

// Referenced classes of package org.apache.commons.math3.stat.descriptive.moment:
//            SecondMoment, Mean

public class Variance extends AbstractStorelessUnivariateStatistic
    implements Serializable, WeightedEvaluation
{

    public Variance()
    {
        moment = null;
        incMoment = true;
        isBiasCorrected = true;
        moment = new SecondMoment();
    }

    public Variance(SecondMoment m2)
    {
        moment = null;
        incMoment = true;
        isBiasCorrected = true;
        incMoment = false;
        moment = m2;
    }

    public Variance(boolean isBiasCorrected)
    {
        moment = null;
        incMoment = true;
        this.isBiasCorrected = true;
        moment = new SecondMoment();
        this.isBiasCorrected = isBiasCorrected;
    }

    public Variance(boolean isBiasCorrected, SecondMoment m2)
    {
        moment = null;
        incMoment = true;
        this.isBiasCorrected = true;
        incMoment = false;
        moment = m2;
        this.isBiasCorrected = isBiasCorrected;
    }

    public Variance(Variance original)
        throws NullArgumentException
    {
        moment = null;
        incMoment = true;
        isBiasCorrected = true;
        copy(original, this);
    }

    public void increment(double d)
    {
        if(incMoment)
            moment.increment(d);
    }

    public double getResult()
    {
        if(moment.n == 0L)
            return (0.0D / 0.0D);
        if(moment.n == 1L)
            return 0.0D;
        if(isBiasCorrected)
            return moment.m2 / ((double)moment.n - 1.0D);
        else
            return moment.m2 / (double)moment.n;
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

    public double evaluate(double values[])
        throws MathIllegalArgumentException
    {
        if(values == null)
            throw new NullArgumentException(LocalizedFormats.INPUT_ARRAY, new Object[0]);
        else
            return evaluate(values, 0, values.length);
    }

    public double evaluate(double values[], int begin, int length)
        throws MathIllegalArgumentException
    {
        double var = (0.0D / 0.0D);
        if(test(values, begin, length))
        {
            clear();
            if(length == 1)
                var = 0.0D;
            else
            if(length > 1)
            {
                Mean mean = new Mean();
                double m = mean.evaluate(values, begin, length);
                var = evaluate(values, m, begin, length);
            }
        }
        return var;
    }

    public double evaluate(double values[], double weights[], int begin, int length)
        throws MathIllegalArgumentException
    {
        double var = (0.0D / 0.0D);
        if(test(values, weights, begin, length))
        {
            clear();
            if(length == 1)
                var = 0.0D;
            else
            if(length > 1)
            {
                Mean mean = new Mean();
                double m = mean.evaluate(values, weights, begin, length);
                var = evaluate(values, weights, m, begin, length);
            }
        }
        return var;
    }

    public double evaluate(double values[], double weights[])
        throws MathIllegalArgumentException
    {
        return evaluate(values, weights, 0, values.length);
    }

    public double evaluate(double values[], double mean, int begin, int length)
        throws MathIllegalArgumentException
    {
        double var = (0.0D / 0.0D);
        if(test(values, begin, length))
            if(length == 1)
                var = 0.0D;
            else
            if(length > 1)
            {
                double accum = 0.0D;
                double dev = 0.0D;
                double accum2 = 0.0D;
                for(int i = begin; i < begin + length; i++)
                {
                    dev = values[i] - mean;
                    accum += dev * dev;
                    accum2 += dev;
                }

                double len = length;
                if(isBiasCorrected)
                    var = (accum - (accum2 * accum2) / len) / (len - 1.0D);
                else
                    var = (accum - (accum2 * accum2) / len) / len;
            }
        return var;
    }

    public double evaluate(double values[], double mean)
        throws MathIllegalArgumentException
    {
        return evaluate(values, mean, 0, values.length);
    }

    public double evaluate(double values[], double weights[], double mean, int begin, int length)
        throws MathIllegalArgumentException
    {
        double var = (0.0D / 0.0D);
        if(test(values, weights, begin, length))
            if(length == 1)
                var = 0.0D;
            else
            if(length > 1)
            {
                double accum = 0.0D;
                double dev = 0.0D;
                double accum2 = 0.0D;
                for(int i = begin; i < begin + length; i++)
                {
                    dev = values[i] - mean;
                    accum += weights[i] * (dev * dev);
                    accum2 += weights[i] * dev;
                }

                double sumWts = 0.0D;
                for(int i = begin; i < begin + length; i++)
                    sumWts += weights[i];

                if(isBiasCorrected)
                    var = (accum - (accum2 * accum2) / sumWts) / (sumWts - 1.0D);
                else
                    var = (accum - (accum2 * accum2) / sumWts) / sumWts;
            }
        return var;
    }

    public double evaluate(double values[], double weights[], double mean)
        throws MathIllegalArgumentException
    {
        return evaluate(values, weights, mean, 0, values.length);
    }

    public boolean isBiasCorrected()
    {
        return isBiasCorrected;
    }

    public void setBiasCorrected(boolean biasCorrected)
    {
        isBiasCorrected = biasCorrected;
    }

    public Variance copy()
    {
        Variance result = new Variance();
        copy(this, result);
        return result;
    }

    public static void copy(Variance source, Variance dest)
        throws NullArgumentException
    {
        MathUtils.checkNotNull(source);
        MathUtils.checkNotNull(dest);
        dest.setData(source.getDataRef());
        dest.moment = source.moment.copy();
        dest.isBiasCorrected = source.isBiasCorrected;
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

    private static final long serialVersionUID = 0x818bce2f5b1467c6L;
    protected SecondMoment moment;
    protected boolean incMoment;
    private boolean isBiasCorrected;
}
