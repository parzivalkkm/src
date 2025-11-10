// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractCastExpr.java

package soot.jimple.internal;

import java.util.ArrayList;
import java.util.List;
import soot.*;
import soot.baf.Baf;
import soot.grimp.PrecedenceTest;
import soot.jimple.*;
import soot.util.Switch;

public abstract class AbstractCastExpr
    implements CastExpr, ConvertToBaf
{

    AbstractCastExpr(Value op, Type type)
    {
        this(Jimple.v().newImmediateBox(op), type);
    }

    public abstract Object clone();

    protected AbstractCastExpr(ValueBox opBox, Type type)
    {
        this.opBox = opBox;
        this.type = type;
    }

    public boolean equivTo(Object o)
    {
        if(o instanceof AbstractCastExpr)
        {
            AbstractCastExpr ace = (AbstractCastExpr)o;
            return opBox.getValue().equivTo(ace.opBox.getValue()) && type.equals(ace.type);
        } else
        {
            return false;
        }
    }

    public int equivHashCode()
    {
        return opBox.getValue().equivHashCode() * 101 + type.hashCode() + 17;
    }

    public String toString()
    {
        return (new StringBuilder()).append("(").append(type.toString()).append(") ").append(opBox.getValue().toString()).toString();
    }

    public void toString(UnitPrinter up)
    {
        up.literal("(");
        up.type(type);
        up.literal(") ");
        boolean needsBrackets = PrecedenceTest.needsBrackets(opBox, this);
        if(needsBrackets)
            up.literal("(");
        opBox.toString(up);
        if(needsBrackets)
            up.literal(")");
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

    public Type getCastType()
    {
        return type;
    }

    public void setCastType(Type castType)
    {
        type = castType;
    }

    public Type getType()
    {
        return type;
    }

    public void apply(Switch sw)
    {
        ((ExprSwitch)sw).caseCastExpr(this);
    }

    public void convertToBaf(JimpleToBafContext context, List out)
    {
        ((ConvertToBaf)getOp()).convertToBaf(context, out);
        Type toType = getCastType();
        Unit u;
        if((toType instanceof ArrayType) || (toType instanceof RefType))
        {
            u = Baf.v().newInstanceCastInst(toType);
        } else
        {
            Type fromType = getOp().getType();
            if(!fromType.equals(toType))
                u = Baf.v().newPrimitiveCastInst(fromType, toType);
            else
                u = Baf.v().newNopInst();
        }
        out.add(u);
        u.addAllTagsOf(context.getCurrentUnit());
    }

    protected final ValueBox opBox;
    protected Type type;
}
