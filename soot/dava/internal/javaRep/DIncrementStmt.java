// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DIncrementStmt.java

package soot.dava.internal.javaRep;

import soot.*;
import soot.grimp.Grimp;
import soot.grimp.internal.GAssignStmt;

public class DIncrementStmt extends GAssignStmt
{

    public DIncrementStmt(Value variable, Value rvalue)
    {
        super(variable, rvalue);
    }

    public Object clone()
    {
        return new DIncrementStmt(Grimp.cloneIfNecessary(getLeftOp()), Grimp.cloneIfNecessary(getRightOp()));
    }

    public String toString()
    {
        return (new StringBuilder()).append(getLeftOpBox().getValue().toString()).append("++").toString();
    }

    public void toString(UnitPrinter up)
    {
        getLeftOpBox().toString(up);
        up.literal("++");
    }
}
