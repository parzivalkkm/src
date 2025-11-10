// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DatasetRenderingOrder.java

package org.jfree.chart.plot;

import java.io.ObjectStreamException;
import java.io.Serializable;

public final class DatasetRenderingOrder
    implements Serializable
{

    private DatasetRenderingOrder(String name)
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
        if(!(obj instanceof DatasetRenderingOrder))
            return false;
        DatasetRenderingOrder order = (DatasetRenderingOrder)obj;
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

    private static final long serialVersionUID = 0xf7aa437939764050L;
    public static final DatasetRenderingOrder FORWARD = new DatasetRenderingOrder("DatasetRenderingOrder.FORWARD");
    public static final DatasetRenderingOrder REVERSE = new DatasetRenderingOrder("DatasetRenderingOrder.REVERSE");
    private String name;

}
