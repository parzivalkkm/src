// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Mean.java

package org.apache.commons.math3.stat.descriptive.moment;

import java.io.Serializable;
import org.apache.commons.math3.exception.MathIllegalArgumentException;
import org.apache.commons.math3.exception.NullArgumentException;
import org.apache.commons.math3.stat.descriptive.*;
import org.apache.commons.math3.stat.descriptive.summary.Sum;
import org.apache.commons.math3.util.MathUtils;

// Referenced classes of package org.apache.commons.math3.stat.descriptive.moment:
//            FirstMoment

public class Mean extends AbstractStorelessUnivariateStatistic
    implements Serializable, WeightedEvaluation
{

    public Mean()
    {
        incMoment = true;
        moment = new FirstMoment();
    }

    public Mean(FirstMoment m1)
    {
        moment = m1;
        incMoment = false;
    }

    public Mean(Mean original)
        throws NullArgumentException
    {
        copy(original, this);
    }

    public void increment(double d)
    {
        if(incMoment)
            moment.increment(d);
    }

    public void clear()
    {
        if(incMoment)
            moment.clear();
    }

    public double getResult()
    {
        return moment.m1;
    }

    public long getN()
    {
        return moment.getN();
    }

    public double evaluate(double values[], int begin, int length)
        throws MathIllegalArgumentException
    {
        if(test(values, begin, length))
        {
            Sum sum = new Sum();
            double sampleSize = length;
            double xbar = sum.evaluate(values, begin, length) / sampleSize;
            double correction = 0.0D;
            for(int i = begin; i < begin + length; i++)
                correction += values[i] - xbar;

            return xbar + correction / sampleSize;
        } else
        {
            return (0.0D / 0.0D);
        }
    }

    public double evaluate(double values[], double weights[], int begin, int length)
        throws MathIllegalArgumentException
    {
        if(test(values, weights, begin, length))
        {
            Sum sum = new Sum();
            double sumw = sum.evaluate(weights, begin, length);
            double xbarw = sum.evaluate(values, weights, begin, length) / sumw;
            double correction = 0.0D;
            for(int i = begin; i < begin + length; i++)
                correction += weights[i] * (values[i] - xbarw);

            return xbarw + correction / sumw;
        } else
        {
            return (0.0D / 0.0D);
        }
    }

    public double evaluate(double values[], double weights[])
        throws MathIllegalArgumentException
    {
        return evaluate(values, weights, 0, values.length);
    }

    public Mean copy()
    {
        Mean result = new Mean();
        copy(this, result);
        return result;
    }

    public static void copy(Mean source, Mean dest)
        throws NullArgumentException
    {
        MathUtils.checkNotNull(source);
        MathUtils.checkNotNull(dest);
        dest.setData(source.getDataRef());
        dest.incMoment = source.incMoment;
        dest.moment = source.moment.copy();
    }

    public volatile StorelessUnivariateStatistic copy()
    {
        return copy();
    }

    public volatile UnivariateStatistic copy()
    {
        return copy();
    }

    private static final long serialVersionUID = 0xee038714457aebb4L;
    protected FirstMoment moment;
    protected boolean incMoment;
}
