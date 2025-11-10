// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NullType.java

package soot;

import soot.util.Switch;

// Referenced classes of package soot:
//            RefLikeType, TypeSwitch, G, Singletons, 
//            Type

public class NullType extends RefLikeType
{

    public NullType(Singletons.Global g)
    {
    }

    public static NullType v()
    {
        return G.v().soot_NullType();
    }

    public int hashCode()
    {
        return 0x9891dfe1;
    }

    public boolean equals(Object t)
    {
        return this == t;
    }

    public String toString()
    {
        return "null_type";
    }

    public void apply(Switch sw)
    {
        ((TypeSwitch)sw).caseNullType(this);
    }

    public Type getArrayElementType()
    {
        throw new RuntimeException("Attempt to get array base type of a non-array");
    }
}
