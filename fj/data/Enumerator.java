// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Enumerator.java

package fj.data;

import fj.*;
import java.math.BigDecimal;
import java.math.BigInteger;

// Referenced classes of package fj.data:
//            Option, Stream, Natural

public final class Enumerator
{

    private Enumerator(F successor, F predecessor, Option max, Option min, Ord order, F plus)
    {
        this.successor = successor;
        this.predecessor = predecessor;
        this.max = max;
        this.min = min;
        this.order = order;
        this.plus = plus;
    }

    public F successor()
    {
        return successor;
    }

    public Option successor(Object a)
    {
        return (Option)successor.f(a);
    }

    public F predecessor()
    {
        return predecessor;
    }

    public Option predecessor(Object a)
    {
        return (Option)predecessor.f(a);
    }

    public Option max()
    {
        return max;
    }

    public Option min()
    {
        return min;
    }

    public F plus()
    {
        return plus;
    }

    public F plus(Object a)
    {
        return (F)plus.f(a);
    }

    public F plus(long l)
    {
        return (F)Function.flip(plus).f(Long.valueOf(l));
    }

    public Option plus(Object a, long l)
    {
        return (Option)((F)plus.f(a)).f(Long.valueOf(l));
    }

    public Ord order()
    {
        return order;
    }

    public Enumerator xmap(final F f, F g)
    {
        F of = new F() {

            public Option f(Option o)
            {
                return o.map(f);
            }

            public volatile Object f(Object obj)
            {
                return f((Option)obj);
            }

            final F val$f;
            final Enumerator this$0;

            
            {
                this.this$0 = Enumerator.this;
                f = f1;
                super();
            }
        }
;
        return enumerator(Function.compose(Function.compose(of, successor), g), Function.compose(Function.compose(of, predecessor), g), max.map(f), min.map(f), order.comap(g), Function.compose(Function.compose((F)Function.compose().f(of), plus), g));
    }

    public Stream toStream(Object a)
    {
        F id = Function.identity();
        return Stream.fromFunction(this, id, a);
    }

    public Enumerator setMin(Option min)
    {
        return enumerator(successor, predecessor, max, min, order, plus);
    }

    public Enumerator setMax(Option max)
    {
        return enumerator(successor, predecessor, max, min, order, plus);
    }

    public static Enumerator enumerator(F successor, F predecessor, Option max, Option min, Ord order, F plus)
    {
        return new Enumerator(successor, predecessor, max, min, order, plus);
    }

    public static Enumerator enumerator(F successor, F predecessor, Option max, Option min, Ord order)
    {
        return new Enumerator(successor, predecessor, max, min, order, Function.curry(new F2(predecessor, successor) {

            public Option f(Object a, Long l)
            {
                if(l.longValue() == 0L)
                    return Option.some(a);
                Object aa;
                if(l.longValue() < 0L)
                {
                    aa = a;
                    for(long x = l.longValue(); x < 0L; x++)
                    {
                        Option s = (Option)predecessor.f(aa);
                        if(s.isNone())
                            return Option.none();
                        aa = s.some();
                    }

                    return Option.some(aa);
                }
                aa = a;
                for(long x = l.longValue(); x > 0L; x--)
                {
                    Option s = (Option)successor.f(aa);
                    if(s.isNone())
                        return Option.none();
                    aa = s.some();
                }

                return Option.some(aa);
            }

            public volatile Object f(Object obj, Object obj1)
            {
                return f(obj, (Long)obj1);
            }

            final F val$predecessor;
            final F val$successor;

            
            {
                predecessor = f1;
                successor = f2;
                super();
            }
        }
));
    }

    private final F successor;
    private final F predecessor;
    private final Option max;
    private final Option min;
    private final Ord order;
    private final F plus;
    public static final Enumerator booleanEnumerator;
    public static final Enumerator byteEnumerator;
    public static final Enumerator charEnumerator;
    public static final Enumerator doubleEnumerator;
    public static final Enumerator floatEnumerator;
    public static final Enumerator intEnumerator;
    public static final Enumerator bigintEnumerator;
    public static final Enumerator bigdecimalEnumerator;
    public static final Enumerator longEnumerator;
    public static final Enumerator shortEnumerator;
    public static final Enumerator orderingEnumerator;
    public static final Enumerator naturalEnumerator;

    static 
    {
        booleanEnumerator = enumerator(new F() {

            public Option f(Boolean b)
            {
                return b.booleanValue() ? Option.none() : Option.some(Boolean.valueOf(true));
            }

            public volatile Object f(Object obj)
            {
                return f((Boolean)obj);
            }

        }
, new F() {

            public Option f(Boolean b)
            {
                return b.booleanValue() ? Option.some(Boolean.valueOf(false)) : Option.none();
            }

            public volatile Object f(Object obj)
            {
                return f((Boolean)obj);
            }

        }
, Option.some(Boolean.valueOf(true)), Option.some(Boolean.valueOf(false)), Ord.booleanOrd);
        byteEnumerator = enumerator(new F() {

            public Option f(Byte b)
            {
                return b.byteValue() != 127 ? Option.some(Byte.valueOf((byte)(b.byteValue() + 1))) : Option.none();
            }

            public volatile Object f(Object obj)
            {
                return f((Byte)obj);
            }

        }
, new F() {

            public Option f(Byte b)
            {
                return b.byteValue() != -128 ? Option.some(Byte.valueOf((byte)(b.byteValue() - 1))) : Option.none();
            }

            public volatile Object f(Object obj)
            {
                return f((Byte)obj);
            }

        }
, Option.some(Byte.valueOf((byte)127)), Option.some(Byte.valueOf((byte)-128)), Ord.byteOrd);
        charEnumerator = enumerator(new F() {

            public Option f(Character c)
            {
                return c.charValue() != '\uFFFF' ? Option.some(Character.valueOf((char)(c.charValue() + 1))) : Option.none();
            }

            public volatile Object f(Object obj)
            {
                return f((Character)obj);
            }

        }
, new F() {

            public Option f(Character c)
            {
                return c.charValue() != 0 ? Option.some(Character.valueOf((char)(c.charValue() - 1))) : Option.none();
            }

            public volatile Object f(Object obj)
            {
                return f((Character)obj);
            }

        }
, Option.some(Character.valueOf('\uFFFF')), Option.some(Character.valueOf('\0')), Ord.charOrd);
        doubleEnumerator = enumerator(new F() {

            public Option f(Double d)
            {
                return d.doubleValue() != 1.7976931348623157E+308D ? Option.some(Double.valueOf(d.doubleValue() + 1.0D)) : Option.none();
            }

            public volatile Object f(Object obj)
            {
                return f((Double)obj);
            }

        }
, new F() {

            public Option f(Double d)
            {
                return d.doubleValue() != 4.9406564584124654E-324D ? Option.some(Double.valueOf(d.doubleValue() - 1.0D)) : Option.none();
            }

            public volatile Object f(Object obj)
            {
                return f((Double)obj);
            }

        }
, Option.some(Double.valueOf(1.7976931348623157E+308D)), Option.some(Double.valueOf(4.9406564584124654E-324D)), Ord.doubleOrd);
        floatEnumerator = enumerator(new F() {

            public Option f(Float f)
            {
                return f.floatValue() != 3.402823E+038F ? Option.some(Float.valueOf(f.floatValue() + 1.0F)) : Option.none();
            }

            public volatile Object f(Object obj)
            {
                return f((Float)obj);
            }

        }
, new F() {

            public Option f(Float f)
            {
                return f.floatValue() != 1.401298E-045F ? Option.some(Float.valueOf(f.floatValue() - 1.0F)) : Option.none();
            }

            public volatile Object f(Object obj)
            {
                return f((Float)obj);
            }

        }
, Option.some(Float.valueOf(3.402823E+038F)), Option.some(Float.valueOf(1.401298E-045F)), Ord.floatOrd);
        intEnumerator = enumerator(new F() {

            public Option f(Integer i)
            {
                return i.intValue() != 0x7fffffff ? Option.some(Integer.valueOf(i.intValue() + 1)) : Option.none();
            }

            public volatile Object f(Object obj)
            {
                return f((Integer)obj);
            }

        }
, new F() {

            public Option f(Integer i)
            {
                return i.intValue() != 0x80000000 ? Option.some(Integer.valueOf(i.intValue() - 1)) : Option.none();
            }

            public volatile Object f(Object obj)
            {
                return f((Integer)obj);
            }

        }
, Option.some(Integer.valueOf(0x7fffffff)), Option.some(Integer.valueOf(0x80000000)), Ord.intOrd);
        bigintEnumerator = enumerator(new F() {

            public Option f(BigInteger i)
            {
                return Option.some(i.add(BigInteger.ONE));
            }

            public volatile Object f(Object obj)
            {
                return f((BigInteger)obj);
            }

        }
, new F() {

            public Option f(BigInteger i)
            {
                return Option.some(i.subtract(BigInteger.ONE));
            }

            public volatile Object f(Object obj)
            {
                return f((BigInteger)obj);
            }

        }
, Option.none(), Option.none(), Ord.bigintOrd, Function.curry(new F2() {

            public Option f(BigInteger i, Long l)
            {
                return Option.some(i.add(BigInteger.valueOf(l.longValue())));
            }

            public volatile Object f(Object obj, Object obj1)
            {
                return f((BigInteger)obj, (Long)obj1);
            }

        }
));
        bigdecimalEnumerator = enumerator(new F() {

            public Option f(BigDecimal i)
            {
                return Option.some(i.add(BigDecimal.ONE));
            }

            public volatile Object f(Object obj)
            {
                return f((BigDecimal)obj);
            }

        }
, new F() {

            public Option f(BigDecimal i)
            {
                return Option.some(i.subtract(BigDecimal.ONE));
            }

            public volatile Object f(Object obj)
            {
                return f((BigDecimal)obj);
            }

        }
, Option.none(), Option.none(), Ord.bigdecimalOrd, Function.curry(new F2() {

            public Option f(BigDecimal d, Long l)
            {
                return Option.some(d.add(BigDecimal.valueOf(l.longValue())));
            }

            public volatile Object f(Object obj, Object obj1)
            {
                return f((BigDecimal)obj, (Long)obj1);
            }

        }
));
        longEnumerator = enumerator(new F() {

            public Option f(Long i)
            {
                return i.longValue() != 0x7fffffffffffffffL ? Option.some(Long.valueOf(i.longValue() + 1L)) : Option.none();
            }

            public volatile Object f(Object obj)
            {
                return f((Long)obj);
            }

        }
, new F() {

            public Option f(Long i)
            {
                return i.longValue() != 0x8000000000000000L ? Option.some(Long.valueOf(i.longValue() - 1L)) : Option.none();
            }

            public volatile Object f(Object obj)
            {
                return f((Long)obj);
            }

        }
, Option.some(Long.valueOf(0x7fffffffffffffffL)), Option.some(Long.valueOf(0x8000000000000000L)), Ord.longOrd);
        shortEnumerator = enumerator(new F() {

            public Option f(Short i)
            {
                return i.shortValue() != 32767 ? Option.some(Short.valueOf((short)(i.shortValue() + 1))) : Option.none();
            }

            public volatile Object f(Object obj)
            {
                return f((Short)obj);
            }

        }
, new F() {

            public Option f(Short i)
            {
                return i.shortValue() != -32768 ? Option.some(Short.valueOf((short)(i.shortValue() - 1))) : Option.none();
            }

            public volatile Object f(Object obj)
            {
                return f((Short)obj);
            }

        }
, Option.some(Short.valueOf((short)32767)), Option.some(Short.valueOf((short)-32768)), Ord.shortOrd);
        orderingEnumerator = enumerator(new F() {

            public Option f(Ordering o)
            {
                return o != Ordering.LT ? o != Ordering.EQ ? Option.none() : Option.some(Ordering.GT) : Option.some(Ordering.EQ);
            }

            public volatile Object f(Object obj)
            {
                return f((Ordering)obj);
            }

        }
, new F() {

            public Option f(Ordering o)
            {
                return o != Ordering.GT ? o != Ordering.EQ ? Option.none() : Option.some(Ordering.LT) : Option.some(Ordering.EQ);
            }

            public volatile Object f(Object obj)
            {
                return f((Ordering)obj);
            }

        }
, Option.some(Ordering.GT), Option.some(Ordering.LT), Ord.orderingOrd);
        naturalEnumerator = enumerator(new F() {

            public Option f(Natural n)
            {
                return Option.some(n.succ());
            }

            public volatile Object f(Object obj)
            {
                return f((Natural)obj);
            }

        }
, new F() {

            public Option f(Natural n)
            {
                return n.pred();
            }

            public volatile Object f(Object obj)
            {
                return f((Natural)obj);
            }

        }
, Option.none(), Option.some(Natural.ZERO), Ord.naturalOrd, Function.curry(new F2() {

            public Option f(Natural n, Long l)
            {
                return Option.some(n).apply(Natural.natural(l.longValue()).map(Function.curry(new F2() {

                    public Natural f(Natural n1, Natural n2)
                    {
                        return n1.add(n2);
                    }

                    public volatile Object f(Object obj, Object obj1)
                    {
                        return f((Natural)obj, (Natural)obj1);
                    }

                    final _cls29 this$0;

                    
                    {
                        this.this$0 = _cls29.this;
                        super();
                    }
                }
)));
            }

            public volatile Object f(Object obj, Object obj1)
            {
                return f((Natural)obj, (Long)obj1);
            }

        }
));
    }
}
