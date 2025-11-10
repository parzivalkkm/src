// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DefaultBoxAndWhiskerXYDataset.java

package org.jfree.data.statistics;

import java.util.*;
import org.jfree.data.Range;
import org.jfree.data.RangeInfo;
import org.jfree.data.xy.AbstractXYDataset;
import org.jfree.util.ObjectUtilities;

// Referenced classes of package org.jfree.data.statistics:
//            BoxAndWhiskerItem, BoxAndWhiskerXYDataset

public class DefaultBoxAndWhiskerXYDataset extends AbstractXYDataset
    implements BoxAndWhiskerXYDataset, RangeInfo
{

    public DefaultBoxAndWhiskerXYDataset(Comparable seriesKey)
    {
        outlierCoefficient = 1.5D;
        faroutCoefficient = 2D;
        this.seriesKey = seriesKey;
        dates = new ArrayList();
        items = new ArrayList();
        minimumRangeValue = null;
        maximumRangeValue = null;
        rangeBounds = null;
    }

    public double getOutlierCoefficient()
    {
        return outlierCoefficient;
    }

    public void setOutlierCoefficient(double outlierCoefficient)
    {
        this.outlierCoefficient = outlierCoefficient;
    }

    public double getFaroutCoefficient()
    {
        return faroutCoefficient;
    }

    public void setFaroutCoefficient(double faroutCoefficient)
    {
        if(faroutCoefficient > getOutlierCoefficient())
            this.faroutCoefficient = faroutCoefficient;
        else
            throw new IllegalArgumentException("Farout value must be greater than the outlier value, which is currently set at: (" + getOutlierCoefficient() + ")");
    }

    public int getSeriesCount()
    {
        return 1;
    }

    public int getItemCount(int series)
    {
        return dates.size();
    }

    public void add(Date date, BoxAndWhiskerItem item)
    {
        dates.add(date);
        items.add(item);
        if(minimumRangeValue == null)
            minimumRangeValue = item.getMinRegularValue();
        else
        if(item.getMinRegularValue().doubleValue() < minimumRangeValue.doubleValue())
            minimumRangeValue = item.getMinRegularValue();
        if(maximumRangeValue == null)
            maximumRangeValue = item.getMaxRegularValue();
        else
        if(item.getMaxRegularValue().doubleValue() > maximumRangeValue.doubleValue())
            maximumRangeValue = item.getMaxRegularValue();
        rangeBounds = new Range(minimumRangeValue.doubleValue(), maximumRangeValue.doubleValue());
        fireDatasetChanged();
    }

    public Comparable getSeriesKey(int i)
    {
        return seriesKey;
    }

    public BoxAndWhiskerItem getItem(int series, int item)
    {
        return (BoxAndWhiskerItem)items.get(item);
    }

    public Number getX(int series, int item)
    {
        return new Long(((Date)dates.get(item)).getTime());
    }

    public Date getXDate(int series, int item)
    {
        return (Date)dates.get(item);
    }

    public Number getY(int series, int item)
    {
        return getMeanValue(series, item);
    }

    public Number getMeanValue(int series, int item)
    {
        Number result = null;
        BoxAndWhiskerItem stats = (BoxAndWhiskerItem)items.get(item);
        if(stats != null)
            result = stats.getMean();
        return result;
    }

    public Number getMedianValue(int series, int item)
    {
        Number result = null;
        BoxAndWhiskerItem stats = (BoxAndWhiskerItem)items.get(item);
        if(stats != null)
            result = stats.getMedian();
        return result;
    }

    public Number getQ1Value(int series, int item)
    {
        Number result = null;
        BoxAndWhiskerItem stats = (BoxAndWhiskerItem)items.get(item);
        if(stats != null)
            result = stats.getQ1();
        return result;
    }

    public Number getQ3Value(int series, int item)
    {
        Number result = null;
        BoxAndWhiskerItem stats = (BoxAndWhiskerItem)items.get(item);
        if(stats != null)
            result = stats.getQ3();
        return result;
    }

    public Number getMinRegularValue(int series, int item)
    {
        Number result = null;
        BoxAndWhiskerItem stats = (BoxAndWhiskerItem)items.get(item);
        if(stats != null)
            result = stats.getMinRegularValue();
        return result;
    }

    public Number getMaxRegularValue(int series, int item)
    {
        Number result = null;
        BoxAndWhiskerItem stats = (BoxAndWhiskerItem)items.get(item);
        if(stats != null)
            result = stats.getMaxRegularValue();
        return result;
    }

    public Number getMinOutlier(int series, int item)
    {
        Number result = null;
        BoxAndWhiskerItem stats = (BoxAndWhiskerItem)items.get(item);
        if(stats != null)
            result = stats.getMinOutlier();
        return result;
    }

    public Number getMaxOutlier(int series, int item)
    {
        Number result = null;
        BoxAndWhiskerItem stats = (BoxAndWhiskerItem)items.get(item);
        if(stats != null)
            result = stats.getMaxOutlier();
        return result;
    }

    public List getOutliers(int series, int item)
    {
        List result = null;
        BoxAndWhiskerItem stats = (BoxAndWhiskerItem)items.get(item);
        if(stats != null)
            result = stats.getOutliers();
        return result;
    }

    public double getRangeLowerBound(boolean includeInterval)
    {
        double result = (0.0D / 0.0D);
        if(minimumRangeValue != null)
            result = minimumRangeValue.doubleValue();
        return result;
    }

    public double getRangeUpperBound(boolean includeInterval)
    {
        double result = (0.0D / 0.0D);
        if(maximumRangeValue != null)
            result = maximumRangeValue.doubleValue();
        return result;
    }

    public Range getRangeBounds(boolean includeInterval)
    {
        return rangeBounds;
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof DefaultBoxAndWhiskerXYDataset))
            return false;
        DefaultBoxAndWhiskerXYDataset that = (DefaultBoxAndWhiskerXYDataset)obj;
        if(!ObjectUtilities.equal(seriesKey, that.seriesKey))
            return false;
        if(!dates.equals(that.dates))
            return false;
        return items.equals(that.items);
    }

    public Object clone()
        throws CloneNotSupportedException
    {
        DefaultBoxAndWhiskerXYDataset clone = (DefaultBoxAndWhiskerXYDataset)super.clone();
        clone.dates = new ArrayList(dates);
        clone.items = new ArrayList(items);
        return clone;
    }

    private Comparable seriesKey;
    private List dates;
    private List items;
    private Number minimumRangeValue;
    private Number maximumRangeValue;
    private Range rangeBounds;
    private double outlierCoefficient;
    private double faroutCoefficient;
}
