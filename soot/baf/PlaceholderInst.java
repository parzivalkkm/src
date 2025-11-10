// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PlaceholderInst.java

package soot.baf;

import soot.Unit;
import soot.baf.internal.AbstractInst;

public class PlaceholderInst extends AbstractInst
{

    PlaceholderInst(Unit source)
    {
        this.source = source;
    }

    public Object clone()
    {
        return new PlaceholderInst(getSource());
    }

    public Unit getSource()
    {
        return source;
    }

    public final String getName()
    {
        return "<placeholder>";
    }

    public String toString()
    {
        return (new StringBuilder()).append("<placeholder: ").append(source.toString()).append(">").toString();
    }

    private final Unit source;
}
