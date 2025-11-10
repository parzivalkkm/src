// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractIntervalXYDataset.java

package org.jfree.data.xy;


// Referenced classes of package org.jfree.data.xy:
//            AbstractXYDataset, IntervalXYDataset

public abstract class AbstractIntervalXYDataset extends AbstractXYDataset
    implements IntervalXYDataset
{

    public AbstractIntervalXYDataset()
    {
    }

    public double getStartXValue(int series, int item)
    {
        double result = (0.0D / 0.0D);
        Number x = getStartX(series, item);
        if(x != null)
            result = x.doubleValue();
        return result;
    }

    public double getEndXValue(int series, int item)
    {
        double result = (0.0D / 0.0D);
        Number x = getEndX(series, item);
        if(x != null)
            result = x.doubleValue();
        return result;
    }

    public double getStartYValue(int series, int item)
    {
        double result = (0.0D / 0.0D);
        Number y = getStartY(series, item);
        if(y != null)
            result = y.doubleValue();
        return result;
    }

    public double getEndYValue(int series, int item)
    {
        double result = (0.0D / 0.0D);
        Number y = getEndY(series, item);
        if(y != null)
            result = y.doubleValue();
        return result;
    }
}
