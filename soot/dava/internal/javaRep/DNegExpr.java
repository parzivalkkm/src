// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DNegExpr.java

package soot.dava.internal.javaRep;

import soot.*;
import soot.grimp.Grimp;
import soot.jimple.internal.AbstractNegExpr;

public class DNegExpr extends AbstractNegExpr
{

    public DNegExpr(Value op)
    {
        super(Grimp.v().newExprBox(op));
    }

    public Object clone()
    {
        return new DNegExpr(Grimp.cloneIfNecessary(getOp()));
    }

    public void toString(UnitPrinter up)
    {
        up.literal("(");
        up.literal("-");
        up.literal(" ");
        up.literal("(");
        getOpBox().toString(up);
        up.literal(")");
        up.literal(")");
    }

    public String toString()
    {
        return (new StringBuilder()).append("(- (").append(getOpBox().getValue().toString()).append("))").toString();
    }
}
