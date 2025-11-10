// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UnknownType.java

package soot;

import soot.util.Switch;

// Referenced classes of package soot:
//            Type, TypeSwitch, RefType, G, 
//            Singletons, Scene

public class UnknownType extends Type
{

    public UnknownType(Singletons.Global g)
    {
    }

    public static UnknownType v()
    {
        return G.v().soot_UnknownType();
    }

    public int hashCode()
    {
        return 0x5cae5357;
    }

    public boolean equals(Object t)
    {
        return this == t;
    }

    public String toString()
    {
        return "unknown";
    }

    public void apply(Switch sw)
    {
        ((TypeSwitch)sw).caseUnknownType(this);
    }

    public Type merge(Type other, Scene cm)
    {
        if(other instanceof RefType)
            return other;
        else
            throw new RuntimeException((new StringBuilder()).append("illegal type merge: ").append(this).append(" and ").append(other).toString());
    }
}
