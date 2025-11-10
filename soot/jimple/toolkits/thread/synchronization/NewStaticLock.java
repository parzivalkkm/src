// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NewStaticLock.java

package soot.jimple.toolkits.thread.synchronization;

import java.util.Collections;
import java.util.List;
import soot.*;
import soot.util.Switch;

public class NewStaticLock
    implements Value
{

    public NewStaticLock(SootClass sc)
    {
        this.sc = sc;
        idnum = nextidnum++;
    }

    public SootClass getLockClass()
    {
        return sc;
    }

    public List getUseBoxes()
    {
        return Collections.emptyList();
    }

    public Object clone()
    {
        return new NewStaticLock(sc);
    }

    public boolean equivTo(Object c)
    {
        return equals(c);
    }

    public boolean equals(Object c)
    {
        if(c instanceof NewStaticLock)
            return ((NewStaticLock)c).idnum == idnum;
        else
            return false;
    }

    public int equivHashCode()
    {
        return hashCode();
    }

    public int hashCode()
    {
        return idnum;
    }

    public void toString(UnitPrinter unitprinter)
    {
    }

    public Type getType()
    {
        return NullType.v();
    }

    public void apply(Switch sw)
    {
        throw new RuntimeException("Not Implemented");
    }

    public String toString()
    {
        return (new StringBuilder()).append("<new static lock in ").append(sc.toString()).append(">").toString();
    }

    SootClass sc;
    static int nextidnum = 1;
    int idnum;

}
