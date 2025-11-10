// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StatsAccumulator.java

package com.google.common.math;

import com.google.common.base.Preconditions;
import com.google.common.primitives.Doubles;
import java.util.Iterator;

// Referenced classes of package com.google.common.math:
//            Stats, DoubleUtils

public final class StatsAccumulator
{

    public StatsAccumulator()
    {
        count = 0L;
        mean = 0.0D;
        sumOfSquaresOfDeltas = 0.0D;
        min = (0.0D / 0.0D);
        max = (0.0D / 0.0D);
    }

    public void add(double value)
    {
        if(count == 0L)
        {
            count = 1L;
            mean = value;
            min = value;
            max = value;
            if(!Doubles.isFinite(value))
                sumOfSquaresOfDeltas = (0.0D / 0.0D);
        } else
        {
            count++;
            if(Doubles.isFinite(value) && Doubles.isFinite(mean))
            {
                double delta = value - mean;
                mean += delta / (double)count;
                sumOfSquaresOfDeltas += delta * (value - mean);
            } else
            {
                mean = calculateNewMeanNonFinite(mean, value);
                sumOfSquaresOfDeltas = (0.0D / 0.0D);
            }
            min = Math.min(min, value);
            max = Math.max(max, value);
        }
    }

    public void addAll(Iterable values)
    {
        Number value;
        for(Iterator iterator = values.iterator(); iterator.hasNext(); add(value.doubleValue()))
            value = (Number)iterator.next();

    }

    public void addAll(Iterator values)
    {
        for(; values.hasNext(); add(((Number)values.next()).doubleValue()));
    }

    public transient void addAll(double values[])
    {
        double ad[] = values;
        int i = ad.length;
        for(int j = 0; j < i; j++)
        {
            double value = ad[j];
            add(value);
        }

    }

    public transient void addAll(int values[])
    {
        int ai[] = values;
        int i = ai.length;
        for(int j = 0; j < i; j++)
        {
            int value = ai[j];
            add(value);
        }

    }

    public transient void addAll(long values[])
    {
        long al[] = values;
        int i = al.length;
        for(int j = 0; j < i; j++)
        {
            long value = al[j];
            add(value);
        }

    }

    public void addAll(Stats values)
    {
        if(values.count() == 0L)
            return;
        if(count == 0L)
        {
            count = values.count();
            mean = values.mean();
            sumOfSquaresOfDeltas = values.sumOfSquaresOfDeltas();
            min = values.min();
            max = values.max();
        } else
        {
            count += values.count();
            if(Doubles.isFinite(mean) && Doubles.isFinite(values.mean()))
            {
                double delta = values.mean() - mean;
                mean += (delta * (double)values.count()) / (double)count;
                sumOfSquaresOfDeltas += values.sumOfSquaresOfDeltas() + delta * (values.mean() - mean) * (double)values.count();
            } else
            {
                mean = calculateNewMeanNonFinite(mean, values.mean());
                sumOfSquaresOfDeltas = (0.0D / 0.0D);
            }
            min = Math.min(min, values.min());
            max = Math.max(max, values.max());
        }
    }

    public Stats snapshot()
    {
        return new Stats(count, mean, sumOfSquaresOfDeltas, min, max);
    }

    public long count()
    {
        return count;
    }

    public double mean()
    {
        Preconditions.checkState(count != 0L);
        return mean;
    }

    public final double sum()
    {
        return mean * (double)count;
    }

    public final double populationVariance()
    {
        Preconditions.checkState(count != 0L);
        if(Double.isNaN(sumOfSquaresOfDeltas))
            return (0.0D / 0.0D);
        if(count == 1L)
            return 0.0D;
        else
            return DoubleUtils.ensureNonNegative(sumOfSquaresOfDeltas) / (double)count;
    }

    public final double populationStandardDeviation()
    {
        return Math.sqrt(populationVariance());
    }

    public final double sampleVariance()
    {
        Preconditions.checkState(count > 1L);
        if(Double.isNaN(sumOfSquaresOfDeltas))
            return (0.0D / 0.0D);
        else
            return DoubleUtils.ensureNonNegative(sumOfSquaresOfDeltas) / (double)(count - 1L);
    }

    public final double sampleStandardDeviation()
    {
        return Math.sqrt(sampleVariance());
    }

    public double min()
    {
        Preconditions.checkState(count != 0L);
        return min;
    }

    public double max()
    {
        Preconditions.checkState(count != 0L);
        return max;
    }

    double sumOfSquaresOfDeltas()
    {
        return sumOfSquaresOfDeltas;
    }

    static double calculateNewMeanNonFinite(double previousMean, double value)
    {
        if(Doubles.isFinite(previousMean))
            return value;
        if(Doubles.isFinite(value) || previousMean == value)
            return previousMean;
        else
            return (0.0D / 0.0D);
    }

    private long count;
    private double mean;
    private double sumOfSquaresOfDeltas;
    private double min;
    private double max;
}
