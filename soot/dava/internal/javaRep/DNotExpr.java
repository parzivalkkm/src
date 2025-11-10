// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DNotExpr.java

package soot.dava.internal.javaRep;

import soot.*;
import soot.grimp.Grimp;
import soot.jimple.internal.AbstractUnopExpr;
import soot.util.Switch;

public class DNotExpr extends AbstractUnopExpr
{

    public DNotExpr(Value op)
    {
        super(Grimp.v().newExprBox(op));
    }

    public Object clone()
    {
        return new DNotExpr(Grimp.cloneIfNecessary(getOpBox().getValue()));
    }

    public void toString(UnitPrinter up)
    {
        up.literal(" ! (");
        getOpBox().toString(up);
        up.literal(")");
    }

    public String toString()
    {
        return (new StringBuilder()).append(" ! (").append(getOpBox().getValue().toString()).append(")").toString();
    }

    public Type getType()
    {
        Value op = getOpBox().getValue();
        if(op.getType().equals(IntType.v()) || op.getType().equals(ByteType.v()) || op.getType().equals(ShortType.v()) || op.getType().equals(BooleanType.v()) || op.getType().equals(CharType.v()))
            return IntType.v();
        if(op.getType().equals(LongType.v()))
            return LongType.v();
        if(op.getType().equals(DoubleType.v()))
            return DoubleType.v();
        if(op.getType().equals(FloatType.v()))
            return FloatType.v();
        else
            return UnknownType.v();
    }

    public void apply(Switch switch1)
    {
    }

    public boolean equivTo(Object o)
    {
        if(o instanceof DNotExpr)
            return getOpBox().getValue().equivTo(((DNotExpr)o).getOpBox().getValue());
        else
            return false;
    }

    public int equivHashCode()
    {
        return getOpBox().getValue().equivHashCode();
    }
}
