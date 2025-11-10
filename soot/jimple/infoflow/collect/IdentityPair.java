// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IdentityPair.java

package soot.jimple.infoflow.collect;

import heros.solver.Pair;

public class IdentityPair extends Pair
{

    public IdentityPair(Object o1, Object o2)
    {
        super(o1, o2);
        o1Hash = System.identityHashCode(o1);
        o2Hash = System.identityHashCode(o2);
    }

    public boolean equals(Object other)
    {
        if(other == null || !(other instanceof IdentityPair))
        {
            return false;
        } else
        {
            IdentityPair pair = (IdentityPair)other;
            return o1 == pair.o1 && o2 == pair.o2;
        }
    }

    public int hashCode()
    {
        return 31 * o1Hash + 7 * o2Hash;
    }

    public void setO1(Object o1)
    {
        super.setO1(o1);
        o1Hash = System.identityHashCode(o1);
    }

    public void setO2(Object o2)
    {
        super.setO2(o2);
        o2Hash = System.identityHashCode(o2);
    }

    protected int o1Hash;
    protected int o2Hash;
}
