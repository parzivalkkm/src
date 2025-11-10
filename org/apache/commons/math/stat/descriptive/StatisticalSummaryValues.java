// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StatisticalSummaryValues.java

package org.apache.commons.math.stat.descriptive;

import java.io.Serializable;
import org.apache.commons.math.util.MathUtils;

// Referenced classes of package org.apache.commons.math.stat.descriptive:
//            StatisticalSummary

public class StatisticalSummaryValues
    implements Serializable, StatisticalSummary
{

    public StatisticalSummaryValues(double mean, double variance, long n, double max, double min, double sum)
    {
        this.mean = mean;
        this.variance = variance;
        this.n = n;
        this.max = max;
        this.min = min;
        this.sum = sum;
    }

    public double getMax()
    {
        return max;
    }

    public double getMean()
    {
        return mean;
    }

    public double getMin()
    {
        return min;
    }

    public long getN()
    {
        return n;
    }

    public double getSum()
    {
        return sum;
    }

    public double getStandardDeviation()
    {
        return Math.sqrt(variance);
    }

    public double getVariance()
    {
        return variance;
    }

    public boolean equals(Object object)
    {
        if(object == this)
            return true;
        if(!(object instanceof StatisticalSummaryValues))
        {
            return false;
        } else
        {
            StatisticalSummaryValues stat = (StatisticalSummaryValues)object;
            return MathUtils.equals(stat.getMax(), getMax()) && MathUtils.equals(stat.getMean(), getMean()) && MathUtils.equals(stat.getMin(), getMin()) && MathUtils.equals(stat.getN(), getN()) && MathUtils.equals(stat.getSum(), getSum()) && MathUtils.equals(stat.getVariance(), getVariance());
        }
    }

    public int hashCode()
    {
        int result = 31 + MathUtils.hash(getMax());
        result = result * 31 + MathUtils.hash(getMean());
        result = result * 31 + MathUtils.hash(getMin());
        result = result * 31 + MathUtils.hash(getN());
        result = result * 31 + MathUtils.hash(getSum());
        result = result * 31 + MathUtils.hash(getVariance());
        return result;
    }

    private static final long serialVersionUID = 0xb919b396d6ded6d8L;
    private final double mean;
    private final double variance;
    private final long n;
    private final double max;
    private final double min;
    private final double sum;
}
