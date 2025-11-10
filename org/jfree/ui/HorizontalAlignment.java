// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   HorizontalAlignment.java

package org.jfree.ui;

import java.io.ObjectStreamException;
import java.io.Serializable;

public final class HorizontalAlignment
    implements Serializable
{

    private HorizontalAlignment(String name)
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
        if(!(obj instanceof HorizontalAlignment))
            return false;
        HorizontalAlignment that = (HorizontalAlignment)obj;
        return name.equals(that.name);
    }

    public int hashCode()
    {
        return name.hashCode();
    }

    private Object readResolve()
        throws ObjectStreamException
    {
        HorizontalAlignment result = null;
        if(equals(LEFT))
            result = LEFT;
        else
        if(equals(RIGHT))
            result = RIGHT;
        else
        if(equals(CENTER))
            result = CENTER;
        return result;
    }

    private static final long serialVersionUID = 0x8d830847e3308181L;
    public static final HorizontalAlignment LEFT = new HorizontalAlignment("HorizontalAlignment.LEFT");
    public static final HorizontalAlignment RIGHT = new HorizontalAlignment("HorizontalAlignment.RIGHT");
    public static final HorizontalAlignment CENTER = new HorizontalAlignment("HorizontalAlignment.CENTER");
    private String name;

}
