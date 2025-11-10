// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TimeSeriesCollection.java

package org.jfree.data.time;

import java.io.Serializable;
import java.util.*;
import org.jfree.data.*;
import org.jfree.data.general.DatasetChangeEvent;
import org.jfree.data.xy.*;
import org.jfree.util.ObjectUtilities;

// Referenced classes of package org.jfree.data.time:
//            TimeSeries, TimePeriodAnchor, RegularTimePeriod

public class TimeSeriesCollection extends AbstractIntervalXYDataset
    implements XYDataset, IntervalXYDataset, DomainInfo, XYDomainInfo, XYRangeInfo, Serializable
{

    public TimeSeriesCollection()
    {
        this(null, TimeZone.getDefault());
    }

    public TimeSeriesCollection(TimeZone zone)
    {
        this(null, zone);
    }

    public TimeSeriesCollection(TimeSeries series)
    {
        this(series, TimeZone.getDefault());
    }

    public TimeSeriesCollection(TimeSeries series, TimeZone zone)
    {
        if(zone == null)
            zone = TimeZone.getDefault();
        workingCalendar = Calendar.getInstance(zone);
        data = new ArrayList();
        if(series != null)
        {
            data.add(series);
            series.addChangeListener(this);
        }
        xPosition = TimePeriodAnchor.START;
        domainIsPointsInTime = true;
    }

    /**
     * @deprecated Method getDomainIsPointsInTime is deprecated
     */

    public boolean getDomainIsPointsInTime()
    {
        return domainIsPointsInTime;
    }

    /**
     * @deprecated Method setDomainIsPointsInTime is deprecated
     */

    public void setDomainIsPointsInTime(boolean flag)
    {
        domainIsPointsInTime = flag;
        notifyListeners(new DatasetChangeEvent(this, this));
    }

    public DomainOrder getDomainOrder()
    {
        return DomainOrder.ASCENDING;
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

    public List getSeries()
    {
        return Collections.unmodifiableList(data);
    }

    public int getSeriesCount()
    {
        return data.size();
    }

    public int indexOf(TimeSeries series)
    {
        if(series == null)
            throw new IllegalArgumentException("Null 'series' argument.");
        else
            return data.indexOf(series);
    }

    public TimeSeries getSeries(int series)
    {
        if(series < 0 || series >= getSeriesCount())
            throw new IllegalArgumentException("The 'series' argument is out of bounds (" + series + ").");
        else
            return (TimeSeries)data.get(series);
    }

    public TimeSeries getSeries(Comparable key)
    {
        TimeSeries result = null;
        Iterator iterator = data.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            TimeSeries series = (TimeSeries)iterator.next();
            Comparable k = series.getKey();
            if(k != null && k.equals(key))
                result = series;
        } while(true);
        return result;
    }

    public Comparable getSeriesKey(int series)
    {
        return getSeries(series).getKey();
    }

    public void addSeries(TimeSeries series)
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

    public void removeSeries(TimeSeries series)
    {
        if(series == null)
        {
            throw new IllegalArgumentException("Null 'series' argument.");
        } else
        {
            data.remove(series);
            series.removeChangeListener(this);
            fireDatasetChanged();
            return;
        }
    }

    public void removeSeries(int index)
    {
        TimeSeries series = getSeries(index);
        if(series != null)
            removeSeries(series);
    }

    public void removeAllSeries()
    {
        for(int i = 0; i < data.size(); i++)
        {
            TimeSeries series = (TimeSeries)data.get(i);
            series.removeChangeListener(this);
        }

        data.clear();
        fireDatasetChanged();
    }

    public int getItemCount(int series)
    {
        return getSeries(series).getItemCount();
    }

    public double getXValue(int series, int item)
    {
        TimeSeries s = (TimeSeries)data.get(series);
        RegularTimePeriod period = s.getTimePeriod(item);
        return (double)getX(period);
    }

    public Number getX(int series, int item)
    {
        TimeSeries ts = (TimeSeries)data.get(series);
        RegularTimePeriod period = ts.getTimePeriod(item);
        return new Long(getX(period));
    }

    protected synchronized long getX(RegularTimePeriod period)
    {
        long result = 0L;
        if(xPosition == TimePeriodAnchor.START)
            result = period.getFirstMillisecond(workingCalendar);
        else
        if(xPosition == TimePeriodAnchor.MIDDLE)
            result = period.getMiddleMillisecond(workingCalendar);
        else
        if(xPosition == TimePeriodAnchor.END)
            result = period.getLastMillisecond(workingCalendar);
        return result;
    }

    public synchronized Number getStartX(int series, int item)
    {
        TimeSeries ts = (TimeSeries)data.get(series);
        return new Long(ts.getTimePeriod(item).getFirstMillisecond(workingCalendar));
    }

    public synchronized Number getEndX(int series, int item)
    {
        TimeSeries ts = (TimeSeries)data.get(series);
        return new Long(ts.getTimePeriod(item).getLastMillisecond(workingCalendar));
    }

    public Number getY(int series, int item)
    {
        TimeSeries ts = (TimeSeries)data.get(series);
        return ts.getValue(item);
    }

    public Number getStartY(int series, int item)
    {
        return getY(series, item);
    }

    public Number getEndY(int series, int item)
    {
        return getY(series, item);
    }

    public int[] getSurroundingItems(int series, long milliseconds)
    {
        int result[] = {
            -1, -1
        };
        TimeSeries timeSeries = getSeries(series);
        int i = 0;
        do
        {
            if(i >= timeSeries.getItemCount())
                break;
            Number x = getX(series, i);
            long m = x.longValue();
            if(m <= milliseconds)
                result[0] = i;
            if(m >= milliseconds)
            {
                result[1] = i;
                break;
            }
            i++;
        } while(true);
        return result;
    }

    public double getDomainLowerBound(boolean includeInterval)
    {
        double result = (0.0D / 0.0D);
        Range r = getDomainBounds(includeInterval);
        if(r != null)
            result = r.getLowerBound();
        return result;
    }

    public double getDomainUpperBound(boolean includeInterval)
    {
        double result = (0.0D / 0.0D);
        Range r = getDomainBounds(includeInterval);
        if(r != null)
            result = r.getUpperBound();
        return result;
    }

    public Range getDomainBounds(boolean includeInterval)
    {
        Range result = null;
        Iterator iterator = data.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            TimeSeries series = (TimeSeries)iterator.next();
            int count = series.getItemCount();
            if(count > 0)
            {
                RegularTimePeriod start = series.getTimePeriod(0);
                RegularTimePeriod end = series.getTimePeriod(count - 1);
                Range temp;
                if(!includeInterval)
                    temp = new Range(getX(start), getX(end));
                else
                    temp = new Range(start.getFirstMillisecond(workingCalendar), end.getLastMillisecond(workingCalendar));
                result = Range.combine(result, temp);
            }
        } while(true);
        return result;
    }

    public Range getDomainBounds(List visibleSeriesKeys, boolean includeInterval)
    {
        Range result = null;
        Iterator iterator = visibleSeriesKeys.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Comparable seriesKey = (Comparable)iterator.next();
            TimeSeries series = getSeries(seriesKey);
            int count = series.getItemCount();
            if(count > 0)
            {
                RegularTimePeriod start = series.getTimePeriod(0);
                RegularTimePeriod end = series.getTimePeriod(count - 1);
                Range temp;
                if(!includeInterval)
                    temp = new Range(getX(start), getX(end));
                else
                    temp = new Range(start.getFirstMillisecond(workingCalendar), end.getLastMillisecond(workingCalendar));
                result = Range.combine(result, temp);
            }
        } while(true);
        return result;
    }

    public Range getRangeBounds(List visibleSeriesKeys, Range xRange, boolean includeInterval)
    {
        Range result = null;
        for(Iterator iterator = visibleSeriesKeys.iterator(); iterator.hasNext();)
        {
            Comparable seriesKey = (Comparable)iterator.next();
            TimeSeries series = getSeries(seriesKey);
            Range r = null;
            r = new Range(series.getMinY(), series.getMaxY());
            result = Range.combine(result, r);
        }

        return result;
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof TimeSeriesCollection))
            return false;
        TimeSeriesCollection that = (TimeSeriesCollection)obj;
        if(xPosition != that.xPosition)
            return false;
        if(domainIsPointsInTime != that.domainIsPointsInTime)
            return false;
        return ObjectUtilities.equal(data, that.data);
    }

    public int hashCode()
    {
        int result = data.hashCode();
        result = 29 * result + (workingCalendar == null ? 0 : workingCalendar.hashCode());
        result = 29 * result + (xPosition == null ? 0 : xPosition.hashCode());
        result = 29 * result + (domainIsPointsInTime ? 1 : 0);
        return result;
    }

    public Object clone()
        throws CloneNotSupportedException
    {
        TimeSeriesCollection clone = (TimeSeriesCollection)super.clone();
        clone.data = (List)ObjectUtilities.deepClone(data);
        clone.workingCalendar = (Calendar)workingCalendar.clone();
        return clone;
    }

    private static final long serialVersionUID = 0xb937ef0e0cbb541L;
    private List data;
    private Calendar workingCalendar;
    private TimePeriodAnchor xPosition;
    /**
     * @deprecated Field domainIsPointsInTime is deprecated
     */
    private boolean domainIsPointsInTime;
}
