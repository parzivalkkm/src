// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractIntLongBinopExpr.java

package soot.jimple.internal;

import soot.*;

// Referenced classes of package soot.jimple.internal:
//            AbstractBinopExpr

public abstract class AbstractIntLongBinopExpr extends AbstractBinopExpr
{

    protected AbstractIntLongBinopExpr(ValueBox op1Box, ValueBox op2Box)
    {
        super(op1Box, op2Box);
    }

    public static boolean isIntLikeType(Type t)
    {
        return IntType.v().equals(t) || ByteType.v().equals(t) || ShortType.v().equals(t) || CharType.v().equals(t) || BooleanType.v().equals(t);
    }

    public Type getType()
    {
        return getType(AbstractBinopExpr.BinopExprEnum.ABASTRACT_INT_LONG_BINOP_EXPR);
    }
}
