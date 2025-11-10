// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Natural.java

package fj.data;

import fj.*;
import fj.data.vector.V;
import fj.data.vector.V2;
import java.math.BigInteger;

// Referenced classes of package fj.data:
//            Option, Stream, List

public final class Natural extends Number
{

    private Natural(BigInteger i)
    {
        if(i.compareTo(BigInteger.ZERO) < 0)
        {
            throw Bottom.error("Natural less than zero");
        } else
        {
            value = i;
            return;
        }
    }

    public static Option natural(BigInteger i)
    {
        return i.compareTo(BigInteger.ZERO) >= 0 ? Option.some(new Natural(i)) : Option.none();
    }

    public static Option natural(long i)
    {
        return natural(BigInteger.valueOf(i));
    }

    public Natural succ()
    {
        return add(ONE);
    }

    public static F succ_()
    {
        return new F() {

            public Natural f(Natural natural)
            {
                return natural.succ();
            }

            public volatile Object f(Object obj)
            {
                return f((Natural)obj);
            }

        }
;
    }

    public Option pred()
    {
        return subtract(ONE);
    }

    public static F pred_()
    {
        return new F() {

            public Option f(Natural natural)
            {
                return natural.pred();
            }

            public volatile Object f(Object obj)
            {
                return f((Natural)obj);
            }

        }
;
    }

    public Natural add(Natural n)
    {
        return (Natural)natural(n.value.add(value)).some();
    }

    public Option subtract(Natural n)
    {
        return natural(n.value.subtract(value));
    }

    public Natural multiply(Natural n)
    {
        return (Natural)natural(n.value.multiply(value)).some();
    }

    public Natural divide(Natural n)
    {
        return (Natural)natural(value.divide(n.value)).some();
    }

    public Natural mod(Natural n)
    {
        return (Natural)natural(value.mod(n.value)).some();
    }

    public V2 divmod(Natural n)
    {
        BigInteger x[] = value.divideAndRemainder(n.value);
        return V.v(natural(x[0]).some(), natural(x[1]).some());
    }

    public BigInteger bigIntegerValue()
    {
        return value;
    }

    public long longValue()
    {
        return value.longValue();
    }

    public float floatValue()
    {
        return value.floatValue();
    }

    public double doubleValue()
    {
        return value.doubleValue();
    }

    public int intValue()
    {
        return value.intValue();
    }

    public static Natural sum(Stream ns)
    {
        return (Natural)Monoid.naturalAdditionMonoid.sumLeft(ns);
    }

    public static Natural product(Stream ns)
    {
        return (Natural)Monoid.naturalMultiplicationMonoid.sumLeft(ns);
    }

    public static Natural sum(List ns)
    {
        return (Natural)Monoid.naturalAdditionMonoid.sumLeft(ns);
    }

    public static Natural product(List ns)
    {
        return (Natural)Monoid.naturalMultiplicationMonoid.sumLeft(ns);
    }

    private final BigInteger value;
    private static final long serialVersionUID = 0xf7d49c6ef2d442feL;
    public static final F fromBigInt = new F() {

        public Option f(BigInteger i)
        {
            return Natural.natural(i);
        }

        public volatile Object f(Object obj)
        {
            return f((BigInteger)obj);
        }

    }
;
    public static final Natural ZERO = (Natural)natural(0L).some();
    public static final Natural ONE = (Natural)natural(1L).some();
    public static final F add = Function.curry(new F2() {

        public Natural f(Natural n1, Natural n2)
        {
            return n1.add(n2);
        }

        public volatile Object f(Object obj, Object obj1)
        {
            return f((Natural)obj, (Natural)obj1);
        }

    }
);
    public static final F subtract = Function.curry(new F2() {

        public Option f(Natural o, Natural o1)
        {
            return o1.subtract(o);
        }

        public volatile Object f(Object obj, Object obj1)
        {
            return f((Natural)obj, (Natural)obj1);
        }

    }
);
    public static final F multiply = Function.curry(new F2() {

        public Natural f(Natural n1, Natural n2)
        {
            return n1.multiply(n2);
        }

        public volatile Object f(Object obj, Object obj1)
        {
            return f((Natural)obj, (Natural)obj1);
        }

    }
);
    public static final F divide = Function.curry(new F2() {

        public Natural f(Natural n1, Natural n2)
        {
            return n2.divide(n1);
        }

        public volatile Object f(Object obj, Object obj1)
        {
            return f((Natural)obj, (Natural)obj1);
        }

    }
);
    public static final F mod = Function.curry(new F2() {

        public Natural f(Natural n1, Natural n2)
        {
            return n2.mod(n1);
        }

        public volatile Object f(Object obj, Object obj1)
        {
            return f((Natural)obj, (Natural)obj1);
        }

    }
);
    public static final F divmod = Function.curry(new F2() {

        public V2 f(Natural n1, Natural n2)
        {
            return n2.divmod(n1);
        }

        public volatile Object f(Object obj, Object obj1)
        {
            return f((Natural)obj, (Natural)obj1);
        }

    }
);
    public static final F bigIntegerValue = new F() {

        public BigInteger f(Natural n)
        {
            return n.bigIntegerValue();
        }

        public volatile Object f(Object obj)
        {
            return f((Natural)obj);
        }

    }
;

}
