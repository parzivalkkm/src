// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Layer.java

package org.jfree.ui;

import java.io.ObjectStreamException;
import java.io.Serializable;

public final class Layer
    implements Serializable
{

    private Layer(String name)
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
        if(!(o instanceof Layer))
            return false;
        Layer layer = (Layer)o;
        return name.equals(layer.name);
    }

    public int hashCode()
    {
        return name.hashCode();
    }

    private Object readResolve()
        throws ObjectStreamException
    {
        Layer result = null;
        if(equals(FOREGROUND))
            result = FOREGROUND;
        else
        if(equals(BACKGROUND))
            result = BACKGROUND;
        return result;
    }

    private static final long serialVersionUID = 0xeb9923ae8ec53e3aL;
    public static final Layer FOREGROUND = new Layer("Layer.FOREGROUND");
    public static final Layer BACKGROUND = new Layer("Layer.BACKGROUND");
    private String name;

}
