// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Doubles.java

package fj.function;

import fj.*;
import fj.data.List;
import fj.data.Option;

public final class Doubles
{

    private Doubles()
    {
        throw new UnsupportedOperationException();
    }

    public static double sum(List doubles)
    {
        return ((Double)Monoid.doubleAdditionMonoid.sumLeft(doubles)).doubleValue();
    }

    public static double product(List doubles)
    {
        return ((Double)Monoid.doubleMultiplicationMonoid.sumLeft(doubles)).doubleValue();
    }

    public static F fromString()
    {
        return new F() {

            public Option f(String s)
            {
                try
                {
                    return Option.some(Double.valueOf(s));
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

        public Double f(Double x, Double y)
        {
            return Double.valueOf(x.doubleValue() - y.doubleValue());
        }

        public volatile Object f(Object obj, Object obj1)
        {
            return f((Double)obj, (Double)obj1);
        }

    }
);
    public static final F negate = new F() {

        public Double f(Double x)
        {
            return Double.valueOf(x.doubleValue() * -1D);
        }

        public volatile Object f(Object obj)
        {
            return f((Double)obj);
        }

    }
;
    public static final F abs = new F() {

        public Double f(Double x)
        {
            return Double.valueOf(Math.abs(x.doubleValue()));
        }

        public volatile Object f(Object obj)
        {
            return f((Double)obj);
        }

    }
;
    public static final F remainder = Function.curry(new F2() {

        public Double f(Double a, Double b)
        {
            return Double.valueOf(a.doubleValue() % b.doubleValue());
        }

        public volatile Object f(Object obj, Object obj1)
        {
            return f((Double)obj, (Double)obj1);
        }

    }
);
    public static final F power = Function.curry(new F2() {

        public Double f(Double a, Double b)
        {
            return Double.valueOf(StrictMath.pow(a.doubleValue(), b.doubleValue()));
        }

        public volatile Object f(Object obj, Object obj1)
        {
            return f((Double)obj, (Double)obj1);
        }

    }
);
    public static final F even = new F() {

        public Boolean f(Double i)
        {
            return Boolean.valueOf(i.doubleValue() % 2D == 0.0D);
        }

        public volatile Object f(Object obj)
        {
            return f((Double)obj);
        }

    }
;
    public static final F gtZero = new F() {

        public Boolean f(Double i)
        {
            return Boolean.valueOf(Double.compare(i.doubleValue(), 0.0D) > 0);
        }

        public volatile Object f(Object obj)
        {
            return f((Double)obj);
        }

    }
;
    public static final F gteZero = new F() {

        public Boolean f(Double i)
        {
            return Boolean.valueOf(Double.compare(i.doubleValue(), 0.0D) >= 0);
        }

        public volatile Object f(Object obj)
        {
            return f((Double)obj);
        }

    }
;
    public static final F ltZero = new F() {

        public Boolean f(Double i)
        {
            return Boolean.valueOf(Double.compare(i.doubleValue(), 0.0D) < 0);
        }

        public volatile Object f(Object obj)
        {
            return f((Double)obj);
        }

    }
;
    public static final F lteZero = new F() {

        public Boolean f(Double i)
        {
            return Boolean.valueOf(Double.compare(i.doubleValue(), 0.0D) <= 0);
        }

        public volatile Object f(Object obj)
        {
            return f((Double)obj);
        }

    }
;

    static 
    {
        add = Semigroup.doubleAdditionSemigroup.sum();
        multiply = Semigroup.doubleMultiplicationSemigroup.sum();
    }
}
