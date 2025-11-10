// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BottomType.java

package soot.jimple.toolkits.typing.fast;

import soot.*;

public class BottomType extends Type
{

    public static BottomType v()
    {
        return G.v().soot_jimple_toolkits_typing_fast_BottomType();
    }

    public BottomType(soot.Singletons.Global g)
    {
    }

    public String toString()
    {
        return "bottom_type";
    }

    public boolean equals(Object t)
    {
        return this == t;
    }
}
