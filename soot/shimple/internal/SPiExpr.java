// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SPiExpr.java

package soot.shimple.internal;

import java.util.Collections;
import java.util.List;
import soot.*;
import soot.shimple.PiExpr;
import soot.shimple.Shimple;
import soot.toolkits.scalar.ValueUnitPair;
import soot.util.Switch;

// Referenced classes of package soot.shimple.internal:
//            SValueUnitPair

public class SPiExpr
    implements PiExpr
{

    public SPiExpr(Value v, Unit u, Object o)
    {
        argBox = new SValueUnitPair(v, u);
        targetKey = o;
    }

    public ValueUnitPair getArgBox()
    {
        return argBox;
    }

    public Value getValue()
    {
        return argBox.getValue();
    }

    public Unit getCondStmt()
    {
        return argBox.getUnit();
    }

    public Object getTargetKey()
    {
        return targetKey;
    }

    public void setValue(Value value)
    {
        argBox.setValue(value);
    }

    public void setCondStmt(Unit pred)
    {
        argBox.setUnit(pred);
    }

    public void setTargetKey(Object targetKey)
    {
        this.targetKey = targetKey;
    }

    public List getUnitBoxes()
    {
        return Collections.singletonList(argBox);
    }

    public void clearUnitBoxes()
    {
        argBox.setUnit(null);
    }

    public boolean equivTo(Object o)
    {
        if(o instanceof SPiExpr)
            return getArgBox().equivTo(((SPiExpr)o).getArgBox());
        else
            return false;
    }

    public int equivHashCode()
    {
        return getArgBox().equivHashCode() * 17;
    }

    public void apply(Switch sw)
    {
        throw new RuntimeException("Not Yet Implemented.");
    }

    public Object clone()
    {
        return new SPiExpr(getValue(), getCondStmt(), getTargetKey());
    }

    public String toString()
    {
        return (new StringBuilder()).append("Pi(").append(getValue()).append(")").toString();
    }

    public void toString(UnitPrinter up)
    {
        up.literal("Pi");
        up.literal("(");
        argBox.toString(up);
        up.literal(" [");
        up.literal(targetKey.toString());
        up.literal("])");
    }

    public Type getType()
    {
        return getValue().getType();
    }

    public List getUseBoxes()
    {
        return Collections.singletonList(argBox);
    }

    protected ValueUnitPair argBox;
    protected Object targetKey;
}
