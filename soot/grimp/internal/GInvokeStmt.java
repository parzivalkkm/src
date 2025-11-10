// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GInvokeStmt.java

package soot.grimp.internal;

import soot.Value;
import soot.grimp.Grimp;
import soot.jimple.internal.JInvokeStmt;

public class GInvokeStmt extends JInvokeStmt
{

    public GInvokeStmt(Value c)
    {
        super(Grimp.v().newInvokeExprBox(c));
    }

    public Object clone()
    {
        return new GInvokeStmt(Grimp.cloneIfNecessary(getInvokeExpr()));
    }
}
