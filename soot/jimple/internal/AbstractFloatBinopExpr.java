// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractFloatBinopExpr.java

package soot.jimple.internal;

import soot.Type;
import soot.ValueBox;

// Referenced classes of package soot.jimple.internal:
//            AbstractBinopExpr

public abstract class AbstractFloatBinopExpr extends AbstractBinopExpr
{

    protected AbstractFloatBinopExpr(ValueBox op1Box, ValueBox op2Box)
    {
        super(op1Box, op2Box);
    }

    public Type getType()
    {
        return getType(AbstractBinopExpr.BinopExprEnum.ABSTRACT_FLOAT_BINOP_EXPR);
    }
}
