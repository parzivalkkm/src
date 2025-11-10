// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UnitValueBoxPair.java

package soot.toolkits.scalar;

import soot.Unit;
import soot.ValueBox;

public class UnitValueBoxPair
{

    public UnitValueBoxPair(Unit unit, ValueBox valueBox)
    {
        this.unit = unit;
        this.valueBox = valueBox;
    }

    public boolean equals(Object other)
    {
        if(other instanceof UnitValueBoxPair)
        {
            UnitValueBoxPair otherPair = (UnitValueBoxPair)other;
            if(unit.equals(otherPair.unit) && valueBox.equals(otherPair.valueBox))
                return true;
        }
        return false;
    }

    public int hashCode()
    {
        return unit.hashCode() + valueBox.hashCode();
    }

    public String toString()
    {
        return (new StringBuilder()).append(valueBox).append(" in ").append(unit).toString();
    }

    public Unit getUnit()
    {
        return unit;
    }

    public ValueBox getValueBox()
    {
        return valueBox;
    }

    public Unit unit;
    public ValueBox valueBox;
}
