// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JNeExpr.java

package soot.jimple.internal;

import soot.*;
import soot.jimple.*;
import soot.util.Switch;

// Referenced classes of package soot.jimple.internal:
//            AbstractJimpleIntBinopExpr

public class JNeExpr extends AbstractJimpleIntBinopExpr
    implements NeExpr
{

    public JNeExpr(Value op1, Value op2)
    {
        super(op1, op2);
    }

    public final String getSymbol()
    {
        return " != ";
    }

    public void apply(Switch sw)
    {
        ((ExprSwitch)sw).caseNeExpr(this);
    }

    protected Unit makeBafInst(Type opType)
    {
        throw new RuntimeException((new StringBuilder()).append("unsupported conversion: ").append(this).toString());
    }

    public Object clone()
    {
        return new JNeExpr(Jimple.cloneIfNecessary(getOp1()), Jimple.cloneIfNecessary(getOp2()));
    }
}
