// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractUnivariateStatistic.java

package org.apache.commons.math3.stat.descriptive;

import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.util.MathArrays;

// Referenced classes of package org.apache.commons.math3.stat.descriptive:
//            UnivariateStatistic

public abstract class AbstractUnivariateStatistic
    implements UnivariateStatistic
{

    public AbstractUnivariateStatistic()
    {
    }

    public void setData(double values[])
    {
        storedData = values != null ? (double[])values.clone() : null;
    }

    public double[] getData()
    {
        return storedData != null ? (double[])storedData.clone() : null;
    }

    protected double[] getDataRef()
    {
        return storedData;
    }

    public void setData(double values[], int begin, int length)
        throws MathIllegalArgumentException
    {
        if(values == null)
            throw new NullArgumentException(LocalizedFormats.INPUT_ARRAY, new Object[0]);
        if(begin < 0)
            throw new NotPositiveException(LocalizedFormats.START_POSITION, Integer.valueOf(begin));
        if(length < 0)
            throw new NotPositiveException(LocalizedFormats.LENGTH, Integer.valueOf(length));
        if(begin + length > values.length)
        {
            throw new NumberIsTooLargeException(LocalizedFormats.SUBARRAY_ENDS_AFTER_ARRAY_END, Integer.valueOf(begin + length), Integer.valueOf(values.length), true);
        } else
        {
            storedData = new double[length];
            System.arraycopy(values, begin, storedData, 0, length);
            return;
        }
    }

    public double evaluate()
        throws MathIllegalArgumentException
    {
        return evaluate(storedData);
    }

    public double evaluate(double values[])
        throws MathIllegalArgumentException
    {
        test(values, 0, 0);
        return evaluate(values, 0, values.length);
    }

    public abstract double evaluate(double ad[], int i, int j)
        throws MathIllegalArgumentException;

    public abstract UnivariateStatistic copy();

    protected boolean test(double values[], int begin, int length)
        throws MathIllegalArgumentException
    {
        return MathArrays.verifyValues(values, begin, length, false);
    }

    protected boolean test(double values[], int begin, int length, boolean allowEmpty)
        throws MathIllegalArgumentException
    {
        return MathArrays.verifyValues(values, begin, length, allowEmpty);
    }

    protected boolean test(double values[], double weights[], int begin, int length)
        throws MathIllegalArgumentException
    {
        return MathArrays.verifyValues(values, weights, begin, length, false);
    }

    protected boolean test(double values[], double weights[], int begin, int length, boolean allowEmpty)
        throws MathIllegalArgumentException
    {
        return MathArrays.verifyValues(values, weights, begin, length, allowEmpty);
    }

    private double storedData[];
}
