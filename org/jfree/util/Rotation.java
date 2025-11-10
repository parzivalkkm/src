// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Rotation.java

package org.jfree.util;

import java.io.ObjectStreamException;
import java.io.Serializable;

public final class Rotation
    implements Serializable
{

    private Rotation(String name, double factor)
    {
        this.name = name;
        this.factor = factor;
    }

    public String toString()
    {
        return name;
    }

    public double getFactor()
    {
        return factor;
    }

    public boolean equals(Object o)
    {
        if(this == o)
            return true;
        if(!(o instanceof Rotation))
            return false;
        Rotation rotation = (Rotation)o;
        return factor == rotation.factor;
    }

    public int hashCode()
    {
        long temp = Double.doubleToLongBits(factor);
        return (int)(temp ^ temp >>> 32);
    }

    private Object readResolve()
        throws ObjectStreamException
    {
        if(equals(CLOCKWISE))
            return CLOCKWISE;
        if(equals(ANTICLOCKWISE))
            return ANTICLOCKWISE;
        else
            return null;
    }

    private static final long serialVersionUID = 0xbf4a5a39ba69dc84L;
    public static final Rotation CLOCKWISE = new Rotation("Rotation.CLOCKWISE", -1D);
    public static final Rotation ANTICLOCKWISE = new Rotation("Rotation.ANTICLOCKWISE", 1.0D);
    private String name;
    private double factor;

}
