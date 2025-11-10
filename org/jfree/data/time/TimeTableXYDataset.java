// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TimeTableXYDataset.java

package org.jfree.data.time;

import java.util.*;
import org.jfree.data.*;
import org.jfree.data.general.DatasetChangeEvent;
import org.jfree.data.xy.*;
import org.jfree.util.PublicCloneable;

// Referenced classes of package org.jfree.data.time:
//            RegularTimePeriod, TimePeriod, TimePeriodAnchor

public class TimeTableXYDataset extends AbstractIntervalXYDataset
    implements Cloneable, PublicCloneable, IntervalXYDataset, DomainInfo, TableXYDataset
{

    public TimeTableXYDataset()
    {
        this(TimeZone.getDefault(), Locale.getDefault());
    }

    public TimeTableXYDataset(TimeZone zone)
    {
        this(zone, Locale.getDefault());
    }

    public TimeTableXYDataset(TimeZone zone, Locale locale)
    {
        if(zone == null)
            throw new IllegalArgumentException("Null 'zone' argument.");
        if(locale == null)
        {
            throw new IllegalArgumentException("Null 'locale' argument.");
        } else
        {
            values = new DefaultKeyedValues2D(true);
            workingCalendar = Calendar.getInstance(zone, locale);
            xPosition = TimePeriodAnchor.START;
            return;
        }
    }

    public boolean getDomainIsPointsInTime()
    {
        return domainIsPointsInTime;
    }

    public void setDomainIsPointsInTime(boolean flag)
    {
        domainIsPointsInTime = flag;
        notifyListeners(new DatasetChangeEvent(this, this));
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

    public void add(TimePeriod period, double y, Comparable seriesName)
    {
        add(period, ((Number) (new Double(y))), seriesName, true);
    }

    public void add(TimePeriod period, Number y, Comparable seriesName, boolean notify)
    {
        if(period instanceof RegularTimePeriod)
        {
            RegularTimePeriod p = (RegularTimePeriod)period;
            p.peg(workingCalendar);
        }
        values.addValue(y, period, seriesName);
        if(notify)
            fireDatasetChanged();
    }

    public void remove(TimePeriod period, Comparable seriesName)
    {
        remove(period, seriesName, true);
    }

    public void remove(TimePeriod period, Comparable seriesName, boolean notify)
    {
        values.removeValue(period, seriesName);
        if(notify)
            fireDatasetChanged();
    }

    public void clear()
    {
        if(values.getRowCount() > 0)
        {
            values.clear();
            fireDatasetChanged();
        }
    }

    public TimePeriod getTimePeriod(int item)
    {
        return (TimePeriod)values.getRowKey(item);
    }

    public int getItemCount()
    {
        return values.getRowCount();
    }

    public int getItemCount(int series)
    {
        return getItemCount();
    }

    public int getSeriesCount()
    {
        return values.getColumnCount();
    }

    public Comparable getSeriesKey(int series)
    {
        return values.getColumnKey(series);
    }

    public Number getX(int series, int item)
    {
        return new Double(getXValue(series, item));
    }

    public double getXValue(int series, int item)
    {
        TimePeriod period = (TimePeriod)values.getRowKey(item);
        return (double)getXValue(period);
    }

    public Number getStartX(int series, int item)
    {
        return new Double(getStartXValue(series, item));
    }

    public double getStartXValue(int series, int item)
    {
        TimePeriod period = (TimePeriod)values.getRowKey(item);
        return (double)period.getStart().getTime();
    }

    public Number getEndX(int series, int item)
    {
        return new Double(getEndXValue(series, item));
    }

    public double getEndXValue(int series, int item)
    {
        TimePeriod period = (TimePeriod)values.getRowKey(item);
        return (double)period.getEnd().getTime();
    }

    public Number getY(int series, int item)
    {
        return values.getValue(item, series);
    }

    public Number getStartY(int series, int item)
    {
        return getY(series, item);
    }

    public Number getEndY(int series, int item)
    {
        return getY(series, item);
    }

    private long getXValue(TimePeriod period)
    {
        long result = 0L;
        if(xPosition == TimePeriodAnchor.START)
            result = period.getStart().getTime();
        else
        if(xPosition == TimePeriodAnchor.MIDDLE)
        {
            long t0 = period.getStart().getTime();
            long t1 = period.getEnd().getTime();
            result = t0 + (t1 - t0) / 2L;
        } else
        if(xPosition == TimePeriodAnchor.END)
            result = period.getEnd().getTime();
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
        List keys = values.getRowKeys();
        if(keys.isEmpty())
            return null;
        TimePeriod first = (TimePeriod)keys.get(0);
        TimePeriod last = (TimePeriod)keys.get(keys.size() - 1);
        if(!includeInterval || domainIsPointsInTime)
            return new Range(getXValue(first), getXValue(last));
        else
            return new Range(first.getStart().getTime(), last.getEnd().getTime());
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof TimeTableXYDataset))
            return false;
        TimeTableXYDataset that = (TimeTableXYDataset)obj;
        if(domainIsPointsInTime != that.domainIsPointsInTime)
            return false;
        if(xPosition != that.xPosition)
            return false;
        if(!workingCalendar.getTimeZone().equals(that.workingCalendar.getTimeZone()))
            return false;
        return values.equals(that.values);
    }

    public Object clone()
        throws CloneNotSupportedException
    {
        TimeTableXYDataset clone = (TimeTableXYDataset)super.clone();
        clone.values = (DefaultKeyedValues2D)values.clone();
        clone.workingCalendar = (Calendar)workingCalendar.clone();
        return clone;
    }

    private DefaultKeyedValues2D values;
    private boolean domainIsPointsInTime;
    private TimePeriodAnchor xPosition;
    private Calendar workingCalendar;
}
