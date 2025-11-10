// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   OHLC.java

package org.jfree.data.time.ohlc;

import java.io.Serializable;
import org.jfree.chart.HashUtilities;

public class OHLC
    implements Serializable
{

    public OHLC(double open, double high, double low, double close)
    {
        this.open = open;
        this.close = close;
        this.high = high;
        this.low = low;
    }

    public double getOpen()
    {
        return open;
    }

    public double getClose()
    {
        return close;
    }

    public double getHigh()
    {
        return high;
    }

    public double getLow()
    {
        return low;
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof OHLC))
            return false;
        OHLC that = (OHLC)obj;
        if(open != that.open)
            return false;
        if(close != that.close)
            return false;
        if(high != that.high)
            return false;
        return low == that.low;
    }

    public int hashCode()
    {
        int result = 193;
        result = HashUtilities.hashCode(result, open);
        result = HashUtilities.hashCode(result, high);
        result = HashUtilities.hashCode(result, low);
        result = HashUtilities.hashCode(result, close);
        return result;
    }

    private double open;
    private double close;
    private double high;
    private double low;
}
