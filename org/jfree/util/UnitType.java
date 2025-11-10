// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UnitType.java

package org.jfree.util;

import java.io.ObjectStreamException;
import java.io.Serializable;

public final class UnitType
    implements Serializable
{

    private UnitType(String name)
    {
        this.name = name;
    }

    public String toString()
    {
        return name;
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof UnitType))
            return false;
        UnitType that = (UnitType)obj;
        return name.equals(that.name);
    }

    public int hashCode()
    {
        return name.hashCode();
    }

    private Object readResolve()
        throws ObjectStreamException
    {
        if(equals(ABSOLUTE))
            return ABSOLUTE;
        if(equals(RELATIVE))
            return RELATIVE;
        else
            return null;
    }

    private static final long serialVersionUID = 0x5aa60f8962b616ccL;
    public static final UnitType ABSOLUTE = new UnitType("UnitType.ABSOLUTE");
    public static final UnitType RELATIVE = new UnitType("UnitType.RELATIVE");
    private String name;

}
