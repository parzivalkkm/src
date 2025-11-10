// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Monoid.java

package fj;

import fj.data.Array;
import fj.data.List;
import fj.data.Natural;
import fj.data.Option;
import fj.data.Set;
import fj.data.Stream;
import java.math.BigDecimal;
import java.math.BigInteger;

// Referenced classes of package fj:
//            Semigroup, F, Function, F2, 
//            Ord, P1

public final class Monoid
{

    private Monoid(F sum, Object zero)
    {
        this.sum = sum;
        this.zero = zero;
    }

    public Semigroup semigroup()
    {
        return Semigroup.semigroup(sum);
    }

    public Object sum(Object a1, Object a2)
    {
        return ((F)sum.f(a1)).f(a2);
    }

    public F sum(Object a1)
    {
        return (F)sum.f(a1);
    }

    public F sum()
    {
        return sum;
    }

    public Object zero()
    {
        return zero;
    }

    public Object sumRight(List as)
    {
        return as.foldRight(sum, zero);
    }

    public Object sumRight(Stream as)
    {
        return as.foldRight(new F2() {

            public Object f(Object a, P1 ap1)
            {
                return sum(a, ap1._1());
            }

            public volatile Object f(Object obj, Object obj1)
            {
                return f(obj, (P1)obj1);
            }

            final Monoid this$0;

            
            {
                this.this$0 = Monoid.this;
                super();
            }
        }
, zero);
    }

    public Object sumLeft(List as)
    {
        return as.foldLeft(sum, zero);
    }

    public Object sumLeft(Stream as)
    {
        return as.foldLeft(sum, zero);
    }

    public F sumLeft()
    {
        return new F() {

            public Object f(List as)
            {
                return sumLeft(as);
            }

            public volatile Object f(Object obj)
            {
                return f((List)obj);
            }

            final Monoid this$0;

            
            {
                this.this$0 = Monoid.this;
                super();
            }
        }
;
    }

    public F sumRight()
    {
        return new F() {

            public Object f(List as)
            {
                return sumRight(as);
            }

            public volatile Object f(Object obj)
            {
                return f((List)obj);
            }

            final Monoid this$0;

            
            {
                this.this$0 = Monoid.this;
                super();
            }
        }
;
    }

    public F sumLeftS()
    {
        return new F() {

            public Object f(Stream as)
            {
                return sumLeft(as);
            }

            public volatile Object f(Object obj)
            {
                return f((Stream)obj);
            }

            final Monoid this$0;

            
            {
                this.this$0 = Monoid.this;
                super();
            }
        }
;
    }

    public Object join(Iterable as, Object a)
    {
        Stream s = Stream.iterableStream(as);
        return s.isEmpty() ? zero : s.foldLeft1(Function.compose(sum, (F)Function.flip(sum).f(a)));
    }

    public static Monoid monoid(F sum, Object zero)
    {
        return new Monoid(sum, zero);
    }

    public static Monoid monoid(F2 sum, Object zero)
    {
        return new Monoid(Function.curry(sum), zero);
    }

    public static Monoid monoid(Semigroup s, Object zero)
    {
        return new Monoid(s.sum(), zero);
    }

    public static Monoid functionMonoid(Monoid mb)
    {
        return monoid(Semigroup.functionSemigroup(mb.semigroup()), Function.constant(mb.zero));
    }

    public static Monoid listMonoid()
    {
        return monoid(Semigroup.listSemigroup(), List.nil());
    }

    public static Monoid optionMonoid()
    {
        return monoid(Semigroup.optionSemigroup(), Option.none());
    }

    public static Monoid firstOptionMonoid()
    {
        return monoid(Semigroup.firstOptionSemigroup(), Option.none());
    }

    public static Monoid lastOptionMonoid()
    {
        return monoid(Semigroup.lastOptionSemigroup(), Option.none());
    }

    public static Monoid streamMonoid()
    {
        return monoid(Semigroup.streamSemigroup(), Stream.nil());
    }

    public static Monoid arrayMonoid()
    {
        return monoid(Semigroup.arraySemigroup(), Array.empty());
    }

    public static Monoid setMonoid(Ord o)
    {
        return monoid(Semigroup.setSemigroup(), Set.empty(o));
    }

    private final F sum;
    private final Object zero;
    public static final Monoid intAdditionMonoid;
    public static final Monoid intMultiplicationMonoid;
    public static final Monoid doubleAdditionMonoid;
    public static final Monoid doubleMultiplicationMonoid;
    public static final Monoid bigintAdditionMonoid;
    public static final Monoid bigintMultiplicationMonoid;
    public static final Monoid bigdecimalAdditionMonoid;
    public static final Monoid bigdecimalMultiplicationMonoid;
    public static final Monoid naturalAdditionMonoid;
    public static final Monoid naturalMultiplicationMonoid;
    public static final Monoid longAdditionMonoid;
    public static final Monoid longMultiplicationMonoid;
    public static final Monoid disjunctionMonoid;
    public static final Monoid exclusiveDisjunctionMonoid;
    public static final Monoid conjunctionMonoid;
    public static final Monoid stringMonoid;
    public static final Monoid stringBufferMonoid;
    public static final Monoid stringBuilderMonoid;

    static 
    {
        intAdditionMonoid = monoid(Semigroup.intAdditionSemigroup, Integer.valueOf(0));
        intMultiplicationMonoid = monoid(Semigroup.intMultiplicationSemigroup, Integer.valueOf(1));
        doubleAdditionMonoid = monoid(Semigroup.doubleAdditionSemigroup, Double.valueOf(0.0D));
        doubleMultiplicationMonoid = monoid(Semigroup.doubleMultiplicationSemigroup, Double.valueOf(1.0D));
        bigintAdditionMonoid = monoid(Semigroup.bigintAdditionSemigroup, BigInteger.ZERO);
        bigintMultiplicationMonoid = monoid(Semigroup.bigintMultiplicationSemigroup, BigInteger.ONE);
        bigdecimalAdditionMonoid = monoid(Semigroup.bigdecimalAdditionSemigroup, BigDecimal.ZERO);
        bigdecimalMultiplicationMonoid = monoid(Semigroup.bigdecimalMultiplicationSemigroup, BigDecimal.ONE);
        naturalAdditionMonoid = monoid(Semigroup.naturalAdditionSemigroup, Natural.ZERO);
        naturalMultiplicationMonoid = monoid(Semigroup.naturalMultiplicationSemigroup, Natural.ONE);
        longAdditionMonoid = monoid(Semigroup.longAdditionSemigroup, Long.valueOf(0L));
        longMultiplicationMonoid = monoid(Semigroup.longMultiplicationSemigroup, Long.valueOf(1L));
        disjunctionMonoid = monoid(Semigroup.disjunctionSemigroup, Boolean.valueOf(false));
        exclusiveDisjunctionMonoid = monoid(Semigroup.exclusiveDisjunctionSemiGroup, Boolean.valueOf(false));
        conjunctionMonoid = monoid(Semigroup.conjunctionSemigroup, Boolean.valueOf(true));
        stringMonoid = monoid(Semigroup.stringSemigroup, "");
        stringBufferMonoid = monoid(Semigroup.stringBufferSemigroup, new StringBuffer());
        stringBuilderMonoid = monoid(Semigroup.stringBuilderSemigroup, new StringBuilder());
    }
}
