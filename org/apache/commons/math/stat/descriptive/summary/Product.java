// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Product.java

package org.apache.commons.math.stat.descriptive.summary;

import java.io.Serializable;
import org.apache.commons.math.stat.descriptive.*;

public class Product extends AbstractStorelessUnivariateStatistic
    implements Serializable, WeightedEvaluation
{

    public Product()
    {
        n = 0L;
        value = (0.0D / 0.0D);
    }

    public Product(Product original)
    {
        copy(original, this);
    }

    public void increment(double d)
    {
        if(n == 0L)
            value = d;
        else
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
        value = (0.0D / 0.0D);
        n = 0L;
    }

    public double evaluate(double values[], int begin, int length)
    {
        double product = (0.0D / 0.0D);
        if(test(values, begin, length))
        {
            product = 1.0D;
            for(int i = begin; i < begin + length; i++)
                product *= values[i];

        }
        return product;
    }

    public double evaluate(double values[], double weights[], int begin, int length)
    {
        double product = (0.0D / 0.0D);
        if(test(values, weights, begin, length))
        {
            product = 1.0D;
            for(int i = begin; i < begin + length; i++)
                product *= Math.pow(values[i], weights[i]);

        }
        return product;
    }

    public double evaluate(double values[], double weights[])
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
    {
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
