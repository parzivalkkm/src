// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TickUnit.java

package org.jfree.chart.axis;

import java.io.Serializable;

public abstract class TickUnit
    implements Comparable, Serializable
{

    public TickUnit(double size)
    {
        this.size = size;
    }

    public TickUnit(double size, int minorTickCount)
    {
        this.size = size;
        this.minorTickCount = minorTickCount;
    }

    public double getSize()
    {
        return size;
    }

    public int getMinorTickCount()
    {
        return minorTickCount;
    }

    public String valueToString(double value)
    {
        return String.valueOf(value);
    }

    public int compareTo(Object object)
    {
        if(object instanceof TickUnit)
        {
            TickUnit other = (TickUnit)object;
            if(size > other.getSize())
                return 1;
            return size >= other.getSize() ? 0 : -1;
        } else
        {
            return -1;
        }
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof TickUnit))
            return false;
        TickUnit that = (TickUnit)obj;
        if(size != that.size)
            return false;
        return minorTickCount == that.minorTickCount;
    }

    public int hashCode()
    {
        long temp = size == 0.0D ? 0L : Double.doubleToLongBits(size);
        return (int)(temp ^ temp >>> 32);
    }

    private static final long serialVersionUID = 0x71485e0083bccd6L;
    private double size;
    private int minorTickCount;
}
