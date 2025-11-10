// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GLengthExpr.java

package soot.grimp.internal;

import soot.Value;
import soot.grimp.Grimp;
import soot.jimple.internal.AbstractLengthExpr;

public class GLengthExpr extends AbstractLengthExpr
{

    public GLengthExpr(Value op)
    {
        super(Grimp.v().newObjExprBox(op));
    }

    public Object clone()
    {
        return new GLengthExpr(Grimp.cloneIfNecessary(getOp()));
    }
}
