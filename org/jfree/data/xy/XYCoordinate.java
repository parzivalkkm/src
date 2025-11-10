// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XYCoordinate.java

package org.jfree.data.xy;

import java.io.Serializable;

public class XYCoordinate
    implements Comparable, Serializable
{

    public XYCoordinate()
    {
        this(0.0D, 0.0D);
    }

    public XYCoordinate(double x, double y)
    {
        this.x = x;
        this.y = y;
    }

    public double getX()
    {
        return x;
    }

    public double getY()
    {
        return y;
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof XYCoordinate))
            return false;
        XYCoordinate that = (XYCoordinate)obj;
        if(x != that.x)
            return false;
        return y == that.y;
    }

    public int hashCode()
    {
        int result = 193;
        long temp = Double.doubleToLongBits(x);
        result = 37 * result + (int)(temp ^ temp >>> 32);
        temp = Double.doubleToLongBits(y);
        result = 37 * result + (int)(temp ^ temp >>> 32);
        return result;
    }

    public String toString()
    {
        return "(" + x + ", " + y + ")";
    }

    public int compareTo(Object obj)
    {
        if(!(obj instanceof XYCoordinate))
            throw new IllegalArgumentException("Incomparable object.");
        XYCoordinate that = (XYCoordinate)obj;
        if(x > that.x)
            return 1;
        if(x < that.x)
            return -1;
        if(y > that.y)
            return 1;
        return y >= that.y ? 0 : -1;
    }

    private double x;
    private double y;
}
