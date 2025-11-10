// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XYBarDataset.java

package org.jfree.data.xy;

import org.jfree.data.general.DatasetChangeEvent;
import org.jfree.data.general.DatasetChangeListener;
import org.jfree.util.PublicCloneable;

// Referenced classes of package org.jfree.data.xy:
//            AbstractIntervalXYDataset, XYDataset, IntervalXYDataset

public class XYBarDataset extends AbstractIntervalXYDataset
    implements IntervalXYDataset, DatasetChangeListener, PublicCloneable
{

    public XYBarDataset(XYDataset underlying, double barWidth)
    {
        this.underlying = underlying;
        this.underlying.addChangeListener(this);
        this.barWidth = barWidth;
    }

    public XYDataset getUnderlyingDataset()
    {
        return underlying;
    }

    public double getBarWidth()
    {
        return barWidth;
    }

    public void setBarWidth(double barWidth)
    {
        this.barWidth = barWidth;
        notifyListeners(new DatasetChangeEvent(this, this));
    }

    public int getSeriesCount()
    {
        return underlying.getSeriesCount();
    }

    public Comparable getSeriesKey(int series)
    {
        return underlying.getSeriesKey(series);
    }

    public int getItemCount(int series)
    {
        return underlying.getItemCount(series);
    }

    public Number getX(int series, int item)
    {
        return underlying.getX(series, item);
    }

    public double getXValue(int series, int item)
    {
        return underlying.getXValue(series, item);
    }

    public Number getY(int series, int item)
    {
        return underlying.getY(series, item);
    }

    public double getYValue(int series, int item)
    {
        return underlying.getYValue(series, item);
    }

    public Number getStartX(int series, int item)
    {
        Number result = null;
        Number xnum = underlying.getX(series, item);
        if(xnum != null)
            result = new Double(xnum.doubleValue() - barWidth / 2D);
        return result;
    }

    public double getStartXValue(int series, int item)
    {
        return getXValue(series, item) - barWidth / 2D;
    }

    public Number getEndX(int series, int item)
    {
        Number result = null;
        Number xnum = underlying.getX(series, item);
        if(xnum != null)
            result = new Double(xnum.doubleValue() + barWidth / 2D);
        return result;
    }

    public double getEndXValue(int series, int item)
    {
        return getXValue(series, item) + barWidth / 2D;
    }

    public Number getStartY(int series, int item)
    {
        return underlying.getY(series, item);
    }

    public double getStartYValue(int series, int item)
    {
        return getYValue(series, item);
    }

    public Number getEndY(int series, int item)
    {
        return underlying.getY(series, item);
    }

    public double getEndYValue(int series, int item)
    {
        return getYValue(series, item);
    }

    public void datasetChanged(DatasetChangeEvent event)
    {
        notifyListeners(event);
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof XYBarDataset))
            return false;
        XYBarDataset that = (XYBarDataset)obj;
        if(!underlying.equals(that.underlying))
            return false;
        return barWidth == that.barWidth;
    }

    public Object clone()
        throws CloneNotSupportedException
    {
        XYBarDataset clone = (XYBarDataset)super.clone();
        if(underlying instanceof PublicCloneable)
        {
            PublicCloneable pc = (PublicCloneable)underlying;
            clone.underlying = (XYDataset)pc.clone();
        }
        return clone;
    }

    private XYDataset underlying;
    private double barWidth;
}
