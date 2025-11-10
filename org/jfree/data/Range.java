// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Range.java

package org.jfree.data;

import java.io.Serializable;

public class Range
    implements Serializable
{

    public Range(double lower, double upper)
    {
        if(lower > upper)
        {
            String msg = "Range(double, double): require lower (" + lower + ") <= upper (" + upper + ").";
            throw new IllegalArgumentException(msg);
        } else
        {
            this.lower = lower;
            this.upper = upper;
            return;
        }
    }

    public double getLowerBound()
    {
        return lower;
    }

    public double getUpperBound()
    {
        return upper;
    }

    public double getLength()
    {
        return upper - lower;
    }

    public double getCentralValue()
    {
        return lower / 2D + upper / 2D;
    }

    public boolean contains(double value)
    {
        return value >= lower && value <= upper;
    }

    public boolean intersects(double b0, double b1)
    {
        if(b0 <= lower)
            return b1 > lower;
        else
            return b0 < upper && b1 >= b0;
    }

    public boolean intersects(Range range)
    {
        return intersects(range.getLowerBound(), range.getUpperBound());
    }

    public double constrain(double value)
    {
        double result = value;
        if(!contains(value))
            if(value > upper)
                result = upper;
            else
            if(value < lower)
                result = lower;
        return result;
    }

    public static Range combine(Range range1, Range range2)
    {
        if(range1 == null)
            return range2;
        if(range2 == null)
        {
            return range1;
        } else
        {
            double l = Math.min(range1.getLowerBound(), range2.getLowerBound());
            double u = Math.max(range1.getUpperBound(), range2.getUpperBound());
            return new Range(l, u);
        }
    }

    public static Range expandToInclude(Range range, double value)
    {
        if(range == null)
            return new Range(value, value);
        if(value < range.getLowerBound())
            return new Range(value, range.getUpperBound());
        if(value > range.getUpperBound())
            return new Range(range.getLowerBound(), value);
        else
            return range;
    }

    public static Range expand(Range range, double lowerMargin, double upperMargin)
    {
        if(range == null)
            throw new IllegalArgumentException("Null 'range' argument.");
        double length = range.getLength();
        double lower = range.getLowerBound() - length * lowerMargin;
        double upper = range.getUpperBound() + length * upperMargin;
        if(lower > upper)
        {
            lower = lower / 2D + upper / 2D;
            upper = lower;
        }
        return new Range(lower, upper);
    }

    public static Range shift(Range base, double delta)
    {
        return shift(base, delta, false);
    }

    public static Range shift(Range base, double delta, boolean allowZeroCrossing)
    {
        if(base == null)
            throw new IllegalArgumentException("Null 'base' argument.");
        if(allowZeroCrossing)
            return new Range(base.getLowerBound() + delta, base.getUpperBound() + delta);
        else
            return new Range(shiftWithNoZeroCrossing(base.getLowerBound(), delta), shiftWithNoZeroCrossing(base.getUpperBound(), delta));
    }

    private static double shiftWithNoZeroCrossing(double value, double delta)
    {
        if(value > 0.0D)
            return Math.max(value + delta, 0.0D);
        if(value < 0.0D)
            return Math.min(value + delta, 0.0D);
        else
            return value + delta;
    }

    public static Range scale(Range base, double factor)
    {
        if(base == null)
            throw new IllegalArgumentException("Null 'base' argument.");
        if(factor < 0.0D)
            throw new IllegalArgumentException("Negative 'factor' argument.");
        else
            return new Range(base.getLowerBound() * factor, base.getUpperBound() * factor);
    }

    public boolean equals(Object obj)
    {
        if(!(obj instanceof Range))
            return false;
        Range range = (Range)obj;
        if(lower != range.lower)
            return false;
        return upper == range.upper;
    }

    public int hashCode()
    {
        long temp = Double.doubleToLongBits(lower);
        int result = (int)(temp ^ temp >>> 32);
        temp = Double.doubleToLongBits(upper);
        result = 29 * result + (int)(temp ^ temp >>> 32);
        return result;
    }

    public String toString()
    {
        return "Range[" + lower + "," + upper + "]";
    }

    private static final long serialVersionUID = 0xf36c0e4e53d113acL;
    private double lower;
    private double upper;
}
