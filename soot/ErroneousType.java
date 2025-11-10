// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ErroneousType.java

package soot;

import soot.util.Switch;

// Referenced classes of package soot:
//            Type, TypeSwitch, G, Singletons

public class ErroneousType extends Type
{

    public ErroneousType(Singletons.Global g)
    {
    }

    public static ErroneousType v()
    {
        return G.v().soot_ErroneousType();
    }

    public int hashCode()
    {
        return 0x92473fff;
    }

    public boolean equals(Object t)
    {
        return this == t;
    }

    public String toString()
    {
        return "<error>";
    }

    public void apply(Switch sw)
    {
        ((TypeSwitch)sw).caseErroneousType(this);
    }
}
