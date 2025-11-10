// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractUnopExpr.java

package soot.jimple.internal;

import java.util.ArrayList;
import java.util.List;
import soot.Value;
import soot.ValueBox;
import soot.jimple.UnopExpr;

public abstract class AbstractUnopExpr
    implements UnopExpr
{

    protected AbstractUnopExpr(ValueBox opBox)
    {
        this.opBox = opBox;
    }

    public abstract Object clone();

    public Value getOp()
    {
        return opBox.getValue();
    }

    public void setOp(Value op)
    {
        opBox.setValue(op);
    }

    public ValueBox getOpBox()
    {
        return opBox;
    }

    public final List getUseBoxes()
    {
        List list = new ArrayList(opBox.getValue().getUseBoxes());
        list.add(opBox);
        return list;
    }

    protected final ValueBox opBox;
}
