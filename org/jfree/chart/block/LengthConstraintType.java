// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LengthConstraintType.java

package org.jfree.chart.block;

import java.io.ObjectStreamException;
import java.io.Serializable;

public final class LengthConstraintType
    implements Serializable
{

    private LengthConstraintType(String name)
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
        if(!(obj instanceof LengthConstraintType))
            return false;
        LengthConstraintType that = (LengthConstraintType)obj;
        return name.equals(that.toString());
    }

    public int hashCode()
    {
        return name.hashCode();
    }

    private Object readResolve()
        throws ObjectStreamException
    {
        if(equals(NONE))
            return NONE;
        if(equals(RANGE))
            return RANGE;
        if(equals(FIXED))
            return FIXED;
        else
            return null;
    }

    private static final long serialVersionUID = 0xeff2b8f22b930a7eL;
    public static final LengthConstraintType NONE = new LengthConstraintType("LengthConstraintType.NONE");
    public static final LengthConstraintType RANGE = new LengthConstraintType("RectangleConstraintType.RANGE");
    public static final LengthConstraintType FIXED = new LengthConstraintType("LengthConstraintType.FIXED");
    private String name;

}
