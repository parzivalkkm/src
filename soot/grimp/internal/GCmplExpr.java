// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GCmplExpr.java

package soot.grimp.internal;

import soot.Value;
import soot.grimp.Grimp;
import soot.jimple.CmplExpr;
import soot.jimple.ExprSwitch;
import soot.util.Switch;

// Referenced classes of package soot.grimp.internal:
//            AbstractGrimpIntBinopExpr

public class GCmplExpr extends AbstractGrimpIntBinopExpr
    implements CmplExpr
{

    public GCmplExpr(Value op1, Value op2)
    {
        super(op1, op2);
    }

    public final String getSymbol()
    {
        return " cmpl ";
    }

    public final int getPrecedence()
    {
        return 600;
    }

    public void apply(Switch sw)
    {
        ((ExprSwitch)sw).caseCmplExpr(this);
    }

    public Object clone()
    {
        return new GCmplExpr(Grimp.cloneIfNecessary(getOp1()), Grimp.cloneIfNecessary(getOp2()));
    }
}
