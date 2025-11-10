// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractNewArrayExpr.java

package soot.jimple.internal;

import java.util.ArrayList;
import java.util.List;
import soot.*;
import soot.baf.Baf;
import soot.jimple.*;
import soot.util.Switch;

public abstract class AbstractNewArrayExpr
    implements NewArrayExpr, ConvertToBaf
{

    protected AbstractNewArrayExpr(Type type, ValueBox sizeBox)
    {
        baseType = type;
        this.sizeBox = sizeBox;
    }

    public abstract Object clone();

    public boolean equivTo(Object o)
    {
        if(o instanceof AbstractNewArrayExpr)
        {
            AbstractNewArrayExpr ae = (AbstractNewArrayExpr)o;
            return sizeBox.getValue().equivTo(ae.sizeBox.getValue()) && baseType.equals(ae.baseType);
        } else
        {
            return false;
        }
    }

    public int equivHashCode()
    {
        return sizeBox.getValue().equivHashCode() * 101 + baseType.hashCode() * 17;
    }

    public String toString()
    {
        StringBuilder buf = new StringBuilder("newarray (");
        buf.append(getBaseTypeString()).append(")[").append(sizeBox.getValue().toString()).append(']');
        return buf.toString();
    }

    public void toString(UnitPrinter up)
    {
        up.literal("newarray (");
        up.type(baseType);
        up.literal(")[");
        sizeBox.toString(up);
        up.literal("]");
    }

    private String getBaseTypeString()
    {
        return baseType.toString();
    }

    public Type getBaseType()
    {
        return baseType;
    }

    public void setBaseType(Type type)
    {
        baseType = type;
    }

    public ValueBox getSizeBox()
    {
        return sizeBox;
    }

    public Value getSize()
    {
        return sizeBox.getValue();
    }

    public void setSize(Value size)
    {
        sizeBox.setValue(size);
    }

    public final List getUseBoxes()
    {
        List useBoxes = new ArrayList(sizeBox.getValue().getUseBoxes());
        useBoxes.add(sizeBox);
        return useBoxes;
    }

    public Type getType()
    {
        if(baseType instanceof ArrayType)
        {
            ArrayType base = (ArrayType)baseType;
            return ArrayType.v(base.baseType, base.numDimensions + 1);
        } else
        {
            return ArrayType.v(baseType, 1);
        }
    }

    public void apply(Switch sw)
    {
        ((ExprSwitch)sw).caseNewArrayExpr(this);
    }

    public void convertToBaf(JimpleToBafContext context, List out)
    {
        ((ConvertToBaf)getSize()).convertToBaf(context, out);
        Unit u = Baf.v().newNewArrayInst(getBaseType());
        out.add(u);
        u.addAllTagsOf(context.getCurrentUnit());
    }

    protected Type baseType;
    protected final ValueBox sizeBox;
}
