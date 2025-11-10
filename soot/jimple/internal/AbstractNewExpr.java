// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractNewExpr.java

package soot.jimple.internal;

import java.util.Collections;
import java.util.List;
import soot.*;
import soot.jimple.*;
import soot.util.Switch;

public abstract class AbstractNewExpr
    implements NewExpr
{

    public AbstractNewExpr()
    {
    }

    public abstract Object clone();

    public boolean equivTo(Object o)
    {
        if(o instanceof AbstractNewExpr)
        {
            AbstractNewExpr ae = (AbstractNewExpr)o;
            return type.equals(ae.type);
        } else
        {
            return false;
        }
    }

    public int equivHashCode()
    {
        return type.hashCode();
    }

    public String toString()
    {
        return (new StringBuilder()).append("new ").append(type.toString()).toString();
    }

    public void toString(UnitPrinter up)
    {
        up.literal("new ");
        up.type(type);
    }

    public RefType getBaseType()
    {
        return type;
    }

    public void setBaseType(RefType type)
    {
        this.type = type;
    }

    public Type getType()
    {
        return type;
    }

    public List getUseBoxes()
    {
        return Collections.emptyList();
    }

    public void apply(Switch sw)
    {
        ((ExprSwitch)sw).caseNewExpr(this);
    }

    protected RefType type;
}
