// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GIfStmt.java

package soot.grimp.internal;

import soot.Unit;
import soot.Value;
import soot.grimp.Grimp;
import soot.jimple.internal.JIfStmt;

public class GIfStmt extends JIfStmt
{

    public GIfStmt(Value condition, Unit target)
    {
        super(Grimp.v().newConditionExprBox(condition), Grimp.v().newStmtBox(target));
    }

    public Object clone()
    {
        return new GIfStmt(Grimp.cloneIfNecessary(getCondition()), getTarget());
    }
}
