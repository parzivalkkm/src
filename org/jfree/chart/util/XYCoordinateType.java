// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XYCoordinateType.java

package org.jfree.chart.util;

import java.io.ObjectStreamException;
import java.io.Serializable;

public final class XYCoordinateType
    implements Serializable
{

    private XYCoordinateType(String name)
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
        if(!(obj instanceof XYCoordinateType))
            return false;
        XYCoordinateType order = (XYCoordinateType)obj;
        return name.equals(order.toString());
    }

    private Object readResolve()
        throws ObjectStreamException
    {
        if(equals(DATA))
            return DATA;
        if(equals(RELATIVE))
            return RELATIVE;
        if(equals(INDEX))
            return INDEX;
        else
            return null;
    }

    public static final XYCoordinateType DATA = new XYCoordinateType("XYCoordinateType.DATA");
    public static final XYCoordinateType RELATIVE = new XYCoordinateType("XYCoordinateType.RELATIVE");
    public static final XYCoordinateType INDEX = new XYCoordinateType("XYCoordinateType.INDEX");
    private String name;

}
