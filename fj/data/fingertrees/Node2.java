// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Node2.java

package fj.data.fingertrees;

import fj.F;
import fj.P2;
import fj.data.vector.V2;

// Referenced classes of package fj.data.fingertrees:
//            Node, Measured, Two, Digit

public final class Node2 extends Node
{

    Node2(Measured m, V2 as)
    {
        super(m, m.sum(m.measure(as._1()), m.measure(as._2())));
        this.as = as;
    }

    public Object foldRight(F aff, Object z)
    {
        return ((F)aff.f(as._1())).f(((F)aff.f(as._2())).f(z));
    }

    public Object foldLeft(F bff, Object z)
    {
        return ((F)bff.f(((F)bff.f(z)).f(as._1()))).f(as._2());
    }

    public Digit toDigit()
    {
        return new Two(measured(), as);
    }

    public P2 lookup(F o, int i)
    {
        return null;
    }

    public Object match(F n2, F n3)
    {
        return n2.f(this);
    }

    public V2 toVector()
    {
        return as;
    }

    private final V2 as;
}
