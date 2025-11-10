// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XIntervalDataItem.java

package org.jfree.data.xy;

import org.jfree.data.ComparableObjectItem;

// Referenced classes of package org.jfree.data.xy:
//            YWithXInterval

public class XIntervalDataItem extends ComparableObjectItem
{

    public XIntervalDataItem(double x, double xLow, double xHigh, double y)
    {
        super(new Double(x), new YWithXInterval(y, xLow, xHigh));
    }

    public Number getX()
    {
        return (Number)getComparable();
    }

    public double getYValue()
    {
        YWithXInterval interval = (YWithXInterval)getObject();
        if(interval != null)
            return interval.getY();
        else
            return (0.0D / 0.0D);
    }

    public double getXLowValue()
    {
        YWithXInterval interval = (YWithXInterval)getObject();
        if(interval != null)
            return interval.getXLow();
        else
            return (0.0D / 0.0D);
    }

    public double getXHighValue()
    {
        YWithXInterval interval = (YWithXInterval)getObject();
        if(interval != null)
            return interval.getXHigh();
        else
            return (0.0D / 0.0D);
    }
}
