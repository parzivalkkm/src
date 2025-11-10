// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ConfidenceInterval.java

package org.apache.commons.math3.stat.interval;

import org.apache.commons.math3.exception.MathIllegalArgumentException;
import org.apache.commons.math3.exception.util.LocalizedFormats;

public class ConfidenceInterval
{

    public ConfidenceInterval(double lowerBound, double upperBound, double confidenceLevel)
    {
        checkParameters(lowerBound, upperBound, confidenceLevel);
        this.lowerBound = lowerBound;
        this.upperBound = upperBound;
        this.confidenceLevel = confidenceLevel;
    }

    public double getLowerBound()
    {
        return lowerBound;
    }

    public double getUpperBound()
    {
        return upperBound;
    }

    public double getConfidenceLevel()
    {
        return confidenceLevel;
    }

    public String toString()
    {
        return (new StringBuilder()).append("[").append(lowerBound).append(";").append(upperBound).append("] (confidence level:").append(confidenceLevel).append(")").toString();
    }

    private void checkParameters(double lower, double upper, double confidence)
    {
        if(lower >= upper)
            throw new MathIllegalArgumentException(LocalizedFormats.LOWER_BOUND_NOT_BELOW_UPPER_BOUND, new Object[] {
                Double.valueOf(lower), Double.valueOf(upper)
            });
        if(confidence <= 0.0D || confidence >= 1.0D)
            throw new MathIllegalArgumentException(LocalizedFormats.OUT_OF_BOUNDS_CONFIDENCE_LEVEL, new Object[] {
                Double.valueOf(confidence), Integer.valueOf(0), Integer.valueOf(1)
            });
        else
            return;
    }

    private double lowerBound;
    private double upperBound;
    private double confidenceLevel;
}
