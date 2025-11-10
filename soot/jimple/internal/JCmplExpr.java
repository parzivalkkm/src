// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JCmplExpr.java

package soot.jimple.internal;

import soot.*;
import soot.baf.Baf;
import soot.jimple.*;
import soot.util.Switch;

// Referenced classes of package soot.jimple.internal:
//            AbstractJimpleIntBinopExpr

public class JCmplExpr extends AbstractJimpleIntBinopExpr
    implements CmplExpr
{

    public JCmplExpr(Value op1, Value op2)
    {
        super(op1, op2);
    }

    public final String getSymbol()
    {
        return " cmpl ";
    }

    public void apply(Switch sw)
    {
        ((ExprSwitch)sw).caseCmplExpr(this);
    }

    protected Unit makeBafInst(Type opType)
    {
        return Baf.v().newCmplInst(getOp1().getType());
    }

    public Object clone()
    {
        return new JCmplExpr(Jimple.cloneIfNecessary(getOp1()), Jimple.cloneIfNecessary(getOp2()));
    }
}
