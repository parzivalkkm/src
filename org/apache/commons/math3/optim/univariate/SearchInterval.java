// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SearchInterval.java

package org.apache.commons.math3.optim.univariate;

import org.apache.commons.math3.exception.NumberIsTooLargeException;
import org.apache.commons.math3.exception.OutOfRangeException;
import org.apache.commons.math3.optim.OptimizationData;

public class SearchInterval
    implements OptimizationData
{

    public SearchInterval(double lo, double hi, double init)
    {
        if(lo >= hi)
            throw new NumberIsTooLargeException(Double.valueOf(lo), Double.valueOf(hi), false);
        if(init < lo || init > hi)
        {
            throw new OutOfRangeException(Double.valueOf(init), Double.valueOf(lo), Double.valueOf(hi));
        } else
        {
            lower = lo;
            upper = hi;
            start = init;
            return;
        }
    }

    public SearchInterval(double lo, double hi)
    {
        this(lo, hi, 0.5D * (lo + hi));
    }

    public double getMin()
    {
        return lower;
    }

    public double getMax()
    {
        return upper;
    }

    public double getStartValue()
    {
        return start;
    }

    private final double lower;
    private final double upper;
    private final double start;
}
