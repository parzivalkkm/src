// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TickType.java

package org.jfree.chart.axis;

import java.io.ObjectStreamException;
import java.io.Serializable;

public final class TickType
    implements Serializable
{

    private TickType(String name)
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
        if(!(obj instanceof TickType))
            return false;
        TickType that = (TickType)obj;
        return name.equals(that.name);
    }

    private Object readResolve()
        throws ObjectStreamException
    {
        Object result = null;
        if(equals(MAJOR))
            result = MAJOR;
        else
        if(equals(MINOR))
            result = MINOR;
        return result;
    }

    public static final TickType MAJOR = new TickType("MAJOR");
    public static final TickType MINOR = new TickType("MINOR");
    private String name;

}
