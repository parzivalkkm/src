// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NullConstant.java

package soot.jimple;

import soot.*;
import soot.util.Switch;

// Referenced classes of package soot.jimple:
//            Constant, Jimple, ConstantSwitch

public class NullConstant extends Constant
{

    public NullConstant(soot.Singletons.Global g)
    {
    }

    public static NullConstant v()
    {
        return G.v().soot_jimple_NullConstant();
    }

    public boolean equals(Object c)
    {
        return c == G.v().soot_jimple_NullConstant();
    }

    public int hashCode()
    {
        return 982;
    }

    public String toString()
    {
        return "null";
    }

    public Type getType()
    {
        return NullType.v();
    }

    public void apply(Switch sw)
    {
        ((ConstantSwitch)sw).caseNullConstant(this);
    }
}
