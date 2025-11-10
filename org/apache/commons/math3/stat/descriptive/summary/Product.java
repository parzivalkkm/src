// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Product.java

package org.apache.commons.math3.stat.descriptive.summary;

import java.io.Serializable;
import org.apache.commons.math3.exception.MathIllegalArgumentException;
import org.apache.commons.math3.exception.NullArgumentException;
import org.apache.commons.math3.stat.descriptive.*;
import org.apache.commons.math3.util.FastMath;
import org.apache.commons.math3.util.MathUtils;

public class Product extends AbstractStorelessUnivariateStatistic
    implements Serializable, WeightedEvaluation
{

    public Product()
    {
        n = 0L;
        value = 1.0D;
    }

    public Product(Product original)
        throws NullArgumentException
    {
        copy(original, this);
    }

    public void increment(double d)
    {
        value *= d;
        n++;
    }

    public double getResult()
    {
        return value;
    }

    public long getN()
    {
        return n;
    }

    public void clear()
    {
        value = 1.0D;
        n = 0L;
    }

    public double evaluate(double values[], int begin, int length)
        throws MathIllegalArgumentException
    {
        double product = (0.0D / 0.0D);
        if(test(values, begin, length, true))
        {
            product = 1.0D;
            for(int i = begin; i < begin + length; i++)
                product *= values[i];

        }
        return product;
    }

    public double evaluate(double values[], double weights[], int begin, int length)
        throws MathIllegalArgumentException
    {
        double product = (0.0D / 0.0D);
        if(test(values, weights, begin, length, true))
        {
            product = 1.0D;
            for(int i = begin; i < begin + length; i++)
                product *= FastMath.pow(values[i], weights[i]);

        }
        return product;
    }

    public double evaluate(double values[], double weights[])
        throws MathIllegalArgumentException
    {
        return evaluate(values, weights, 0, values.length);
    }

    public Product copy()
    {
        Product result = new Product();
        copy(this, result);
        return result;
    }

    public static void copy(Product source, Product dest)
        throws NullArgumentException
    {
        MathUtils.checkNotNull(source);
        MathUtils.checkNotNull(dest);
        dest.setData(source.getDataRef());
        dest.n = source.n;
        dest.value = source.value;
    }

    public volatile StorelessUnivariateStatistic copy()
    {
        return copy();
    }

    public volatile UnivariateStatistic copy()
    {
        return copy();
    }

    private static final long serialVersionUID = 0x2731aa96cc7d290aL;
    private long n;
    private double value;
}
