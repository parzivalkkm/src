// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XYSeriesCollection.java

package org.jfree.data.xy;

import java.beans.*;
import java.io.Serializable;
import java.util.*;
import org.jfree.chart.HashUtilities;
import org.jfree.chart.util.ParamChecks;
import org.jfree.data.*;
import org.jfree.data.general.Series;
import org.jfree.util.ObjectUtilities;
import org.jfree.util.PublicCloneable;

// Referenced classes of package org.jfree.data.xy:
//            AbstractIntervalXYDataset, IntervalXYDelegate, XYSeries, IntervalXYDataset

public class XYSeriesCollection extends AbstractIntervalXYDataset
    implements IntervalXYDataset, DomainInfo, RangeInfo, VetoableChangeListener, PublicCloneable, Serializable
{

    public XYSeriesCollection()
    {
        this(null);
    }

    public XYSeriesCollection(XYSeries series)
    {
        data = new ArrayList();
        intervalDelegate = new IntervalXYDelegate(this, false);
        addChangeListener(intervalDelegate);
        if(series != null)
        {
            data.add(series);
            series.addChangeListener(this);
            series.addVetoableChangeListener(this);
        }
    }

    public DomainOrder getDomainOrder()
    {
        int seriesCount = getSeriesCount();
        for(int i = 0; i < seriesCount; i++)
        {
            XYSeries s = getSeries(i);
            if(!s.getAutoSort())
                return DomainOrder.NONE;
        }

        return DomainOrder.ASCENDING;
    }

    public void addSeries(XYSeries series)
    {
        ParamChecks.nullNotPermitted(series, "series");
        if(getSeriesIndex(series.getKey()) >= 0)
        {
            throw new IllegalArgumentException("This dataset already contains a series with the key " + series.getKey());
        } else
        {
            data.add(series);
            series.addChangeListener(this);
            series.addVetoableChangeListener(this);
            fireDatasetChanged();
            return;
        }
    }

    public void removeSeries(int series)
    {
        if(series < 0 || series >= getSeriesCount())
        {
            throw new IllegalArgumentException("Series index out of bounds.");
        } else
        {
            XYSeries ts = (XYSeries)data.get(series);
            ts.removeChangeListener(this);
            data.remove(series);
            fireDatasetChanged();
            return;
        }
    }

    public void removeSeries(XYSeries series)
    {
        if(series == null)
            throw new IllegalArgumentException("Null 'series' argument.");
        if(data.contains(series))
        {
            series.removeChangeListener(this);
            series.removeVetoableChangeListener(this);
            data.remove(series);
            fireDatasetChanged();
        }
    }

    public void removeAllSeries()
    {
        for(int i = 0; i < data.size(); i++)
        {
            XYSeries series = (XYSeries)data.get(i);
            series.removeChangeListener(this);
            series.removeVetoableChangeListener(this);
        }

        data.clear();
        fireDatasetChanged();
    }

    public int getSeriesCount()
    {
        return data.size();
    }

    public List getSeries()
    {
        return Collections.unmodifiableList(data);
    }

    public int indexOf(XYSeries series)
    {
        if(series == null)
            throw new IllegalArgumentException("Null 'series' argument.");
        else
            return data.indexOf(series);
    }

    public XYSeries getSeries(int series)
    {
        if(series < 0 || series >= getSeriesCount())
            throw new IllegalArgumentException("Series index out of bounds");
        else
            return (XYSeries)data.get(series);
    }

    public XYSeries getSeries(Comparable key)
    {
        if(key == null)
            throw new IllegalArgumentException("Null 'key' argument.");
        for(Iterator iterator = data.iterator(); iterator.hasNext();)
        {
            XYSeries series = (XYSeries)iterator.next();
            if(key.equals(series.getKey()))
                return series;
        }

        throw new UnknownKeyException("Key not found: " + key);
    }

    public Comparable getSeriesKey(int series)
    {
        return getSeries(series).getKey();
    }

    public int getSeriesIndex(Comparable key)
    {
        ParamChecks.nullNotPermitted(key, "key");
        int seriesCount = getSeriesCount();
        for(int i = 0; i < seriesCount; i++)
        {
            XYSeries series = (XYSeries)data.get(i);
            if(key.equals(series.getKey()))
                return i;
        }

        return -1;
    }

    public int getItemCount(int series)
    {
        return getSeries(series).getItemCount();
    }

    public Number getX(int series, int item)
    {
        XYSeries s = (XYSeries)data.get(series);
        return s.getX(item);
    }

    public Number getStartX(int series, int item)
    {
        return intervalDelegate.getStartX(series, item);
    }

    public Number getEndX(int series, int item)
    {
        return intervalDelegate.getEndX(series, item);
    }

    public Number getY(int series, int index)
    {
        XYSeries s = (XYSeries)data.get(series);
        return s.getY(index);
    }

    public Number getStartY(int series, int item)
    {
        return getY(series, item);
    }

    public Number getEndY(int series, int item)
    {
        return getY(series, item);
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof XYSeriesCollection))
            return false;
        XYSeriesCollection that = (XYSeriesCollection)obj;
        if(!intervalDelegate.equals(that.intervalDelegate))
            return false;
        else
            return ObjectUtilities.equal(data, that.data);
    }

    public Object clone()
        throws CloneNotSupportedException
    {
        XYSeriesCollection clone = (XYSeriesCollection)super.clone();
        clone.data = (List)ObjectUtilities.deepClone(data);
        clone.intervalDelegate = (IntervalXYDelegate)intervalDelegate.clone();
        return clone;
    }

    public int hashCode()
    {
        int hash = 5;
        hash = HashUtilities.hashCode(hash, intervalDelegate);
        hash = HashUtilities.hashCode(hash, data);
        return hash;
    }

    public double getDomainLowerBound(boolean includeInterval)
    {
        if(includeInterval)
            return intervalDelegate.getDomainLowerBound(includeInterval);
        double result = (0.0D / 0.0D);
        int seriesCount = getSeriesCount();
        for(int s = 0; s < seriesCount; s++)
        {
            XYSeries series = getSeries(s);
            double lowX = series.getMinX();
            if(Double.isNaN(result))
            {
                result = lowX;
                continue;
            }
            if(!Double.isNaN(lowX))
                result = Math.min(result, lowX);
        }

        return result;
    }

    public double getDomainUpperBound(boolean includeInterval)
    {
        if(includeInterval)
            return intervalDelegate.getDomainUpperBound(includeInterval);
        double result = (0.0D / 0.0D);
        int seriesCount = getSeriesCount();
        for(int s = 0; s < seriesCount; s++)
        {
            XYSeries series = getSeries(s);
            double hiX = series.getMaxX();
            if(Double.isNaN(result))
            {
                result = hiX;
                continue;
            }
            if(!Double.isNaN(hiX))
                result = Math.max(result, hiX);
        }

        return result;
    }

    public Range getDomainBounds(boolean includeInterval)
    {
        if(includeInterval)
            return intervalDelegate.getDomainBounds(includeInterval);
        double lower = (1.0D / 0.0D);
        double upper = (-1.0D / 0.0D);
        int seriesCount = getSeriesCount();
        for(int s = 0; s < seriesCount; s++)
        {
            XYSeries series = getSeries(s);
            double minX = series.getMinX();
            if(!Double.isNaN(minX))
                lower = Math.min(lower, minX);
            double maxX = series.getMaxX();
            if(!Double.isNaN(maxX))
                upper = Math.max(upper, maxX);
        }

        if(lower > upper)
            return null;
        else
            return new Range(lower, upper);
    }

    public double getIntervalWidth()
    {
        return intervalDelegate.getIntervalWidth();
    }

    public void setIntervalWidth(double width)
    {
        if(width < 0.0D)
        {
            throw new IllegalArgumentException("Negative 'width' argument.");
        } else
        {
            intervalDelegate.setFixedIntervalWidth(width);
            fireDatasetChanged();
            return;
        }
    }

    public double getIntervalPositionFactor()
    {
        return intervalDelegate.getIntervalPositionFactor();
    }

    public void setIntervalPositionFactor(double factor)
    {
        intervalDelegate.setIntervalPositionFactor(factor);
        fireDatasetChanged();
    }

    public boolean isAutoWidth()
    {
        return intervalDelegate.isAutoWidth();
    }

    public void setAutoWidth(boolean b)
    {
        intervalDelegate.setAutoWidth(b);
        fireDatasetChanged();
    }

    public Range getRangeBounds(boolean includeInterval)
    {
        double lower = (1.0D / 0.0D);
        double upper = (-1.0D / 0.0D);
        int seriesCount = getSeriesCount();
        for(int s = 0; s < seriesCount; s++)
        {
            XYSeries series = getSeries(s);
            double minY = series.getMinY();
            if(!Double.isNaN(minY))
                lower = Math.min(lower, minY);
            double maxY = series.getMaxY();
            if(!Double.isNaN(maxY))
                upper = Math.max(upper, maxY);
        }

        if(lower > upper)
            return null;
        else
            return new Range(lower, upper);
    }

    public double getRangeLowerBound(boolean includeInterval)
    {
        double result = (0.0D / 0.0D);
        int seriesCount = getSeriesCount();
        for(int s = 0; s < seriesCount; s++)
        {
            XYSeries series = getSeries(s);
            double lowY = series.getMinY();
            if(Double.isNaN(result))
            {
                result = lowY;
                continue;
            }
            if(!Double.isNaN(lowY))
                result = Math.min(result, lowY);
        }

        return result;
    }

    public double getRangeUpperBound(boolean includeInterval)
    {
        double result = (0.0D / 0.0D);
        int seriesCount = getSeriesCount();
        for(int s = 0; s < seriesCount; s++)
        {
            XYSeries series = getSeries(s);
            double hiY = series.getMaxY();
            if(Double.isNaN(result))
            {
                result = hiY;
                continue;
            }
            if(!Double.isNaN(hiY))
                result = Math.max(result, hiY);
        }

        return result;
    }

    public void vetoableChange(PropertyChangeEvent e)
        throws PropertyVetoException
    {
        if(!"Key".equals(e.getPropertyName()))
            return;
        Series s = (Series)e.getSource();
        if(getSeries(s.getKey()) == null)
            throw new IllegalStateException("Receiving events from a series that does not belong to this collection.");
        Comparable key = (Comparable)e.getNewValue();
        if(getSeries(key) != null)
            throw new PropertyVetoException("Duplicate key2", e);
        else
            return;
    }

    private static final long serialVersionUID = 0x96aadaa3910cb2c2L;
    private List data;
    private IntervalXYDelegate intervalDelegate;
}
