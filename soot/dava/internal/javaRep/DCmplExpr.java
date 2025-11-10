// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DCmplExpr.java

package soot.dava.internal.javaRep;

import soot.*;
import soot.grimp.Grimp;
import soot.grimp.internal.AbstractGrimpIntBinopExpr;
import soot.jimple.CmplExpr;
import soot.jimple.ExprSwitch;
import soot.util.Switch;

public class DCmplExpr extends AbstractGrimpIntBinopExpr
    implements CmplExpr
{

    public DCmplExpr(Value op1, Value op2)
    {
        super(op1, op2);
    }

    public final String getSymbol()
    {
        return " - ";
    }

    public final int getPrecedence()
    {
        return 700;
    }

    public void apply(Switch sw)
    {
        ((ExprSwitch)sw).caseCmplExpr(this);
    }

    public Object clone()
    {
        return new DCmplExpr(Grimp.cloneIfNecessary(getOp1()), Grimp.cloneIfNecessary(getOp2()));
    }

    public Type getType()
    {
        if(getOp1().getType().equals(getOp2().getType()))
            return getOp1().getType();
        else
            return IntType.v();
    }
}
