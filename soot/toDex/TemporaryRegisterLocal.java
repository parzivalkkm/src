// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TemporaryRegisterLocal.java

package soot.toDex;

import java.util.Collections;
import java.util.List;
import soot.*;
import soot.jimple.JimpleValueSwitch;
import soot.util.Switch;

public class TemporaryRegisterLocal
    implements Local
{

    public TemporaryRegisterLocal(Type regType)
    {
        setType(regType);
    }

    public Local clone()
    {
        throw new RuntimeException("Not implemented");
    }

    public final List getUseBoxes()
    {
        return Collections.emptyList();
    }

    public Type getType()
    {
        return type;
    }

    public void toString(UnitPrinter up)
    {
        throw new RuntimeException("Not implemented.");
    }

    public void apply(Switch sw)
    {
        ((JimpleValueSwitch)sw).caseLocal(this);
    }

    public boolean equivTo(Object o)
    {
        return equals(o);
    }

    public int equivHashCode()
    {
        int prime = 31;
        int result = 1;
        result = 31 * result + (type != null ? type.hashCode() : 0);
        return result;
    }

    public void setNumber(int number)
    {
        throw new RuntimeException("Not implemented.");
    }

    public int getNumber()
    {
        throw new RuntimeException("Not implemented.");
    }

    public String getName()
    {
        throw new RuntimeException("Not implemented.");
    }

    public void setName(String name)
    {
        throw new RuntimeException("Not implemented.");
    }

    public void setType(Type t)
    {
        type = t;
    }

    public boolean isStackLocal()
    {
        throw new RuntimeException("Not implemented.");
    }

    public volatile Object clone()
        throws CloneNotSupportedException
    {
        return clone();
    }

    private static final long serialVersionUID = 1L;
    private Type type;
}
