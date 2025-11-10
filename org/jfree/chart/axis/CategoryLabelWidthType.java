// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CategoryLabelWidthType.java

package org.jfree.chart.axis;

import java.io.ObjectStreamException;
import java.io.Serializable;

public final class CategoryLabelWidthType
    implements Serializable
{

    private CategoryLabelWidthType(String name)
    {
        if(name == null)
        {
            throw new IllegalArgumentException("Null 'name' argument.");
        } else
        {
            this.name = name;
            return;
        }
    }

    public String toString()
    {
        return name;
    }

    public boolean equals(Object obj)
    {
        if(this == obj)
            return true;
        if(!(obj instanceof CategoryLabelWidthType))
            return false;
        CategoryLabelWidthType t = (CategoryLabelWidthType)obj;
        return name.equals(t.toString());
    }

    private Object readResolve()
        throws ObjectStreamException
    {
        if(equals(CATEGORY))
            return CATEGORY;
        if(equals(RANGE))
            return RANGE;
        else
            return null;
    }

    private static final long serialVersionUID = 0x9f302e6965c674e8L;
    public static final CategoryLabelWidthType CATEGORY = new CategoryLabelWidthType("CategoryLabelWidthType.CATEGORY");
    public static final CategoryLabelWidthType RANGE = new CategoryLabelWidthType("CategoryLabelWidthType.RANGE");
    private String name;

}
