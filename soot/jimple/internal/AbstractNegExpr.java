// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractNegExpr.java

package soot.jimple.internal;

import soot.*;
import soot.jimple.*;
import soot.util.Switch;

// Referenced classes of package soot.jimple.internal:
//            AbstractUnopExpr

public abstract class AbstractNegExpr extends AbstractUnopExpr
    implements NegExpr
{

    protected AbstractNegExpr(ValueBox opBox)
    {
        super(opBox);
    }

    public boolean equivTo(Object o)
    {
        if(o instanceof AbstractNegExpr)
            return opBox.getValue().equivTo(((AbstractNegExpr)o).opBox.getValue());
        else
            return false;
    }

    public int equivHashCode()
    {
        return opBox.getValue().equivHashCode();
    }

    public String toString()
    {
        return (new StringBuilder()).append("neg ").append(opBox.getValue().toString()).toString();
    }

    public void toString(UnitPrinter up)
    {
        up.literal("neg ");
        opBox.toString(up);
    }

    public Type getType()
    {
        Type type = opBox.getValue().getType();
        IntType tyInt = IntType.v();
        ByteType tyByte = ByteType.v();
        ShortType tyShort = ShortType.v();
        CharType tyChar = CharType.v();
        BooleanType tyBool = BooleanType.v();
        if(tyInt.equals(type) || tyByte.equals(type) || tyShort.equals(type) || tyChar.equals(type) || tyBool.equals(type))
            return tyInt;
        LongType tyLong = LongType.v();
        if(tyLong.equals(type))
            return tyLong;
        DoubleType tyDouble = DoubleType.v();
        if(tyDouble.equals(type))
            return tyDouble;
        FloatType tyFloat = FloatType.v();
        if(tyFloat.equals(type))
            return tyFloat;
        else
            return UnknownType.v();
    }

    public void apply(Switch sw)
    {
        ((ExprSwitch)sw).caseNegExpr(this);
    }
}
