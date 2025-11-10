// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GCmpExpr.java

package soot.grimp.internal;

import soot.Value;
import soot.grimp.Grimp;
import soot.jimple.CmpExpr;
import soot.jimple.ExprSwitch;
import soot.util.Switch;

// Referenced classes of package soot.grimp.internal:
//            AbstractGrimpIntBinopExpr

public class GCmpExpr extends AbstractGrimpIntBinopExpr
    implements CmpExpr
{

    public GCmpExpr(Value op1, Value op2)
    {
        super(op1, op2);
    }

    public final String getSymbol()
    {
        return " cmp ";
    }

    public final int getPrecedence()
    {
        return 550;
    }

    public void apply(Switch sw)
    {
        ((ExprSwitch)sw).caseCmpExpr(this);
    }

    public Object clone()
    {
        return new GCmpExpr(Grimp.cloneIfNecessary(getOp1()), Grimp.cloneIfNecessary(getOp2()));
    }
}
