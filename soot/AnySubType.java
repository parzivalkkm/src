// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AnySubType.java

package soot;

import soot.util.Switch;

// Referenced classes of package soot:
//            RefLikeType, TypeSwitch, RefType, Type

public class AnySubType extends RefLikeType
{

    private AnySubType(RefType base)
    {
        this.base = base;
    }

    public static AnySubType v(RefType base)
    {
        if(base.getAnySubType() == null)
            synchronized(base)
            {
                if(base.getAnySubType() == null)
                    base.setAnySubType(new AnySubType(base));
            }
        return base.getAnySubType();
    }

    public String toString()
    {
        return (new StringBuilder()).append("Any_subtype_of_").append(base).toString();
    }

    public void apply(Switch sw)
    {
        ((TypeSwitch)sw).caseAnySubType(this);
    }

    public Type getArrayElementType()
    {
        throw new RuntimeException("Attempt to get array base type of a non-array");
    }

    public RefType getBase()
    {
        return base;
    }

    public void setBase(RefType base)
    {
        this.base = base;
    }

    private RefType base;
}
