// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Node3.java

package fj.data.fingertrees;

import fj.F;
import fj.P2;
import fj.data.vector.V3;

// Referenced classes of package fj.data.fingertrees:
//            Node, Measured, Three, Digit

public final class Node3 extends Node
{

    Node3(Measured m, V3 as)
    {
        super(m, m.sum(m.measure(as._1()), m.sum(m.measure(as._2()), m.measure(as._3()))));
        this.as = as;
    }

    public Object foldRight(F aff, Object z)
    {
        return ((F)aff.f(as._1())).f(((F)aff.f(as._2())).f(((F)aff.f(as._3())).f(z)));
    }

    public Object foldLeft(F bff, Object z)
    {
        return ((F)bff.f(((F)bff.f(((F)bff.f(z)).f(as._1()))).f(as._2()))).f(as._3());
    }

    public Object match(F n2, F n3)
    {
        return n3.f(this);
    }

    public Digit toDigit()
    {
        return new Three(measured(), as);
    }

    public P2 lookup(F o, int i)
    {
        return null;
    }

    public V3 toVector()
    {
        return as;
    }

    private final V3 as;
}
