// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractInstanceFieldRef.java

package soot.jimple.internal;

import java.util.ArrayList;
import java.util.List;
import soot.*;
import soot.baf.Baf;
import soot.grimp.PrecedenceTest;
import soot.jimple.*;
import soot.util.Switch;

public abstract class AbstractInstanceFieldRef
    implements InstanceFieldRef, ConvertToBaf
{

    protected AbstractInstanceFieldRef(ValueBox baseBox, SootFieldRef fieldRef)
    {
        if(fieldRef.isStatic())
        {
            throw new RuntimeException("wrong static-ness");
        } else
        {
            this.baseBox = baseBox;
            this.fieldRef = fieldRef;
            return;
        }
    }

    public abstract Object clone();

    public String toString()
    {
        return (new StringBuilder()).append(baseBox.getValue().toString()).append(".").append(fieldRef.getSignature()).toString();
    }

    public void toString(UnitPrinter up)
    {
        if(PrecedenceTest.needsBrackets(baseBox, this))
            up.literal("(");
        baseBox.toString(up);
        if(PrecedenceTest.needsBrackets(baseBox, this))
            up.literal(")");
        up.literal(".");
        up.fieldRef(fieldRef);
    }

    public Value getBase()
    {
        return baseBox.getValue();
    }

    public ValueBox getBaseBox()
    {
        return baseBox;
    }

    public void setBase(Value base)
    {
        baseBox.setValue(base);
    }

    public SootFieldRef getFieldRef()
    {
        return fieldRef;
    }

    public void setFieldRef(SootFieldRef fieldRef)
    {
        this.fieldRef = fieldRef;
    }

    public SootField getField()
    {
        return fieldRef.resolve();
    }

    public final List getUseBoxes()
    {
        List useBoxes = new ArrayList();
        useBoxes.addAll(baseBox.getValue().getUseBoxes());
        useBoxes.add(baseBox);
        return useBoxes;
    }

    public Type getType()
    {
        return fieldRef.type();
    }

    public void apply(Switch sw)
    {
        ((RefSwitch)sw).caseInstanceFieldRef(this);
    }

    public boolean equivTo(Object o)
    {
        if(o instanceof AbstractInstanceFieldRef)
        {
            AbstractInstanceFieldRef fr = (AbstractInstanceFieldRef)o;
            return fr.getField().equals(getField()) && fr.baseBox.getValue().equivTo(baseBox.getValue());
        } else
        {
            return false;
        }
    }

    public int equivHashCode()
    {
        return getField().equivHashCode() * 101 + baseBox.getValue().equivHashCode() + 17;
    }

    public void convertToBaf(JimpleToBafContext context, List out)
    {
        ((ConvertToBaf)getBase()).convertToBaf(context, out);
        Unit u;
        out.add(u = Baf.v().newFieldGetInst(fieldRef));
        u.addAllTagsOf(context.getCurrentUnit());
    }

    protected SootFieldRef fieldRef;
    final ValueBox baseBox;
}
