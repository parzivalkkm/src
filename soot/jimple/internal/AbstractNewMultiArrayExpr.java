// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractNewMultiArrayExpr.java

package soot.jimple.internal;

import java.util.*;
import soot.*;
import soot.baf.Baf;
import soot.jimple.*;
import soot.util.Switch;

public abstract class AbstractNewMultiArrayExpr
    implements NewMultiArrayExpr, ConvertToBaf
{

    protected AbstractNewMultiArrayExpr(ArrayType type, ValueBox sizeBoxes[])
    {
        baseType = type;
        this.sizeBoxes = sizeBoxes;
    }

    public abstract Object clone();

    public boolean equivTo(Object o)
    {
        if(o instanceof AbstractNewMultiArrayExpr)
        {
            AbstractNewMultiArrayExpr ae = (AbstractNewMultiArrayExpr)o;
            return baseType.equals(ae.baseType) && sizeBoxes.length == ae.sizeBoxes.length;
        } else
        {
            return false;
        }
    }

    public int equivHashCode()
    {
        return baseType.hashCode();
    }

    public String toString()
    {
        StringBuilder buf = new StringBuilder("newmultiarray (");
        buf.append(baseType.baseType.toString()).append(')');
        ValueBox avaluebox[] = sizeBoxes;
        int j = avaluebox.length;
        for(int k = 0; k < j; k++)
        {
            ValueBox element = avaluebox[k];
            buf.append('[').append(element.getValue().toString()).append(']');
        }

        int i = 0;
        for(int e = baseType.numDimensions - sizeBoxes.length; i < e; i++)
            buf.append("[]");

        return buf.toString();
    }

    public void toString(UnitPrinter up)
    {
        up.literal("newmultiarray (");
        up.type(baseType.baseType);
        up.literal(")");
        ValueBox avaluebox[] = sizeBoxes;
        int j = avaluebox.length;
        for(int k = 0; k < j; k++)
        {
            ValueBox element = avaluebox[k];
            up.literal("[");
            element.toString(up);
            up.literal("]");
        }

        int i = 0;
        for(int e = baseType.numDimensions - sizeBoxes.length; i < e; i++)
            up.literal("[]");

    }

    public ArrayType getBaseType()
    {
        return baseType;
    }

    public void setBaseType(ArrayType baseType)
    {
        this.baseType = baseType;
    }

    public ValueBox getSizeBox(int index)
    {
        return sizeBoxes[index];
    }

    public int getSizeCount()
    {
        return sizeBoxes.length;
    }

    public Value getSize(int index)
    {
        return sizeBoxes[index].getValue();
    }

    public List getSizes()
    {
        ValueBox boxes[] = sizeBoxes;
        List toReturn = new ArrayList(boxes.length);
        ValueBox avaluebox[] = boxes;
        int i = avaluebox.length;
        for(int j = 0; j < i; j++)
        {
            ValueBox element = avaluebox[j];
            toReturn.add(element.getValue());
        }

        return toReturn;
    }

    public void setSize(int index, Value size)
    {
        sizeBoxes[index].setValue(size);
    }

    public final List getUseBoxes()
    {
        List list = new ArrayList();
        Collections.addAll(list, sizeBoxes);
        ValueBox avaluebox[] = sizeBoxes;
        int i = avaluebox.length;
        for(int j = 0; j < i; j++)
        {
            ValueBox element = avaluebox[j];
            list.addAll(element.getValue().getUseBoxes());
        }

        return list;
    }

    public Type getType()
    {
        return baseType;
    }

    public void apply(Switch sw)
    {
        ((ExprSwitch)sw).caseNewMultiArrayExpr(this);
    }

    public void convertToBaf(JimpleToBafContext context, List out)
    {
        List sizes = getSizes();
        Value s;
        for(Iterator iterator = sizes.iterator(); iterator.hasNext(); ((ConvertToBaf)s).convertToBaf(context, out))
            s = (Value)iterator.next();

        Unit u = Baf.v().newNewMultiArrayInst(getBaseType(), sizes.size());
        out.add(u);
        u.addAllTagsOf(context.getCurrentUnit());
    }

    protected ArrayType baseType;
    protected final ValueBox sizeBoxes[];
}
