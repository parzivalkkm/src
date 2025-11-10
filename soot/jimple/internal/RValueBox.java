// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RValueBox.java

package soot.jimple.internal;

import soot.*;
import soot.jimple.ConcreteRef;
import soot.jimple.Expr;

public class RValueBox extends AbstractValueBox
{

    public RValueBox(Value value)
    {
        setValue(value);
    }

    public boolean canContainValue(Value value)
    {
        return (value instanceof Immediate) || (value instanceof ConcreteRef) || (value instanceof Expr);
    }
}
