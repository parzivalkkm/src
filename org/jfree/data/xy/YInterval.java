// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   YInterval.java

package org.jfree.data.xy;

import java.io.Serializable;

public class YInterval
    implements Serializable
{

    public YInterval(double y, double yLow, double yHigh)
    {
        this.y = y;
        this.yLow = yLow;
        this.yHigh = yHigh;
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
        if(!(obj instanceof YInterval))
            return false;
        YInterval that = (YInterval)obj;
        if(y != that.y)
            return false;
        if(yLow != that.yLow)
            return false;
        return yHigh == that.yHigh;
    }

    private double y;
    private double yLow;
    private double yHigh;
}
