// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FixedMillisecond.java

package org.jfree.data.time;

import java.io.Serializable;
import java.util.Calendar;
import java.util.Date;

// Referenced classes of package org.jfree.data.time:
//            RegularTimePeriod

public class FixedMillisecond extends RegularTimePeriod
    implements Serializable
{

    public FixedMillisecond()
    {
        this(new Date());
    }

    public FixedMillisecond(long millisecond)
    {
        this(new Date(millisecond));
    }

    public FixedMillisecond(Date time)
    {
        this.time = time.getTime();
    }

    public Date getTime()
    {
        return new Date(time);
    }

    public void peg(Calendar calendar1)
    {
    }

    public RegularTimePeriod previous()
    {
        RegularTimePeriod result = null;
        long t = time;
        if(t != 0x8000000000000000L)
            result = new FixedMillisecond(t - 1L);
        return result;
    }

    public RegularTimePeriod next()
    {
        RegularTimePeriod result = null;
        long t = time;
        if(t != 0x7fffffffffffffffL)
            result = new FixedMillisecond(t + 1L);
        return result;
    }

    public boolean equals(Object object)
    {
        if(object instanceof FixedMillisecond)
        {
            FixedMillisecond m = (FixedMillisecond)object;
            return time == m.getFirstMillisecond();
        } else
        {
            return false;
        }
    }

    public int hashCode()
    {
        return (int)time;
    }

    public int compareTo(Object o1)
    {
        int result;
        if(o1 instanceof FixedMillisecond)
        {
            FixedMillisecond t1 = (FixedMillisecond)o1;
            long difference = time - t1.time;
            if(difference > 0L)
                result = 1;
            else
            if(difference < 0L)
                result = -1;
            else
                result = 0;
        } else
        if(o1 instanceof RegularTimePeriod)
            result = 0;
        else
            result = 1;
        return result;
    }

    public long getFirstMillisecond()
    {
        return time;
    }

    public long getFirstMillisecond(Calendar calendar)
    {
        return time;
    }

    public long getLastMillisecond()
    {
        return time;
    }

    public long getLastMillisecond(Calendar calendar)
    {
        return time;
    }

    public long getMiddleMillisecond()
    {
        return time;
    }

    public long getMiddleMillisecond(Calendar calendar)
    {
        return time;
    }

    public long getSerialIndex()
    {
        return time;
    }

    private static final long serialVersionUID = 0x6d2f0d1b3518e153L;
    private long time;
}
