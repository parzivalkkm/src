// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractDataSource.java

package soot.jimple.toolkits.infoflow;

import java.util.Collections;
import java.util.List;
import soot.*;
import soot.util.Switch;

public class AbstractDataSource
    implements Value
{

    public AbstractDataSource(Object sourcename)
    {
        this.sourcename = sourcename;
    }

    public List getUseBoxes()
    {
        return Collections.emptyList();
    }

    public Object clone()
    {
        return new AbstractDataSource(sourcename);
    }

    public boolean equivTo(Object c)
    {
        if(sourcename instanceof Value)
            return (c instanceof AbstractDataSource) && ((Value)sourcename).equivTo(((AbstractDataSource)c).sourcename);
        else
            return (c instanceof AbstractDataSource) && ((AbstractDataSource)c).sourcename.equals(sourcename);
    }

    public boolean equals(Object c)
    {
        return (c instanceof AbstractDataSource) && ((AbstractDataSource)c).sourcename.equals(sourcename);
    }

    public int equivHashCode()
    {
        if(sourcename instanceof Value)
            return ((Value)sourcename).equivHashCode();
        else
            return sourcename.hashCode();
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
        return (new StringBuilder()).append("sourceof<").append(sourcename.toString()).append(">").toString();
    }

    Object sourcename;
}
