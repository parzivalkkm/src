// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EquivalentValue.java

package soot;

import java.util.List;
import soot.util.Switch;

// Referenced classes of package soot:
//            Value, Type, UnitPrinter

public class EquivalentValue
    implements Value
{

    public EquivalentValue(Value v)
    {
        e = (v instanceof EquivalentValue) ? ((EquivalentValue)v).e : v;
    }

    public boolean equals(Object o)
    {
        return e.equivTo((o instanceof EquivalentValue) ? ((Object) (((EquivalentValue)o).e)) : o);
    }

    public boolean equivToValue(Value v)
    {
        return e.equivTo(v);
    }

    public boolean equalsToValue(Value v)
    {
        return e.equals(v);
    }

    /**
     * @deprecated Method getDeepestValue is deprecated
     */

    public Value getDeepestValue()
    {
        return getValue();
    }

    public int hashCode()
    {
        return e.equivHashCode();
    }

    public String toString()
    {
        return e.toString();
    }

    public Value getValue()
    {
        return e;
    }

    public List getUseBoxes()
    {
        return e.getUseBoxes();
    }

    public Type getType()
    {
        return e.getType();
    }

    public Object clone()
    {
        return new EquivalentValue((Value)e.clone());
    }

    public boolean equivTo(Object o)
    {
        return e.equivTo(o);
    }

    public int equivHashCode()
    {
        return e.equivHashCode();
    }

    public void apply(Switch sw)
    {
        e.apply(sw);
    }

    public void toString(UnitPrinter up)
    {
        e.toString(up);
    }

    private final Value e;
}
