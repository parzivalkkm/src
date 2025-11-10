// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FingerTree.java

package fj.data.fingertrees;

import fj.*;
import java.lang.invoke.MethodHandles;

// Referenced classes of package fj.data.fingertrees:
//            Empty, Measured, MakeTree

public abstract class FingerTree
{

    public abstract Object foldRight(F f, Object obj);

    public Object foldRight(F2 f, Object z)
    {
        return foldRight(F2Functions.curry(f), z);
    }

    public abstract Object reduceRight(F f);

    public abstract Object foldLeft(F f, Object obj);

    public Object foldLeft(F2 f, Object z)
    {
        return foldLeft(F2Functions.curry(f), z);
    }

    public abstract Object reduceLeft(F f);

    public abstract FingerTree map(F f, Measured measured1);

    public FingerTree filter(F f)
    {
        FingerTree tree = new Empty(m);
        class .Lambda._cls1
            implements F2
        {

            private static F2 get$Lambda(F f1)
            {
                return new .Lambda._cls1(f1);
            }

            public Object f(Object obj, Object obj1)
            {
                return FingerTree.lambda$filter$156(arg$1, (FingerTree)obj, obj1);
            }

            public static F2 lambdaFactory$(F f1)
            {
                return new .Lambda._cls1(f1);
            }

            private final F arg$1;

            private .Lambda._cls1(F f1)
            {
                arg$1 = f1;
            }
        }

        return (FingerTree)foldLeft(.Lambda._cls1.lambdaFactory.(f), tree);
    }

    public abstract Object measure();

    public final boolean isEmpty()
    {
        return this instanceof Empty;
    }

    Measured measured()
    {
        return m;
    }

    public abstract Object match(F f, F f1, F f2);

    FingerTree(Measured m)
    {
        this.m = m;
    }

    public static Measured measured(Monoid monoid, F measure)
    {
        return Measured.measured(monoid, measure);
    }

    public static MakeTree mkTree(Measured m)
    {
        return new MakeTree(m);
    }

    public abstract FingerTree cons(Object obj);

    public abstract FingerTree snoc(Object obj);

    public abstract FingerTree append(FingerTree fingertree);

    public abstract P2 lookup(F f, int i);

    private static FingerTree lambda$filter$156(F f, FingerTree acc, Object a)
    {
        return ((Boolean)f.f(a)).booleanValue() ? acc.snoc(a) : acc;
    }

    private final Measured m;

}
