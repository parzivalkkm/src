// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractStorelessUnivariateStatistic.java

package org.apache.commons.math3.stat.descriptive;

import org.apache.commons.math3.exception.MathIllegalArgumentException;
import org.apache.commons.math3.exception.NullArgumentException;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.util.MathUtils;
import org.apache.commons.math3.util.Precision;

// Referenced classes of package org.apache.commons.math3.stat.descriptive:
//            AbstractUnivariateStatistic, StorelessUnivariateStatistic, UnivariateStatistic

public abstract class AbstractStorelessUnivariateStatistic extends AbstractUnivariateStatistic
    implements StorelessUnivariateStatistic
{

    public AbstractStorelessUnivariateStatistic()
    {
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
        if(test(values, begin, length))
        {
            clear();
            incrementAll(values, begin, length);
        }
        return getResult();
    }

    public abstract StorelessUnivariateStatistic copy();

    public abstract void clear();

    public abstract double getResult();

    public abstract void increment(double d);

    public void incrementAll(double values[])
        throws MathIllegalArgumentException
    {
        if(values == null)
        {
            throw new NullArgumentException(LocalizedFormats.INPUT_ARRAY, new Object[0]);
        } else
        {
            incrementAll(values, 0, values.length);
            return;
        }
    }

    public void incrementAll(double values[], int begin, int length)
        throws MathIllegalArgumentException
    {
        if(test(values, begin, length))
        {
            int k = begin + length;
            for(int i = begin; i < k; i++)
                increment(values[i]);

        }
    }

    public boolean equals(Object object)
    {
        if(object == this)
            return true;
        if(!(object instanceof AbstractStorelessUnivariateStatistic))
        {
            return false;
        } else
        {
            AbstractStorelessUnivariateStatistic stat = (AbstractStorelessUnivariateStatistic)object;
            return Precision.equalsIncludingNaN(stat.getResult(), getResult()) && Precision.equalsIncludingNaN(stat.getN(), getN());
        }
    }

    public int hashCode()
    {
        return 31 * (31 + MathUtils.hash(getResult())) + MathUtils.hash(getN());
    }

    public volatile UnivariateStatistic copy()
    {
        return copy();
    }
}
