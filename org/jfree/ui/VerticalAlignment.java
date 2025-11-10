// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   VerticalAlignment.java

package org.jfree.ui;

import java.io.ObjectStreamException;
import java.io.Serializable;

public final class VerticalAlignment
    implements Serializable
{

    private VerticalAlignment(String name)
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
        if(!(o instanceof VerticalAlignment))
            return false;
        VerticalAlignment alignment = (VerticalAlignment)o;
        return name.equals(alignment.name);
    }

    public int hashCode()
    {
        return name.hashCode();
    }

    private Object readResolve()
        throws ObjectStreamException
    {
        if(equals(TOP))
            return TOP;
        if(equals(BOTTOM))
            return BOTTOM;
        if(equals(CENTER))
            return CENTER;
        else
            return null;
    }

    private static final long serialVersionUID = 0x64ecbe9268924e5dL;
    public static final VerticalAlignment TOP = new VerticalAlignment("VerticalAlignment.TOP");
    public static final VerticalAlignment BOTTOM = new VerticalAlignment("VerticalAlignment.BOTTOM");
    public static final VerticalAlignment CENTER = new VerticalAlignment("VerticalAlignment.CENTER");
    private String name;

}
