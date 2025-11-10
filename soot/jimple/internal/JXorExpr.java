// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JXorExpr.java

package soot.jimple.internal;

import soot.*;
import soot.baf.Baf;
import soot.jimple.*;
import soot.util.Switch;

// Referenced classes of package soot.jimple.internal:
//            AbstractJimpleIntLongBinopExpr

public class JXorExpr extends AbstractJimpleIntLongBinopExpr
    implements XorExpr
{

    public JXorExpr(Value op1, Value op2)
    {
        super(op1, op2);
    }

    public final String getSymbol()
    {
        return " ^ ";
    }

    public void apply(Switch sw)
    {
        ((ExprSwitch)sw).caseXorExpr(this);
    }

    protected Unit makeBafInst(Type opType)
    {
        return Baf.v().newXorInst(getOp1().getType());
    }

    public Object clone()
    {
        return new JXorExpr(Jimple.cloneIfNecessary(getOp1()), Jimple.cloneIfNecessary(getOp2()));
    }
}
