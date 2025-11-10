// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GReturnStmt.java

package soot.grimp.internal;

import soot.Value;
import soot.grimp.Grimp;
import soot.jimple.internal.JReturnStmt;

public class GReturnStmt extends JReturnStmt
{

    public GReturnStmt(Value returnValue)
    {
        super(Grimp.v().newExprBox(returnValue));
    }

    public Object clone()
    {
        return new GReturnStmt(Grimp.cloneIfNecessary(getOp()));
    }
}
