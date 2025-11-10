// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BaseSelector.java

package soot.jimple.infoflow.util;

import soot.Value;
import soot.jimple.*;

public class BaseSelector
{

    public BaseSelector()
    {
    }

    public static Value selectBase(Value val, boolean keepArrayRef)
    {
        if((val instanceof ArrayRef) && !keepArrayRef)
            return ((ArrayRef)val).getBase();
        if(val instanceof CastExpr)
            return ((CastExpr)val).getOp();
        if(val instanceof NewArrayExpr)
            return ((NewArrayExpr)val).getSize();
        if(val instanceof InstanceOfExpr)
            return ((InstanceOfExpr)val).getOp();
        if(val instanceof UnopExpr)
            return ((UnopExpr)val).getOp();
        else
            return val;
    }

    public static Value[] selectBaseList(Value val, boolean keepArrayRef)
    {
        if(val instanceof BinopExpr)
        {
            Value set[] = new Value[2];
            BinopExpr expr = (BinopExpr)val;
            set[0] = expr.getOp1();
            set[1] = expr.getOp2();
            return set;
        } else
        {
            return (new Value[] {
                selectBase(val, keepArrayRef)
            });
        }
    }
}
