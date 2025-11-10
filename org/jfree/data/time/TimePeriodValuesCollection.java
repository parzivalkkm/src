// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TimePeriodValuesCollection.java

package org.jfree.data.time;

import java.io.Serializable;
import java.util.*;
import org.jfree.data.DomainInfo;
import org.jfree.data.Range;
import org.jfree.data.xy.AbstractIntervalXYDataset;
import org.jfree.data.xy.IntervalXYDataset;
import org.jfree.util.ObjectUtilities;

// Referenced classes of package org.jfree.data.time:
//            TimePeriodValues, TimePeriodAnchor, TimePeriodValue, TimePeriod

public class TimePeriodValuesCollection extends AbstractIntervalXYDataset
    implements IntervalXYDataset, DomainInfo, Serializable
{

    public TimePeriodValuesCollection()
    {
        this((TimePeriodValues)null);
    }

    public TimePeriodValuesCollection(TimePeriodValues series)
    {
        data = new ArrayList();
        xPosition = TimePeriodAnchor.MIDDLE;
        domainIsPointsInTime = false;
        if(series != null)
        {
            data.add(series);
            series.addChangeListener(this);
        }
    }

    public TimePeriodAnchor getXPosition()
    {
        return xPosition;
    }

    public void setXPosition(TimePeriodAnchor position)
    {
        if(position == null)
        {
            throw new IllegalArgumentException("Null 'position' argument.");
        } else
        {
            xPosition = position;
            return;
        }
    }

    public int getSeriesCount()
    {
        return data.size();
    }

    public TimePeriodValues getSeries(int series)
    {
        if(series < 0 || series >= getSeriesCount())
            throw new IllegalArgumentException("Index 'series' out of range.");
        else
            return (TimePeriodValues)data.get(series);
    }

    public Comparable getSeriesKey(int series)
    {
        return getSeries(series).getKey();
    }

    public void addSeries(TimePeriodValues series)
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

    public void removeSeries(TimePeriodValues series)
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
        TimePeriodValues series = getSeries(index);
        if(series != null)
            removeSeries(series);
    }

    public int getItemCount(int series)
    {
        return getSeries(series).getItemCount();
    }

    public Number getX(int series, int item)
    {
        TimePeriodValues ts = (TimePeriodValues)data.get(series);
        TimePeriodValue dp = ts.getDataItem(item);
        TimePeriod period = dp.getPeriod();
        return new Long(getX(period));
    }

    private long getX(TimePeriod period)
    {
        if(xPosition == TimePeriodAnchor.START)
            return period.getStart().getTime();
        if(xPosition == TimePeriodAnchor.MIDDLE)
            return period.getStart().getTime() / 2L + period.getEnd().getTime() / 2L;
        if(xPosition == TimePeriodAnchor.END)
            return period.getEnd().getTime();
        else
            throw new IllegalStateException("TimePeriodAnchor unknown.");
    }

    public Number getStartX(int series, int item)
    {
        TimePeriodValues ts = (TimePeriodValues)data.get(series);
        TimePeriodValue dp = ts.getDataItem(item);
        return new Long(dp.getPeriod().getStart().getTime());
    }

    public Number getEndX(int series, int item)
    {
        TimePeriodValues ts = (TimePeriodValues)data.get(series);
        TimePeriodValue dp = ts.getDataItem(item);
        return new Long(dp.getPeriod().getEnd().getTime());
    }

    public Number getY(int series, int item)
    {
        TimePeriodValues ts = (TimePeriodValues)data.get(series);
        TimePeriodValue dp = ts.getDataItem(item);
        return dp.getValue();
    }

    public Number getStartY(int series, int item)
    {
        return getY(series, item);
    }

    public Number getEndY(int series, int item)
    {
        return getY(series, item);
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
        boolean interval = includeInterval || domainIsPointsInTime;
        Range result = null;
        Range temp = null;
        Iterator iterator = data.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            TimePeriodValues series = (TimePeriodValues)iterator.next();
            int count = series.getItemCount();
            if(count > 0)
            {
                TimePeriod start = series.getTimePeriod(series.getMinStartIndex());
                TimePeriod end = series.getTimePeriod(series.getMaxEndIndex());
                if(!interval)
                {
                    if(xPosition == TimePeriodAnchor.START)
                    {
                        TimePeriod maxStart = series.getTimePeriod(series.getMaxStartIndex());
                        temp = new Range(start.getStart().getTime(), maxStart.getStart().getTime());
                    } else
                    if(xPosition == TimePeriodAnchor.MIDDLE)
                    {
                        TimePeriod minMiddle = series.getTimePeriod(series.getMinMiddleIndex());
                        long s1 = minMiddle.getStart().getTime();
                        long e1 = minMiddle.getEnd().getTime();
                        TimePeriod maxMiddle = series.getTimePeriod(series.getMaxMiddleIndex());
                        long s2 = maxMiddle.getStart().getTime();
                        long e2 = maxMiddle.getEnd().getTime();
                        temp = new Range(s1 + (e1 - s1) / 2L, s2 + (e2 - s2) / 2L);
                    } else
                    if(xPosition == TimePeriodAnchor.END)
                    {
                        TimePeriod minEnd = series.getTimePeriod(series.getMinEndIndex());
                        temp = new Range(minEnd.getEnd().getTime(), end.getEnd().getTime());
                    }
                } else
                {
                    temp = new Range(start.getStart().getTime(), end.getEnd().getTime());
                }
                result = Range.combine(result, temp);
            }
        } while(true);
        return result;
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof TimePeriodValuesCollection))
            return false;
        TimePeriodValuesCollection that = (TimePeriodValuesCollection)obj;
        if(domainIsPointsInTime != that.domainIsPointsInTime)
            return false;
        if(xPosition != that.xPosition)
            return false;
        return ObjectUtilities.equal(data, that.data);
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
    }

    private static final long serialVersionUID = 0xd548fb467781d4c9L;
    private List data;
    private TimePeriodAnchor xPosition;
    private boolean domainIsPointsInTime;
}
