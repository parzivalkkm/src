// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PlaceholderStmt.java

package soot.jimple;

import soot.Unit;
import soot.UnitPrinter;
import soot.jimple.internal.AbstractStmt;

public class PlaceholderStmt extends AbstractStmt
{

    public String toString()
    {
        return (new StringBuilder()).append("<placeholder: ").append(source.toString()).append(">").toString();
    }

    public void toString(UnitPrinter up)
    {
        up.literal("<placeholder: ");
        source.toString(up);
        up.literal(">");
    }

    PlaceholderStmt(Unit source)
    {
        this.source = source;
    }

    public Unit getSource()
    {
        return source;
    }

    public boolean fallsThrough()
    {
        throw new RuntimeException();
    }

    public boolean branches()
    {
        throw new RuntimeException();
    }

    public Object clone()
    {
        throw new RuntimeException();
    }

    private Unit source;
}
