// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractInstanceOfExpr.java

package soot.jimple.internal;

import java.util.ArrayList;
import java.util.List;
import soot.*;
import soot.jimple.*;
import soot.util.Switch;

public abstract class AbstractInstanceOfExpr
    implements InstanceOfExpr
{

    protected AbstractInstanceOfExpr(ValueBox opBox, Type checkType)
    {
        this.opBox = opBox;
        this.checkType = checkType;
    }

    public abstract Object clone();

    public boolean equivTo(Object o)
    {
        if(o instanceof AbstractInstanceOfExpr)
        {
            AbstractInstanceOfExpr aie = (AbstractInstanceOfExpr)o;
            return opBox.getValue().equivTo(aie.opBox.getValue()) && checkType.equals(aie.checkType);
        } else
        {
            return false;
        }
    }

    public int equivHashCode()
    {
        return opBox.getValue().equivHashCode() * 101 + checkType.hashCode() * 17;
    }

    public String toString()
    {
        return (new StringBuilder()).append(opBox.getValue().toString()).append(" ").append("instanceof").append(" ").append(checkType.toString()).toString();
    }

    public void toString(UnitPrinter up)
    {
        opBox.toString(up);
        up.literal(" instanceof ");
        up.type(checkType);
    }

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

    public Type getType()
    {
        return BooleanType.v();
    }

    public Type getCheckType()
    {
        return checkType;
    }

    public void setCheckType(Type checkType)
    {
        this.checkType = checkType;
    }

    public void apply(Switch sw)
    {
        ((ExprSwitch)sw).caseInstanceOfExpr(this);
    }

    protected final ValueBox opBox;
    protected Type checkType;
}
