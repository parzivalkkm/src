// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Shrink.java

package fj.test;

import fj.F;
import fj.Function;
import fj.P;
import fj.P1;
import fj.P2;
import fj.P3;
import fj.P4;
import fj.P5;
import fj.P6;
import fj.P7;
import fj.P8;
import fj.Primitive;
import fj.data.Array;
import fj.data.Conversions;
import fj.data.Either;
import fj.data.Java;
import fj.data.List;
import fj.data.Option;
import fj.data.Stream;
import java.lang.invoke.MethodHandles;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.sql.Date;
import java.sql.Time;
import java.sql.Timestamp;
import java.util.Calendar;
import java.util.EnumMap;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Properties;
import java.util.Set;
import java.util.TreeMap;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;

public final class Shrink
{

    private Shrink(F f)
    {
        this.f = f;
    }

    public Stream shrink(Object a)
    {
        return (Stream)f.f(a);
    }

    public Shrink map(final F f, final F g)
    {
        return new Shrink(new F() {

            public Stream f(Object b)
            {
                return ((Stream)Shrink.this.f.f(g.f(b))).map(f);
            }

            public volatile Object f(Object obj)
            {
                return f(obj);
            }

            final F val$g;
            final F val$f;
            final Shrink this$0;

            
            {
                this.this$0 = Shrink.this;
                g = f1;
                f = f2;
                super();
            }
        }
);
    }

    public static Shrink shrink(F f)
    {
        return new Shrink(f);
    }

    public static Shrink empty()
    {
        return new Shrink(new F() {

            public Stream f(Object a)
            {
                return Stream.nil();
            }

            public volatile Object f(Object obj)
            {
                return f(obj);
            }

        }
);
    }

    public static Shrink shrinkOption(Shrink sa)
    {
        return new Shrink(new F(sa) {

            public Stream f(final Option o)
            {
                return o.isNone() ? Stream.nil() : Stream.cons(Option.none(), new P1() {

                    public Stream _1()
                    {
                        return sa.shrink(o.some()).map(Option.some_());
                    }

                    public volatile Object _1()
                    {
                        return _1();
                    }

                    final Option val$o;
                    final _cls4 this$0;

                    
                    {
                        this.this$0 = _cls4.this;
                        o = option;
                        super();
                    }
                }
);
            }

            public volatile Object f(Object obj)
            {
                return f((Option)obj);
            }

            final Shrink val$sa;

            
            {
                sa = shrink1;
                super();
            }
        }
);
    }

    public static Shrink shrinkEither(Shrink sa, Shrink sb)
    {
        return new Shrink(new F(sa, sb) {

            public Stream f(Either e)
            {
                return e.isLeft() ? sa.shrink(e.left().value()).map(Either.left_()) : sb.shrink(e.right().value()).map(Either.right_());
            }

            public volatile Object f(Object obj)
            {
                return f((Either)obj);
            }

            final Shrink val$sa;
            final Shrink val$sb;

            
            {
                sa = shrink1;
                sb = shrink2;
                super();
            }
        }
);
    }

    public static Shrink shrinkList(Shrink sa)
    {
        return new Shrink(new F(sa) {

            public Stream f(List as)
            {
                final class _cls1Util
                {

                    Stream removeChunks(int n, final List as)
                    {
                        if(as.isEmpty())
                            return Stream.nil();
                        if(as.tail().isEmpty())
                        {
                            return Stream.cons(List.nil(), Stream.nil_());
                        } else
                        {
                            final int n1 = n / 2;
                            final int n2 = n - n1;
                            final List as1 = as.take(n1);
                            final F isNotEmpty = List.isNotEmpty_();
                            return Stream.cons(as1, new P1() {

                                public Stream _1()
                                {
                                    final List as2 = as.drop(n1);
                                    return Stream.cons(as2, new P1() {

                                        public Stream _1()
                                        {
                                            return removeChunks(n1, as1).filter(isNotEmpty).map(new F() {

                                                public List f(List aas)
                                                {
                                                    return aas.append(as2);
                                                }

                                                public volatile Object f(Object obj)
                                                {
                                                    return f((List)obj);
                                                }

                                                final _cls1 this$2;

                            
                            {
                                this.this$2 = _cls1.this;
                                super();
                            }
                                            }
).interleave(removeChunks(n2, as2).filter(isNotEmpty).map(new F() {

                                                public List f(List aas)
                                                {
                                                    return as1.append(aas);
                                                }

                                                public volatile Object f(Object obj)
                                                {
                                                    return f((List)obj);
                                                }

                                                final _cls1 this$2;

                            
                            {
                                this.this$2 = _cls1.this;
                                super();
                            }
                                            }
));
                                        }

                                        public volatile Object _1()
                                        {
                                            return _1();
                                        }

                                        final List val$as2;
                                        final _cls1 this$1;

                        
                        {
                            this.this$1 = _cls1.this;
                            as2 = list;
                            super();
                        }
                                    }
);
                                }

                                public volatile Object _1()
                                {
                                    return _1();
                                }

                                final List val$as;
                                final int val$n1;
                                final List val$as1;
                                final F val$isNotEmpty;
                                final int val$n2;
                                final _cls1Util this$0;

                    
                    {
                        this.this$0 = _cls1Util.this;
                        as = list;
                        n1 = i;
                        as1 = list1;
                        isNotEmpty = f1;
                        n2 = j;
                        super();
                    }
                            }
);
                        }
                    }

                    Stream shrinkOne(final List as)
                    {
                        if(as.isEmpty())
                            return Stream.nil();
                        else
                            return sa.shrink(as.head()).map(new F() {

                                public List f(Object a)
                                {
                                    return as.tail().cons(a);
                                }

                                public volatile Object f(Object obj)
                                {
                                    return f(obj);
                                }

                                final List val$as;
                                final _cls1Util this$0;

                    
                    {
                        this.this$0 = _cls1Util.this;
                        as = list;
                        super();
                    }
                            }
).append(shrinkOne(as.tail()).map(new F() {

                                public List f(List aas)
                                {
                                    return aas.cons(as.head());
                                }

                                public volatile Object f(Object obj)
                                {
                                    return f((List)obj);
                                }

                                final List val$as;
                                final _cls1Util this$0;

                    
                    {
                        this.this$0 = _cls1Util.this;
                        as = list;
                        super();
                    }
                            }
));
                    }

                    final Shrink val$sa;

            _cls1Util()
            {
                sa = shrink1;
                super();
            }
                }

                _cls1Util u = new _cls1Util();
                return u.removeChunks(as.length(), as).append(u.shrinkOne(as));
            }

            public volatile Object f(Object obj)
            {
                return f((List)obj);
            }

            final Shrink val$sa;

            
            {
                sa = shrink1;
                super();
            }
        }
);
    }

    public static Shrink shrinkArray(Shrink sa)
    {
        return shrinkList(sa).map(Conversions.List_Array(), Conversions.Array_List());
    }

    public static Shrink shrinkStream(Shrink sa)
    {
        return shrinkList(sa).map(Conversions.List_Stream(), Conversions.Stream_List());
    }

    public static Shrink shrinkThrowable(Shrink ss)
    {
        return ss.map(new F() {

            public Throwable f(String s)
            {
                return new Throwable(s);
            }

            public volatile Object f(Object obj)
            {
                return f((String)obj);
            }

        }
, new F() {

            public String f(Throwable t)
            {
                return t.getMessage();
            }

            public volatile Object f(Object obj)
            {
                return f((Throwable)obj);
            }

        }
);
    }

    public static Shrink shrinkArrayList(Shrink sa)
    {
        return shrinkList(sa).map(Java.List_ArrayList(), Java.ArrayList_List());
    }

    public static Shrink shrinkEnumMap(Shrink sk, Shrink sv)
    {
        return shrinkHashtable(sk, sv).map(new F() {

            public EnumMap f(Hashtable h)
            {
                return new EnumMap(h);
            }

            public volatile Object f(Object obj)
            {
                return f((Hashtable)obj);
            }

        }
, new F() {

            public Hashtable f(EnumMap m)
            {
                return new Hashtable(m);
            }

            public volatile Object f(Object obj)
            {
                return f((EnumMap)obj);
            }

        }
);
    }

    public static Shrink shrinkEnumSet(Shrink sa)
    {
        return shrinkList(sa).map(Java.List_EnumSet(), Java.EnumSet_List());
    }

    public static Shrink shrinkHashMap(Shrink sk, Shrink sv)
    {
        return shrinkHashtable(sk, sv).map(new F() {

            public HashMap f(Hashtable h)
            {
                return new HashMap(h);
            }

            public volatile Object f(Object obj)
            {
                return f((Hashtable)obj);
            }

        }
, new F() {

            public Hashtable f(HashMap m)
            {
                return new Hashtable(m);
            }

            public volatile Object f(Object obj)
            {
                return f((HashMap)obj);
            }

        }
);
    }

    public static Shrink shrinkHashSet(Shrink sa)
    {
        return shrinkList(sa).map(Java.List_HashSet(), Java.HashSet_List());
    }

    public static Shrink shrinkHashtable(Shrink sk, Shrink sv)
    {
        return shrinkList(shrinkP2(sk, sv)).map(new F() {

            public Hashtable f(List kvs)
            {
                Hashtable h = new Hashtable();
                class .Lambda._cls1
                    implements Effect1
                {

                    private static Effect1 get$Lambda(Hashtable hashtable)
                    {
                        return new .Lambda._cls1(hashtable);
                    }

                    public void f(Object obj)
                    {
                        _cls19.lambda.f._mth161(arg$1, (P2)obj);
                    }

                    public static Effect1 lambdaFactory$(Hashtable hashtable)
                    {
                        return new .Lambda._cls1(hashtable);
                    }

                    private final Hashtable arg$1;

                        private .Lambda._cls1(Hashtable hashtable)
                        {
                            arg$1 = hashtable;
                        }
                }

                kvs.foreachDoEffect(.Lambda._cls1.lambdaFactory.(h));
                return h;
            }

            public volatile Object f(Object obj)
            {
                return f((List)obj);
            }

            private static void lambda$f$161(Hashtable hashtable, P2 kv)
            {
                hashtable.put(kv._1(), kv._2());
            }


        }
, new F() {

            public List f(Hashtable h)
            {
                List x = List.nil();
                for(Iterator iterator = h.keySet().iterator(); iterator.hasNext();)
                {
                    Object k = iterator.next();
                    x = x.snoc(P.p(k, h.get(k)));
                }

                return x;
            }

            public volatile Object f(Object obj)
            {
                return f((Hashtable)obj);
            }

        }
);
    }

    public static Shrink shrinkIdentityHashMap(Shrink sk, Shrink sv)
    {
        return shrinkHashtable(sk, sv).map(new F() {

            public IdentityHashMap f(Hashtable h)
            {
                return new IdentityHashMap(h);
            }

            public volatile Object f(Object obj)
            {
                return f((Hashtable)obj);
            }

        }
, new F() {

            public Hashtable f(IdentityHashMap m)
            {
                return new Hashtable(m);
            }

            public volatile Object f(Object obj)
            {
                return f((IdentityHashMap)obj);
            }

        }
);
    }

    public static Shrink shrinkLinkedHashMap(Shrink sk, Shrink sv)
    {
        return shrinkHashtable(sk, sv).map(new F() {

            public LinkedHashMap f(Hashtable h)
            {
                return new LinkedHashMap(h);
            }

            public volatile Object f(Object obj)
            {
                return f((Hashtable)obj);
            }

        }
, new F() {

            public Hashtable f(LinkedHashMap m)
            {
                return new Hashtable(m);
            }

            public volatile Object f(Object obj)
            {
                return f((LinkedHashMap)obj);
            }

        }
);
    }

    public static Shrink shrinkLinkedHashSet(Shrink sa)
    {
        return shrinkList(sa).map(Java.List_LinkedHashSet(), Java.LinkedHashSet_List());
    }

    public static Shrink shrinkLinkedList(Shrink sa)
    {
        return shrinkList(sa).map(Java.List_LinkedList(), Java.LinkedList_List());
    }

    public static Shrink shrinkPriorityQueue(Shrink sa)
    {
        return shrinkList(sa).map(Java.List_PriorityQueue(), Java.PriorityQueue_List());
    }

    public static Shrink shrinkStack(Shrink sa)
    {
        return shrinkList(sa).map(Java.List_Stack(), Java.Stack_List());
    }

    public static Shrink shrinkTreeMap(Shrink sk, Shrink sv)
    {
        return shrinkHashtable(sk, sv).map(new F() {

            public TreeMap f(Hashtable h)
            {
                return new TreeMap(h);
            }

            public volatile Object f(Object obj)
            {
                return f((Hashtable)obj);
            }

        }
, new F() {

            public Hashtable f(TreeMap m)
            {
                return new Hashtable(m);
            }

            public volatile Object f(Object obj)
            {
                return f((TreeMap)obj);
            }

        }
);
    }

    public static Shrink shrinkTreeSet(Shrink sa)
    {
        return shrinkList(sa).map(Java.List_TreeSet(), Java.TreeSet_List());
    }

    public static Shrink shrinkVector(Shrink sa)
    {
        return shrinkList(sa).map(Java.List_Vector(), Java.Vector_List());
    }

    public static Shrink shrinkWeakHashMap(Shrink sk, Shrink sv)
    {
        return shrinkHashtable(sk, sv).map(new F() {

            public WeakHashMap f(Hashtable h)
            {
                return new WeakHashMap(h);
            }

            public volatile Object f(Object obj)
            {
                return f((Hashtable)obj);
            }

        }
, new F() {

            public Hashtable f(WeakHashMap m)
            {
                return new Hashtable(m);
            }

            public volatile Object f(Object obj)
            {
                return f((WeakHashMap)obj);
            }

        }
);
    }

    public static Shrink shrinkArrayBlockingQueue(Shrink sa)
    {
        return shrinkList(sa).map(Java.List_ArrayBlockingQueue(false), Java.ArrayBlockingQueue_List());
    }

    public static Shrink shrinkConcurrentHashMap(Shrink sk, Shrink sv)
    {
        return shrinkHashtable(sk, sv).map(new F() {

            public ConcurrentHashMap f(Hashtable h)
            {
                return new ConcurrentHashMap(h);
            }

            public volatile Object f(Object obj)
            {
                return f((Hashtable)obj);
            }

        }
, new F() {

            public Hashtable f(ConcurrentHashMap m)
            {
                return new Hashtable(m);
            }

            public volatile Object f(Object obj)
            {
                return f((ConcurrentHashMap)obj);
            }

        }
);
    }

    public static Shrink shrinkConcurrentLinkedQueue(Shrink sa)
    {
        return shrinkList(sa).map(Java.List_ConcurrentLinkedQueue(), Java.ConcurrentLinkedQueue_List());
    }

    public static Shrink shrinkCopyOnWriteArrayList(Shrink sa)
    {
        return shrinkList(sa).map(Java.List_CopyOnWriteArrayList(), Java.CopyOnWriteArrayList_List());
    }

    public static Shrink shrinkCopyOnWriteArraySet(Shrink sa)
    {
        return shrinkList(sa).map(Java.List_CopyOnWriteArraySet(), Java.CopyOnWriteArraySet_List());
    }

    public static Shrink shrinkDelayQueue(Shrink sa)
    {
        return shrinkList(sa).map(Java.List_DelayQueue(), Java.DelayQueue_List());
    }

    public static Shrink shrinkLinkedBlockingQueue(Shrink sa)
    {
        return shrinkList(sa).map(Java.List_LinkedBlockingQueue(), Java.LinkedBlockingQueue_List());
    }

    public static Shrink shrinkPriorityBlockingQueue(Shrink sa)
    {
        return shrinkList(sa).map(Java.List_PriorityBlockingQueue(), Java.PriorityBlockingQueue_List());
    }

    public static Shrink shrinkSynchronousQueue(Shrink sa)
    {
        return shrinkList(sa).map(Java.List_SynchronousQueue(false), Java.SynchronousQueue_List());
    }

    public static Shrink shrinkP1(Shrink sa)
    {
        return new Shrink(new F(sa) {

            public Stream f(P1 p)
            {
                return sa.shrink(p._1()).map(new F() {

                    public P1 f(Object a)
                    {
                        return P.p(a);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f(obj);
                    }

                    final _cls43 this$0;

                    
                    {
                        this.this$0 = _cls43.this;
                        super();
                    }
                }
);
            }

            public volatile Object f(Object obj)
            {
                return f((P1)obj);
            }

            final Shrink val$sa;

            
            {
                sa = shrink1;
                super();
            }
        }
);
    }

    public static Shrink shrinkP2(Shrink sa, Shrink sb)
    {
        return new Shrink(new F(sa, sb) {

            public Stream f(P2 p)
            {
                F p2 = P.p2();
                return sa.shrink(p._1()).bind(sb.shrink(p._2()), p2);
            }

            public volatile Object f(Object obj)
            {
                return f((P2)obj);
            }

            final Shrink val$sa;
            final Shrink val$sb;

            
            {
                sa = shrink1;
                sb = shrink2;
                super();
            }
        }
);
    }

    public static Shrink shrinkP3(Shrink sa, Shrink sb, Shrink sc)
    {
        return new Shrink(new F(sa, sb, sc) {

            public Stream f(P3 p)
            {
                F p3 = P.p3();
                return sa.shrink(p._1()).bind(sb.shrink(p._2()), sc.shrink(p._3()), p3);
            }

            public volatile Object f(Object obj)
            {
                return f((P3)obj);
            }

            final Shrink val$sa;
            final Shrink val$sb;
            final Shrink val$sc;

            
            {
                sa = shrink1;
                sb = shrink2;
                sc = shrink3;
                super();
            }
        }
);
    }

    public static Shrink shrinkP4(Shrink sa, Shrink sb, Shrink sc, Shrink sd)
    {
        return new Shrink(new F(sa, sb, sc, sd) {

            public Stream f(P4 p)
            {
                F p4 = P.p4();
                return sa.shrink(p._1()).bind(sb.shrink(p._2()), sc.shrink(p._3()), sd.shrink(p._4()), p4);
            }

            public volatile Object f(Object obj)
            {
                return f((P4)obj);
            }

            final Shrink val$sa;
            final Shrink val$sb;
            final Shrink val$sc;
            final Shrink val$sd;

            
            {
                sa = shrink1;
                sb = shrink2;
                sc = shrink3;
                sd = shrink4;
                super();
            }
        }
);
    }

    public static Shrink shrinkP5(Shrink sa, Shrink sb, Shrink sc, Shrink sd, Shrink se)
    {
        return new Shrink(new F(sa, sb, sc, sd, se) {

            public Stream f(P5 p)
            {
                F p5 = P.p5();
                return sa.shrink(p._1()).bind(sb.shrink(p._2()), sc.shrink(p._3()), sd.shrink(p._4()), se.shrink(p._5()), p5);
            }

            public volatile Object f(Object obj)
            {
                return f((P5)obj);
            }

            final Shrink val$sa;
            final Shrink val$sb;
            final Shrink val$sc;
            final Shrink val$sd;
            final Shrink val$se;

            
            {
                sa = shrink1;
                sb = shrink2;
                sc = shrink3;
                sd = shrink4;
                se = shrink5;
                super();
            }
        }
);
    }

    public static Shrink shrinkP6(Shrink sa, Shrink sb, Shrink sc, Shrink sd, Shrink se, Shrink sf)
    {
        return new Shrink(new F(sa, sb, sc, sd, se, sf) {

            public Stream f(P6 p)
            {
                F p6 = P.p6();
                return sa.shrink(p._1()).bind(sb.shrink(p._2()), sc.shrink(p._3()), sd.shrink(p._4()), se.shrink(p._5()), sf.shrink(p._6()), p6);
            }

            public volatile Object f(Object obj)
            {
                return f((P6)obj);
            }

            final Shrink val$sa;
            final Shrink val$sb;
            final Shrink val$sc;
            final Shrink val$sd;
            final Shrink val$se;
            final Shrink val$sf;

            
            {
                sa = shrink1;
                sb = shrink2;
                sc = shrink3;
                sd = shrink4;
                se = shrink5;
                sf = shrink6;
                super();
            }
        }
);
    }

    public static Shrink shrinkP7(Shrink sa, Shrink sb, Shrink sc, Shrink sd, Shrink se, Shrink sf, Shrink sg)
    {
        return new Shrink(new F(sa, sb, sc, sd, se, sf, sg) {

            public Stream f(P7 p)
            {
                F p7 = P.p7();
                return sa.shrink(p._1()).bind(sb.shrink(p._2()), sc.shrink(p._3()), sd.shrink(p._4()), se.shrink(p._5()), sf.shrink(p._6()), sg.shrink(p._7()), p7);
            }

            public volatile Object f(Object obj)
            {
                return f((P7)obj);
            }

            final Shrink val$sa;
            final Shrink val$sb;
            final Shrink val$sc;
            final Shrink val$sd;
            final Shrink val$se;
            final Shrink val$sf;
            final Shrink val$sg;

            
            {
                sa = shrink1;
                sb = shrink2;
                sc = shrink3;
                sd = shrink4;
                se = shrink5;
                sf = shrink6;
                sg = shrink7;
                super();
            }
        }
);
    }

    public static Shrink shrinkP8(Shrink sa, Shrink sb, Shrink sc, Shrink sd, Shrink se, Shrink sf, Shrink sg, Shrink sh)
    {
        return new Shrink(new F(sa, sb, sc, sd, se, sf, sg, sh) {

            public Stream f(P8 p)
            {
                F p8 = P.p8();
                return sa.shrink(p._1()).bind(sb.shrink(p._2()), sc.shrink(p._3()), sd.shrink(p._4()), se.shrink(p._5()), sf.shrink(p._6()), sg.shrink(p._7()), sh.shrink(p._8()), p8);
            }

            public volatile Object f(Object obj)
            {
                return f((P8)obj);
            }

            final Shrink val$sa;
            final Shrink val$sb;
            final Shrink val$sc;
            final Shrink val$sd;
            final Shrink val$se;
            final Shrink val$sf;
            final Shrink val$sg;
            final Shrink val$sh;

            
            {
                sa = shrink1;
                sb = shrink2;
                sc = shrink3;
                sd = shrink4;
                se = shrink5;
                sf = shrink6;
                sg = shrink7;
                sh = shrink8;
                super();
            }
        }
);
    }

    private final F f;
    public static final Shrink shrinkLong;
    public static final Shrink shrinkBoolean;
    public static final Shrink shrinkInteger;
    public static final Shrink shrinkByte;
    public static final Shrink shrinkCharacter;
    public static final Shrink shrinkShort;
    public static final Shrink shrinkFloat;
    public static final Shrink shrinkDouble;
    public static final Shrink shrinkString;
    public static final Shrink shrinkStringBuffer;
    public static final Shrink shrinkStringBuilder;
    public static final Shrink shrinkThrowable;
    public static final Shrink shrinkBitSet;
    public static final Shrink shrinkCalendar;
    public static final Shrink shrinkDate;
    public static final Shrink shrinkGregorianCalendar;
    public static final Shrink shrinkProperties;
    public static final Shrink shrinkSQLDate;
    public static final Shrink shrinkTime;
    public static final Shrink shrinkTimestamp;
    public static final Shrink shrinkBigInteger;
    public static final Shrink shrinkBigDecimal;

    static 
    {
        shrinkLong = new Shrink(new F() {

            public Stream f(final Long i)
            {
                if(i.longValue() == 0L)
                {
                    return Stream.nil();
                } else
                {
                    final Stream is = Stream.cons(Long.valueOf(0L), new P1() {

                        public Stream _1()
                        {
                            return Stream.iterate(new F() {

                                public Long f(Long x)
                                {
                                    return Long.valueOf(x.longValue() / 2L);
                                }

                                public volatile Object f(Object obj)
                                {
                                    return f((Long)obj);
                                }

                                final _cls1 this$1;

                        
                        {
                            this.this$1 = _cls1.this;
                            super();
                        }
                            }
, i).takeWhile(new F() {

                                public Boolean f(Long x)
                                {
                                    return Boolean.valueOf(x.longValue() != 0L);
                                }

                                public volatile Object f(Object obj)
                                {
                                    return f((Long)obj);
                                }

                                final _cls1 this$1;

                        
                        {
                            this.this$1 = _cls1.this;
                            super();
                        }
                            }
).map(new F() {

                                public Long f(Long x)
                                {
                                    return Long.valueOf(i.longValue() - x.longValue());
                                }

                                public volatile Object f(Object obj)
                                {
                                    return f((Long)obj);
                                }

                                final _cls1 this$1;

                        
                        {
                            this.this$1 = _cls1.this;
                            super();
                        }
                            }
);
                        }

                        public volatile Object _1()
                        {
                            return _1();
                        }

                        final Long val$i;
                        final _cls3 this$0;

                    
                    {
                        this.this$0 = _cls3.this;
                        i = long1;
                        super();
                    }
                    }
);
                    return i.longValue() >= 0L ? is : Stream.cons(Long.valueOf(-i.longValue()), new P1() {

                        public Stream _1()
                        {
                            return is;
                        }

                        public volatile Object _1()
                        {
                            return _1();
                        }

                        final Stream val$is;
                        final _cls3 this$0;

                    
                    {
                        this.this$0 = _cls3.this;
                        is = stream;
                        super();
                    }
                    }
);
                }
            }

            public volatile Object f(Object obj)
            {
                return f((Long)obj);
            }

        }
);
        shrinkBoolean = shrink(Function.constant(Stream.single(Boolean.valueOf(false))));
        shrinkInteger = shrinkLong.map(Primitive.Long_Integer, Primitive.Integer_Long);
        shrinkByte = shrinkLong.map(Primitive.Long_Byte, Primitive.Byte_Long);
        shrinkCharacter = shrinkLong.map(Primitive.Long_Character, Primitive.Character_Long);
        shrinkShort = shrinkLong.map(Primitive.Long_Short, Primitive.Short_Long);
        shrinkFloat = shrinkLong.map(Primitive.Long_Float, Primitive.Float_Long);
        shrinkDouble = shrinkLong.map(Primitive.Long_Double, Primitive.Double_Long);
        shrinkString = shrinkList(shrinkCharacter).map(Conversions.List_String, Conversions.String_List);
        shrinkStringBuffer = shrinkList(shrinkCharacter).map(Conversions.List_StringBuffer, Conversions.StringBuffer_List);
        shrinkStringBuilder = shrinkList(shrinkCharacter).map(Conversions.List_StringBuilder, Conversions.StringBuilder_List);
        shrinkThrowable = shrinkThrowable(shrinkString);
        shrinkBitSet = shrinkList(shrinkBoolean).map(Java.List_BitSet, Java.BitSet_List);
        shrinkCalendar = shrinkLong.map(new F() {

            public Calendar f(Long i)
            {
                Calendar c = Calendar.getInstance();
                c.setTimeInMillis(i.longValue());
                return c;
            }

            public volatile Object f(Object obj)
            {
                return f((Long)obj);
            }

        }
, new F() {

            public Long f(Calendar c)
            {
                return Long.valueOf(c.getTime().getTime());
            }

            public volatile Object f(Object obj)
            {
                return f((Calendar)obj);
            }

        }
);
        shrinkDate = shrinkLong.map(new F() {

            public java.util.Date f(Long i)
            {
                return new java.util.Date(i.longValue());
            }

            public volatile Object f(Object obj)
            {
                return f((Long)obj);
            }

        }
, new F() {

            public Long f(java.util.Date d)
            {
                return Long.valueOf(d.getTime());
            }

            public volatile Object f(Object obj)
            {
                return f((java.util.Date)obj);
            }

        }
);
        shrinkGregorianCalendar = shrinkLong.map(new F() {

            public GregorianCalendar f(Long i)
            {
                GregorianCalendar c = new GregorianCalendar();
                c.setTimeInMillis(i.longValue());
                return c;
            }

            public volatile Object f(Object obj)
            {
                return f((Long)obj);
            }

        }
, new F() {

            public Long f(GregorianCalendar c)
            {
                return Long.valueOf(c.getTime().getTime());
            }

            public volatile Object f(Object obj)
            {
                return f((GregorianCalendar)obj);
            }

        }
);
        shrinkProperties = shrinkHashtable(shrinkString, shrinkString).map(new F() {

            public Properties f(Hashtable h)
            {
                Properties p = new Properties();
                String k;
                for(Iterator iterator = h.keySet().iterator(); iterator.hasNext(); p.setProperty(k, (String)h.get(k)))
                    k = (String)iterator.next();

                return p;
            }

            public volatile Object f(Object obj)
            {
                return f((Hashtable)obj);
            }

        }
, new F() {

            public Hashtable f(Properties p)
            {
                Hashtable t = new Hashtable();
                Object s;
                for(Iterator iterator = p.keySet().iterator(); iterator.hasNext(); t.put((String)s, p.getProperty((String)s)))
                    s = iterator.next();

                return t;
            }

            public volatile Object f(Object obj)
            {
                return f((Properties)obj);
            }

        }
);
        shrinkSQLDate = shrinkLong.map(new F() {

            public Date f(Long i)
            {
                return new Date(i.longValue());
            }

            public volatile Object f(Object obj)
            {
                return f((Long)obj);
            }

        }
, new F() {

            public Long f(Date c)
            {
                return Long.valueOf(c.getTime());
            }

            public volatile Object f(Object obj)
            {
                return f((Date)obj);
            }

        }
);
        shrinkTime = shrinkLong.map(new F() {

            public Time f(Long i)
            {
                return new Time(i.longValue());
            }

            public volatile Object f(Object obj)
            {
                return f((Long)obj);
            }

        }
, new F() {

            public Long f(Time c)
            {
                return Long.valueOf(c.getTime());
            }

            public volatile Object f(Object obj)
            {
                return f((Time)obj);
            }

        }
);
        shrinkTimestamp = shrinkLong.map(new F() {

            public Timestamp f(Long i)
            {
                return new Timestamp(i.longValue());
            }

            public volatile Object f(Object obj)
            {
                return f((Long)obj);
            }

        }
, new F() {

            public Long f(Timestamp c)
            {
                return Long.valueOf(c.getTime());
            }

            public volatile Object f(Object obj)
            {
                return f((Timestamp)obj);
            }

        }
);
        shrinkBigInteger = shrinkP2(shrinkByte, shrinkArray(shrinkByte)).map(new F() {

            public BigInteger f(P2 bs)
            {
                byte x[] = new byte[((Array)bs._2()).length() + 1];
                for(int i = 0; i < ((Array)bs._2()).array().length; i++)
                    x[i] = ((Byte)((Array)bs._2()).get(i)).byteValue();

                x[((Array)bs._2()).length()] = ((Byte)bs._1()).byteValue();
                return new BigInteger(x);
            }

            public volatile Object f(Object obj)
            {
                return f((P2)obj);
            }

        }
, new F() {

            public P2 f(BigInteger i)
            {
                byte b[] = i.toByteArray();
                Byte x[] = new Byte[b.length - 1];
                System.arraycopy(b, 0, x, 0, b.length - 1);
                return P.p(Byte.valueOf(b[0]), Array.array(x));
            }

            public volatile Object f(Object obj)
            {
                return f((BigInteger)obj);
            }

        }
);
        shrinkBigDecimal = shrinkBigInteger.map(new F() {

            public BigDecimal f(BigInteger i)
            {
                return new BigDecimal(i);
            }

            public volatile Object f(Object obj)
            {
                return f((BigInteger)obj);
            }

        }
, new F() {

            public BigInteger f(BigDecimal d)
            {
                return d.toBigInteger();
            }

            public volatile Object f(Object obj)
            {
                return f((BigDecimal)obj);
            }

        }
);
    }

}
