// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BafLocal.java

package soot.baf.internal;

import java.util.Collections;
import java.util.List;
import soot.*;
import soot.util.Switch;

public class BafLocal
    implements Local
{

    public BafLocal(String name, Type t)
    {
        number = 0;
        this.name = name;
        type = t;
    }

    public Object clone()
    {
        BafLocal baf = new BafLocal(name, type);
        baf.originalLocal = originalLocal;
        return baf;
    }

    public boolean equivTo(Object o)
    {
        return equals(o);
    }

    public int equivHashCode()
    {
        return name.hashCode() * 101 + type.hashCode() * 17;
    }

    public Local getOriginalLocal()
    {
        return originalLocal;
    }

    public void setOriginalLocal(Local l)
    {
        originalLocal = l;
    }

    public String getName()
    {
        return name;
    }

    public void setName(String name)
    {
        this.name = name;
    }

    public Type getType()
    {
        return type;
    }

    public void setType(Type t)
    {
        type = t;
    }

    public String toString()
    {
        return getName();
    }

    public void toString(UnitPrinter up)
    {
        up.local(this);
    }

    public List getUseBoxes()
    {
        return Collections.emptyList();
    }

    public void apply(Switch s)
    {
        throw new RuntimeException("invalid case switch");
    }

    public final int getNumber()
    {
        return number;
    }

    public final void setNumber(int number)
    {
        this.number = number;
    }

    public boolean isStackLocal()
    {
        return true;
    }

    String name;
    Type type;
    int fixedHashCode;
    boolean isHashCodeChosen;
    private Local originalLocal;
    private int number;
}
