// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BigIntegers.java

package fj.function;

import fj.*;
import fj.data.List;
import java.math.BigInteger;

public final class BigIntegers
{

    private BigIntegers()
    {
        throw new UnsupportedOperationException();
    }

    public static BigInteger sum(List ints)
    {
        return (BigInteger)Monoid.bigintAdditionMonoid.sumLeft(ints);
    }

    public static BigInteger product(List ints)
    {
        return (BigInteger)Monoid.bigintMultiplicationMonoid.sumLeft(ints);
    }

    public static final F add = Function.curry(new F2() {

        public BigInteger f(BigInteger a1, BigInteger a2)
        {
            return a1.add(a2);
        }

        public volatile Object f(Object obj, Object obj1)
        {
            return f((BigInteger)obj, (BigInteger)obj1);
        }

    }
);
    public static final F multiply = Function.curry(new F2() {

        public BigInteger f(BigInteger a1, BigInteger a2)
        {
            return a1.multiply(a2);
        }

        public volatile Object f(Object obj, Object obj1)
        {
            return f((BigInteger)obj, (BigInteger)obj1);
        }

    }
);
    public static final F subtract = Function.curry(new F2() {

        public BigInteger f(BigInteger a1, BigInteger a2)
        {
            return a1.subtract(a2);
        }

        public volatile Object f(Object obj, Object obj1)
        {
            return f((BigInteger)obj, (BigInteger)obj1);
        }

    }
);
    public static final F negate = new F() {

        public BigInteger f(BigInteger i)
        {
            return i.negate();
        }

        public volatile Object f(Object obj)
        {
            return f((BigInteger)obj);
        }

    }
;
    public static final F abs = new F() {

        public BigInteger f(BigInteger i)
        {
            return i.abs();
        }

        public volatile Object f(Object obj)
        {
            return f((BigInteger)obj);
        }

    }
;
    public static final F remainder = Function.curry(new F2() {

        public BigInteger f(BigInteger a1, BigInteger a2)
        {
            return a1.remainder(a2);
        }

        public volatile Object f(Object obj, Object obj1)
        {
            return f((BigInteger)obj, (BigInteger)obj1);
        }

    }
);
    public static final F power = Function.curry(new F2() {

        public BigInteger f(BigInteger a1, Integer a2)
        {
            return a1.pow(a2.intValue());
        }

        public volatile Object f(Object obj, Object obj1)
        {
            return f((BigInteger)obj, (Integer)obj1);
        }

    }
);

}
