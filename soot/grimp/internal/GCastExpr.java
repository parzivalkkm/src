// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GCastExpr.java

package soot.grimp.internal;

import soot.Type;
import soot.Value;
import soot.grimp.Grimp;
import soot.grimp.Precedence;
import soot.jimple.internal.AbstractCastExpr;

public class GCastExpr extends AbstractCastExpr
    implements Precedence
{

    public GCastExpr(Value op, Type type)
    {
        super(Grimp.v().newExprBox(op), type);
    }

    public int getPrecedence()
    {
        return 850;
    }

    public String toString()
    {
        Value op = getOp();
        String opString = op.toString();
        if((op instanceof Precedence) && ((Precedence)op).getPrecedence() < getPrecedence())
            opString = (new StringBuilder()).append("(").append(opString).append(")").toString();
        return (new StringBuilder()).append("(").append(getCastType().toString()).append(") ").append(opString).toString();
    }

    public Object clone()
    {
        return new GCastExpr(Grimp.cloneIfNecessary(getOp()), getCastType());
    }
}
