// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ObjExprBox.java

package soot.grimp.internal;

import soot.Local;
import soot.Value;
import soot.jimple.*;

// Referenced classes of package soot.grimp.internal:
//            ExprBox

public class ObjExprBox extends ExprBox
{

    public ObjExprBox(Value value)
    {
        super(value);
    }

    public boolean canContainValue(Value value)
    {
        return (value instanceof ConcreteRef) || (value instanceof InvokeExpr) || (value instanceof NewArrayExpr) || (value instanceof NewMultiArrayExpr) || (value instanceof Local) || (value instanceof NullConstant) || (value instanceof StringConstant) || (value instanceof ClassConstant) || (value instanceof CastExpr) && canContainValue(((CastExpr)value).getOp());
    }
}
