// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LocalUnitPair.java

package soot.toolkits.scalar;

import soot.Local;
import soot.Unit;

public class LocalUnitPair
{

    public LocalUnitPair(Local local, Unit unit)
    {
        this.local = local;
        this.unit = unit;
    }

    public boolean equals(Object other)
    {
        if(other instanceof LocalUnitPair)
        {
            LocalUnitPair temp = (LocalUnitPair)other;
            return temp.local == local && temp.unit == unit;
        } else
        {
            return false;
        }
    }

    public int hashCode()
    {
        return local.hashCode() * 101 + unit.hashCode() + 17;
    }

    public Local getLocal()
    {
        return local;
    }

    public Unit getUnit()
    {
        return unit;
    }

    Local local;
    Unit unit;
}
