// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SeriesRenderingOrder.java

package org.jfree.chart.plot;

import java.io.ObjectStreamException;
import java.io.Serializable;

public final class SeriesRenderingOrder
    implements Serializable
{

    private SeriesRenderingOrder(String name)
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
        if(!(obj instanceof SeriesRenderingOrder))
            return false;
        SeriesRenderingOrder order = (SeriesRenderingOrder)obj;
        return name.equals(order.toString());
    }

    public int hashCode()
    {
        return name.hashCode();
    }

    private Object readResolve()
        throws ObjectStreamException
    {
        if(equals(FORWARD))
            return FORWARD;
        if(equals(REVERSE))
            return REVERSE;
        else
            return null;
    }

    private static final long serialVersionUID = 0x2e7b66ac8de2537L;
    public static final SeriesRenderingOrder FORWARD = new SeriesRenderingOrder("SeriesRenderingOrder.FORWARD");
    public static final SeriesRenderingOrder REVERSE = new SeriesRenderingOrder("SeriesRenderingOrder.REVERSE");
    private String name;

}
