// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LegendRenderingOrder.java

package org.jfree.chart;

import java.io.ObjectStreamException;
import java.io.Serializable;

public final class LegendRenderingOrder
    implements Serializable
{

    private LegendRenderingOrder(String name)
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
        if(!(obj instanceof LegendRenderingOrder))
            return false;
        LegendRenderingOrder order = (LegendRenderingOrder)obj;
        return name.equals(order.toString());
    }

    private Object readResolve()
        throws ObjectStreamException
    {
        if(equals(STANDARD))
            return STANDARD;
        if(equals(REVERSE))
            return REVERSE;
        else
            return null;
    }

    private static final long serialVersionUID = 0xcad045bb2c6c1c18L;
    public static final LegendRenderingOrder STANDARD = new LegendRenderingOrder("LegendRenderingOrder.STANDARD");
    public static final LegendRenderingOrder REVERSE = new LegendRenderingOrder("LegendRenderingOrder.REVERSE");
    private String name;

}
