// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   OHLCItem.java

package org.jfree.data.time.ohlc;

import org.jfree.data.ComparableObjectItem;
import org.jfree.data.time.RegularTimePeriod;

// Referenced classes of package org.jfree.data.time.ohlc:
//            OHLC

public class OHLCItem extends ComparableObjectItem
{

    public OHLCItem(RegularTimePeriod period, double open, double high, double low, 
            double close)
    {
        super(period, new OHLC(open, high, low, close));
    }

    public RegularTimePeriod getPeriod()
    {
        return (RegularTimePeriod)getComparable();
    }

    public double getYValue()
    {
        return getCloseValue();
    }

    public double getOpenValue()
    {
        OHLC ohlc = (OHLC)getObject();
        if(ohlc != null)
            return ohlc.getOpen();
        else
            return (0.0D / 0.0D);
    }

    public double getHighValue()
    {
        OHLC ohlc = (OHLC)getObject();
        if(ohlc != null)
            return ohlc.getHigh();
        else
            return (0.0D / 0.0D);
    }

    public double getLowValue()
    {
        OHLC ohlc = (OHLC)getObject();
        if(ohlc != null)
            return ohlc.getLow();
        else
            return (0.0D / 0.0D);
    }

    public double getCloseValue()
    {
        OHLC ohlc = (OHLC)getObject();
        if(ohlc != null)
            return ohlc.getClose();
        else
            return (0.0D / 0.0D);
    }
}
