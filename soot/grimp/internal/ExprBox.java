// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ExprBox.java

package soot.grimp.internal;

import soot.*;
import soot.jimple.*;

public class ExprBox extends AbstractValueBox
{

    public ExprBox(Value value)
    {
        setValue(value);
    }

    public boolean canContainValue(Value value)
    {
        return (value instanceof Local) || (value instanceof Constant) || (value instanceof Expr) || (value instanceof ConcreteRef);
    }
}
