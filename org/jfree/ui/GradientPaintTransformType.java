// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GradientPaintTransformType.java

package org.jfree.ui;

import java.io.ObjectStreamException;
import java.io.Serializable;

public final class GradientPaintTransformType
    implements Serializable
{

    private GradientPaintTransformType(String name)
    {
        this.name = name;
    }

    public String toString()
    {
        return name;
    }

    public boolean equals(Object o)
    {
        if(this == o)
            return true;
        if(!(o instanceof GradientPaintTransformType))
            return false;
        GradientPaintTransformType t = (GradientPaintTransformType)o;
        return name.equals(t.name);
    }

    public int hashCode()
    {
        return name.hashCode();
    }

    private Object readResolve()
        throws ObjectStreamException
    {
        GradientPaintTransformType result = null;
        if(equals(HORIZONTAL))
            result = HORIZONTAL;
        else
        if(equals(VERTICAL))
            result = VERTICAL;
        else
        if(equals(CENTER_HORIZONTAL))
            result = CENTER_HORIZONTAL;
        else
        if(equals(CENTER_VERTICAL))
            result = CENTER_VERTICAL;
        return result;
    }

    private static final long serialVersionUID = 0x739fa74d0735a0f2L;
    public static final GradientPaintTransformType VERTICAL = new GradientPaintTransformType("GradientPaintTransformType.VERTICAL");
    public static final GradientPaintTransformType HORIZONTAL = new GradientPaintTransformType("GradientPaintTransformType.HORIZONTAL");
    public static final GradientPaintTransformType CENTER_VERTICAL = new GradientPaintTransformType("GradientPaintTransformType.CENTER_VERTICAL");
    public static final GradientPaintTransformType CENTER_HORIZONTAL = new GradientPaintTransformType("GradientPaintTransformType.CENTER_HORIZONTAL");
    private String name;

}
