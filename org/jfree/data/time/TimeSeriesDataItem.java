// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TimeSeriesDataItem.java

package org.jfree.data.time;

import java.io.Serializable;
import org.jfree.util.ObjectUtilities;

// Referenced classes of package org.jfree.data.time:
//            RegularTimePeriod

public class TimeSeriesDataItem
    implements Cloneable, Comparable, Serializable
{

    public TimeSeriesDataItem(RegularTimePeriod period, Number value)
    {
        if(period == null)
        {
            throw new IllegalArgumentException("Null 'period' argument.");
        } else
        {
            this.period = period;
            this.value = value;
            return;
        }
    }

    public TimeSeriesDataItem(RegularTimePeriod period, double value)
    {
        this(period, ((Number) (new Double(value))));
    }

    public RegularTimePeriod getPeriod()
    {
        return period;
    }

    public Number getValue()
    {
        return value;
    }

    public void setValue(Number value)
    {
        this.value = value;
    }

    public boolean equals(Object obj)
    {
        if(this == obj)
            return true;
        if(!(obj instanceof TimeSeriesDataItem))
            return false;
        TimeSeriesDataItem that = (TimeSeriesDataItem)obj;
        if(!ObjectUtilities.equal(period, that.period))
            return false;
        return ObjectUtilities.equal(value, that.value);
    }

    public int hashCode()
    {
        int result = period == null ? 0 : period.hashCode();
        result = 29 * result + (value == null ? 0 : value.hashCode());
        return result;
    }

    public int compareTo(Object o1)
    {
        int result;
        if(o1 instanceof TimeSeriesDataItem)
        {
            TimeSeriesDataItem datapair = (TimeSeriesDataItem)o1;
            result = getPeriod().compareTo(datapair.getPeriod());
        } else
        {
            result = 1;
        }
        return result;
    }

    public Object clone()
    {
        Object clone = null;
        try
        {
            clone = super.clone();
        }
        catch(CloneNotSupportedException e)
        {
            e.printStackTrace();
        }
        return clone;
    }

    private static final long serialVersionUID = 0xe0fa73c71cd8606aL;
    private RegularTimePeriod period;
    private Number value;
}
