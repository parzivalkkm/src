// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NormalDistributionFunction2D.java

package org.jfree.data.function;

import java.io.Serializable;
import org.jfree.chart.HashUtilities;

// Referenced classes of package org.jfree.data.function:
//            Function2D

public class NormalDistributionFunction2D
    implements Function2D, Serializable
{

    public NormalDistributionFunction2D(double mean, double std)
    {
        if(std <= 0.0D)
        {
            throw new IllegalArgumentException("Requires 'std' > 0.");
        } else
        {
            this.mean = mean;
            this.std = std;
            factor = 1.0D / (std * Math.sqrt(6.2831853071795862D));
            denominator = 2D * std * std;
            return;
        }
    }

    public double getMean()
    {
        return mean;
    }

    public double getStandardDeviation()
    {
        return std;
    }

    public double getValue(double x)
    {
        double z = x - mean;
        return factor * Math.exp((-z * z) / denominator);
    }

    public boolean equals(Object obj)
    {
        if(!(obj instanceof NormalDistributionFunction2D))
            return false;
        NormalDistributionFunction2D that = (NormalDistributionFunction2D)obj;
        if(mean != that.mean)
            return false;
        return std == that.std;
    }

    public int hashCode()
    {
        int result = 29;
        result = HashUtilities.hashCode(result, mean);
        result = HashUtilities.hashCode(result, std);
        return result;
    }

    private double mean;
    private double std;
    private double factor;
    private double denominator;
}
