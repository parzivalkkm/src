// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   OHLCDataItem.java

package org.jfree.data.xy;

import java.io.Serializable;
import java.util.Date;

public class OHLCDataItem
    implements Comparable, Serializable
{

    public OHLCDataItem(Date date, double open, double high, double low, 
            double close, double volume)
    {
        if(date == null)
        {
            throw new IllegalArgumentException("Null 'date' argument.");
        } else
        {
            this.date = date;
            this.open = new Double(open);
            this.high = new Double(high);
            this.low = new Double(low);
            this.close = new Double(close);
            this.volume = new Double(volume);
            return;
        }
    }

    public Date getDate()
    {
        return date;
    }

    public Number getOpen()
    {
        return open;
    }

    public Number getHigh()
    {
        return high;
    }

    public Number getLow()
    {
        return low;
    }

    public Number getClose()
    {
        return close;
    }

    public Number getVolume()
    {
        return volume;
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof OHLCDataItem))
            return false;
        OHLCDataItem that = (OHLCDataItem)obj;
        if(!date.equals(that.date))
            return false;
        if(!high.equals(that.high))
            return false;
        if(!low.equals(that.low))
            return false;
        if(!open.equals(that.open))
            return false;
        return close.equals(that.close);
    }

    public int compareTo(Object object)
    {
        if(object instanceof OHLCDataItem)
        {
            OHLCDataItem item = (OHLCDataItem)object;
            return date.compareTo(item.date);
        } else
        {
            throw new ClassCastException("OHLCDataItem.compareTo().");
        }
    }

    private static final long serialVersionUID = 0x6b9b179ed56971edL;
    private Date date;
    private Number open;
    private Number high;
    private Number low;
    private Number close;
    private Number volume;
}
