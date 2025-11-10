// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Empty.java

package fj.data.fingertrees;

import fj.*;

// Referenced classes of package fj.data.fingertrees:
//            FingerTree, Single, Measured

public final class Empty extends FingerTree
{

    Empty(Measured m)
    {
        super(m);
    }

    public FingerTree cons(Object a)
    {
        return new Single(measured(), a);
    }

    public FingerTree snoc(Object a)
    {
        return cons(a);
    }

    public FingerTree append(FingerTree t)
    {
        return t;
    }

    public P2 lookup(F o, int i)
    {
        throw Bottom.error("Lookup of empty tree.");
    }

    public Object foldRight(F aff, Object z)
    {
        return z;
    }

    public Object reduceRight(F aff)
    {
        throw Bottom.error("Reduction of empty tree");
    }

    public Object foldLeft(F bff, Object z)
    {
        return z;
    }

    public Object reduceLeft(F aff)
    {
        throw Bottom.error("Reduction of empty tree");
    }

    public FingerTree map(F abf, Measured m)
    {
        return new Empty(m);
    }

    public Object measure()
    {
        return measured().zero();
    }

    public Object match(F empty, F single, F deep)
    {
        return empty.f(this);
    }
}
