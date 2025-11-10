// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GNewArrayExpr.java

package soot.grimp.internal;

import soot.Type;
import soot.Value;
import soot.grimp.Grimp;
import soot.grimp.Precedence;
import soot.jimple.internal.AbstractNewArrayExpr;

public class GNewArrayExpr extends AbstractNewArrayExpr
    implements Precedence
{

    public GNewArrayExpr(Type type, Value size)
    {
        super(type, Grimp.v().newExprBox(size));
    }

    public int getPrecedence()
    {
        return 850;
    }

    public Object clone()
    {
        return new GNewArrayExpr(getBaseType(), Grimp.cloneIfNecessary(getSize()));
    }
}
