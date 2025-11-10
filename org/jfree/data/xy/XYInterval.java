// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XYInterval.java

package org.jfree.data.xy;

import java.io.Serializable;

public class XYInterval
    implements Serializable
{

    public XYInterval(double xLow, double xHigh, double y, double yLow, double yHigh)
    {
        this.xLow = xLow;
        this.xHigh = xHigh;
        this.y = y;
        this.yLow = yLow;
        this.yHigh = yHigh;
    }

    public double getXLow()
    {
        return xLow;
    }

    public double getXHigh()
    {
        return xHigh;
    }

    public double getY()
    {
        return y;
    }

    public double getYLow()
    {
        return yLow;
    }

    public double getYHigh()
    {
        return yHigh;
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof XYInterval))
            return false;
        XYInterval that = (XYInterval)obj;
        if(xLow != that.xLow)
            return false;
        if(xHigh != that.xHigh)
            return false;
        if(y != that.y)
            return false;
        if(yLow != that.yLow)
            return false;
        return yHigh == that.yHigh;
    }

    private double xLow;
    private double xHigh;
    private double y;
    private double yLow;
    private double yHigh;
}
