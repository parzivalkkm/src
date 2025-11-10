// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MakeTree.java

package fj.data.fingertrees;

import fj.data.vector.*;

// Referenced classes of package fj.data.fingertrees:
//            Empty, Single, Digit, FingerTree, 
//            Measured, Deep, One, Two, 
//            Three, Four, Node2, Node3

public final class MakeTree
{

    MakeTree(Measured m)
    {
        this.m = m;
    }

    public FingerTree empty()
    {
        return new Empty(m);
    }

    public FingerTree single(Object a)
    {
        return new Single(m, a);
    }

    public FingerTree deep(Digit prefix, FingerTree middle, Digit suffix)
    {
        return deep(m.sum(prefix.measure(), m.sum(middle.measure(), suffix.measure())), prefix, middle, suffix);
    }

    public FingerTree deep(Object v, Digit prefix, FingerTree middle, Digit suffix)
    {
        return new Deep(m, v, prefix, middle, suffix);
    }

    public One one(Object a)
    {
        return new One(m, a);
    }

    public Two two(Object a, Object b)
    {
        return new Two(m, V.v(a, b));
    }

    public Three three(Object a, Object b, Object c)
    {
        return new Three(m, V.v(a, b, c));
    }

    public Four four(Object a, Object b, Object c, Object d)
    {
        return new Four(m, V.v(a, b, c, d));
    }

    public Node2 node2(Object a, Object b)
    {
        return new Node2(m, V.v(a, b));
    }

    public Node3 node3(Object a, Object b, Object c)
    {
        return new Node3(m, V.v(a, b, c));
    }

    public Node2 node2(V2 v)
    {
        return new Node2(m, v);
    }

    public Node3 node3(V3 v)
    {
        return new Node3(m, v);
    }

    private final Measured m;
}
