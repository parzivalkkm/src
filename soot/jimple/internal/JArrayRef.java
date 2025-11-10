// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JArrayRef.java

package soot.jimple.internal;

import java.util.*;
import soot.*;
import soot.baf.Baf;
import soot.jimple.*;
import soot.tagkit.Tag;
import soot.util.Switch;

public class JArrayRef
    implements ArrayRef, ConvertToBaf
{

    public JArrayRef(Value base, Value index)
    {
        this(Jimple.v().newLocalBox(base), Jimple.v().newImmediateBox(index));
    }

    protected JArrayRef(ValueBox baseBox, ValueBox indexBox)
    {
        this.baseBox = baseBox;
        this.indexBox = indexBox;
    }

    public Object clone()
    {
        return new JArrayRef(Jimple.cloneIfNecessary(getBase()), Jimple.cloneIfNecessary(getIndex()));
    }

    public boolean equivTo(Object o)
    {
        if(o instanceof ArrayRef)
        {
            ArrayRef oArrayRef = (ArrayRef)o;
            return getBase().equivTo(oArrayRef.getBase()) && getIndex().equivTo(oArrayRef.getIndex());
        } else
        {
            return false;
        }
    }

    public int equivHashCode()
    {
        return getBase().equivHashCode() * 101 + getIndex().equivHashCode() + 17;
    }

    public String toString()
    {
        return (new StringBuilder()).append(baseBox.getValue().toString()).append("[").append(indexBox.getValue().toString()).append("]").toString();
    }

    public void toString(UnitPrinter up)
    {
        baseBox.toString(up);
        up.literal("[");
        indexBox.toString(up);
        up.literal("]");
    }

    public Value getBase()
    {
        return baseBox.getValue();
    }

    public void setBase(Local base)
    {
        baseBox.setValue(base);
    }

    public ValueBox getBaseBox()
    {
        return baseBox;
    }

    public Value getIndex()
    {
        return indexBox.getValue();
    }

    public void setIndex(Value index)
    {
        indexBox.setValue(index);
    }

    public ValueBox getIndexBox()
    {
        return indexBox;
    }

    public List getUseBoxes()
    {
        List useBoxes = new ArrayList();
        useBoxes.addAll(baseBox.getValue().getUseBoxes());
        useBoxes.add(baseBox);
        useBoxes.addAll(indexBox.getValue().getUseBoxes());
        useBoxes.add(indexBox);
        return useBoxes;
    }

    public Type getType()
    {
        Type type = baseBox.getValue().getType();
        if(UnknownType.v().equals(type))
            return UnknownType.v();
        if(NullType.v().equals(type))
            return NullType.v();
        ArrayType arrayType = (type instanceof ArrayType) ? (ArrayType)type : type.makeArrayType();
        if(arrayType.numDimensions == 1)
            return arrayType.baseType;
        else
            return ArrayType.v(arrayType.baseType, arrayType.numDimensions - 1);
    }

    public void apply(Switch sw)
    {
        ((RefSwitch)sw).caseArrayRef(this);
    }

    public void convertToBaf(JimpleToBafContext context, List out)
    {
        ((ConvertToBaf)getBase()).convertToBaf(context, out);
        ((ConvertToBaf)getIndex()).convertToBaf(context, out);
        Unit x = Baf.v().newArrayReadInst(getType());
        out.add(x);
        Tag next;
        for(Iterator iterator = context.getCurrentUnit().getTags().iterator(); iterator.hasNext(); x.addTag(next))
            next = (Tag)iterator.next();

    }

    protected final ValueBox baseBox;
    protected final ValueBox indexBox;
}
