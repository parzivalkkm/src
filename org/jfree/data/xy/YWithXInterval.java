// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   YWithXInterval.java

package org.jfree.data.xy;

import java.io.Serializable;

public class YWithXInterval
    implements Serializable
{

    public YWithXInterval(double y, double xLow, double xHigh)
    {
        this.y = y;
        this.xLow = xLow;
        this.xHigh = xHigh;
    }

    public double getY()
    {
        return y;
    }

    public double getXLow()
    {
        return xLow;
    }

    public double getXHigh()
    {
        return xHigh;
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof YWithXInterval))
            return false;
        YWithXInterval that = (YWithXInterval)obj;
        if(y != that.y)
            return false;
        if(xLow != that.xLow)
            return false;
        return xHigh == that.xHigh;
    }

    private double y;
    private double xLow;
    private double xHigh;
}
