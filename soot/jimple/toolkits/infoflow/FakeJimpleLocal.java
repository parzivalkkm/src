// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FakeJimpleLocal.java

package soot.jimple.toolkits.infoflow;

import soot.Local;
import soot.Type;
import soot.jimple.internal.JimpleLocal;

public class FakeJimpleLocal extends JimpleLocal
{

    public FakeJimpleLocal(String name, Type t, Local realLocal)
    {
        this(name, t, realLocal, null);
    }

    public FakeJimpleLocal(String name, Type t, Local realLocal, Object info)
    {
        super(name, t);
        this.realLocal = realLocal;
        this.info = info;
    }

    public boolean equivTo(Object o)
    {
        if(o == null)
            return false;
        if(o instanceof JimpleLocal)
        {
            if(getName() != null && getType() != null)
                return getName().equals(((Local)o).getName()) && getType().equals(((Local)o).getType());
            if(getName() != null)
                return getName().equals(((Local)o).getName()) && ((Local)o).getType() == null;
            if(getType() != null)
                return ((Local)o).getName() == null && getType().equals(((Local)o).getType());
            else
                return ((Local)o).getName() == null && ((Local)o).getType() == null;
        } else
        {
            return false;
        }
    }

    public boolean equals(Object o)
    {
        return equivTo(o);
    }

    public Object clone()
    {
        return new FakeJimpleLocal(getName(), getType(), realLocal, info);
    }

    public Local getRealLocal()
    {
        return realLocal;
    }

    public Object getInfo()
    {
        return info;
    }

    public void setInfo(Object o)
    {
        info = o;
    }

    Local realLocal;
    Object info;
}
