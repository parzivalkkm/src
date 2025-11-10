// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Longs.java

package fj.function;

import fj.*;

public final class Longs
{

    private Longs()
    {
        throw new UnsupportedOperationException();
    }

    public static final F add;
    public static final F multiply;
    public static final F subtract = Function.curry(new F2() {

        public Long f(Long x, Long y)
        {
            return Long.valueOf(x.longValue() - y.longValue());
        }

        public volatile Object f(Object obj, Object obj1)
        {
            return f((Long)obj, (Long)obj1);
        }

    }
);
    public static final F negate = new F() {

        public Long f(Long x)
        {
            return Long.valueOf(x.longValue() * -1L);
        }

        public volatile Object f(Object obj)
        {
            return f((Long)obj);
        }

    }
;
    public static final F abs = new F() {

        public Long f(Long x)
        {
            return Long.valueOf(Math.abs(x.longValue()));
        }

        public volatile Object f(Object obj)
        {
            return f((Long)obj);
        }

    }
;
    public static final F remainder = Function.curry(new F2() {

        public Long f(Long a, Long b)
        {
            return Long.valueOf(a.longValue() % b.longValue());
        }

        public volatile Object f(Object obj, Object obj1)
        {
            return f((Long)obj, (Long)obj1);
        }

    }
);

    static 
    {
        add = Semigroup.longAdditionSemigroup.sum();
        multiply = Semigroup.longMultiplicationSemigroup.sum();
    }
}
