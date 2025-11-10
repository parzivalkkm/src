// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GInstanceOfExpr.java

package soot.grimp.internal;

import soot.Type;
import soot.Value;
import soot.grimp.Grimp;
import soot.jimple.internal.AbstractInstanceOfExpr;

public class GInstanceOfExpr extends AbstractInstanceOfExpr
{

    public GInstanceOfExpr(Value op, Type checkType)
    {
        super(Grimp.v().newObjExprBox(op), checkType);
    }

    public Object clone()
    {
        return new GInstanceOfExpr(Grimp.cloneIfNecessary(getOp()), getCheckType());
    }
}
