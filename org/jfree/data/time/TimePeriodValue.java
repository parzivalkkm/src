// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TimePeriodValue.java

package org.jfree.data.time;

import java.io.Serializable;

// Referenced classes of package org.jfree.data.time:
//            TimePeriod

public class TimePeriodValue
    implements Cloneable, Serializable
{

    public TimePeriodValue(TimePeriod period, Number value)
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

    public TimePeriodValue(TimePeriod period, double value)
    {
        this(period, ((Number) (new Double(value))));
    }

    public TimePeriod getPeriod()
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
        if(!(obj instanceof TimePeriodValue))
            return false;
        TimePeriodValue timePeriodValue = (TimePeriodValue)obj;
        if(period == null ? timePeriodValue.period != null : !period.equals(timePeriodValue.period))
            return false;
        return value == null ? timePeriodValue.value == null : value.equals(timePeriodValue.value);
    }

    public int hashCode()
    {
        int result = period == null ? 0 : period.hashCode();
        result = 29 * result + (value == null ? 0 : value.hashCode());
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

    public String toString()
    {
        return "TimePeriodValue[" + getPeriod() + "," + getValue() + "]";
    }

    private static final long serialVersionUID = 0x2f0d4645fa4a47abL;
    private TimePeriod period;
    private Number value;
}
