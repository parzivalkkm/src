// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JGeExpr.java

package soot.jimple.internal;

import soot.*;
import soot.jimple.*;
import soot.util.Switch;

// Referenced classes of package soot.jimple.internal:
//            AbstractJimpleIntBinopExpr

public class JGeExpr extends AbstractJimpleIntBinopExpr
    implements GeExpr
{

    public JGeExpr(Value op1, Value op2)
    {
        super(op1, op2);
    }

    public final String getSymbol()
    {
        return " >= ";
    }

    public void apply(Switch sw)
    {
        ((ExprSwitch)sw).caseGeExpr(this);
    }

    protected Unit makeBafInst(Type opType)
    {
        throw new RuntimeException((new StringBuilder()).append("unsupported conversion: ").append(this).toString());
    }

    public Object clone()
    {
        return new JGeExpr(Jimple.cloneIfNecessary(getOp1()), Jimple.cloneIfNecessary(getOp2()));
    }
}
