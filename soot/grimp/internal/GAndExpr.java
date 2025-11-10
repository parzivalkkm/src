// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GAndExpr.java

package soot.grimp.internal;

import soot.Value;
import soot.grimp.Grimp;
import soot.jimple.AndExpr;
import soot.jimple.ExprSwitch;
import soot.util.Switch;

// Referenced classes of package soot.grimp.internal:
//            AbstractGrimpIntLongBinopExpr

public class GAndExpr extends AbstractGrimpIntLongBinopExpr
    implements AndExpr
{

    public GAndExpr(Value op1, Value op2)
    {
        super(op1, op2);
    }

    public final String getSymbol()
    {
        return " & ";
    }

    public final int getPrecedence()
    {
        return 500;
    }

    public void apply(Switch sw)
    {
        ((ExprSwitch)sw).caseAndExpr(this);
    }

    public Object clone()
    {
        return new GAndExpr(Grimp.cloneIfNecessary(getOp1()), Grimp.cloneIfNecessary(getOp2()));
    }
}
