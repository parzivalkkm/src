// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   YIntervalDataItem.java

package org.jfree.data.xy;

import org.jfree.data.ComparableObjectItem;

// Referenced classes of package org.jfree.data.xy:
//            YInterval

public class YIntervalDataItem extends ComparableObjectItem
{

    public YIntervalDataItem(double x, double y, double yLow, double yHigh)
    {
        super(new Double(x), new YInterval(y, yLow, yHigh));
    }

    public Double getX()
    {
        return (Double)getComparable();
    }

    public double getYValue()
    {
        YInterval interval = (YInterval)getObject();
        if(interval != null)
            return interval.getY();
        else
            return (0.0D / 0.0D);
    }

    public double getYLowValue()
    {
        YInterval interval = (YInterval)getObject();
        if(interval != null)
            return interval.getYLow();
        else
            return (0.0D / 0.0D);
    }

    public double getYHighValue()
    {
        YInterval interval = (YInterval)getObject();
        if(interval != null)
            return interval.getYHigh();
        else
            return (0.0D / 0.0D);
    }
}
