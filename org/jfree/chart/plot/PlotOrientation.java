// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PlotOrientation.java

package org.jfree.chart.plot;

import java.io.ObjectStreamException;
import java.io.Serializable;

public final class PlotOrientation
    implements Serializable
{

    private PlotOrientation(String name)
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
        if(!(obj instanceof PlotOrientation))
            return false;
        PlotOrientation orientation = (PlotOrientation)obj;
        return name.equals(orientation.toString());
    }

    public int hashCode()
    {
        return name.hashCode();
    }

    private Object readResolve()
        throws ObjectStreamException
    {
        Object result = null;
        if(equals(HORIZONTAL))
            result = HORIZONTAL;
        else
        if(equals(VERTICAL))
            result = VERTICAL;
        return result;
    }

    private static final long serialVersionUID = 0xdd2f0d507635250aL;
    public static final PlotOrientation HORIZONTAL = new PlotOrientation("PlotOrientation.HORIZONTAL");
    public static final PlotOrientation VERTICAL = new PlotOrientation("PlotOrientation.VERTICAL");
    private String name;

}
