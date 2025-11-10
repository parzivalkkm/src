// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Interval.java

package org.apache.commons.math3.geometry.euclidean.oned;

import org.apache.commons.math3.geometry.partitioning.Region;

public class Interval
{

    public Interval(double lower, double upper)
    {
        this.lower = lower;
        this.upper = upper;
    }

    public double getInf()
    {
        return lower;
    }

    /**
     * @deprecated Method getLower is deprecated
     */

    public double getLower()
    {
        return getInf();
    }

    public double getSup()
    {
        return upper;
    }

    /**
     * @deprecated Method getUpper is deprecated
     */

    public double getUpper()
    {
        return getSup();
    }

    public double getSize()
    {
        return upper - lower;
    }

    /**
     * @deprecated Method getLength is deprecated
     */

    public double getLength()
    {
        return getSize();
    }

    public double getBarycenter()
    {
        return 0.5D * (lower + upper);
    }

    /**
     * @deprecated Method getMidPoint is deprecated
     */

    public double getMidPoint()
    {
        return getBarycenter();
    }

    public org.apache.commons.math3.geometry.partitioning.Region.Location checkPoint(double point, double tolerance)
    {
        if(point < lower - tolerance || point > upper + tolerance)
            return org.apache.commons.math3.geometry.partitioning.Region.Location.OUTSIDE;
        if(point > lower + tolerance && point < upper - tolerance)
            return org.apache.commons.math3.geometry.partitioning.Region.Location.INSIDE;
        else
            return org.apache.commons.math3.geometry.partitioning.Region.Location.BOUNDARY;
    }

    private final double lower;
    private final double upper;
}
