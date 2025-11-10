// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JDivExpr.java

package soot.jimple.internal;

import soot.*;
import soot.baf.Baf;
import soot.jimple.*;
import soot.util.Switch;

// Referenced classes of package soot.jimple.internal:
//            AbstractJimpleFloatBinopExpr

public class JDivExpr extends AbstractJimpleFloatBinopExpr
    implements DivExpr
{

    public JDivExpr(Value op1, Value op2)
    {
        super(op1, op2);
    }

    public JDivExpr(ValueBox op1, ValueBox op2)
    {
        super(op1, op2);
    }

    public final String getSymbol()
    {
        return " / ";
    }

    public void apply(Switch sw)
    {
        ((ExprSwitch)sw).caseDivExpr(this);
    }

    protected Unit makeBafInst(Type opType)
    {
        return Baf.v().newDivInst(getOp1().getType());
    }

    public Object clone()
    {
        return new JDivExpr(Jimple.cloneIfNecessary(getOp1()), Jimple.cloneIfNecessary(getOp2()));
    }
}
