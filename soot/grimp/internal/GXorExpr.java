// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GXorExpr.java

package soot.grimp.internal;

import soot.Value;
import soot.grimp.Grimp;
import soot.jimple.ExprSwitch;
import soot.jimple.XorExpr;
import soot.util.Switch;

// Referenced classes of package soot.grimp.internal:
//            AbstractGrimpIntLongBinopExpr

public class GXorExpr extends AbstractGrimpIntLongBinopExpr
    implements XorExpr
{

    public GXorExpr(Value op1, Value op2)
    {
        super(op1, op2);
    }

    public final String getSymbol()
    {
        return " ^ ";
    }

    public final int getPrecedence()
    {
        return 450;
    }

    public void apply(Switch sw)
    {
        ((ExprSwitch)sw).caseXorExpr(this);
    }

    public Object clone()
    {
        return new GXorExpr(Grimp.cloneIfNecessary(getOp1()), Grimp.cloneIfNecessary(getOp2()));
    }
}
