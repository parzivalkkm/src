// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Booleans.java

package fj.function;

import fj.*;
import fj.data.List;
import fj.data.Stream;

public final class Booleans
{

    private Booleans()
    {
        throw new UnsupportedOperationException();
    }

    public static boolean and(List l)
    {
        return ((Boolean)Monoid.conjunctionMonoid.sumLeft(l)).booleanValue();
    }

    public static boolean and(Stream l)
    {
        return ((Boolean)Monoid.conjunctionMonoid.sumLeft(l)).booleanValue();
    }

    public static boolean or(List l)
    {
        return ((Boolean)Monoid.disjunctionMonoid.sumLeft(l)).booleanValue();
    }

    public static boolean or(Stream l)
    {
        return ((Boolean)Monoid.disjunctionMonoid.sumLeft(l)).booleanValue();
    }

    public static F not(F p)
    {
        return Function.compose(not, p);
    }

    public static F cond()
    {
        return Function.curry(new F3() {

            public Object f(Boolean p, Object a1, Object a2)
            {
                return p.booleanValue() ? a1 : a2;
            }

            public volatile Object f(Object obj, Object obj1, Object obj2)
            {
                return f((Boolean)obj, obj1, obj2);
            }

        }
);
    }

    public static final F or;
    public static final F and;
    public static final F xor;
    public static final F not;
    public static final F implies;
    public static final F if_;
    public static final F iff;
    public static final F nimp;
    public static final F nif;
    public static final F nor;

    static 
    {
        or = Semigroup.disjunctionSemigroup.sum();
        and = Semigroup.conjunctionSemigroup.sum();
        xor = Semigroup.exclusiveDisjunctionSemiGroup.sum();
        not = new F() {

            public Boolean f(Boolean p)
            {
                return Boolean.valueOf(!p.booleanValue());
            }

            public volatile Object f(Object obj)
            {
                return f((Boolean)obj);
            }

        }
;
        implies = Function.curry(new F2() {

            public Boolean f(Boolean p, Boolean q)
            {
                return Boolean.valueOf(!p.booleanValue() || q.booleanValue());
            }

            public volatile Object f(Object obj, Object obj1)
            {
                return f((Boolean)obj, (Boolean)obj1);
            }

        }
);
        if_ = Function.flip(implies);
        iff = Function.compose2(not, xor);
        nimp = Function.compose2(not, implies);
        nif = Function.compose2(not, if_);
        nor = Function.compose2(not, or);
    }
}
