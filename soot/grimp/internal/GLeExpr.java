// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GLeExpr.java

package soot.grimp.internal;

import soot.Value;
import soot.grimp.Grimp;
import soot.jimple.ExprSwitch;
import soot.jimple.LeExpr;
import soot.util.Switch;

// Referenced classes of package soot.grimp.internal:
//            AbstractGrimpIntBinopExpr

public class GLeExpr extends AbstractGrimpIntBinopExpr
    implements LeExpr
{

    public GLeExpr(Value op1, Value op2)
    {
        super(op1, op2);
    }

    public final String getSymbol()
    {
        return " <= ";
    }

    public final int getPrecedence()
    {
        return 600;
    }

    public void apply(Switch sw)
    {
        ((ExprSwitch)sw).caseLeExpr(this);
    }

    public Object clone()
    {
        return new GLeExpr(Grimp.cloneIfNecessary(getOp1()), Grimp.cloneIfNecessary(getOp2()));
    }
}
