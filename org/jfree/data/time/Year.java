// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Year.java

package org.jfree.data.time;

import java.io.Serializable;
import java.util.*;

// Referenced classes of package org.jfree.data.time:
//            RegularTimePeriod, TimePeriodFormatException

public class Year extends RegularTimePeriod
    implements Serializable
{

    public Year()
    {
        this(new Date());
    }

    public Year(int year)
    {
        if(year < -9999 || year > 9999)
        {
            throw new IllegalArgumentException("Year constructor: year (" + year + ") outside valid range.");
        } else
        {
            this.year = (short)year;
            peg(Calendar.getInstance());
            return;
        }
    }

    public Year(Date time)
    {
        this(time, TimeZone.getDefault());
    }

    /**
     * @deprecated Method Year is deprecated
     */

    public Year(Date time, TimeZone zone)
    {
        this(time, zone, Locale.getDefault());
    }

    public Year(Date time, TimeZone zone, Locale locale)
    {
        Calendar calendar = Calendar.getInstance(zone, locale);
        calendar.setTime(time);
        year = (short)calendar.get(1);
        peg(calendar);
    }

    public int getYear()
    {
        return year;
    }

    public long getFirstMillisecond()
    {
        return firstMillisecond;
    }

    public long getLastMillisecond()
    {
        return lastMillisecond;
    }

    public void peg(Calendar calendar)
    {
        firstMillisecond = getFirstMillisecond(calendar);
        lastMillisecond = getLastMillisecond(calendar);
    }

    public RegularTimePeriod previous()
    {
        if(year > -9999)
            return new Year(year - 1);
        else
            return null;
    }

    public RegularTimePeriod next()
    {
        if(year < 9999)
            return new Year(year + 1);
        else
            return null;
    }

    public long getSerialIndex()
    {
        return (long)year;
    }

    public long getFirstMillisecond(Calendar calendar)
    {
        calendar.set(year, 0, 1, 0, 0, 0);
        calendar.set(14, 0);
        return calendar.getTime().getTime();
    }

    public long getLastMillisecond(Calendar calendar)
    {
        calendar.set(year, 11, 31, 23, 59, 59);
        calendar.set(14, 999);
        return calendar.getTime().getTime();
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof Year))
        {
            return false;
        } else
        {
            Year that = (Year)obj;
            return year == that.year;
        }
    }

    public int hashCode()
    {
        int result = 17;
        int c = year;
        result = 37 * result + c;
        return result;
    }

    public int compareTo(Object o1)
    {
        int result;
        if(o1 instanceof Year)
        {
            Year y = (Year)o1;
            result = year - y.getYear();
        } else
        if(o1 instanceof RegularTimePeriod)
            result = 0;
        else
            result = 1;
        return result;
    }

    public String toString()
    {
        return Integer.toString(year);
    }

    public static Year parseYear(String s)
    {
        int y;
        IllegalArgumentException e;
        try
        {
            y = Integer.parseInt(s.trim());
        }
        // Misplaced declaration of an exception variable
        catch(IllegalArgumentException e)
        {
            throw new TimePeriodFormatException("Cannot parse string.");
        }
        return new Year(y);
        e;
        throw new TimePeriodFormatException("Year outside valid range.");
    }

    public static final int MINIMUM_YEAR = -9999;
    public static final int MAXIMUM_YEAR = 9999;
    private static final long serialVersionUID = 0x95b23ed5725df9acL;
    private short year;
    private long firstMillisecond;
    private long lastMillisecond;
}
