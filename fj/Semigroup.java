// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Semigroup.java

package fj;

import fj.data.Array;
import fj.data.List;
import fj.data.Natural;
import fj.data.NonEmptyList;
import fj.data.Option;
import fj.data.Set;
import fj.data.Stream;
import java.math.BigDecimal;
import java.math.BigInteger;

// Referenced classes of package fj:
//            F, Function, Ord, F2, 
//            Unit, P2, P1

public final class Semigroup
{

    private Semigroup(F sum)
    {
        this.sum = sum;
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

    public static Semigroup semigroup(F sum)
    {
        return new Semigroup(sum);
    }

    public static Semigroup semigroup(F2 sum)
    {
        return new Semigroup(Function.curry(sum));
    }

    public static Semigroup functionSemigroup(Semigroup sb)
    {
        return semigroup(new F2(sb) {

            public F f(final F a1, final F a2)
            {
                return new F() {

                    public Object f(Object a)
                    {
                        return sb.sum(a1.f(a), a2.f(a));
                    }

                    final F val$a1;
                    final F val$a2;
                    final _cls19 this$0;

                    
                    {
                        this.this$0 = _cls19.this;
                        a1 = f1;
                        a2 = f2;
                        super();
                    }
                }
;
            }

            public volatile Object f(Object obj, Object obj1)
            {
                return f((F)obj, (F)obj1);
            }

            final Semigroup val$sb;

            
            {
                sb = semigroup1;
                super();
            }
        }
);
    }

    public static Semigroup listSemigroup()
    {
        return semigroup(new F2() {

            public List f(List a1, List a2)
            {
                return a1.append(a2);
            }

            public volatile Object f(Object obj, Object obj1)
            {
                return f((List)obj, (List)obj1);
            }

        }
);
    }

    public static Semigroup nonEmptyListSemigroup()
    {
        return semigroup(new F2() {

            public NonEmptyList f(NonEmptyList a1, NonEmptyList a2)
            {
                return a1.append(a2);
            }

            public volatile Object f(Object obj, Object obj1)
            {
                return f((NonEmptyList)obj, (NonEmptyList)obj1);
            }

        }
);
    }

    public static Semigroup optionSemigroup()
    {
        return semigroup(new F2() {

            public Option f(Option a1, Option a2)
            {
                return a1.isSome() ? a1 : a2;
            }

            public volatile Object f(Object obj, Object obj1)
            {
                return f((Option)obj, (Option)obj1);
            }

        }
);
    }

    public static Semigroup firstOptionSemigroup()
    {
        return semigroup(new F2() {

            public Option f(Option a1, Option a2)
            {
                return a1.orElse(a2);
            }

            public volatile Object f(Object obj, Object obj1)
            {
                return f((Option)obj, (Option)obj1);
            }

        }
);
    }

    public static Semigroup lastOptionSemigroup()
    {
        return semigroup(new F2() {

            public Option f(Option a1, Option a2)
            {
                return a2.orElse(a1);
            }

            public volatile Object f(Object obj, Object obj1)
            {
                return f((Option)obj, (Option)obj1);
            }

        }
);
    }

    public static Semigroup streamSemigroup()
    {
        return semigroup(new F2() {

            public Stream f(Stream a1, Stream a2)
            {
                return a1.append(a2);
            }

            public volatile Object f(Object obj, Object obj1)
            {
                return f((Stream)obj, (Stream)obj1);
            }

        }
);
    }

    public static Semigroup arraySemigroup()
    {
        return semigroup(new F2() {

            public Array f(Array a1, Array a2)
            {
                return a1.append(a2);
            }

            public volatile Object f(Object obj, Object obj1)
            {
                return f((Array)obj, (Array)obj1);
            }

        }
);
    }

    public static Semigroup p1Semigroup(Semigroup sa)
    {
        return semigroup(new F2(sa) {

            public P1 f(final P1 a1, final P1 a2)
            {
                return new P1() {

                    public Object _1()
                    {
                        return sa.sum(a1._1(), a2._1());
                    }

                    final P1 val$a1;
                    final P1 val$a2;
                    final _cls27 this$0;

                    
                    {
                        this.this$0 = _cls27.this;
                        a1 = p1;
                        a2 = p1_1;
                        super();
                    }
                }
;
            }

            public volatile Object f(Object obj, Object obj1)
            {
                return f((P1)obj, (P1)obj1);
            }

            final Semigroup val$sa;

            
            {
                sa = semigroup1;
                super();
            }
        }
);
    }

    public static Semigroup p2Semigroup(Semigroup sa, Semigroup sb)
    {
        return semigroup(new F2(sa, sb) {

            public P2 f(final P2 a1, final P2 a2)
            {
                return new P2() {

                    public Object _1()
                    {
                        return sa.sum(a1._1(), a2._1());
                    }

                    public Object _2()
                    {
                        return sb.sum(a1._2(), a2._2());
                    }

                    final P2 val$a1;
                    final P2 val$a2;
                    final _cls28 this$0;

                    
                    {
                        this.this$0 = _cls28.this;
                        a1 = p2;
                        a2 = p2_1;
                        super();
                    }
                }
;
            }

            public volatile Object f(Object obj, Object obj1)
            {
                return f((P2)obj, (P2)obj1);
            }

            final Semigroup val$sa;
            final Semigroup val$sb;

            
            {
                sa = semigroup1;
                sb = semigroup2;
                super();
            }
        }
);
    }

    public static Semigroup setSemigroup()
    {
        return semigroup(new F2() {

            public Set f(Set a, Set b)
            {
                return a.union(b);
            }

            public volatile Object f(Object obj, Object obj1)
            {
                return f((Set)obj, (Set)obj1);
            }

        }
);
    }

    private final F sum;
    public static final Semigroup intAdditionSemigroup = semigroup(new F2() {

        public Integer f(Integer i1, Integer i2)
        {
            return Integer.valueOf(i1.intValue() + i2.intValue());
        }

        public volatile Object f(Object obj, Object obj1)
        {
            return f((Integer)obj, (Integer)obj1);
        }

    }
);
    public static final Semigroup doubleAdditionSemigroup = semigroup(new F2() {

        public Double f(Double d1, Double d2)
        {
            return Double.valueOf(d1.doubleValue() + d2.doubleValue());
        }

        public volatile Object f(Object obj, Object obj1)
        {
            return f((Double)obj, (Double)obj1);
        }

    }
);
    public static final Semigroup intMultiplicationSemigroup = semigroup(new F2() {

        public Integer f(Integer i1, Integer i2)
        {
            return Integer.valueOf(i1.intValue() * i2.intValue());
        }

        public volatile Object f(Object obj, Object obj1)
        {
            return f((Integer)obj, (Integer)obj1);
        }

    }
);
    public static final Semigroup doubleMultiplicationSemigroup = semigroup(new F2() {

        public Double f(Double d1, Double d2)
        {
            return Double.valueOf(d1.doubleValue() * d2.doubleValue());
        }

        public volatile Object f(Object obj, Object obj1)
        {
            return f((Double)obj, (Double)obj1);
        }

    }
);
    public static final Semigroup intMaximumSemigroup;
    public static final Semigroup intMinimumSemigroup;
    public static final Semigroup bigintAdditionSemigroup = semigroup(new F2() {

        public BigInteger f(BigInteger i1, BigInteger i2)
        {
            return i1.add(i2);
        }

        public volatile Object f(Object obj, Object obj1)
        {
            return f((BigInteger)obj, (BigInteger)obj1);
        }

    }
);
    public static final Semigroup bigintMultiplicationSemigroup = semigroup(new F2() {

        public BigInteger f(BigInteger i1, BigInteger i2)
        {
            return i1.multiply(i2);
        }

        public volatile Object f(Object obj, Object obj1)
        {
            return f((BigInteger)obj, (BigInteger)obj1);
        }

    }
);
    public static final Semigroup bigintMaximumSemigroup;
    public static final Semigroup bigintMinimumSemigroup;
    public static final Semigroup bigdecimalAdditionSemigroup = semigroup(new F2() {

        public BigDecimal f(BigDecimal i1, BigDecimal i2)
        {
            return i1.add(i2);
        }

        public volatile Object f(Object obj, Object obj1)
        {
            return f((BigDecimal)obj, (BigDecimal)obj1);
        }

    }
);
    public static final Semigroup bigdecimalMultiplicationSemigroup = semigroup(new F2() {

        public BigDecimal f(BigDecimal i1, BigDecimal i2)
        {
            return i1.multiply(i2);
        }

        public volatile Object f(Object obj, Object obj1)
        {
            return f((BigDecimal)obj, (BigDecimal)obj1);
        }

    }
);
    public static final Semigroup bigDecimalMaximumSemigroup;
    public static final Semigroup bigDecimalMinimumSemigroup;
    public static final Semigroup naturalMultiplicationSemigroup = semigroup(new F2() {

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
    public static final Semigroup naturalAdditionSemigroup = semigroup(new F2() {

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
    public static final Semigroup naturalMaximumSemigroup;
    public static final Semigroup naturalMinimumSemigroup;
    public static final Semigroup longAdditionSemigroup = semigroup(new F2() {

        public Long f(Long x, Long y)
        {
            return Long.valueOf(x.longValue() + y.longValue());
        }

        public volatile Object f(Object obj, Object obj1)
        {
            return f((Long)obj, (Long)obj1);
        }

    }
);
    public static final Semigroup longMultiplicationSemigroup = semigroup(new F2() {

        public Long f(Long x, Long y)
        {
            return Long.valueOf(x.longValue() * y.longValue());
        }

        public volatile Object f(Object obj, Object obj1)
        {
            return f((Long)obj, (Long)obj1);
        }

    }
);
    public static final Semigroup longMaximumSemigroup;
    public static final Semigroup longMinimumSemigroup;
    public static final Semigroup disjunctionSemigroup = semigroup(new F2() {

        public Boolean f(Boolean b1, Boolean b2)
        {
            return Boolean.valueOf(b1.booleanValue() || b2.booleanValue());
        }

        public volatile Object f(Object obj, Object obj1)
        {
            return f((Boolean)obj, (Boolean)obj1);
        }

    }
);
    public static final Semigroup exclusiveDisjunctionSemiGroup = semigroup(new F2() {

        public Boolean f(Boolean p, Boolean q)
        {
            return Boolean.valueOf(p.booleanValue() && !q.booleanValue() || !p.booleanValue() && q.booleanValue());
        }

        public volatile Object f(Object obj, Object obj1)
        {
            return f((Boolean)obj, (Boolean)obj1);
        }

    }
);
    public static final Semigroup conjunctionSemigroup = semigroup(new F2() {

        public Boolean f(Boolean b1, Boolean b2)
        {
            return Boolean.valueOf(b1.booleanValue() && b2.booleanValue());
        }

        public volatile Object f(Object obj, Object obj1)
        {
            return f((Boolean)obj, (Boolean)obj1);
        }

    }
);
    public static final Semigroup stringSemigroup = semigroup(new F2() {

        public String f(String s1, String s2)
        {
            return (new StringBuilder()).append(s1).append(s2).toString();
        }

        public volatile Object f(Object obj, Object obj1)
        {
            return f((String)obj, (String)obj1);
        }

    }
);
    public static final Semigroup stringBufferSemigroup = semigroup(new F2() {

        public StringBuffer f(StringBuffer s1, StringBuffer s2)
        {
            return (new StringBuffer(s1)).append(s2);
        }

        public volatile Object f(Object obj, Object obj1)
        {
            return f((StringBuffer)obj, (StringBuffer)obj1);
        }

    }
);
    public static final Semigroup stringBuilderSemigroup = semigroup(new F2() {

        public StringBuilder f(StringBuilder s1, StringBuilder s2)
        {
            return (new StringBuilder(s1)).append(s2);
        }

        public volatile Object f(Object obj, Object obj1)
        {
            return f((StringBuilder)obj, (StringBuilder)obj1);
        }

    }
);
    public static final Semigroup unitSemigroup = semigroup(new F2() {

        public Unit f(Unit u1, Unit u2)
        {
            return Unit.unit();
        }

        public volatile Object f(Object obj, Object obj1)
        {
            return f((Unit)obj, (Unit)obj1);
        }

    }
);

    static 
    {
        intMaximumSemigroup = semigroup(Ord.intOrd.max);
        intMinimumSemigroup = semigroup(Ord.intOrd.min);
        bigintMaximumSemigroup = semigroup(Ord.bigintOrd.max);
        bigintMinimumSemigroup = semigroup(Ord.bigintOrd.min);
        bigDecimalMaximumSemigroup = semigroup(Ord.bigdecimalOrd.max);
        bigDecimalMinimumSemigroup = semigroup(Ord.bigdecimalOrd.min);
        naturalMaximumSemigroup = semigroup(Ord.naturalOrd.max);
        naturalMinimumSemigroup = semigroup(Ord.naturalOrd.min);
        longMaximumSemigroup = semigroup(Ord.longOrd.max);
        longMinimumSemigroup = semigroup(Ord.longOrd.min);
    }
}
