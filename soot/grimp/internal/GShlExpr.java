// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GShlExpr.java

package soot.grimp.internal;

import soot.*;
import soot.grimp.Grimp;
import soot.jimple.ExprSwitch;
import soot.jimple.ShlExpr;
import soot.util.Switch;

// Referenced classes of package soot.grimp.internal:
//            AbstractGrimpIntLongBinopExpr

public class GShlExpr extends AbstractGrimpIntLongBinopExpr
    implements ShlExpr
{

    public GShlExpr(Value op1, Value op2)
    {
        super(op1, op2);
    }

    public String getSymbol()
    {
        return " << ";
    }

    public int getPrecedence()
    {
        return 650;
    }

    public void apply(Switch sw)
    {
        ((ExprSwitch)sw).caseShlExpr(this);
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
                return tyLong;
        }
        return UnknownType.v();
    }

    public Object clone()
    {
        return new GShlExpr(Grimp.cloneIfNecessary(getOp1()), Grimp.cloneIfNecessary(getOp2()));
    }
}
