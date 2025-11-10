// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractLengthExpr.java

package soot.jimple.internal;

import soot.*;
import soot.jimple.*;
import soot.util.Switch;

// Referenced classes of package soot.jimple.internal:
//            AbstractUnopExpr

public abstract class AbstractLengthExpr extends AbstractUnopExpr
    implements LengthExpr
{

    protected AbstractLengthExpr(ValueBox opBox)
    {
        super(opBox);
    }

    public boolean equivTo(Object o)
    {
        if(o instanceof AbstractLengthExpr)
            return opBox.getValue().equivTo(((AbstractLengthExpr)o).opBox.getValue());
        else
            return false;
    }

    public int equivHashCode()
    {
        return opBox.getValue().equivHashCode();
    }

    public String toString()
    {
        return (new StringBuilder()).append("lengthof ").append(opBox.getValue().toString()).toString();
    }

    public void toString(UnitPrinter up)
    {
        up.literal("lengthof ");
        opBox.toString(up);
    }

    public Type getType()
    {
        return IntType.v();
    }

    public void apply(Switch sw)
    {
        ((ExprSwitch)sw).caseLengthExpr(this);
    }
}
