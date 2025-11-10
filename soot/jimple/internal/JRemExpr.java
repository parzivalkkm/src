// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JRemExpr.java

package soot.jimple.internal;

import soot.*;
import soot.baf.Baf;
import soot.jimple.*;
import soot.util.Switch;

// Referenced classes of package soot.jimple.internal:
//            AbstractJimpleFloatBinopExpr

public class JRemExpr extends AbstractJimpleFloatBinopExpr
    implements RemExpr
{

    public JRemExpr(Value op1, Value op2)
    {
        super(op1, op2);
    }

    public JRemExpr(ValueBox op1, ValueBox op2)
    {
        super(op1, op2);
    }

    public String getSymbol()
    {
        return " % ";
    }

    public void apply(Switch sw)
    {
        ((ExprSwitch)sw).caseRemExpr(this);
    }

    protected Unit makeBafInst(Type opType)
    {
        return Baf.v().newRemInst(getOp1().getType());
    }

    public Object clone()
    {
        return new JRemExpr(Jimple.cloneIfNecessary(getOp1()), Jimple.cloneIfNecessary(getOp2()));
    }
}
