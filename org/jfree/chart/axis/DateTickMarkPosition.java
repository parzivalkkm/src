// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DateTickMarkPosition.java

package org.jfree.chart.axis;

import java.io.ObjectStreamException;
import java.io.Serializable;

public final class DateTickMarkPosition
    implements Serializable
{

    private DateTickMarkPosition(String name)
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
        if(!(obj instanceof DateTickMarkPosition))
            return false;
        DateTickMarkPosition position = (DateTickMarkPosition)obj;
        return name.equals(position.toString());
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

    private static final long serialVersionUID = 0x23428f4680f70998L;
    public static final DateTickMarkPosition START = new DateTickMarkPosition("DateTickMarkPosition.START");
    public static final DateTickMarkPosition MIDDLE = new DateTickMarkPosition("DateTickMarkPosition.MIDDLE");
    public static final DateTickMarkPosition END = new DateTickMarkPosition("DateTickMarkPosition.END");
    private String name;

}
