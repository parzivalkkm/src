// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RegularTimePeriod.java

package org.jfree.data.time;

import java.lang.reflect.Constructor;
import java.util.*;
import org.jfree.date.MonthConstants;

// Referenced classes of package org.jfree.data.time:
//            TimePeriod

public abstract class RegularTimePeriod
    implements TimePeriod, Comparable, MonthConstants
{

    public RegularTimePeriod()
    {
    }

    public static RegularTimePeriod createInstance(Class c, Date millisecond, TimeZone zone)
    {
        RegularTimePeriod result = null;
        try
        {
            Constructor constructor = c.getDeclaredConstructor(new Class[] {
                java.util.Date.class, java.util.TimeZone.class
            });
            result = (RegularTimePeriod)constructor.newInstance(new Object[] {
                millisecond, zone
            });
        }
        catch(Exception e) { }
        return result;
    }

    public static Class downsize(Class c)
    {
        if(c.equals(org.jfree.data.time.Year.class))
            return org.jfree.data.time.Quarter.class;
        if(c.equals(org.jfree.data.time.Quarter.class))
            return org.jfree.data.time.Month.class;
        if(c.equals(org.jfree.data.time.Month.class))
            return org.jfree.data.time.Day.class;
        if(c.equals(org.jfree.data.time.Day.class))
            return org.jfree.data.time.Hour.class;
        if(c.equals(org.jfree.data.time.Hour.class))
            return org.jfree.data.time.Minute.class;
        if(c.equals(org.jfree.data.time.Minute.class))
            return org.jfree.data.time.Second.class;
        if(c.equals(org.jfree.data.time.Second.class))
            return org.jfree.data.time.Millisecond.class;
        else
            return org.jfree.data.time.Millisecond.class;
    }

    public abstract RegularTimePeriod previous();

    public abstract RegularTimePeriod next();

    public abstract long getSerialIndex();

    public abstract void peg(Calendar calendar);

    public Date getStart()
    {
        return new Date(getFirstMillisecond());
    }

    public Date getEnd()
    {
        return new Date(getLastMillisecond());
    }

    public abstract long getFirstMillisecond();

    /**
     * @deprecated Method getFirstMillisecond is deprecated
     */

    public long getFirstMillisecond(TimeZone zone)
    {
        Calendar calendar = Calendar.getInstance(zone);
        return getFirstMillisecond(calendar);
    }

    public abstract long getFirstMillisecond(Calendar calendar);

    public abstract long getLastMillisecond();

    /**
     * @deprecated Method getLastMillisecond is deprecated
     */

    public long getLastMillisecond(TimeZone zone)
    {
        Calendar calendar = Calendar.getInstance(zone);
        return getLastMillisecond(calendar);
    }

    public abstract long getLastMillisecond(Calendar calendar);

    public long getMiddleMillisecond()
    {
        long m1 = getFirstMillisecond();
        long m2 = getLastMillisecond();
        return m1 + (m2 - m1) / 2L;
    }

    /**
     * @deprecated Method getMiddleMillisecond is deprecated
     */

    public long getMiddleMillisecond(TimeZone zone)
    {
        Calendar calendar = Calendar.getInstance(zone);
        long m1 = getFirstMillisecond(calendar);
        long m2 = getLastMillisecond(calendar);
        return m1 + (m2 - m1) / 2L;
    }

    public long getMiddleMillisecond(Calendar calendar)
    {
        long m1 = getFirstMillisecond(calendar);
        long m2 = getLastMillisecond(calendar);
        return m1 + (m2 - m1) / 2L;
    }

    public String toString()
    {
        return String.valueOf(getStart());
    }

    /**
     * @deprecated Field DEFAULT_TIME_ZONE is deprecated
     */
    public static final TimeZone DEFAULT_TIME_ZONE;
    /**
     * @deprecated Field WORKING_CALENDAR is deprecated
     */
    public static final Calendar WORKING_CALENDAR;

    static 
    {
        DEFAULT_TIME_ZONE = TimeZone.getDefault();
        WORKING_CALENDAR = Calendar.getInstance(DEFAULT_TIME_ZONE);
    }
}
