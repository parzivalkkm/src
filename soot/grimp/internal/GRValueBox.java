// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GRValueBox.java

package soot.grimp.internal;

import soot.*;
import soot.jimple.*;

public class GRValueBox extends AbstractValueBox
{

    public GRValueBox(Value value)
    {
        setValue(value);
    }

    public boolean canContainValue(Value value)
    {
        return (value instanceof Local) || (value instanceof Constant) || (value instanceof ConcreteRef) || (value instanceof Expr);
    }

    public Object clone()
    {
        throw new RuntimeException();
    }
}
