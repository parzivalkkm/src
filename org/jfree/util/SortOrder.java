// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SortOrder.java

package org.jfree.util;

import java.io.ObjectStreamException;
import java.io.Serializable;

public final class SortOrder
    implements Serializable
{

    private SortOrder(String name)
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
        if(!(obj instanceof SortOrder))
            return false;
        SortOrder that = (SortOrder)obj;
        return name.equals(that.toString());
    }

    public int hashCode()
    {
        return name.hashCode();
    }

    private Object readResolve()
        throws ObjectStreamException
    {
        if(equals(ASCENDING))
            return ASCENDING;
        if(equals(DESCENDING))
            return DESCENDING;
        else
            return null;
    }

    private static final long serialVersionUID = 0xe2845dedec598968L;
    public static final SortOrder ASCENDING = new SortOrder("SortOrder.ASCENDING");
    public static final SortOrder DESCENDING = new SortOrder("SortOrder.DESCENDING");
    private String name;

}
