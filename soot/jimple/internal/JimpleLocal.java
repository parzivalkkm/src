// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JimpleLocal.java

package soot.jimple.internal;

import java.util.Collections;
import java.util.List;
import soot.*;
import soot.baf.Baf;
import soot.jimple.*;
import soot.util.Numberer;
import soot.util.Switch;

public class JimpleLocal
    implements Local, ConvertToBaf
{

    public JimpleLocal(String name, Type type)
    {
        number = 0;
        setName(name);
        setType(type);
        addToNumberer();
    }

    protected void addToNumberer()
    {
        Numberer numberer = Scene.v().getLocalNumberer();
        if(numberer != null)
            numberer.add(this);
    }

    public boolean equivTo(Object o)
    {
        return equals(o);
    }

    public int equivHashCode()
    {
        int prime = 31;
        int result = 1;
        result = 31 * result + (name != null ? name.hashCode() : 0);
        result = 31 * result + (type != null ? type.hashCode() : 0);
        return result;
    }

    public Object clone()
    {
        JimpleLocal local = new JimpleLocal(null, type);
        local.name = name;
        return local;
    }

    public String getName()
    {
        return name;
    }

    public void setName(String name)
    {
        this.name = name != null ? name.intern() : null;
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

    public final List getUseBoxes()
    {
        return Collections.emptyList();
    }

    public void apply(Switch sw)
    {
        ((JimpleValueSwitch)sw).caseLocal(this);
    }

    public void convertToBaf(JimpleToBafContext context, List out)
    {
        Unit u = Baf.v().newLoadInst(getType(), context.getBafLocalOfJimpleLocal(this));
        u.addAllTagsOf(context.getCurrentUnit());
        out.add(u);
    }

    public final int getNumber()
    {
        return number;
    }

    public void setNumber(int number)
    {
        this.number = number;
    }

    public boolean isStackLocal()
    {
        String n = getName();
        return n != null && n.charAt(0) == '$';
    }

    protected String name;
    protected Type type;
    private volatile int number;
}
