// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Minute.java

package org.jfree.data.time;

import java.io.Serializable;
import java.util.*;

// Referenced classes of package org.jfree.data.time:
//            RegularTimePeriod, Day, Hour

public class Minute extends RegularTimePeriod
    implements Serializable
{

    public Minute()
    {
        this(new Date());
    }

    public Minute(int minute, Hour hour)
    {
        if(hour == null)
        {
            throw new IllegalArgumentException("Null 'hour' argument.");
        } else
        {
            this.minute = (byte)minute;
            this.hour = (byte)hour.getHour();
            day = hour.getDay();
            peg(Calendar.getInstance());
            return;
        }
    }

    public Minute(Date time)
    {
        this(time, TimeZone.getDefault(), Locale.getDefault());
    }

    /**
     * @deprecated Method Minute is deprecated
     */

    public Minute(Date time, TimeZone zone)
    {
        this(time, zone, Locale.getDefault());
    }

    public Minute(Date time, TimeZone zone, Locale locale)
    {
        if(time == null)
            throw new IllegalArgumentException("Null 'time' argument.");
        if(zone == null)
            throw new IllegalArgumentException("Null 'zone' argument.");
        if(locale == null)
        {
            throw new IllegalArgumentException("Null 'locale' argument.");
        } else
        {
            Calendar calendar = Calendar.getInstance(zone, locale);
            calendar.setTime(time);
            int min = calendar.get(12);
            minute = (byte)min;
            hour = (byte)calendar.get(11);
            day = new Day(time, zone, locale);
            peg(calendar);
            return;
        }
    }

    public Minute(int minute, int hour, int day, int month, int year)
    {
        this(minute, new Hour(hour, new Day(day, month, year)));
    }

    public Day getDay()
    {
        return day;
    }

    public Hour getHour()
    {
        return new Hour(hour, day);
    }

    public int getHourValue()
    {
        return hour;
    }

    public int getMinute()
    {
        return minute;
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
        Minute result;
        if(minute != 0)
        {
            result = new Minute(minute - 1, getHour());
        } else
        {
            Hour h = (Hour)getHour().previous();
            if(h != null)
                result = new Minute(59, h);
            else
                result = null;
        }
        return result;
    }

    public RegularTimePeriod next()
    {
        Minute result;
        if(minute != 59)
        {
            result = new Minute(minute + 1, getHour());
        } else
        {
            Hour nextHour = (Hour)getHour().next();
            if(nextHour != null)
                result = new Minute(0, nextHour);
            else
                result = null;
        }
        return result;
    }

    public long getSerialIndex()
    {
        long hourIndex = day.getSerialIndex() * 24L + (long)hour;
        return hourIndex * 60L + (long)minute;
    }

    public long getFirstMillisecond(Calendar calendar)
    {
        int year = this.day.getYear();
        int month = this.day.getMonth() - 1;
        int day = this.day.getDayOfMonth();
        calendar.clear();
        calendar.set(year, month, day, hour, minute, 0);
        calendar.set(14, 0);
        return calendar.getTime().getTime();
    }

    public long getLastMillisecond(Calendar calendar)
    {
        int year = this.day.getYear();
        int month = this.day.getMonth() - 1;
        int day = this.day.getDayOfMonth();
        calendar.clear();
        calendar.set(year, month, day, hour, minute, 59);
        calendar.set(14, 999);
        return calendar.getTime().getTime();
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof Minute))
            return false;
        Minute that = (Minute)obj;
        if(minute != that.minute)
            return false;
        return hour == that.hour;
    }

    public int hashCode()
    {
        int result = 17;
        result = 37 * result + minute;
        result = 37 * result + hour;
        result = 37 * result + day.hashCode();
        return result;
    }

    public int compareTo(Object o1)
    {
        int result;
        if(o1 instanceof Minute)
        {
            Minute m = (Minute)o1;
            result = getHour().compareTo(m.getHour());
            if(result == 0)
                result = minute - m.getMinute();
        } else
        if(o1 instanceof RegularTimePeriod)
            result = 0;
        else
            result = 1;
        return result;
    }

    public static Minute parseMinute(String s)
    {
        Minute result = null;
        s = s.trim();
        String daystr = s.substring(0, Math.min(10, s.length()));
        Day day = Day.parseDay(daystr);
        if(day != null)
        {
            String hmstr = s.substring(Math.min(daystr.length() + 1, s.length()), s.length());
            hmstr = hmstr.trim();
            String hourstr = hmstr.substring(0, Math.min(2, hmstr.length()));
            int hour = Integer.parseInt(hourstr);
            if(hour >= 0 && hour <= 23)
            {
                String minstr = hmstr.substring(Math.min(hourstr.length() + 1, hmstr.length()), hmstr.length());
                int minute = Integer.parseInt(minstr);
                if(minute >= 0 && minute <= 59)
                    result = new Minute(minute, new Hour(hour, day));
            }
        }
        return result;
    }

    private static final long serialVersionUID = 0x1dc30da2b53a38f7L;
    public static final int FIRST_MINUTE_IN_HOUR = 0;
    public static final int LAST_MINUTE_IN_HOUR = 59;
    private Day day;
    private byte hour;
    private byte minute;
    private long firstMillisecond;
    private long lastMillisecond;
}
