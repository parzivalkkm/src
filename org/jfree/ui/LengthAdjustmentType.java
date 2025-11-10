// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LengthAdjustmentType.java

package org.jfree.ui;

import java.io.ObjectStreamException;
import java.io.Serializable;

public final class LengthAdjustmentType
    implements Serializable
{

    private LengthAdjustmentType(String name)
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
        if(!(obj instanceof LengthAdjustmentType))
            return false;
        LengthAdjustmentType that = (LengthAdjustmentType)obj;
        return name.equals(that.name);
    }

    public int hashCode()
    {
        return name.hashCode();
    }

    private Object readResolve()
        throws ObjectStreamException
    {
        if(equals(NO_CHANGE))
            return NO_CHANGE;
        if(equals(EXPAND))
            return EXPAND;
        if(equals(CONTRACT))
            return CONTRACT;
        else
            return null;
    }

    private static final long serialVersionUID = 0xab61a743acb8220eL;
    public static final LengthAdjustmentType NO_CHANGE = new LengthAdjustmentType("NO_CHANGE");
    public static final LengthAdjustmentType EXPAND = new LengthAdjustmentType("EXPAND");
    public static final LengthAdjustmentType CONTRACT = new LengthAdjustmentType("CONTRACT");
    private String name;

}
