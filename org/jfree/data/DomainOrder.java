// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DomainOrder.java

package org.jfree.data;

import java.io.ObjectStreamException;
import java.io.Serializable;

public final class DomainOrder
    implements Serializable
{

    private DomainOrder(String name)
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
        if(!(obj instanceof DomainOrder))
            return false;
        DomainOrder that = (DomainOrder)obj;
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
        if(equals(NONE))
            return NONE;
        else
            return null;
    }

    private static final long serialVersionUID = 0x440a27d5c9b911b3L;
    public static final DomainOrder NONE = new DomainOrder("DomainOrder.NONE");
    public static final DomainOrder ASCENDING = new DomainOrder("DomainOrder.ASCENDING");
    public static final DomainOrder DESCENDING = new DomainOrder("DomainOrder.DESCENDING");
    private String name;

}
