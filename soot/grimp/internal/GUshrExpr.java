// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GUshrExpr.java

package soot.grimp.internal;

import soot.*;
import soot.grimp.Grimp;
import soot.jimple.ExprSwitch;
import soot.jimple.UshrExpr;
import soot.util.Switch;

// Referenced classes of package soot.grimp.internal:
//            AbstractGrimpIntLongBinopExpr

public class GUshrExpr extends AbstractGrimpIntLongBinopExpr
    implements UshrExpr
{

    public GUshrExpr(Value op1, Value op2)
    {
        super(op1, op2);
    }

    public String getSymbol()
    {
        return " >>> ";
    }

    public int getPrecedence()
    {
        return 650;
    }

    public void apply(Switch sw)
    {
        ((ExprSwitch)sw).caseUshrExpr(this);
    }

    public Type getType()
    {
        if(isIntLikeType(op2Box.getValue().getType()))
        {
            Type t1 = op1Box.getValue().getType();
            if(isIntLikeType(t1))
                return IntType.v();
            LongType tyLong = LongType.v();
            if(tyLong.equals(t1))
                return LongType.v();
        }
        return UnknownType.v();
    }

    public Object clone()
    {
        return new GUshrExpr(Grimp.cloneIfNecessary(getOp1()), Grimp.cloneIfNecessary(getOp2()));
    }
}
