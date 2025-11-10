// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DoubleWordType.java

package soot.baf;

import soot.*;
import soot.util.Switch;

public class DoubleWordType extends Type
{

    public DoubleWordType(soot.Singletons.Global g)
    {
    }

    public static DoubleWordType v()
    {
        return G.v().soot_baf_DoubleWordType();
    }

    public boolean equals(Object t)
    {
        return this == t;
    }

    public int hashCode()
    {
        return 0xa247839f;
    }

    public String toString()
    {
        return "dword";
    }

    public void apply(Switch sw)
    {
        throw new RuntimeException("invalid switch case");
    }
}
