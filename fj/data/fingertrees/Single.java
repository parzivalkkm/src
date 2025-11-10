// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Single.java

package fj.data.fingertrees;

import fj.*;

// Referenced classes of package fj.data.fingertrees:
//            FingerTree, Measured, MakeTree, Empty

public final class Single extends FingerTree
{

    Single(Measured m, Object a)
    {
        super(m);
        this.a = a;
        v = m.measure(a);
    }

    public Object foldRight(F aff, Object z)
    {
        return ((F)aff.f(a)).f(z);
    }

    public Object reduceRight(F aff)
    {
        return a;
    }

    public Object foldLeft(F bff, Object z)
    {
        return ((F)bff.f(z)).f(a);
    }

    public Object reduceLeft(F aff)
    {
        return a;
    }

    public FingerTree map(F abf, Measured m)
    {
        return new Single(m, abf.f(a));
    }

    public Object measure()
    {
        return v;
    }

    public Object match(F empty, F single, F deep)
    {
        return single.f(this);
    }

    public FingerTree cons(Object b)
    {
        MakeTree mk = mkTree(measured());
        return mk.deep(mk.one(b), new Empty(measured().nodeMeasured()), mk.one(a));
    }

    public FingerTree snoc(Object b)
    {
        MakeTree mk = mkTree(measured());
        return mk.deep(mk.one(a), new Empty(measured().nodeMeasured()), mk.one(b));
    }

    public FingerTree append(FingerTree t)
    {
        return t.cons(a);
    }

    public P2 lookup(F o, int i)
    {
        return P.p(Integer.valueOf(i), a);
    }

    public Object value()
    {
        return a;
    }

    private final Object a;
    private final Object v;
}
