// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Seq.java

package fj.data;

import fj.*;
import fj.data.fingertrees.FingerTree;
import fj.data.fingertrees.MakeTree;
import fj.data.fingertrees.Measured;

public final class Seq
{

    private static MakeTree mkTree()
    {
        return FingerTree.mkTree(elemMeasured());
    }

    private Seq(FingerTree ftree)
    {
        this.ftree = ftree;
    }

    private static Measured elemMeasured()
    {
        return FingerTree.measured(Monoid.intAdditionMonoid, Function.constant(Integer.valueOf(1)));
    }

    public static Seq empty()
    {
        return new Seq(mkTree().empty());
    }

    public static Seq single(Object a)
    {
        return new Seq(mkTree().single(a));
    }

    public Seq cons(Object a)
    {
        return new Seq(ftree.cons(a));
    }

    public Seq snoc(Object a)
    {
        return new Seq(ftree.snoc(a));
    }

    public Seq append(Seq as)
    {
        return new Seq(ftree.append(as.ftree));
    }

    public boolean isEmpty()
    {
        return ftree.isEmpty();
    }

    public int length()
    {
        return ((Integer)ftree.measure()).intValue();
    }

    public Object index(int i)
    {
        if(i < 0 || i >= length())
            throw Bottom.error((new StringBuilder()).append("Index ").append(i).append("out of bounds.").toString());
        else
            return ftree.lookup(Function.identity(), i)._2();
    }

    public Object foldLeft(F2 f, Object z)
    {
        return ftree.foldLeft(f, z);
    }

    public Object foldRight(F2 f, Object z)
    {
        return ftree.foldRight(f, z);
    }

    public Seq map(F f)
    {
        return new Seq(ftree.map(f, elemMeasured()));
    }

    private final FingerTree ftree;
}
