// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StmtAddressType.java

package soot;

import soot.util.Switch;

// Referenced classes of package soot:
//            Type, TypeSwitch, G, Singletons

public class StmtAddressType extends Type
{

    public StmtAddressType(Singletons.Global g)
    {
    }

    public static StmtAddressType v()
    {
        return G.v().soot_StmtAddressType();
    }

    public boolean equals(Object t)
    {
        return this == t;
    }

    public int hashCode()
    {
        return 0x74f368d1;
    }

    public String toString()
    {
        return "address";
    }

    public void apply(Switch sw)
    {
        ((TypeSwitch)sw).caseStmtAddressType(this);
    }
}
