// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   OHLCSeriesCollection.java

package org.jfree.data.time.ohlc;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import org.jfree.chart.HashUtilities;
import org.jfree.data.general.DatasetChangeEvent;
import org.jfree.data.time.RegularTimePeriod;
import org.jfree.data.time.TimePeriodAnchor;
import org.jfree.data.xy.AbstractXYDataset;
import org.jfree.data.xy.OHLCDataset;
import org.jfree.util.ObjectUtilities;

// Referenced classes of package org.jfree.data.time.ohlc:
//            OHLCSeries, OHLCItem

public class OHLCSeriesCollection extends AbstractXYDataset
    implements OHLCDataset, Serializable
{

    public OHLCSeriesCollection()
    {
        xPosition = TimePeriodAnchor.MIDDLE;
        data = new ArrayList();
    }

    public TimePeriodAnchor getXPosition()
    {
        return xPosition;
    }

    public void setXPosition(TimePeriodAnchor anchor)
    {
        if(anchor == null)
        {
            throw new IllegalArgumentException("Null 'anchor' argument.");
        } else
        {
            xPosition = anchor;
            notifyListeners(new DatasetChangeEvent(this, this));
            return;
        }
    }

    public void addSeries(OHLCSeries series)
    {
        if(series == null)
        {
            throw new IllegalArgumentException("Null 'series' argument.");
        } else
        {
            data.add(series);
            series.addChangeListener(this);
            fireDatasetChanged();
            return;
        }
    }

    public int getSeriesCount()
    {
        return data.size();
    }

    public OHLCSeries getSeries(int series)
    {
        if(series < 0 || series >= getSeriesCount())
            throw new IllegalArgumentException("Series index out of bounds");
        else
            return (OHLCSeries)data.get(series);
    }

    public Comparable getSeriesKey(int series)
    {
        return getSeries(series).getKey();
    }

    public int getItemCount(int series)
    {
        return getSeries(series).getItemCount();
    }

    protected synchronized long getX(RegularTimePeriod period)
    {
        long result = 0L;
        if(xPosition == TimePeriodAnchor.START)
            result = period.getFirstMillisecond();
        else
        if(xPosition == TimePeriodAnchor.MIDDLE)
            result = period.getMiddleMillisecond();
        else
        if(xPosition == TimePeriodAnchor.END)
            result = period.getLastMillisecond();
        return result;
    }

    public double getXValue(int series, int item)
    {
        OHLCSeries s = (OHLCSeries)data.get(series);
        OHLCItem di = (OHLCItem)s.getDataItem(item);
        RegularTimePeriod period = di.getPeriod();
        return (double)getX(period);
    }

    public Number getX(int series, int item)
    {
        return new Double(getXValue(series, item));
    }

    public Number getY(int series, int item)
    {
        OHLCSeries s = (OHLCSeries)data.get(series);
        OHLCItem di = (OHLCItem)s.getDataItem(item);
        return new Double(di.getYValue());
    }

    public double getOpenValue(int series, int item)
    {
        OHLCSeries s = (OHLCSeries)data.get(series);
        OHLCItem di = (OHLCItem)s.getDataItem(item);
        return di.getOpenValue();
    }

    public Number getOpen(int series, int item)
    {
        return new Double(getOpenValue(series, item));
    }

    public double getCloseValue(int series, int item)
    {
        OHLCSeries s = (OHLCSeries)data.get(series);
        OHLCItem di = (OHLCItem)s.getDataItem(item);
        return di.getCloseValue();
    }

    public Number getClose(int series, int item)
    {
        return new Double(getCloseValue(series, item));
    }

    public double getHighValue(int series, int item)
    {
        OHLCSeries s = (OHLCSeries)data.get(series);
        OHLCItem di = (OHLCItem)s.getDataItem(item);
        return di.getHighValue();
    }

    public Number getHigh(int series, int item)
    {
        return new Double(getHighValue(series, item));
    }

    public double getLowValue(int series, int item)
    {
        OHLCSeries s = (OHLCSeries)data.get(series);
        OHLCItem di = (OHLCItem)s.getDataItem(item);
        return di.getLowValue();
    }

    public Number getLow(int series, int item)
    {
        return new Double(getLowValue(series, item));
    }

    public Number getVolume(int series, int item)
    {
        return null;
    }

    public double getVolumeValue(int series, int item)
    {
        return (0.0D / 0.0D);
    }

    public void removeSeries(int index)
    {
        OHLCSeries series = getSeries(index);
        if(series != null)
            removeSeries(series);
    }

    public boolean removeSeries(OHLCSeries series)
    {
        if(series == null)
            throw new IllegalArgumentException("Null 'series' argument.");
        boolean removed = data.remove(series);
        if(removed)
        {
            series.removeChangeListener(this);
            fireDatasetChanged();
        }
        return removed;
    }

    public void removeAllSeries()
    {
        if(data.size() == 0)
            return;
        for(int i = 0; i < data.size(); i++)
        {
            OHLCSeries series = (OHLCSeries)data.get(i);
            series.removeChangeListener(this);
        }

        data.clear();
        fireDatasetChanged();
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof OHLCSeriesCollection))
            return false;
        OHLCSeriesCollection that = (OHLCSeriesCollection)obj;
        if(!xPosition.equals(that.xPosition))
            return false;
        else
            return ObjectUtilities.equal(data, that.data);
    }

    public int hashCode()
    {
        int result = 137;
        result = HashUtilities.hashCode(result, xPosition);
        for(int i = 0; i < data.size(); i++)
            result = HashUtilities.hashCode(result, data.get(i));

        return result;
    }

    public Object clone()
        throws CloneNotSupportedException
    {
        OHLCSeriesCollection clone = (OHLCSeriesCollection)super.clone();
        clone.data = (List)ObjectUtilities.deepClone(data);
        return clone;
    }

    private List data;
    private TimePeriodAnchor xPosition;
}
