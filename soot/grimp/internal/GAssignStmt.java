// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GAssignStmt.java

package soot.grimp.internal;

import soot.Value;
import soot.grimp.Grimp;
import soot.jimple.internal.JAssignStmt;

public class GAssignStmt extends JAssignStmt
{

    public GAssignStmt(Value variable, Value rvalue)
    {
        super(Grimp.v().newVariableBox(variable), Grimp.v().newRValueBox(rvalue));
    }

    public Object clone()
    {
        return new GAssignStmt(Grimp.cloneIfNecessary(getLeftOp()), Grimp.cloneIfNecessary(getRightOp()));
    }
}
