// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Arc.java

package org.apache.commons.math3.geometry.spherical.oned;

import org.apache.commons.math3.exception.NumberIsTooLargeException;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.geometry.partitioning.Region;
import org.apache.commons.math3.util.MathUtils;
import org.apache.commons.math3.util.Precision;

public class Arc
{

    public Arc(double lower, double upper, double tolerance)
        throws NumberIsTooLargeException
    {
        this.tolerance = tolerance;
        if(Precision.equals(lower, upper, 0) || upper - lower >= 6.2831853071795862D)
        {
            this.lower = 0.0D;
            this.upper = 6.2831853071795862D;
            middle = 3.1415926535897931D;
        } else
        if(lower <= upper)
        {
            this.lower = MathUtils.normalizeAngle(lower, 3.1415926535897931D);
            this.upper = this.lower + (upper - lower);
            middle = 0.5D * (this.lower + this.upper);
        } else
        {
            throw new NumberIsTooLargeException(LocalizedFormats.ENDPOINTS_NOT_AN_INTERVAL, Double.valueOf(lower), Double.valueOf(upper), true);
        }
    }

    public double getInf()
    {
        return lower;
    }

    public double getSup()
    {
        return upper;
    }

    public double getSize()
    {
        return upper - lower;
    }

    public double getBarycenter()
    {
        return middle;
    }

    public double getTolerance()
    {
        return tolerance;
    }

    public org.apache.commons.math3.geometry.partitioning.Region.Location checkPoint(double point)
    {
        double normalizedPoint = MathUtils.normalizeAngle(point, middle);
        if(normalizedPoint < lower - tolerance || normalizedPoint > upper + tolerance)
            return org.apache.commons.math3.geometry.partitioning.Region.Location.OUTSIDE;
        if(normalizedPoint > lower + tolerance && normalizedPoint < upper - tolerance)
            return org.apache.commons.math3.geometry.partitioning.Region.Location.INSIDE;
        else
            return getSize() < 6.2831853071795862D - tolerance ? org.apache.commons.math3.geometry.partitioning.Region.Location.BOUNDARY : org.apache.commons.math3.geometry.partitioning.Region.Location.INSIDE;
    }

    private final double lower;
    private final double upper;
    private final double middle;
    private final double tolerance;
}
