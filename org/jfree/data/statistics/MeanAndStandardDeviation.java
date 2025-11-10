// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MeanAndStandardDeviation.java

package org.jfree.data.statistics;

import java.io.Serializable;
import org.jfree.util.ObjectUtilities;

public class MeanAndStandardDeviation
    implements Serializable
{

    public MeanAndStandardDeviation(double mean, double standardDeviation)
    {
        this(((Number) (new Double(mean))), ((Number) (new Double(standardDeviation))));
    }

    public MeanAndStandardDeviation(Number mean, Number standardDeviation)
    {
        this.mean = mean;
        this.standardDeviation = standardDeviation;
    }

    public Number getMean()
    {
        return mean;
    }

    public double getMeanValue()
    {
        double result = (0.0D / 0.0D);
        if(mean != null)
            result = mean.doubleValue();
        return result;
    }

    public Number getStandardDeviation()
    {
        return standardDeviation;
    }

    public double getStandardDeviationValue()
    {
        double result = (0.0D / 0.0D);
        if(standardDeviation != null)
            result = standardDeviation.doubleValue();
        return result;
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof MeanAndStandardDeviation))
            return false;
        MeanAndStandardDeviation that = (MeanAndStandardDeviation)obj;
        if(!ObjectUtilities.equal(mean, that.mean))
            return false;
        return ObjectUtilities.equal(standardDeviation, that.standardDeviation);
    }

    public String toString()
    {
        return "[" + mean + ", " + standardDeviation + "]";
    }

    private static final long serialVersionUID = 0x66e1ee8080fb412bL;
    private Number mean;
    private Number standardDeviation;
}
