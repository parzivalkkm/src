// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Arbitrary.java

package fj.test;

import fj.F;
import fj.Function;
import fj.LcgRng;
import fj.P;
import fj.P1;
import fj.P2;
import fj.P3;
import fj.P4;
import fj.P5;
import fj.P6;
import fj.P7;
import fj.P8;
import fj.data.Array;
import fj.data.Either;
import fj.data.Enumerator;
import fj.data.List;
import fj.data.Option;
import fj.data.Reader;
import fj.data.State;
import fj.data.Stream;
import fj.function.Effect1;
import java.lang.invoke.MethodHandles;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.sql.Date;
import java.sql.Time;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Calendar;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.Locale;
import java.util.PriorityQueue;
import java.util.Properties;
import java.util.Set;
import java.util.Stack;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.Vector;
import java.util.WeakHashMap;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.DelayQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.SynchronousQueue;

// Referenced classes of package fj.test:
//            Gen, Coarbitrary

public final class Arbitrary
{

    private Arbitrary(Gen gen)
    {
        this.gen = gen;
    }

    public static Arbitrary arbitrary(Gen g)
    {
        return new Arbitrary(g);
    }

    public static Arbitrary arbF(Coarbitrary c, Arbitrary a)
    {
        return arbitrary(Gen.promote(new F(c, a) {

            public Gen f(Object x)
            {
                return c.coarbitrary(x, a.gen);
            }

            public volatile Object f(Object obj)
            {
                return f(obj);
            }

            final Coarbitrary val$c;
            final Arbitrary val$a;

            
            {
                c = coarbitrary;
                a = arbitrary1;
                super();
            }
        }
));
    }

    public static Arbitrary arbReader(Coarbitrary aa, Arbitrary ab)
    {
        class .Lambda._cls1
            implements F
        {

            public Object f(Object obj)
            {
                return Arbitrary.lambda$arbReader$157((F)obj);
            }

            public static F lambdaFactory$()
            {
                return instance;
            }

            private static final .Lambda._cls1 instance = new .Lambda._cls1();


            private .Lambda._cls1()
            {
            }
        }

        return arbitrary(arbF(aa, ab).gen.map(.Lambda._cls1.lambdaFactory.()));
    }

    public static Arbitrary arbState(Arbitrary as, Coarbitrary cs, Arbitrary aa)
    {
        class .Lambda._cls2
            implements F
        {

            public Object f(Object obj)
            {
                return Arbitrary.lambda$arbState$158((F)obj);
            }

            public static F lambdaFactory$()
            {
                return instance;
            }

            private static final .Lambda._cls2 instance = new .Lambda._cls2();


            private .Lambda._cls2()
            {
            }
        }

        return arbitrary(arbF(cs, arbP2(as, aa)).gen.map(.Lambda._cls2.lambdaFactory.()));
    }

    public static Arbitrary arbLcgRng()
    {
        class .Lambda._cls3
            implements F
        {

            public Object f(Object obj)
            {
                return Arbitrary.lambda$arbLcgRng$159((Long)obj);
            }

            public static F lambdaFactory$()
            {
                return instance;
            }

            private static final .Lambda._cls3 instance = new .Lambda._cls3();


            private .Lambda._cls3()
            {
            }
        }

        return arbitrary(arbLong.gen.map(.Lambda._cls3.lambdaFactory.()));
    }

    public static Arbitrary arbFInvariant(Arbitrary a)
    {
        return arbitrary(a.gen.map(Function.constant()));
    }

    public static Arbitrary arbF2(Coarbitrary ca, Coarbitrary cb, Arbitrary a)
    {
        return arbitrary(arbF(ca, arbF(cb, a)).gen.map(Function.uncurryF2()));
    }

    public static Arbitrary arbF2Invariant(Arbitrary a)
    {
        return arbitrary(a.gen.map(Function.compose(Function.uncurryF2(), Function.compose(Function.constant(), Function.constant()))));
    }

    public static Arbitrary arbF3(Coarbitrary ca, Coarbitrary cb, Coarbitrary cc, Arbitrary a)
    {
        return arbitrary(arbF(ca, arbF(cb, arbF(cc, a))).gen.map(Function.uncurryF3()));
    }

    public static Arbitrary arbF3Invariant(Arbitrary a)
    {
        return arbitrary(a.gen.map(Function.compose(Function.uncurryF3(), Function.compose(Function.constant(), Function.compose(Function.constant(), Function.constant())))));
    }

    public static Arbitrary arbF4(Coarbitrary ca, Coarbitrary cb, Coarbitrary cc, Coarbitrary cd, Arbitrary a)
    {
        return arbitrary(arbF(ca, arbF(cb, arbF(cc, arbF(cd, a)))).gen.map(Function.uncurryF4()));
    }

    public static Arbitrary arbF4Invariant(Arbitrary a)
    {
        return arbitrary(a.gen.map(Function.compose(Function.uncurryF4(), Function.compose(Function.constant(), Function.compose(Function.constant(), Function.compose(Function.constant(), Function.constant()))))));
    }

    public static Arbitrary arbF5(Coarbitrary ca, Coarbitrary cb, Coarbitrary cc, Coarbitrary cd, Coarbitrary ce, Arbitrary a)
    {
        return arbitrary(arbF(ca, arbF(cb, arbF(cc, arbF(cd, arbF(ce, a))))).gen.map(Function.uncurryF5()));
    }

    public static Arbitrary arbF5Invariant(Arbitrary a)
    {
        return arbitrary(a.gen.map(Function.compose(Function.uncurryF5(), Function.compose(Function.constant(), Function.compose(Function.constant(), Function.compose(Function.constant(), Function.compose(Function.constant(), Function.constant())))))));
    }

    public static Arbitrary arbF6(Coarbitrary ca, Coarbitrary cb, Coarbitrary cc, Coarbitrary cd, Coarbitrary ce, Coarbitrary cf, Arbitrary a)
    {
        return arbitrary(arbF(ca, arbF(cb, arbF(cc, arbF(cd, arbF(ce, arbF(cf, a)))))).gen.map(Function.uncurryF6()));
    }

    public static Arbitrary arbF6Invariant(Arbitrary a)
    {
        return arbitrary(a.gen.map(Function.compose(Function.uncurryF6(), Function.compose(Function.constant(), Function.compose(Function.constant(), Function.compose(Function.constant(), Function.compose(Function.constant(), Function.compose(Function.constant(), Function.constant()))))))));
    }

    public static Arbitrary arbF7(Coarbitrary ca, Coarbitrary cb, Coarbitrary cc, Coarbitrary cd, Coarbitrary ce, Coarbitrary cf, Coarbitrary cg, Arbitrary a)
    {
        return arbitrary(arbF(ca, arbF(cb, arbF(cc, arbF(cd, arbF(ce, arbF(cf, arbF(cg, a))))))).gen.map(Function.uncurryF7()));
    }

    public static Arbitrary arbF7Invariant(Arbitrary a)
    {
        return arbitrary(a.gen.map(Function.compose(Function.uncurryF7(), Function.compose(Function.constant(), Function.compose(Function.constant(), Function.compose(Function.constant(), Function.compose(Function.constant(), Function.compose(Function.constant(), Function.compose(Function.constant(), Function.constant())))))))));
    }

    public static Arbitrary arbF8(Coarbitrary ca, Coarbitrary cb, Coarbitrary cc, Coarbitrary cd, Coarbitrary ce, Coarbitrary cf, Coarbitrary cg, Coarbitrary ch, 
            Arbitrary a)
    {
        return arbitrary(arbF(ca, arbF(cb, arbF(cc, arbF(cd, arbF(ce, arbF(cf, arbF(cg, arbF(ch, a)))))))).gen.map(Function.uncurryF8()));
    }

    public static Arbitrary arbF8Invariant(Arbitrary a)
    {
        return arbitrary(a.gen.map(Function.compose(Function.uncurryF8(), Function.compose(Function.constant(), Function.compose(Function.constant(), Function.compose(Function.constant(), Function.compose(Function.constant(), Function.compose(Function.constant(), Function.compose(Function.constant(), Function.compose(Function.constant(), Function.constant()))))))))));
    }

    public static Arbitrary arbGen(Arbitrary aa)
    {
        return arbitrary(Gen.sized(new F(aa) {

            public Gen f(Integer i)
            {
                if(i.intValue() == 0)
                    return Gen.fail();
                else
                    return aa.gen.map(new F() {

                        public Gen f(Object a)
                        {
                            return Gen.value(a);
                        }

                        public volatile Object f(Object obj)
                        {
                            return f(obj);
                        }

                        final _cls20 this$0;

                    
                    {
                        this.this$0 = _cls20.this;
                        super();
                    }
                    }
).resize(i.intValue() - 1);
            }

            public volatile Object f(Object obj)
            {
                return f((Integer)obj);
            }

            final Arbitrary val$aa;

            
            {
                aa = arbitrary1;
                super();
            }
        }
));
    }

    public static Arbitrary arbOption(Arbitrary aa)
    {
        return arbitrary(Gen.sized(new F(aa) {

            public Gen f(Integer i)
            {
                return i.intValue() != 0 ? aa.gen.map(new F() {

                    public Option f(Object a)
                    {
                        return Option.some(a);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f(obj);
                    }

                    final _cls21 this$0;

                    
                    {
                        this.this$0 = _cls21.this;
                        super();
                    }
                }
).resize(i.intValue() - 1) : Gen.value(Option.none());
            }

            public volatile Object f(Object obj)
            {
                return f((Integer)obj);
            }

            final Arbitrary val$aa;

            
            {
                aa = arbitrary1;
                super();
            }
        }
));
    }

    public static Arbitrary arbEither(Arbitrary aa, Arbitrary ab)
    {
        Gen left = aa.gen.map(new F() {

            public Either f(Object a)
            {
                return Either.left(a);
            }

            public volatile Object f(Object obj)
            {
                return f(obj);
            }

        }
);
        Gen right = ab.gen.map(new F() {

            public Either f(Object b)
            {
                return Either.right(b);
            }

            public volatile Object f(Object obj)
            {
                return f(obj);
            }

        }
);
        return arbitrary(Gen.oneOf(List.list(new Gen[] {
            left, right
        })));
    }

    public static Arbitrary arbList(Arbitrary aa)
    {
        return arbitrary(Gen.listOf(aa.gen));
    }

    public static Arbitrary arbStream(Arbitrary aa)
    {
        return arbitrary(arbList(aa).gen.map(new F() {

            public Stream f(List as)
            {
                return as.toStream();
            }

            public volatile Object f(Object obj)
            {
                return f((List)obj);
            }

        }
));
    }

    public static Arbitrary arbArray(Arbitrary aa)
    {
        return arbitrary(arbList(aa).gen.map(new F() {

            public Array f(List as)
            {
                return as.toArray();
            }

            public volatile Object f(Object obj)
            {
                return f((List)obj);
            }

        }
));
    }

    public static Arbitrary arbThrowable(Arbitrary as)
    {
        return arbitrary(as.gen.map(new F() {

            public Throwable f(String msg)
            {
                return new Throwable(msg);
            }

            public volatile Object f(Object obj)
            {
                return f((String)obj);
            }

        }
));
    }

    public static Arbitrary arbArrayList(Arbitrary aa)
    {
        return arbitrary(arbArray(aa).gen.map(new F() {

            public ArrayList f(Array a)
            {
                return new ArrayList(a.toCollection());
            }

            public volatile Object f(Object obj)
            {
                return f((Array)obj);
            }

        }
));
    }

    public static Arbitrary arbEnumValue(Class clazz)
    {
        return arbitrary(Gen.elements(clazz.getEnumConstants()));
    }

    public static Arbitrary arbEnumMap(Arbitrary ak, Arbitrary av)
    {
        return arbitrary(arbHashtable(ak, av).gen.map(new F() {

            public EnumMap f(Hashtable ht)
            {
                return new EnumMap(ht);
            }

            public volatile Object f(Object obj)
            {
                return f((Hashtable)obj);
            }

        }
));
    }

    public static Arbitrary arbEnumSet(Arbitrary aa)
    {
        return arbitrary(arbArray(aa).gen.map(new F() {

            public EnumSet f(Array a)
            {
                return EnumSet.copyOf(a.toCollection());
            }

            public volatile Object f(Object obj)
            {
                return f((Array)obj);
            }

        }
));
    }

    public static Arbitrary arbHashMap(Arbitrary ak, Arbitrary av)
    {
        return arbitrary(arbHashtable(ak, av).gen.map(new F() {

            public HashMap f(Hashtable ht)
            {
                return new HashMap(ht);
            }

            public volatile Object f(Object obj)
            {
                return f((Hashtable)obj);
            }

        }
));
    }

    public static Arbitrary arbHashSet(Arbitrary aa)
    {
        return arbitrary(arbArray(aa).gen.map(new F() {

            public HashSet f(Array a)
            {
                return new HashSet(a.toCollection());
            }

            public volatile Object f(Object obj)
            {
                return f((Array)obj);
            }

        }
));
    }

    public static Arbitrary arbHashtable(Arbitrary ak, Arbitrary av)
    {
        return arbitrary(arbList(ak).gen.bind(arbList(av).gen, new F() {

            public F f(final List ks)
            {
                return new F() {

                    public Hashtable f(List vs)
                    {
                        final Hashtable t = new Hashtable();
                        ks.zip(vs).foreachDoEffect(new Effect1() {

                            public void f(P2 kv)
                            {
                                t.put(kv._1(), kv._2());
                            }

                            public volatile void f(Object obj)
                            {
                                f((P2)obj);
                            }

                            final Hashtable val$t;
                            final _cls1 this$1;

                        
                        {
                            this.this$1 = _cls1.this;
                            t = hashtable;
                            super();
                        }
                        }
);
                        return t;
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((List)obj);
                    }

                    final List val$ks;
                    final _cls36 this$0;

                    
                    {
                        this.this$0 = _cls36.this;
                        ks = list;
                        super();
                    }
                }
;
            }

            public volatile Object f(Object obj)
            {
                return f((List)obj);
            }

        }
));
    }

    public static Arbitrary arbIdentityHashMap(Arbitrary ak, Arbitrary av)
    {
        return arbitrary(arbHashtable(ak, av).gen.map(new F() {

            public IdentityHashMap f(Hashtable ht)
            {
                return new IdentityHashMap(ht);
            }

            public volatile Object f(Object obj)
            {
                return f((Hashtable)obj);
            }

        }
));
    }

    public static Arbitrary arbLinkedHashMap(Arbitrary ak, Arbitrary av)
    {
        return arbitrary(arbHashtable(ak, av).gen.map(new F() {

            public LinkedHashMap f(Hashtable ht)
            {
                return new LinkedHashMap(ht);
            }

            public volatile Object f(Object obj)
            {
                return f((Hashtable)obj);
            }

        }
));
    }

    public static Arbitrary arbLinkedHashSet(Arbitrary aa)
    {
        return arbitrary(arbArray(aa).gen.map(new F() {

            public LinkedHashSet f(Array a)
            {
                return new LinkedHashSet(a.toCollection());
            }

            public volatile Object f(Object obj)
            {
                return f((Array)obj);
            }

        }
));
    }

    public static Arbitrary arbLinkedList(Arbitrary aa)
    {
        return arbitrary(arbArray(aa).gen.map(new F() {

            public LinkedList f(Array a)
            {
                return new LinkedList(a.toCollection());
            }

            public volatile Object f(Object obj)
            {
                return f((Array)obj);
            }

        }
));
    }

    public static Arbitrary arbPriorityQueue(Arbitrary aa)
    {
        return arbitrary(arbArray(aa).gen.map(new F() {

            public PriorityQueue f(Array a)
            {
                return new PriorityQueue(a.toCollection());
            }

            public volatile Object f(Object obj)
            {
                return f((Array)obj);
            }

        }
));
    }

    public static Arbitrary arbStack(Arbitrary aa)
    {
        return arbitrary(arbArray(aa).gen.map(new F() {

            public Stack f(Array a)
            {
                Stack s = new Stack();
                s.addAll(a.toCollection());
                return s;
            }

            public volatile Object f(Object obj)
            {
                return f((Array)obj);
            }

        }
));
    }

    public static Arbitrary arbTreeMap(Arbitrary ak, Arbitrary av)
    {
        return arbitrary(arbHashtable(ak, av).gen.map(new F() {

            public TreeMap f(Hashtable ht)
            {
                return new TreeMap(ht);
            }

            public volatile Object f(Object obj)
            {
                return f((Hashtable)obj);
            }

        }
));
    }

    public static Arbitrary arbTreeSet(Arbitrary aa)
    {
        return arbitrary(arbArray(aa).gen.map(new F() {

            public TreeSet f(Array a)
            {
                return new TreeSet(a.toCollection());
            }

            public volatile Object f(Object obj)
            {
                return f((Array)obj);
            }

        }
));
    }

    public static Arbitrary arbVector(Arbitrary aa)
    {
        return arbitrary(arbArray(aa).gen.map(new F() {

            public Vector f(Array a)
            {
                return new Vector(a.toCollection());
            }

            public volatile Object f(Object obj)
            {
                return f((Array)obj);
            }

        }
));
    }

    public static Arbitrary arbWeakHashMap(Arbitrary ak, Arbitrary av)
    {
        return arbitrary(arbHashtable(ak, av).gen.map(new F() {

            public WeakHashMap f(Hashtable ht)
            {
                return new WeakHashMap(ht);
            }

            public volatile Object f(Object obj)
            {
                return f((Hashtable)obj);
            }

        }
));
    }

    public static Arbitrary arbArrayBlockingQueue(Arbitrary aa)
    {
        return arbitrary(arbArray(aa).gen.bind(arbInteger.gen, arbBoolean.gen, new F() {

            public F f(final Array a)
            {
                return new F() {

                    public F f(final Integer capacity)
                    {
                        return new F() {

                            public ArrayBlockingQueue f(Boolean fair)
                            {
                                return new ArrayBlockingQueue(a.length() + Math.abs(capacity.intValue()), fair.booleanValue(), a.toCollection());
                            }

                            public volatile Object f(Object obj)
                            {
                                return f((Boolean)obj);
                            }

                            final Integer val$capacity;
                            final _cls1 this$1;

                        
                        {
                            this.this$1 = _cls1.this;
                            capacity = integer;
                            super();
                        }
                        }
;
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Integer)obj);
                    }

                    final Array val$a;
                    final _cls48 this$0;

                    
                    {
                        this.this$0 = _cls48.this;
                        a = array;
                        super();
                    }
                }
;
            }

            public volatile Object f(Object obj)
            {
                return f((Array)obj);
            }

        }
));
    }

    public static Arbitrary arbConcurrentHashMap(Arbitrary ak, Arbitrary av)
    {
        return arbitrary(arbHashtable(ak, av).gen.map(new F() {

            public ConcurrentHashMap f(Hashtable ht)
            {
                return new ConcurrentHashMap(ht);
            }

            public volatile Object f(Object obj)
            {
                return f((Hashtable)obj);
            }

        }
));
    }

    public static Arbitrary arbConcurrentLinkedQueue(Arbitrary aa)
    {
        return arbitrary(arbArray(aa).gen.map(new F() {

            public ConcurrentLinkedQueue f(Array a)
            {
                return new ConcurrentLinkedQueue(a.toCollection());
            }

            public volatile Object f(Object obj)
            {
                return f((Array)obj);
            }

        }
));
    }

    public static Arbitrary arbCopyOnWriteArrayList(Arbitrary aa)
    {
        return arbitrary(arbArray(aa).gen.map(new F() {

            public CopyOnWriteArrayList f(Array a)
            {
                return new CopyOnWriteArrayList(a.toCollection());
            }

            public volatile Object f(Object obj)
            {
                return f((Array)obj);
            }

        }
));
    }

    public static Arbitrary arbCopyOnWriteArraySet(Arbitrary aa)
    {
        return arbitrary(arbArray(aa).gen.map(new F() {

            public CopyOnWriteArraySet f(Array a)
            {
                return new CopyOnWriteArraySet(a.toCollection());
            }

            public volatile Object f(Object obj)
            {
                return f((Array)obj);
            }

        }
));
    }

    public static Arbitrary arbDelayQueue(Arbitrary aa)
    {
        return arbitrary(arbArray(aa).gen.map(new F() {

            public DelayQueue f(Array a)
            {
                return new DelayQueue(a.toCollection());
            }

            public volatile Object f(Object obj)
            {
                return f((Array)obj);
            }

        }
));
    }

    public static Arbitrary arbLinkedBlockingQueue(Arbitrary aa)
    {
        return arbitrary(arbArray(aa).gen.map(new F() {

            public LinkedBlockingQueue f(Array a)
            {
                return new LinkedBlockingQueue(a.toCollection());
            }

            public volatile Object f(Object obj)
            {
                return f((Array)obj);
            }

        }
));
    }

    public static Arbitrary arbPriorityBlockingQueue(Arbitrary aa)
    {
        return arbitrary(arbArray(aa).gen.map(new F() {

            public PriorityBlockingQueue f(Array a)
            {
                return new PriorityBlockingQueue(a.toCollection());
            }

            public volatile Object f(Object obj)
            {
                return f((Array)obj);
            }

        }
));
    }

    public static Arbitrary arbSynchronousQueue(Arbitrary aa)
    {
        return arbitrary(arbArray(aa).gen.bind(arbBoolean.gen, new F() {

            public F f(final Array a)
            {
                return new F() {

                    public SynchronousQueue f(Boolean fair)
                    {
                        SynchronousQueue q = new SynchronousQueue(fair.booleanValue());
                        q.addAll(a.toCollection());
                        return q;
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Boolean)obj);
                    }

                    final Array val$a;
                    final _cls56 this$0;

                    
                    {
                        this.this$0 = _cls56.this;
                        a = array;
                        super();
                    }
                }
;
            }

            public volatile Object f(Object obj)
            {
                return f((Array)obj);
            }

        }
));
    }

    public static Arbitrary arbP1(Arbitrary aa)
    {
        return arbitrary(aa.gen.map(new F() {

            public P1 f(Object a)
            {
                return P.p(a);
            }

            public volatile Object f(Object obj)
            {
                return f(obj);
            }

        }
));
    }

    public static Arbitrary arbP2(Arbitrary aa, Arbitrary ab)
    {
        return arbitrary(aa.gen.bind(ab.gen, new F() {

            public F f(final Object a)
            {
                return new F() {

                    public P2 f(Object b)
                    {
                        return P.p(a, b);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f(obj);
                    }

                    final Object val$a;
                    final _cls63 this$0;

                    
                    {
                        this.this$0 = _cls63.this;
                        a = obj;
                        super();
                    }
                }
;
            }

            public volatile Object f(Object obj)
            {
                return f(obj);
            }

        }
));
    }

    public static Arbitrary arbP3(Arbitrary aa, Arbitrary ab, Arbitrary ac)
    {
        return arbitrary(aa.gen.bind(ab.gen, ac.gen, new F() {

            public F f(final Object a)
            {
                return new F() {

                    public F f(final Object b)
                    {
                        return new F() {

                            public P3 f(Object c)
                            {
                                return P.p(a, b, c);
                            }

                            public volatile Object f(Object obj)
                            {
                                return f(obj);
                            }

                            final Object val$b;
                            final _cls1 this$1;

                        
                        {
                            this.this$1 = _cls1.this;
                            b = obj;
                            super();
                        }
                        }
;
                    }

                    public volatile Object f(Object obj)
                    {
                        return f(obj);
                    }

                    final Object val$a;
                    final _cls64 this$0;

                    
                    {
                        this.this$0 = _cls64.this;
                        a = obj;
                        super();
                    }
                }
;
            }

            public volatile Object f(Object obj)
            {
                return f(obj);
            }

        }
));
    }

    public static Arbitrary arbP4(Arbitrary aa, Arbitrary ab, Arbitrary ac, Arbitrary ad)
    {
        return arbitrary(aa.gen.bind(ab.gen, ac.gen, ad.gen, new F() {

            public F f(final Object a)
            {
                return new F() {

                    public F f(final Object b)
                    {
                        return new F() {

                            public F f(final Object c)
                            {
                                return new F() {

                                    public P4 f(Object d)
                                    {
                                        return P.p(a, b, c, d);
                                    }

                                    public volatile Object f(Object obj)
                                    {
                                        return f(obj);
                                    }

                                    final Object val$c;
                                    final _cls1 this$2;

                            
                            {
                                this.this$2 = _cls1.this;
                                c = obj;
                                super();
                            }
                                }
;
                            }

                            public volatile Object f(Object obj)
                            {
                                return f(obj);
                            }

                            final Object val$b;
                            final _cls1 this$1;

                        
                        {
                            this.this$1 = _cls1.this;
                            b = obj;
                            super();
                        }
                        }
;
                    }

                    public volatile Object f(Object obj)
                    {
                        return f(obj);
                    }

                    final Object val$a;
                    final _cls65 this$0;

                    
                    {
                        this.this$0 = _cls65.this;
                        a = obj;
                        super();
                    }
                }
;
            }

            public volatile Object f(Object obj)
            {
                return f(obj);
            }

        }
));
    }

    public static Arbitrary arbP5(Arbitrary aa, Arbitrary ab, Arbitrary ac, Arbitrary ad, Arbitrary ae)
    {
        return arbitrary(aa.gen.bind(ab.gen, ac.gen, ad.gen, ae.gen, new F() {

            public F f(final Object a)
            {
                return new F() {

                    public F f(final Object b)
                    {
                        return new F() {

                            public F f(final Object c)
                            {
                                return new F() {

                                    public F f(final Object d)
                                    {
                                        return new F() {

                                            public P5 f(Object e)
                                            {
                                                return P.p(a, b, c, d, e);
                                            }

                                            public volatile Object f(Object obj)
                                            {
                                                return f(obj);
                                            }

                                            final Object val$d;
                                            final _cls1 this$3;

                                
                                {
                                    this.this$3 = _cls1.this;
                                    d = obj;
                                    super();
                                }
                                        }
;
                                    }

                                    public volatile Object f(Object obj)
                                    {
                                        return f(obj);
                                    }

                                    final Object val$c;
                                    final _cls1 this$2;

                            
                            {
                                this.this$2 = _cls1.this;
                                c = obj;
                                super();
                            }
                                }
;
                            }

                            public volatile Object f(Object obj)
                            {
                                return f(obj);
                            }

                            final Object val$b;
                            final _cls1 this$1;

                        
                        {
                            this.this$1 = _cls1.this;
                            b = obj;
                            super();
                        }
                        }
;
                    }

                    public volatile Object f(Object obj)
                    {
                        return f(obj);
                    }

                    final Object val$a;
                    final _cls66 this$0;

                    
                    {
                        this.this$0 = _cls66.this;
                        a = obj;
                        super();
                    }
                }
;
            }

            public volatile Object f(Object obj)
            {
                return f(obj);
            }

        }
));
    }

    public static Arbitrary arbP6(Arbitrary aa, Arbitrary ab, Arbitrary ac, Arbitrary ad, Arbitrary ae, Arbitrary af)
    {
        return arbitrary(aa.gen.bind(ab.gen, ac.gen, ad.gen, ae.gen, af.gen, new F() {

            public F f(final Object a)
            {
                return new F() {

                    public F f(final Object b)
                    {
                        return new F() {

                            public F f(final Object c)
                            {
                                return new F() {

                                    public F f(final Object d)
                                    {
                                        return new F() {

                                            public F f(final Object e)
                                            {
                                                return new F() {

                                                    public P6 f(Object f)
                                                    {
                                                        return P.p(a, b, c, d, e, f);
                                                    }

                                                    public volatile Object f(Object obj)
                                                    {
                                                        return f(obj);
                                                    }

                                                    final Object val$e;
                                                    final _cls1 this$4;

                                    
                                    {
                                        this.this$4 = _cls1.this;
                                        e = obj;
                                        super();
                                    }
                                                }
;
                                            }

                                            public volatile Object f(Object obj)
                                            {
                                                return f(obj);
                                            }

                                            final Object val$d;
                                            final _cls1 this$3;

                                
                                {
                                    this.this$3 = _cls1.this;
                                    d = obj;
                                    super();
                                }
                                        }
;
                                    }

                                    public volatile Object f(Object obj)
                                    {
                                        return f(obj);
                                    }

                                    final Object val$c;
                                    final _cls1 this$2;

                            
                            {
                                this.this$2 = _cls1.this;
                                c = obj;
                                super();
                            }
                                }
;
                            }

                            public volatile Object f(Object obj)
                            {
                                return f(obj);
                            }

                            final Object val$b;
                            final _cls1 this$1;

                        
                        {
                            this.this$1 = _cls1.this;
                            b = obj;
                            super();
                        }
                        }
;
                    }

                    public volatile Object f(Object obj)
                    {
                        return f(obj);
                    }

                    final Object val$a;
                    final _cls67 this$0;

                    
                    {
                        this.this$0 = _cls67.this;
                        a = obj;
                        super();
                    }
                }
;
            }

            public volatile Object f(Object obj)
            {
                return f(obj);
            }

        }
));
    }

    public static Arbitrary arbP7(Arbitrary aa, Arbitrary ab, Arbitrary ac, Arbitrary ad, Arbitrary ae, Arbitrary af, Arbitrary ag)
    {
        return arbitrary(aa.gen.bind(ab.gen, ac.gen, ad.gen, ae.gen, af.gen, ag.gen, new F() {

            public F f(final Object a)
            {
                return new F() {

                    public F f(final Object b)
                    {
                        return new F() {

                            public F f(final Object c)
                            {
                                return new F() {

                                    public F f(final Object d)
                                    {
                                        return new F() {

                                            public F f(final Object e)
                                            {
                                                return new F() {

                                                    public F f(final Object f)
                                                    {
                                                        return new F() {

                                                            public P7 f(Object g)
                                                            {
                                                                return P.p(a, b, c, d, e, f, g);
                                                            }

                                                            public volatile Object f(Object obj)
                                                            {
                                                                return f(obj);
                                                            }

                                                            final Object val$f;
                                                            final _cls1 this$5;

                                        
                                        {
                                            this.this$5 = _cls1.this;
                                            f = obj;
                                            super();
                                        }
                                                        }
;
                                                    }

                                                    public volatile Object f(Object obj)
                                                    {
                                                        return f(obj);
                                                    }

                                                    final Object val$e;
                                                    final _cls1 this$4;

                                    
                                    {
                                        this.this$4 = _cls1.this;
                                        e = obj;
                                        super();
                                    }
                                                }
;
                                            }

                                            public volatile Object f(Object obj)
                                            {
                                                return f(obj);
                                            }

                                            final Object val$d;
                                            final _cls1 this$3;

                                
                                {
                                    this.this$3 = _cls1.this;
                                    d = obj;
                                    super();
                                }
                                        }
;
                                    }

                                    public volatile Object f(Object obj)
                                    {
                                        return f(obj);
                                    }

                                    final Object val$c;
                                    final _cls1 this$2;

                            
                            {
                                this.this$2 = _cls1.this;
                                c = obj;
                                super();
                            }
                                }
;
                            }

                            public volatile Object f(Object obj)
                            {
                                return f(obj);
                            }

                            final Object val$b;
                            final _cls1 this$1;

                        
                        {
                            this.this$1 = _cls1.this;
                            b = obj;
                            super();
                        }
                        }
;
                    }

                    public volatile Object f(Object obj)
                    {
                        return f(obj);
                    }

                    final Object val$a;
                    final _cls68 this$0;

                    
                    {
                        this.this$0 = _cls68.this;
                        a = obj;
                        super();
                    }
                }
;
            }

            public volatile Object f(Object obj)
            {
                return f(obj);
            }

        }
));
    }

    public static Arbitrary arbP8(Arbitrary aa, Arbitrary ab, Arbitrary ac, Arbitrary ad, Arbitrary ae, Arbitrary af, Arbitrary ag, Arbitrary ah)
    {
        return arbitrary(aa.gen.bind(ab.gen, ac.gen, ad.gen, ae.gen, af.gen, ag.gen, ah.gen, new F() {

            public F f(final Object a)
            {
                return new F() {

                    public F f(final Object b)
                    {
                        return new F() {

                            public F f(final Object c)
                            {
                                return new F() {

                                    public F f(final Object d)
                                    {
                                        return new F() {

                                            public F f(final Object e)
                                            {
                                                return new F() {

                                                    public F f(final Object f)
                                                    {
                                                        return new F() {

                                                            public F f(final Object g)
                                                            {
                                                                return new F() {

                                                                    public P8 f(Object h)
                                                                    {
                                                                        return P.p(a, b, c, d, e, _cls1.this.f, g, h);
                                                                    }

                                                                    public volatile Object f(Object obj)
                                                                    {
                                                                        return f(obj);
                                                                    }

                                                                    final Object val$g;
                                                                    final _cls1 this$6;

                                            
                                            {
                                                this.this$6 = _cls1.this;
                                                g = obj;
                                                super();
                                            }
                                                                }
;
                                                            }

                                                            public volatile Object f(Object obj)
                                                            {
                                                                return f(obj);
                                                            }

                                                            final Object val$f;
                                                            final _cls1 this$5;

                                        
                                        {
                                            this.this$5 = _cls1.this;
                                            f = obj;
                                            super();
                                        }
                                                        }
;
                                                    }

                                                    public volatile Object f(Object obj)
                                                    {
                                                        return f(obj);
                                                    }

                                                    final Object val$e;
                                                    final _cls1 this$4;

                                    
                                    {
                                        this.this$4 = _cls1.this;
                                        e = obj;
                                        super();
                                    }
                                                }
;
                                            }

                                            public volatile Object f(Object obj)
                                            {
                                                return f(obj);
                                            }

                                            final Object val$d;
                                            final _cls1 this$3;

                                
                                {
                                    this.this$3 = _cls1.this;
                                    d = obj;
                                    super();
                                }
                                        }
;
                                    }

                                    public volatile Object f(Object obj)
                                    {
                                        return f(obj);
                                    }

                                    final Object val$c;
                                    final _cls1 this$2;

                            
                            {
                                this.this$2 = _cls1.this;
                                c = obj;
                                super();
                            }
                                }
;
                            }

                            public volatile Object f(Object obj)
                            {
                                return f(obj);
                            }

                            final Object val$b;
                            final _cls1 this$1;

                        
                        {
                            this.this$1 = _cls1.this;
                            b = obj;
                            super();
                        }
                        }
;
                    }

                    public volatile Object f(Object obj)
                    {
                        return f(obj);
                    }

                    final Object val$a;
                    final _cls69 this$0;

                    
                    {
                        this.this$0 = _cls69.this;
                        a = obj;
                        super();
                    }
                }
;
            }

            public volatile Object f(Object obj)
            {
                return f(obj);
            }

        }
));
    }

    private static LcgRng lambda$arbLcgRng$159(Long l)
    {
        return new LcgRng(l.longValue());
    }

    private static State lambda$arbState$158(F f)
    {
        return State.unit(f);
    }

    private static Reader lambda$arbReader$157(F f)
    {
        return Reader.unit(f);
    }

    public final Gen gen;
    public static final Arbitrary arbBoolean;
    public static final Arbitrary arbInteger;
    public static final Arbitrary arbIntegerBoundaries = arbitrary(Gen.sized(new F() {

        public Gen f(Integer i)
        {
            return Gen.frequency(List.list(new P2[] {
                P.p(Integer.valueOf(1), Gen.value(Integer.valueOf(0))), P.p(Integer.valueOf(1), Gen.value(Integer.valueOf(1))), P.p(Integer.valueOf(1), Gen.value(Integer.valueOf(-1))), P.p(Integer.valueOf(1), Gen.value(Integer.valueOf(0x7fffffff))), P.p(Integer.valueOf(1), Gen.value(Integer.valueOf(0x80000000))), P.p(Integer.valueOf(1), Gen.value(Integer.valueOf(0x7ffffffe))), P.p(Integer.valueOf(1), Gen.value(Integer.valueOf(0x80000001))), P.p(Integer.valueOf(93), Arbitrary.arbInteger.gen)
            }));
        }

        public volatile Object f(Object obj)
        {
            return f((Integer)obj);
        }

    }
));
    public static final Arbitrary arbLong;
    public static final Arbitrary arbLongBoundaries = arbitrary(Gen.sized(new F() {

        public Gen f(Integer i)
        {
            return Gen.frequency(List.list(new P2[] {
                P.p(Integer.valueOf(1), Gen.value(Long.valueOf(0L))), P.p(Integer.valueOf(1), Gen.value(Long.valueOf(1L))), P.p(Integer.valueOf(1), Gen.value(Long.valueOf(-1L))), P.p(Integer.valueOf(1), Gen.value(Long.valueOf(0x7fffffffffffffffL))), P.p(Integer.valueOf(1), Gen.value(Long.valueOf(0x8000000000000000L))), P.p(Integer.valueOf(1), Gen.value(Long.valueOf(0x7ffffffffffffffeL))), P.p(Integer.valueOf(1), Gen.value(Long.valueOf(0x8000000000000001L))), P.p(Integer.valueOf(93), Arbitrary.arbLong.gen)
            }));
        }

        public volatile Object f(Object obj)
        {
            return f((Integer)obj);
        }

    }
));
    public static final Arbitrary arbByte;
    public static final Arbitrary arbByteBoundaries = arbitrary(Gen.sized(new F() {

        public Gen f(Integer i)
        {
            return Gen.frequency(List.list(new P2[] {
                P.p(Integer.valueOf(1), Gen.value(Byte.valueOf((byte)0))), P.p(Integer.valueOf(1), Gen.value(Byte.valueOf((byte)1))), P.p(Integer.valueOf(1), Gen.value(Byte.valueOf((byte)-1))), P.p(Integer.valueOf(1), Gen.value(Byte.valueOf((byte)127))), P.p(Integer.valueOf(1), Gen.value(Byte.valueOf((byte)-128))), P.p(Integer.valueOf(1), Gen.value(Byte.valueOf((byte)126))), P.p(Integer.valueOf(1), Gen.value(Byte.valueOf((byte)-127))), P.p(Integer.valueOf(93), Arbitrary.arbByte.gen)
            }));
        }

        public volatile Object f(Object obj)
        {
            return f((Integer)obj);
        }

    }
));
    public static final Arbitrary arbShort;
    public static final Arbitrary arbShortBoundaries = arbitrary(Gen.sized(new F() {

        public Gen f(Integer i)
        {
            return Gen.frequency(List.list(new P2[] {
                P.p(Integer.valueOf(1), Gen.value(Short.valueOf((short)0))), P.p(Integer.valueOf(1), Gen.value(Short.valueOf((short)1))), P.p(Integer.valueOf(1), Gen.value(Short.valueOf((short)-1))), P.p(Integer.valueOf(1), Gen.value(Short.valueOf((short)32767))), P.p(Integer.valueOf(1), Gen.value(Short.valueOf((short)-32768))), P.p(Integer.valueOf(1), Gen.value(Short.valueOf((short)32766))), P.p(Integer.valueOf(1), Gen.value(Short.valueOf((short)-32767))), P.p(Integer.valueOf(93), Arbitrary.arbShort.gen)
            }));
        }

        public volatile Object f(Object obj)
        {
            return f((Integer)obj);
        }

    }
));
    public static final Arbitrary arbCharacter;
    public static final Arbitrary arbCharacterBoundaries = arbitrary(Gen.sized(new F() {

        public Gen f(Integer i)
        {
            return Gen.frequency(List.list(new P2[] {
                P.p(Integer.valueOf(1), Gen.value(Character.valueOf('\0'))), P.p(Integer.valueOf(1), Gen.value(Character.valueOf('\001'))), P.p(Integer.valueOf(1), Gen.value(Character.valueOf('\uFFFF'))), P.p(Integer.valueOf(1), Gen.value(Character.valueOf('\uFFFE'))), P.p(Integer.valueOf(95), Arbitrary.arbCharacter.gen)
            }));
        }

        public volatile Object f(Object obj)
        {
            return f((Integer)obj);
        }

    }
));
    public static final Arbitrary arbDouble;
    public static final Arbitrary arbDoubleBoundaries = arbitrary(Gen.sized(new F() {

        public Gen f(Integer i)
        {
            return Gen.frequency(List.list(new P2[] {
                P.p(Integer.valueOf(1), Gen.value(Double.valueOf(0.0D))), P.p(Integer.valueOf(1), Gen.value(Double.valueOf(1.0D))), P.p(Integer.valueOf(1), Gen.value(Double.valueOf(-1D))), P.p(Integer.valueOf(1), Gen.value(Double.valueOf(1.7976931348623157E+308D))), P.p(Integer.valueOf(1), Gen.value(Double.valueOf(4.9406564584124654E-324D))), P.p(Integer.valueOf(1), Gen.value(Double.valueOf((0.0D / 0.0D)))), P.p(Integer.valueOf(1), Gen.value(Double.valueOf((-1.0D / 0.0D)))), P.p(Integer.valueOf(1), Gen.value(Double.valueOf((1.0D / 0.0D)))), P.p(Integer.valueOf(1), Gen.value(Double.valueOf(1.7976931348623157E+308D))), P.p(Integer.valueOf(91), Arbitrary.arbDouble.gen)
            }));
        }

        public volatile Object f(Object obj)
        {
            return f((Integer)obj);
        }

    }
));
    public static final Arbitrary arbFloat;
    public static final Arbitrary arbFloatBoundaries = arbitrary(Gen.sized(new F() {

        public Gen f(Integer i)
        {
            return Gen.frequency(List.list(new P2[] {
                P.p(Integer.valueOf(1), Gen.value(Float.valueOf(0.0F))), P.p(Integer.valueOf(1), Gen.value(Float.valueOf(1.0F))), P.p(Integer.valueOf(1), Gen.value(Float.valueOf(-1F))), P.p(Integer.valueOf(1), Gen.value(Float.valueOf(3.402823E+038F))), P.p(Integer.valueOf(1), Gen.value(Float.valueOf(1.401298E-045F))), P.p(Integer.valueOf(1), Gen.value(Float.valueOf((0.0F / 0.0F)))), P.p(Integer.valueOf(1), Gen.value(Float.valueOf((-1.0F / 0.0F)))), P.p(Integer.valueOf(1), Gen.value(Float.valueOf((1.0F / 0.0F)))), P.p(Integer.valueOf(1), Gen.value(Float.valueOf(3.402823E+038F))), P.p(Integer.valueOf(91), Arbitrary.arbFloat.gen)
            }));
        }

        public volatile Object f(Object obj)
        {
            return f((Integer)obj);
        }

    }
));
    public static final Arbitrary arbString;
    public static final Arbitrary arbUSASCIIString;
    public static final Arbitrary arbAlphaNumString;
    public static final Arbitrary arbStringBuffer;
    public static final Arbitrary arbStringBuilder;
    public static final Arbitrary arbThrowable;
    public static final Arbitrary arbBitSet;
    public static final Arbitrary arbCalendar;
    public static final Arbitrary arbDate;
    public static final Arbitrary arbGregorianCalendar;
    public static final Arbitrary arbProperties;
    public static final Arbitrary arbSQLDate;
    public static final Arbitrary arbTime;
    public static final Arbitrary arbTimestamp;
    public static final Arbitrary arbBigInteger;
    public static final Arbitrary arbBigDecimal;
    public static final Arbitrary arbLocale = arbitrary(Gen.elements(Locale.getAvailableLocales()));

    static 
    {
        arbBoolean = arbitrary(Gen.elements(new Boolean[] {
            Boolean.valueOf(true), Boolean.valueOf(false)
        }));
        arbInteger = arbitrary(Gen.sized(new F() {

            public Gen f(Integer i)
            {
                return Gen.choose(-i.intValue(), i.intValue());
            }

            public volatile Object f(Object obj)
            {
                return f((Integer)obj);
            }

        }
));
        arbLong = arbitrary(arbInteger.gen.bind(arbInteger.gen, new F() {

            public F f(final Integer i1)
            {
                return new F() {

                    public Long f(Integer i2)
                    {
                        return Long.valueOf((long)i1.intValue() << 32 & (long)i2.intValue());
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Integer)obj);
                    }

                    final Integer val$i1;
                    final _cls4 this$0;

                    
                    {
                        this.this$0 = _cls4.this;
                        i1 = integer;
                        super();
                    }
                }
;
            }

            public volatile Object f(Object obj)
            {
                return f((Integer)obj);
            }

        }
));
        arbByte = arbitrary(arbInteger.gen.map(new F() {

            public Byte f(Integer i)
            {
                return Byte.valueOf((byte)i.intValue());
            }

            public volatile Object f(Object obj)
            {
                return f((Integer)obj);
            }

        }
));
        arbShort = arbitrary(arbInteger.gen.map(new F() {

            public Short f(Integer i)
            {
                return Short.valueOf((short)i.intValue());
            }

            public volatile Object f(Object obj)
            {
                return f((Integer)obj);
            }

        }
));
        arbCharacter = arbitrary(Gen.choose(0, 0x10000).map(new F() {

            public Character f(Integer i)
            {
                return Character.valueOf((char)i.intValue());
            }

            public volatile Object f(Object obj)
            {
                return f((Integer)obj);
            }

        }
));
        arbDouble = arbitrary(Gen.sized(new F() {

            public Gen f(Integer i)
            {
                return Gen.choose(-i.intValue(), i.intValue());
            }

            public volatile Object f(Object obj)
            {
                return f((Integer)obj);
            }

        }
));
        arbFloat = arbitrary(arbDouble.gen.map(new F() {

            public Float f(Double d)
            {
                return Float.valueOf((float)d.doubleValue());
            }

            public volatile Object f(Object obj)
            {
                return f((Double)obj);
            }

        }
));
        arbString = arbitrary(arbList(arbCharacter).gen.map(new F() {

            public String f(List cs)
            {
                return List.asString(cs);
            }

            public volatile Object f(Object obj)
            {
                return f((List)obj);
            }

        }
));
        arbUSASCIIString = arbitrary(arbList(arbCharacter).gen.map(new F() {

            public String f(List cs)
            {
                return List.asString(cs.map(new F() {

                    public Character f(Character c)
                    {
                        return Character.valueOf((char)(c.charValue() % 128));
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Character)obj);
                    }

                    final _cls17 this$0;

                    
                    {
                        this.this$0 = _cls17.this;
                        super();
                    }
                }
));
            }

            public volatile Object f(Object obj)
            {
                return f((List)obj);
            }

        }
));
        arbAlphaNumString = arbitrary(arbList(arbitrary(Gen.elements(Stream.range(Enumerator.charEnumerator, Character.valueOf('a'), Character.valueOf('z')).append(Stream.range(Enumerator.charEnumerator, Character.valueOf('A'), Character.valueOf('Z'))).append(Stream.range(Enumerator.charEnumerator, Character.valueOf('0'), Character.valueOf('9'))).toArray().array([Ljava/lang/Character;)))).gen.map(List.asString()));
        arbStringBuffer = arbitrary(arbString.gen.map(new F() {

            public StringBuffer f(String s)
            {
                return new StringBuffer(s);
            }

            public volatile Object f(Object obj)
            {
                return f((String)obj);
            }

        }
));
        arbStringBuilder = arbitrary(arbString.gen.map(new F() {

            public StringBuilder f(String s)
            {
                return new StringBuilder(s);
            }

            public volatile Object f(Object obj)
            {
                return f((String)obj);
            }

        }
));
        arbThrowable = arbThrowable(arbString);
        arbBitSet = arbitrary(arbList(arbBoolean).gen.map(new F() {

            public BitSet f(List bs)
            {
                final BitSet s = new BitSet(bs.length());
                bs.zipIndex().foreachDoEffect(new Effect1() {

                    public void f(P2 bi)
                    {
                        s.set(((Integer)bi._2()).intValue(), ((Boolean)bi._1()).booleanValue());
                    }

                    public volatile void f(Object obj)
                    {
                        f((P2)obj);
                    }

                    final BitSet val$s;
                    final _cls28 this$0;

                    
                    {
                        this.this$0 = _cls28.this;
                        s = bitset;
                        super();
                    }
                }
);
                return s;
            }

            public volatile Object f(Object obj)
            {
                return f((List)obj);
            }

        }
));
        arbCalendar = arbitrary(arbLong.gen.map(new F() {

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
));
        arbDate = arbitrary(arbLong.gen.map(new F() {

            public java.util.Date f(Long i)
            {
                return new java.util.Date(i.longValue());
            }

            public volatile Object f(Object obj)
            {
                return f((Long)obj);
            }

        }
));
        arbGregorianCalendar = arbitrary(arbLong.gen.map(new F() {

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
));
        arbProperties = arbitrary(arbHashtable(arbString, arbString).gen.map(new F() {

            public Properties f(Hashtable ht)
            {
                Properties p = new Properties();
                String k;
                for(Iterator iterator = ht.keySet().iterator(); iterator.hasNext(); p.setProperty(k, (String)ht.get(k)))
                    k = (String)iterator.next();

                return p;
            }

            public volatile Object f(Object obj)
            {
                return f((Hashtable)obj);
            }

        }
));
        arbSQLDate = arbitrary(arbLong.gen.map(new F() {

            public Date f(Long i)
            {
                return new Date(i.longValue());
            }

            public volatile Object f(Object obj)
            {
                return f((Long)obj);
            }

        }
));
        arbTime = arbitrary(arbLong.gen.map(new F() {

            public Time f(Long i)
            {
                return new Time(i.longValue());
            }

            public volatile Object f(Object obj)
            {
                return f((Long)obj);
            }

        }
));
        arbTimestamp = arbitrary(arbLong.gen.map(new F() {

            public Timestamp f(Long i)
            {
                return new Timestamp(i.longValue());
            }

            public volatile Object f(Object obj)
            {
                return f((Long)obj);
            }

        }
));
        arbBigInteger = arbitrary(arbArray(arbByte).gen.bind(arbByte.gen, new F() {

            public F f(final Array a)
            {
                return new F() {

                    public BigInteger f(Byte b)
                    {
                        byte x[] = new byte[a.length() + 1];
                        for(int i = 0; i < a.array().length; i++)
                            x[i] = ((Byte)a.get(i)).byteValue();

                        x[a.length()] = b.byteValue();
                        return new BigInteger(x);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Byte)obj);
                    }

                    final Array val$a;
                    final _cls60 this$0;

                    
                    {
                        this.this$0 = _cls60.this;
                        a = array;
                        super();
                    }
                }
;
            }

            public volatile Object f(Object obj)
            {
                return f((Array)obj);
            }

        }
));
        arbBigDecimal = arbitrary(arbBigInteger.gen.map(new F() {

            public BigDecimal f(BigInteger i)
            {
                return new BigDecimal(i);
            }

            public volatile Object f(Object obj)
            {
                return f((BigInteger)obj);
            }

        }
));
    }



}
