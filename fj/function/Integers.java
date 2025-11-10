// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Integers.java

package fj.function;

import fj.*;
import fj.data.List;
import fj.data.Option;

public final class Integers
{

    private Integers()
    {
        throw new UnsupportedOperationException();
    }

    public static int sum(List ints)
    {
        return ((Integer)Monoid.intAdditionMonoid.sumLeft(ints)).intValue();
    }

    public static int product(List ints)
    {
        return ((Integer)Monoid.intMultiplicationMonoid.sumLeft(ints)).intValue();
    }

    public static F fromString()
    {
        return new F() {

            public Option f(String s)
            {
                try
                {
                    return Option.some(Integer.valueOf(s));
                }
                catch(NumberFormatException ignored)
                {
                    return Option.none();
                }
            }

            public volatile Object f(Object obj)
            {
                return f((String)obj);
            }

        }
;
    }

    public static final F add;
    public static final F multiply;
    public static final F subtract = Function.curry(new F2() {

        public Integer f(Integer x, Integer y)
        {
            return Integer.valueOf(x.intValue() - y.intValue());
        }

        public volatile Object f(Object obj, Object obj1)
        {
            return f((Integer)obj, (Integer)obj1);
        }

    }
);
    public static final F negate = new F() {

        public Integer f(Integer x)
        {
            return Integer.valueOf(x.intValue() * -1);
        }

        public volatile Object f(Object obj)
        {
            return f((Integer)obj);
        }

    }
;
    public static final F abs = new F() {

        public Integer f(Integer x)
        {
            return Integer.valueOf(Math.abs(x.intValue()));
        }

        public volatile Object f(Object obj)
        {
            return f((Integer)obj);
        }

    }
;
    public static final F remainder = Function.curry(new F2() {

        public Integer f(Integer a, Integer b)
        {
            return Integer.valueOf(a.intValue() % b.intValue());
        }

        public volatile Object f(Object obj, Object obj1)
        {
            return f((Integer)obj, (Integer)obj1);
        }

    }
);
    public static final F power = Function.curry(new F2() {

        public Integer f(Integer a, Integer b)
        {
            return Integer.valueOf((int)StrictMath.pow(a.intValue(), b.intValue()));
        }

        public volatile Object f(Object obj, Object obj1)
        {
            return f((Integer)obj, (Integer)obj1);
        }

    }
);
    public static final F even = new F() {

        public Boolean f(Integer i)
        {
            return Boolean.valueOf(i.intValue() % 2 == 0);
        }

        public volatile Object f(Object obj)
        {
            return f((Integer)obj);
        }

    }
;
    public static final F gtZero = new F() {

        public Boolean f(Integer i)
        {
            return Boolean.valueOf(i.intValue() > 0);
        }

        public volatile Object f(Object obj)
        {
            return f((Integer)obj);
        }

    }
;
    public static final F gteZero = new F() {

        public Boolean f(Integer i)
        {
            return Boolean.valueOf(i.intValue() >= 0);
        }

        public volatile Object f(Object obj)
        {
            return f((Integer)obj);
        }

    }
;
    public static final F ltZero = new F() {

        public Boolean f(Integer i)
        {
            return Boolean.valueOf(i.intValue() < 0);
        }

        public volatile Object f(Object obj)
        {
            return f((Integer)obj);
        }

    }
;
    public static final F lteZero = new F() {

        public Boolean f(Integer i)
        {
            return Boolean.valueOf(i.intValue() <= 0);
        }

        public volatile Object f(Object obj)
        {
            return f((Integer)obj);
        }

    }
;

    static 
    {
        add = Semigroup.intAdditionSemigroup.sum();
        multiply = Semigroup.intMultiplicationSemigroup.sum();
    }
}
