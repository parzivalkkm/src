// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TimePeriodAnchor.java

package org.jfree.data.time;

import java.io.ObjectStreamException;
import java.io.Serializable;

public final class TimePeriodAnchor
    implements Serializable
{

    private TimePeriodAnchor(String name)
    {
        this.name = name;
    }

    public String toString()
    {
        return name;
    }

    public boolean equals(Object obj)
    {
        if(this == obj)
            return true;
        if(!(obj instanceof TimePeriodAnchor))
            return false;
        TimePeriodAnchor position = (TimePeriodAnchor)obj;
        return name.equals(position.name);
    }

    public int hashCode()
    {
        return name.hashCode();
    }

    private Object readResolve()
        throws ObjectStreamException
    {
        if(equals(START))
            return START;
        if(equals(MIDDLE))
            return MIDDLE;
        if(equals(END))
            return END;
        else
            return null;
    }

    private static final long serialVersionUID = 0x1bebe70c0ac7ce3eL;
    public static final TimePeriodAnchor START = new TimePeriodAnchor("TimePeriodAnchor.START");
    public static final TimePeriodAnchor MIDDLE = new TimePeriodAnchor("TimePeriodAnchor.MIDDLE");
    public static final TimePeriodAnchor END = new TimePeriodAnchor("TimePeriodAnchor.END");
    private String name;

}
