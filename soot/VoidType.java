// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   VoidType.java

package soot;

import soot.util.Switch;

// Referenced classes of package soot:
//            Type, TypeSwitch, G, Singletons

public class VoidType extends Type
{

    public VoidType(Singletons.Global g)
    {
    }

    public static VoidType v()
    {
        return G.v().soot_VoidType();
    }

    public int hashCode()
    {
        return 0x3a8c1035;
    }

    public boolean equals(Object t)
    {
        return this == t;
    }

    public String toString()
    {
        return "void";
    }

    public void apply(Switch sw)
    {
        ((TypeSwitch)sw).caseVoidType(this);
    }

    public boolean isAllowedInFinalCode()
    {
        return true;
    }
}
