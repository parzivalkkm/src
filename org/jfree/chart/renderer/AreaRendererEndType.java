// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AreaRendererEndType.java

package org.jfree.chart.renderer;

import java.io.ObjectStreamException;
import java.io.Serializable;

public final class AreaRendererEndType
    implements Serializable
{

    private AreaRendererEndType(String name)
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
        if(!(obj instanceof AreaRendererEndType))
            return false;
        AreaRendererEndType t = (AreaRendererEndType)obj;
        return name.equals(t.toString());
    }

    private Object readResolve()
        throws ObjectStreamException
    {
        Object result = null;
        if(equals(LEVEL))
            result = LEVEL;
        else
        if(equals(TAPER))
            result = TAPER;
        else
        if(equals(TRUNCATE))
            result = TRUNCATE;
        return result;
    }

    private static final long serialVersionUID = 0xe760f74166ae0561L;
    public static final AreaRendererEndType TAPER = new AreaRendererEndType("AreaRendererEndType.TAPER");
    public static final AreaRendererEndType TRUNCATE = new AreaRendererEndType("AreaRendererEndType.TRUNCATE");
    public static final AreaRendererEndType LEVEL = new AreaRendererEndType("AreaRendererEndType.LEVEL");
    private String name;

}
