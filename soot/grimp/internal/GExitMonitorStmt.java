// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GExitMonitorStmt.java

package soot.grimp.internal;

import soot.Value;
import soot.grimp.Grimp;
import soot.jimple.internal.JExitMonitorStmt;

public class GExitMonitorStmt extends JExitMonitorStmt
{

    public GExitMonitorStmt(Value op)
    {
        super(Grimp.v().newExprBox(op));
    }

    public Object clone()
    {
        return new GExitMonitorStmt(Grimp.cloneIfNecessary(getOp()));
    }
}
