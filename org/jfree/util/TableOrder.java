// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TableOrder.java

package org.jfree.util;

import java.io.ObjectStreamException;
import java.io.Serializable;

public final class TableOrder
    implements Serializable
{

    private TableOrder(String name)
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
        if(!(obj instanceof TableOrder))
            return false;
        TableOrder that = (TableOrder)obj;
        return name.equals(that.name);
    }

    public int hashCode()
    {
        return name.hashCode();
    }

    private Object readResolve()
        throws ObjectStreamException
    {
        if(equals(BY_ROW))
            return BY_ROW;
        if(equals(BY_COLUMN))
            return BY_COLUMN;
        else
            return null;
    }

    private static final long serialVersionUID = 0x749dc84b359d8a1L;
    public static final TableOrder BY_ROW = new TableOrder("TableOrder.BY_ROW");
    public static final TableOrder BY_COLUMN = new TableOrder("TableOrder.BY_COLUMN");
    private String name;

}
