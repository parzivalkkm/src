// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DialShape.java

package org.jfree.chart.plot;

import java.io.ObjectStreamException;
import java.io.Serializable;

public final class DialShape
    implements Serializable
{

    private DialShape(String name)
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
        if(!(obj instanceof DialShape))
            return false;
        DialShape shape = (DialShape)obj;
        return name.equals(shape.toString());
    }

    public int hashCode()
    {
        return name.hashCode();
    }

    private Object readResolve()
        throws ObjectStreamException
    {
        if(equals(CIRCLE))
            return CIRCLE;
        if(equals(CHORD))
            return CHORD;
        if(equals(PIE))
            return PIE;
        else
            return null;
    }

    private static final long serialVersionUID = 0xcfd137480972c985L;
    public static final DialShape CIRCLE = new DialShape("DialShape.CIRCLE");
    public static final DialShape CHORD = new DialShape("DialShape.CHORD");
    public static final DialShape PIE = new DialShape("DialShape.PIE");
    private String name;

}
