// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DLengthExpr.java

package soot.dava.internal.javaRep;

import soot.*;
import soot.grimp.*;
import soot.jimple.internal.AbstractLengthExpr;

public class DLengthExpr extends AbstractLengthExpr
    implements Precedence
{

    public DLengthExpr(Value op)
    {
        super(Grimp.v().newObjExprBox(op));
    }

    public int getPrecedence()
    {
        return 950;
    }

    public Object clone()
    {
        return new DLengthExpr(Grimp.cloneIfNecessary(getOp()));
    }

    public void toString(UnitPrinter up)
    {
        if(PrecedenceTest.needsBrackets(getOpBox(), this))
            up.literal("(");
        getOpBox().toString(up);
        if(PrecedenceTest.needsBrackets(getOpBox(), this))
            up.literal(")");
        up.literal(".");
        up.literal("length");
    }

    public String toString()
    {
        StringBuffer b = new StringBuffer();
        if(PrecedenceTest.needsBrackets(getOpBox(), this))
            b.append("(");
        b.append(getOpBox().getValue().toString());
        if(PrecedenceTest.needsBrackets(getOpBox(), this))
            b.append(")");
        b.append(".length");
        return b.toString();
    }
}
