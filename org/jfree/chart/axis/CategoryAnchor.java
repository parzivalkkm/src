// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CategoryAnchor.java

package org.jfree.chart.axis;

import java.io.ObjectStreamException;
import java.io.Serializable;

public final class CategoryAnchor
    implements Serializable
{

    private CategoryAnchor(String name)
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
        if(!(obj instanceof CategoryAnchor))
            return false;
        CategoryAnchor position = (CategoryAnchor)obj;
        return name.equals(position.toString());
    }

    private Object readResolve()
        throws ObjectStreamException
    {
        if(equals(START))
            return START;
        if(equals(MIDDLE))
            return MIDDLE;
        if(equals(END))
            return END;
        else
            return null;
    }

    private static final long serialVersionUID = 0xdbdc39f92a26a48eL;
    public static final CategoryAnchor START = new CategoryAnchor("CategoryAnchor.START");
    public static final CategoryAnchor MIDDLE = new CategoryAnchor("CategoryAnchor.MIDDLE");
    public static final CategoryAnchor END = new CategoryAnchor("CategoryAnchor.END");
    private String name;

}
