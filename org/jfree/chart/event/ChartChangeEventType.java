// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ChartChangeEventType.java

package org.jfree.chart.event;

import java.io.ObjectStreamException;
import java.io.Serializable;

public final class ChartChangeEventType
    implements Serializable
{

    private ChartChangeEventType(String name)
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
        if(!(obj instanceof ChartChangeEventType))
            return false;
        ChartChangeEventType that = (ChartChangeEventType)obj;
        return name.equals(that.toString());
    }

    public int hashCode()
    {
        return name.hashCode();
    }

    private Object readResolve()
        throws ObjectStreamException
    {
        if(equals(GENERAL))
            return GENERAL;
        if(equals(NEW_DATASET))
            return NEW_DATASET;
        if(equals(DATASET_UPDATED))
            return DATASET_UPDATED;
        else
            return null;
    }

    private static final long serialVersionUID = 0x4c13ae7cca72f832L;
    public static final ChartChangeEventType GENERAL = new ChartChangeEventType("ChartChangeEventType.GENERAL");
    public static final ChartChangeEventType NEW_DATASET = new ChartChangeEventType("ChartChangeEventType.NEW_DATASET");
    public static final ChartChangeEventType DATASET_UPDATED = new ChartChangeEventType("ChartChangeEventType.DATASET_UPDATED");
    private String name;

}
