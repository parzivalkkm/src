// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XYIntervalDataItem.java

package org.jfree.data.xy;

import org.jfree.data.ComparableObjectItem;

// Referenced classes of package org.jfree.data.xy:
//            XYInterval

public class XYIntervalDataItem extends ComparableObjectItem
{

    public XYIntervalDataItem(double x, double xLow, double xHigh, double y, double yLow, double yHigh)
    {
        super(new Double(x), new XYInterval(xLow, xHigh, y, yLow, yHigh));
    }

    public Double getX()
    {
        return (Double)getComparable();
    }

    public double getYValue()
    {
        XYInterval interval = (XYInterval)getObject();
        if(interval != null)
            return interval.getY();
        else
            return (0.0D / 0.0D);
    }

    public double getXLowValue()
    {
        XYInterval interval = (XYInterval)getObject();
        if(interval != null)
            return interval.getXLow();
        else
            return (0.0D / 0.0D);
    }

    public double getXHighValue()
    {
        XYInterval interval = (XYInterval)getObject();
        if(interval != null)
            return interval.getXHigh();
        else
            return (0.0D / 0.0D);
    }

    public double getYLowValue()
    {
        XYInterval interval = (XYInterval)getObject();
        if(interval != null)
            return interval.getYLow();
        else
            return (0.0D / 0.0D);
    }

    public double getYHighValue()
    {
        XYInterval interval = (XYInterval)getObject();
        if(interval != null)
            return interval.getYHigh();
        else
            return (0.0D / 0.0D);
    }
}
