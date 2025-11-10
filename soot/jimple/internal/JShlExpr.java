// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JShlExpr.java

package soot.jimple.internal;

import soot.*;
import soot.baf.Baf;
import soot.jimple.*;
import soot.util.Switch;

// Referenced classes of package soot.jimple.internal:
//            AbstractJimpleIntLongBinopExpr

public class JShlExpr extends AbstractJimpleIntLongBinopExpr
    implements ShlExpr
{

    public JShlExpr(Value op1, Value op2)
    {
        super(op1, op2);
    }

    public String getSymbol()
    {
        return " << ";
    }

    public void apply(Switch sw)
    {
        ((ExprSwitch)sw).caseShlExpr(this);
    }

    protected Unit makeBafInst(Type opType)
    {
        return Baf.v().newShlInst(getOp1().getType());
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
        return new JShlExpr(Jimple.cloneIfNecessary(getOp1()), Jimple.cloneIfNecessary(getOp2()));
    }
}
