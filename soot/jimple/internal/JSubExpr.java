// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JSubExpr.java

package soot.jimple.internal;

import soot.*;
import soot.baf.Baf;
import soot.jimple.*;
import soot.util.Switch;

// Referenced classes of package soot.jimple.internal:
//            AbstractJimpleFloatBinopExpr

public class JSubExpr extends AbstractJimpleFloatBinopExpr
    implements SubExpr
{

    public JSubExpr(Value op1, Value op2)
    {
        super(op1, op2);
    }

    public final String getSymbol()
    {
        return " - ";
    }

    public void apply(Switch sw)
    {
        ((ExprSwitch)sw).caseSubExpr(this);
    }

    protected Unit makeBafInst(Type opType)
    {
        return Baf.v().newSubInst(getOp1().getType());
    }

    public Object clone()
    {
        return new JSubExpr(Jimple.cloneIfNecessary(getOp1()), Jimple.cloneIfNecessary(getOp2()));
    }
}
