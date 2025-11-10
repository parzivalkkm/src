// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Coarbitrary.java

package fj.test;

import fj.F;
import fj.F2;
import fj.F3;
import fj.F4;
import fj.F5;
import fj.F6;
import fj.F7;
import fj.F8;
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
import fj.data.List;
import fj.data.Option;
import fj.data.State;
import fj.data.Stream;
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
//            Gen, Arbitrary, Variant

public abstract class Coarbitrary
{

    public Coarbitrary()
    {
    }

    public abstract Gen coarbitrary(Object obj, Gen gen);

    public final F coarbitrary(final Object a)
    {
        return new F() {

            public Gen f(Gen g)
            {
                return coarbitrary(a, g);
            }

            public volatile Object f(Object obj)
            {
                return f((Gen)obj);
            }

            final Object val$a;
            final Coarbitrary this$0;

            
            {
                this.this$0 = Coarbitrary.this;
                a = obj;
                super();
            }
        }
;
    }

    public final Coarbitrary compose(final F f)
    {
        return new Coarbitrary() {

            public Gen coarbitrary(Object b, Gen g)
            {
                return Coarbitrary.this.coarbitrary(f.f(b), g);
            }

            final F val$f;
            final Coarbitrary this$0;

            
            {
                this.this$0 = Coarbitrary.this;
                f = f1;
                super();
            }
        }
;
    }

    public final Coarbitrary comap(final F f)
    {
        return new Coarbitrary() {

            public Gen coarbitrary(Object b, Gen g)
            {
                return Coarbitrary.this.coarbitrary(f.f(b), g);
            }

            final F val$f;
            final Coarbitrary this$0;

            
            {
                this.this$0 = Coarbitrary.this;
                f = f1;
                super();
            }
        }
;
    }

    public static Coarbitrary coarbF(Arbitrary a, Coarbitrary c)
    {
        return new Coarbitrary(a, c) {

            public Gen coarbitrary(final F f, final Gen g)
            {
                return a.gen.bind(new F() {

                    public Gen f(Object a)
                    {
                        return c.coarbitrary(f.f(a), g);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f(obj);
                    }

                    final F val$f;
                    final Gen val$g;
                    final _cls4 this$0;

                    
                    {
                        this.this$0 = _cls4.this;
                        f = f1;
                        g = gen;
                        super();
                    }
                }
);
            }

            public volatile Gen coarbitrary(Object obj, Gen gen)
            {
                return coarbitrary((F)obj, gen);
            }

            final Arbitrary val$a;
            final Coarbitrary val$c;

            
            {
                a = arbitrary;
                c = coarbitrary1;
                super();
            }
        }
;
    }

    public static Coarbitrary coarbF2(Arbitrary aa, Arbitrary ab, Coarbitrary c)
    {
        return new Coarbitrary(aa, ab, c) {

            public Gen coarbitrary(F2 f, Gen g)
            {
                return coarbF(aa, coarbF(ab, c)).coarbitrary(Function.curry(f), g);
            }

            public volatile Gen coarbitrary(Object obj, Gen gen)
            {
                return coarbitrary((F2)obj, gen);
            }

            final Arbitrary val$aa;
            final Arbitrary val$ab;
            final Coarbitrary val$c;

            
            {
                aa = arbitrary;
                ab = arbitrary1;
                c = coarbitrary1;
                super();
            }
        }
;
    }

    public static Coarbitrary coarbF3(Arbitrary aa, Arbitrary ab, Arbitrary ac, Coarbitrary c)
    {
        return new Coarbitrary(aa, ab, ac, c) {

            public Gen coarbitrary(F3 f, Gen g)
            {
                return coarbF(aa, coarbF(ab, coarbF(ac, c))).coarbitrary(Function.curry(f), g);
            }

            public volatile Gen coarbitrary(Object obj, Gen gen)
            {
                return coarbitrary((F3)obj, gen);
            }

            final Arbitrary val$aa;
            final Arbitrary val$ab;
            final Arbitrary val$ac;
            final Coarbitrary val$c;

            
            {
                aa = arbitrary;
                ab = arbitrary1;
                ac = arbitrary2;
                c = coarbitrary1;
                super();
            }
        }
;
    }

    public static Coarbitrary coarbF4(Arbitrary aa, Arbitrary ab, Arbitrary ac, Arbitrary ad, Coarbitrary c)
    {
        return new Coarbitrary(aa, ab, ac, ad, c) {

            public Gen coarbitrary(F4 f, Gen g)
            {
                return coarbF(aa, coarbF(ab, coarbF(ac, coarbF(ad, c)))).coarbitrary(Function.curry(f), g);
            }

            public volatile Gen coarbitrary(Object obj, Gen gen)
            {
                return coarbitrary((F4)obj, gen);
            }

            final Arbitrary val$aa;
            final Arbitrary val$ab;
            final Arbitrary val$ac;
            final Arbitrary val$ad;
            final Coarbitrary val$c;

            
            {
                aa = arbitrary;
                ab = arbitrary1;
                ac = arbitrary2;
                ad = arbitrary3;
                c = coarbitrary1;
                super();
            }
        }
;
    }

    public static Coarbitrary coarbF5(Arbitrary aa, Arbitrary ab, Arbitrary ac, Arbitrary ad, Arbitrary ae, Coarbitrary c)
    {
        return new Coarbitrary(aa, ab, ac, ad, ae, c) {

            public Gen coarbitrary(F5 f, Gen g)
            {
                return coarbF(aa, coarbF(ab, coarbF(ac, coarbF(ad, coarbF(ae, c))))).coarbitrary(Function.curry(f), g);
            }

            public volatile Gen coarbitrary(Object obj, Gen gen)
            {
                return coarbitrary((F5)obj, gen);
            }

            final Arbitrary val$aa;
            final Arbitrary val$ab;
            final Arbitrary val$ac;
            final Arbitrary val$ad;
            final Arbitrary val$ae;
            final Coarbitrary val$c;

            
            {
                aa = arbitrary;
                ab = arbitrary1;
                ac = arbitrary2;
                ad = arbitrary3;
                ae = arbitrary4;
                c = coarbitrary1;
                super();
            }
        }
;
    }

    public static Coarbitrary coarbF6(Arbitrary aa, Arbitrary ab, Arbitrary ac, Arbitrary ad, Arbitrary ae, Arbitrary af, Coarbitrary c)
    {
        return new Coarbitrary(aa, ab, ac, ad, ae, af, c) {

            public Gen coarbitrary(F6 f, Gen g)
            {
                return coarbF(aa, coarbF(ab, coarbF(ac, coarbF(ad, coarbF(ae, coarbF(af, c)))))).coarbitrary(Function.curry(f), g);
            }

            public volatile Gen coarbitrary(Object obj, Gen gen)
            {
                return coarbitrary((F6)obj, gen);
            }

            final Arbitrary val$aa;
            final Arbitrary val$ab;
            final Arbitrary val$ac;
            final Arbitrary val$ad;
            final Arbitrary val$ae;
            final Arbitrary val$af;
            final Coarbitrary val$c;

            
            {
                aa = arbitrary;
                ab = arbitrary1;
                ac = arbitrary2;
                ad = arbitrary3;
                ae = arbitrary4;
                af = arbitrary5;
                c = coarbitrary1;
                super();
            }
        }
;
    }

    public static Coarbitrary coarbF7(Arbitrary aa, Arbitrary ab, Arbitrary ac, Arbitrary ad, Arbitrary ae, Arbitrary af, Arbitrary ag, Coarbitrary c)
    {
        return new Coarbitrary(aa, ab, ac, ad, ae, af, ag, c) {

            public Gen coarbitrary(F7 f, Gen g)
            {
                return coarbF(aa, coarbF(ab, coarbF(ac, coarbF(ad, coarbF(ae, coarbF(af, coarbF(ag, c))))))).coarbitrary(Function.curry(f), g);
            }

            public volatile Gen coarbitrary(Object obj, Gen gen)
            {
                return coarbitrary((F7)obj, gen);
            }

            final Arbitrary val$aa;
            final Arbitrary val$ab;
            final Arbitrary val$ac;
            final Arbitrary val$ad;
            final Arbitrary val$ae;
            final Arbitrary val$af;
            final Arbitrary val$ag;
            final Coarbitrary val$c;

            
            {
                aa = arbitrary;
                ab = arbitrary1;
                ac = arbitrary2;
                ad = arbitrary3;
                ae = arbitrary4;
                af = arbitrary5;
                ag = arbitrary6;
                c = coarbitrary1;
                super();
            }
        }
;
    }

    public static Coarbitrary coarbF8(Arbitrary aa, Arbitrary ab, Arbitrary ac, Arbitrary ad, Arbitrary ae, Arbitrary af, Arbitrary ag, Arbitrary ah, 
            Coarbitrary c)
    {
        return new Coarbitrary(aa, ab, ac, ad, ae, af, ag, ah, c) {

            public Gen coarbitrary(F8 f, Gen g)
            {
                return coarbF(aa, coarbF(ab, coarbF(ac, coarbF(ad, coarbF(ae, coarbF(af, coarbF(ag, coarbF(ah, c)))))))).coarbitrary(Function.curry(f), g);
            }

            public volatile Gen coarbitrary(Object obj, Gen gen)
            {
                return coarbitrary((F8)obj, gen);
            }

            final Arbitrary val$aa;
            final Arbitrary val$ab;
            final Arbitrary val$ac;
            final Arbitrary val$ad;
            final Arbitrary val$ae;
            final Arbitrary val$af;
            final Arbitrary val$ag;
            final Arbitrary val$ah;
            final Coarbitrary val$c;

            
            {
                aa = arbitrary;
                ab = arbitrary1;
                ac = arbitrary2;
                ad = arbitrary3;
                ae = arbitrary4;
                af = arbitrary5;
                ag = arbitrary6;
                ah = arbitrary7;
                c = coarbitrary1;
                super();
            }
        }
;
    }

    public static Coarbitrary coarbOption(Coarbitrary ca)
    {
        return new Coarbitrary(ca) {

            public Gen coarbitrary(Option o, Gen g)
            {
                return o.isNone() ? Variant.variant(0L, g) : Variant.variant(1L, ca.coarbitrary(o.some(), g));
            }

            public volatile Gen coarbitrary(Object obj, Gen gen)
            {
                return coarbitrary((Option)obj, gen);
            }

            final Coarbitrary val$ca;

            
            {
                ca = coarbitrary1;
                super();
            }
        }
;
    }

    public static Coarbitrary coarbEither(Coarbitrary ca, Coarbitrary cb)
    {
        return new Coarbitrary(ca, cb) {

            public Gen coarbitrary(Either e, Gen g)
            {
                return e.isLeft() ? Variant.variant(0L, ca.coarbitrary(e.left().value(), g)) : Variant.variant(1L, cb.coarbitrary(e.right().value(), g));
            }

            public volatile Gen coarbitrary(Object obj, Gen gen)
            {
                return coarbitrary((Either)obj, gen);
            }

            final Coarbitrary val$ca;
            final Coarbitrary val$cb;

            
            {
                ca = coarbitrary1;
                cb = coarbitrary2;
                super();
            }
        }
;
    }

    public static Coarbitrary coarbList(Coarbitrary ca)
    {
        return new Coarbitrary(ca) {

            public Gen coarbitrary(List as, Gen g)
            {
                return as.isEmpty() ? Variant.variant(0L, g) : Variant.variant(1L, ca.coarbitrary(as.head(), coarbitrary(as.tail(), g)));
            }

            public volatile Gen coarbitrary(Object obj, Gen gen)
            {
                return coarbitrary((List)obj, gen);
            }

            final Coarbitrary val$ca;

            
            {
                ca = coarbitrary1;
                super();
            }
        }
;
    }

    public static Coarbitrary coarbStream(Coarbitrary ca)
    {
        return new Coarbitrary(ca) {

            public Gen coarbitrary(Stream as, Gen g)
            {
                return as.isEmpty() ? Variant.variant(0L, g) : Variant.variant(1L, ca.coarbitrary(as.head(), coarbitrary((Stream)as.tail()._1(), g)));
            }

            public volatile Gen coarbitrary(Object obj, Gen gen)
            {
                return coarbitrary((Stream)obj, gen);
            }

            final Coarbitrary val$ca;

            
            {
                ca = coarbitrary1;
                super();
            }
        }
;
    }

    public static Coarbitrary coarbLcgRng()
    {
        return new Coarbitrary() {

            public Gen coarbitrary(LcgRng rng, Gen g)
            {
                long i = rng.getSeed();
                return Variant.variant(i < 0L ? -2L * i + 1L : 2L * i, g);
            }

            public volatile Gen coarbitrary(Object obj, Gen gen)
            {
                return coarbitrary((LcgRng)obj, gen);
            }

        }
;
    }

    public static Coarbitrary coarbState(Arbitrary as, F2 f)
    {
        return new Coarbitrary(as, f) {

            public Gen coarbitrary(State s1, Gen g)
            {
                class .Lambda._cls1
                    implements F
                {

                    private static F get$Lambda(State state, F2 f2, Gen gen)
                    {
                        return new .Lambda._cls1(state, f2, gen);
                    }

                    public Object f(Object obj)
                    {
                        return _cls28.lambda.coarbitrary._mth160(arg$1, arg$2, arg$3, obj);
                    }

                    public static F lambdaFactory$(State state, F2 f2, Gen gen)
                    {
                        return new .Lambda._cls1(state, f2, gen);
                    }

                    private final State arg$1;
                    private final F2 arg$2;
                    private final Gen arg$3;

                        private .Lambda._cls1(State state, F2 f2, Gen gen)
                        {
                            arg$1 = state;
                            arg$2 = f2;
                            arg$3 = gen;
                        }
                }

                return as.gen.bind(.Lambda._cls1.lambdaFactory.(s1, f, g));
            }

            public volatile Gen coarbitrary(Object obj, Gen gen)
            {
                return coarbitrary((State)obj, gen);
            }

            private static Gen lambda$coarbitrary$160(State state, F2 f2, Gen gen, Object r)
            {
                P2 p = state.run(r);
                return Variant.variant(((Long)f2.f(p._1(), p._2())).longValue(), gen);
            }

            final Arbitrary val$as;
            final F2 val$f;


            
            {
                as = arbitrary;
                f = f2;
                super();
            }
        }
;
    }

    public static Coarbitrary coarbArray(Coarbitrary ca)
    {
        return new Coarbitrary(ca) {

            public Gen coarbitrary(Array as, Gen g)
            {
                return coarbList(ca).coarbitrary(as.toList(), g);
            }

            public volatile Gen coarbitrary(Object obj, Gen gen)
            {
                return coarbitrary((Array)obj, gen);
            }

            final Coarbitrary val$ca;

            
            {
                ca = coarbitrary1;
                super();
            }
        }
;
    }

    public static Coarbitrary coarbThrowable(Coarbitrary cs)
    {
        return cs.comap(new F() {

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

    public static Coarbitrary coarbArrayList(Coarbitrary ca)
    {
        return new Coarbitrary(ca) {

            public Gen coarbitrary(ArrayList as, Gen g)
            {
                return coarbArray(ca).coarbitrary(Array.array(as.toArray((Object[])new Object[as.size()])), g);
            }

            public volatile Gen coarbitrary(Object obj, Gen gen)
            {
                return coarbitrary((ArrayList)obj, gen);
            }

            final Coarbitrary val$ca;

            
            {
                ca = coarbitrary1;
                super();
            }
        }
;
    }

    public static Coarbitrary coarbEnumMap(Coarbitrary ck, Coarbitrary cv)
    {
        return new Coarbitrary(ck, cv) {

            public Gen coarbitrary(EnumMap m, Gen g)
            {
                return coarbHashtable(ck, cv).coarbitrary(new Hashtable(m), g);
            }

            public volatile Gen coarbitrary(Object obj, Gen gen)
            {
                return coarbitrary((EnumMap)obj, gen);
            }

            final Coarbitrary val$ck;
            final Coarbitrary val$cv;

            
            {
                ck = coarbitrary1;
                cv = coarbitrary2;
                super();
            }
        }
;
    }

    public static Coarbitrary coarbEnumSet(Coarbitrary c)
    {
        return new Coarbitrary(c) {

            public Gen coarbitrary(EnumSet as, Gen g)
            {
                return coarbHashSet(c).coarbitrary(new HashSet(as), g);
            }

            public volatile Gen coarbitrary(Object obj, Gen gen)
            {
                return coarbitrary((EnumSet)obj, gen);
            }

            final Coarbitrary val$c;

            
            {
                c = coarbitrary1;
                super();
            }
        }
;
    }

    public static Coarbitrary coarbHashMap(Coarbitrary ck, Coarbitrary cv)
    {
        return new Coarbitrary(ck, cv) {

            public Gen coarbitrary(HashMap m, Gen g)
            {
                return coarbHashtable(ck, cv).coarbitrary(new Hashtable(m), g);
            }

            public volatile Gen coarbitrary(Object obj, Gen gen)
            {
                return coarbitrary((HashMap)obj, gen);
            }

            final Coarbitrary val$ck;
            final Coarbitrary val$cv;

            
            {
                ck = coarbitrary1;
                cv = coarbitrary2;
                super();
            }
        }
;
    }

    public static Coarbitrary coarbHashSet(Coarbitrary c)
    {
        return new Coarbitrary(c) {

            public Gen coarbitrary(HashSet as, Gen g)
            {
                return coarbArray(c).coarbitrary(Array.array(as.toArray((Object[])new Object[as.size()])), g);
            }

            public volatile Gen coarbitrary(Object obj, Gen gen)
            {
                return coarbitrary((HashSet)obj, gen);
            }

            final Coarbitrary val$c;

            
            {
                c = coarbitrary1;
                super();
            }
        }
;
    }

    public static Coarbitrary coarbHashtable(Coarbitrary ck, Coarbitrary cv)
    {
        return new Coarbitrary(ck, cv) {

            public Gen coarbitrary(Hashtable h, Gen g)
            {
                List x = List.nil();
                for(Iterator iterator = h.keySet().iterator(); iterator.hasNext();)
                {
                    Object k = iterator.next();
                    x = x.snoc(P.p(k, h.get(k)));
                }

                return coarbList(coarbP2(ck, cv)).coarbitrary(x, g);
            }

            public volatile Gen coarbitrary(Object obj, Gen gen)
            {
                return coarbitrary((Hashtable)obj, gen);
            }

            final Coarbitrary val$ck;
            final Coarbitrary val$cv;

            
            {
                ck = coarbitrary1;
                cv = coarbitrary2;
                super();
            }
        }
;
    }

    public static Coarbitrary coarbIdentityHashMap(Coarbitrary ck, Coarbitrary cv)
    {
        return new Coarbitrary(ck, cv) {

            public Gen coarbitrary(IdentityHashMap m, Gen g)
            {
                return coarbHashtable(ck, cv).coarbitrary(new Hashtable(m), g);
            }

            public volatile Gen coarbitrary(Object obj, Gen gen)
            {
                return coarbitrary((IdentityHashMap)obj, gen);
            }

            final Coarbitrary val$ck;
            final Coarbitrary val$cv;

            
            {
                ck = coarbitrary1;
                cv = coarbitrary2;
                super();
            }
        }
;
    }

    public static Coarbitrary coarbLinkedHashMap(Coarbitrary ck, Coarbitrary cv)
    {
        return new Coarbitrary(ck, cv) {

            public Gen coarbitrary(LinkedHashMap m, Gen g)
            {
                return coarbHashtable(ck, cv).coarbitrary(new Hashtable(m), g);
            }

            public volatile Gen coarbitrary(Object obj, Gen gen)
            {
                return coarbitrary((LinkedHashMap)obj, gen);
            }

            final Coarbitrary val$ck;
            final Coarbitrary val$cv;

            
            {
                ck = coarbitrary1;
                cv = coarbitrary2;
                super();
            }
        }
;
    }

    public static Coarbitrary coarbLinkedHashSet(Coarbitrary c)
    {
        return new Coarbitrary(c) {

            public Gen coarbitrary(LinkedHashSet as, Gen g)
            {
                return coarbHashSet(c).coarbitrary(new HashSet(as), g);
            }

            public volatile Gen coarbitrary(Object obj, Gen gen)
            {
                return coarbitrary((LinkedHashSet)obj, gen);
            }

            final Coarbitrary val$c;

            
            {
                c = coarbitrary1;
                super();
            }
        }
;
    }

    public static Coarbitrary coarbLinkedList(Coarbitrary c)
    {
        return new Coarbitrary(c) {

            public Gen coarbitrary(LinkedList as, Gen g)
            {
                return coarbArray(c).coarbitrary(Array.array(as.toArray((Object[])new Object[as.size()])), g);
            }

            public volatile Gen coarbitrary(Object obj, Gen gen)
            {
                return coarbitrary((LinkedList)obj, gen);
            }

            final Coarbitrary val$c;

            
            {
                c = coarbitrary1;
                super();
            }
        }
;
    }

    public static Coarbitrary coarbPriorityQueue(Coarbitrary c)
    {
        return new Coarbitrary(c) {

            public Gen coarbitrary(PriorityQueue as, Gen g)
            {
                return coarbArray(c).coarbitrary(Array.array(as.toArray((Object[])new Object[as.size()])), g);
            }

            public volatile Gen coarbitrary(Object obj, Gen gen)
            {
                return coarbitrary((PriorityQueue)obj, gen);
            }

            final Coarbitrary val$c;

            
            {
                c = coarbitrary1;
                super();
            }
        }
;
    }

    public static Coarbitrary coarbStack(Coarbitrary c)
    {
        return new Coarbitrary(c) {

            public Gen coarbitrary(Stack as, Gen g)
            {
                return coarbArray(c).coarbitrary(Array.array(as.toArray((Object[])new Object[as.size()])), g);
            }

            public volatile Gen coarbitrary(Object obj, Gen gen)
            {
                return coarbitrary((Stack)obj, gen);
            }

            final Coarbitrary val$c;

            
            {
                c = coarbitrary1;
                super();
            }
        }
;
    }

    public static Coarbitrary coarbTreeMap(Coarbitrary ck, Coarbitrary cv)
    {
        return new Coarbitrary(ck, cv) {

            public Gen coarbitrary(TreeMap m, Gen g)
            {
                return coarbHashtable(ck, cv).coarbitrary(new Hashtable(m), g);
            }

            public volatile Gen coarbitrary(Object obj, Gen gen)
            {
                return coarbitrary((TreeMap)obj, gen);
            }

            final Coarbitrary val$ck;
            final Coarbitrary val$cv;

            
            {
                ck = coarbitrary1;
                cv = coarbitrary2;
                super();
            }
        }
;
    }

    public static Coarbitrary coarbTreeSet(Coarbitrary c)
    {
        return new Coarbitrary(c) {

            public Gen coarbitrary(TreeSet as, Gen g)
            {
                return coarbHashSet(c).coarbitrary(new HashSet(as), g);
            }

            public volatile Gen coarbitrary(Object obj, Gen gen)
            {
                return coarbitrary((TreeSet)obj, gen);
            }

            final Coarbitrary val$c;

            
            {
                c = coarbitrary1;
                super();
            }
        }
;
    }

    public static Coarbitrary coarbVector(Coarbitrary c)
    {
        return new Coarbitrary(c) {

            public Gen coarbitrary(Vector as, Gen g)
            {
                return coarbArray(c).coarbitrary(Array.array(as.toArray((Object[])new Object[as.size()])), g);
            }

            public volatile Gen coarbitrary(Object obj, Gen gen)
            {
                return coarbitrary((Vector)obj, gen);
            }

            final Coarbitrary val$c;

            
            {
                c = coarbitrary1;
                super();
            }
        }
;
    }

    public static Coarbitrary coarbWeakHashMap(Coarbitrary ck, Coarbitrary cv)
    {
        return new Coarbitrary(ck, cv) {

            public Gen coarbitrary(WeakHashMap m, Gen g)
            {
                return coarbHashtable(ck, cv).coarbitrary(new Hashtable(m), g);
            }

            public volatile Gen coarbitrary(Object obj, Gen gen)
            {
                return coarbitrary((WeakHashMap)obj, gen);
            }

            final Coarbitrary val$ck;
            final Coarbitrary val$cv;

            
            {
                ck = coarbitrary1;
                cv = coarbitrary2;
                super();
            }
        }
;
    }

    public static Coarbitrary coarbArrayBlockingQueue(Coarbitrary c)
    {
        return new Coarbitrary(c) {

            public Gen coarbitrary(ArrayBlockingQueue as, Gen g)
            {
                return coarbArray(c).coarbitrary(Array.array(as.toArray((Object[])new Object[as.size()])), g);
            }

            public volatile Gen coarbitrary(Object obj, Gen gen)
            {
                return coarbitrary((ArrayBlockingQueue)obj, gen);
            }

            final Coarbitrary val$c;

            
            {
                c = coarbitrary1;
                super();
            }
        }
;
    }

    public static Coarbitrary coarbConcurrentHashMap(Coarbitrary ck, Coarbitrary cv)
    {
        return new Coarbitrary(ck, cv) {

            public Gen coarbitrary(ConcurrentHashMap m, Gen g)
            {
                return coarbHashtable(ck, cv).coarbitrary(new Hashtable(m), g);
            }

            public volatile Gen coarbitrary(Object obj, Gen gen)
            {
                return coarbitrary((ConcurrentHashMap)obj, gen);
            }

            final Coarbitrary val$ck;
            final Coarbitrary val$cv;

            
            {
                ck = coarbitrary1;
                cv = coarbitrary2;
                super();
            }
        }
;
    }

    public static Coarbitrary coarbConcurrentLinkedQueue(Coarbitrary c)
    {
        return new Coarbitrary(c) {

            public Gen coarbitrary(ConcurrentLinkedQueue as, Gen g)
            {
                return coarbArray(c).coarbitrary(Array.array(as.toArray((Object[])new Object[as.size()])), g);
            }

            public volatile Gen coarbitrary(Object obj, Gen gen)
            {
                return coarbitrary((ConcurrentLinkedQueue)obj, gen);
            }

            final Coarbitrary val$c;

            
            {
                c = coarbitrary1;
                super();
            }
        }
;
    }

    public static Coarbitrary coarbCopyOnWriteArrayList(Coarbitrary c)
    {
        return new Coarbitrary(c) {

            public Gen coarbitrary(CopyOnWriteArrayList as, Gen g)
            {
                return coarbArray(c).coarbitrary(Array.array(as.toArray((Object[])new Object[as.size()])), g);
            }

            public volatile Gen coarbitrary(Object obj, Gen gen)
            {
                return coarbitrary((CopyOnWriteArrayList)obj, gen);
            }

            final Coarbitrary val$c;

            
            {
                c = coarbitrary1;
                super();
            }
        }
;
    }

    public static Coarbitrary coarbCopyOnWriteArraySet(Coarbitrary c)
    {
        return new Coarbitrary(c) {

            public Gen coarbitrary(CopyOnWriteArraySet as, Gen g)
            {
                return coarbArray(c).coarbitrary(Array.array(as.toArray((Object[])new Object[as.size()])), g);
            }

            public volatile Gen coarbitrary(Object obj, Gen gen)
            {
                return coarbitrary((CopyOnWriteArraySet)obj, gen);
            }

            final Coarbitrary val$c;

            
            {
                c = coarbitrary1;
                super();
            }
        }
;
    }

    public static Coarbitrary coarbDelayQueue(Coarbitrary c)
    {
        return new Coarbitrary(c) {

            public Gen coarbitrary(DelayQueue as, Gen g)
            {
                return coarbArray(c).coarbitrary(Array.array(as.toArray((java.util.concurrent.Delayed[])new Object[as.size()])), g);
            }

            public volatile Gen coarbitrary(Object obj, Gen gen)
            {
                return coarbitrary((DelayQueue)obj, gen);
            }

            final Coarbitrary val$c;

            
            {
                c = coarbitrary1;
                super();
            }
        }
;
    }

    public static Coarbitrary coarbLinkedBlockingQueue(Coarbitrary c)
    {
        return new Coarbitrary(c) {

            public Gen coarbitrary(LinkedBlockingQueue as, Gen g)
            {
                return coarbArray(c).coarbitrary(Array.array(as.toArray((Object[])new Object[as.size()])), g);
            }

            public volatile Gen coarbitrary(Object obj, Gen gen)
            {
                return coarbitrary((LinkedBlockingQueue)obj, gen);
            }

            final Coarbitrary val$c;

            
            {
                c = coarbitrary1;
                super();
            }
        }
;
    }

    public static Coarbitrary coarbPriorityBlockingQueue(Coarbitrary c)
    {
        return new Coarbitrary(c) {

            public Gen coarbitrary(PriorityBlockingQueue as, Gen g)
            {
                return coarbArray(c).coarbitrary(Array.array(as.toArray((Object[])new Object[as.size()])), g);
            }

            public volatile Gen coarbitrary(Object obj, Gen gen)
            {
                return coarbitrary((PriorityBlockingQueue)obj, gen);
            }

            final Coarbitrary val$c;

            
            {
                c = coarbitrary1;
                super();
            }
        }
;
    }

    public static Coarbitrary coarbSynchronousQueue(Coarbitrary c)
    {
        return new Coarbitrary(c) {

            public Gen coarbitrary(SynchronousQueue as, Gen g)
            {
                return coarbArray(c).coarbitrary(Array.array(as.toArray((Object[])new Object[as.size()])), g);
            }

            public volatile Gen coarbitrary(Object obj, Gen gen)
            {
                return coarbitrary((SynchronousQueue)obj, gen);
            }

            final Coarbitrary val$c;

            
            {
                c = coarbitrary1;
                super();
            }
        }
;
    }

    public static Coarbitrary coarbP1(Coarbitrary ca)
    {
        return new Coarbitrary(ca) {

            public Gen coarbitrary(P1 p, Gen g)
            {
                return ca.coarbitrary(p._1(), g);
            }

            public volatile Gen coarbitrary(Object obj, Gen gen)
            {
                return coarbitrary((P1)obj, gen);
            }

            final Coarbitrary val$ca;

            
            {
                ca = coarbitrary1;
                super();
            }
        }
;
    }

    public static Coarbitrary coarbP2(Coarbitrary ca, Coarbitrary cb)
    {
        return new Coarbitrary(ca, cb) {

            public Gen coarbitrary(P2 p, Gen g)
            {
                return ca.coarbitrary(p._1(), cb.coarbitrary(p._2(), g));
            }

            public volatile Gen coarbitrary(Object obj, Gen gen)
            {
                return coarbitrary((P2)obj, gen);
            }

            final Coarbitrary val$ca;
            final Coarbitrary val$cb;

            
            {
                ca = coarbitrary1;
                cb = coarbitrary2;
                super();
            }
        }
;
    }

    public static Coarbitrary coarbP3(Coarbitrary ca, Coarbitrary cb, Coarbitrary cc)
    {
        return new Coarbitrary(ca, cb, cc) {

            public Gen coarbitrary(P3 p, Gen g)
            {
                return ca.coarbitrary(p._1(), cb.coarbitrary(p._2(), cc.coarbitrary(p._3(), g)));
            }

            public volatile Gen coarbitrary(Object obj, Gen gen)
            {
                return coarbitrary((P3)obj, gen);
            }

            final Coarbitrary val$ca;
            final Coarbitrary val$cb;
            final Coarbitrary val$cc;

            
            {
                ca = coarbitrary1;
                cb = coarbitrary2;
                cc = coarbitrary3;
                super();
            }
        }
;
    }

    public static Coarbitrary coarbP4(Coarbitrary ca, Coarbitrary cb, Coarbitrary cc, Coarbitrary cd)
    {
        return new Coarbitrary(ca, cb, cc, cd) {

            public Gen coarbitrary(P4 p, Gen g)
            {
                return ca.coarbitrary(p._1(), cb.coarbitrary(p._2(), cc.coarbitrary(p._3(), cd.coarbitrary(p._4(), g))));
            }

            public volatile Gen coarbitrary(Object obj, Gen gen)
            {
                return coarbitrary((P4)obj, gen);
            }

            final Coarbitrary val$ca;
            final Coarbitrary val$cb;
            final Coarbitrary val$cc;
            final Coarbitrary val$cd;

            
            {
                ca = coarbitrary1;
                cb = coarbitrary2;
                cc = coarbitrary3;
                cd = coarbitrary4;
                super();
            }
        }
;
    }

    public static Coarbitrary coarbP5(Coarbitrary ca, Coarbitrary cb, Coarbitrary cc, Coarbitrary cd, Coarbitrary ce)
    {
        return new Coarbitrary(ca, cb, cc, cd, ce) {

            public Gen coarbitrary(P5 p, Gen g)
            {
                return ca.coarbitrary(p._1(), cb.coarbitrary(p._2(), cc.coarbitrary(p._3(), cd.coarbitrary(p._4(), ce.coarbitrary(p._5(), g)))));
            }

            public volatile Gen coarbitrary(Object obj, Gen gen)
            {
                return coarbitrary((P5)obj, gen);
            }

            final Coarbitrary val$ca;
            final Coarbitrary val$cb;
            final Coarbitrary val$cc;
            final Coarbitrary val$cd;
            final Coarbitrary val$ce;

            
            {
                ca = coarbitrary1;
                cb = coarbitrary2;
                cc = coarbitrary3;
                cd = coarbitrary4;
                ce = coarbitrary5;
                super();
            }
        }
;
    }

    public static Coarbitrary coarbP6(Coarbitrary ca, Coarbitrary cb, Coarbitrary cc, Coarbitrary cd, Coarbitrary ce, Coarbitrary cf)
    {
        return new Coarbitrary(ca, cb, cc, cd, ce, cf) {

            public Gen coarbitrary(P6 p, Gen g)
            {
                return ca.coarbitrary(p._1(), cb.coarbitrary(p._2(), cc.coarbitrary(p._3(), cd.coarbitrary(p._4(), ce.coarbitrary(p._5(), cf.coarbitrary(p._6(), g))))));
            }

            public volatile Gen coarbitrary(Object obj, Gen gen)
            {
                return coarbitrary((P6)obj, gen);
            }

            final Coarbitrary val$ca;
            final Coarbitrary val$cb;
            final Coarbitrary val$cc;
            final Coarbitrary val$cd;
            final Coarbitrary val$ce;
            final Coarbitrary val$cf;

            
            {
                ca = coarbitrary1;
                cb = coarbitrary2;
                cc = coarbitrary3;
                cd = coarbitrary4;
                ce = coarbitrary5;
                cf = coarbitrary6;
                super();
            }
        }
;
    }

    public static Coarbitrary coarbP7(Coarbitrary ca, Coarbitrary cb, Coarbitrary cc, Coarbitrary cd, Coarbitrary ce, Coarbitrary cf, Coarbitrary cg)
    {
        return new Coarbitrary(ca, cb, cc, cd, ce, cf, cg) {

            public Gen coarbitrary(P7 p, Gen g)
            {
                return ca.coarbitrary(p._1(), cb.coarbitrary(p._2(), cc.coarbitrary(p._3(), cd.coarbitrary(p._4(), ce.coarbitrary(p._5(), cf.coarbitrary(p._6(), cg.coarbitrary(p._7(), g)))))));
            }

            public volatile Gen coarbitrary(Object obj, Gen gen)
            {
                return coarbitrary((P7)obj, gen);
            }

            final Coarbitrary val$ca;
            final Coarbitrary val$cb;
            final Coarbitrary val$cc;
            final Coarbitrary val$cd;
            final Coarbitrary val$ce;
            final Coarbitrary val$cf;
            final Coarbitrary val$cg;

            
            {
                ca = coarbitrary1;
                cb = coarbitrary2;
                cc = coarbitrary3;
                cd = coarbitrary4;
                ce = coarbitrary5;
                cf = coarbitrary6;
                cg = coarbitrary7;
                super();
            }
        }
;
    }

    public static Coarbitrary coarbP8(Coarbitrary ca, Coarbitrary cb, Coarbitrary cc, Coarbitrary cd, Coarbitrary ce, Coarbitrary cf, Coarbitrary cg, Coarbitrary ch)
    {
        return new Coarbitrary(ca, cb, cc, cd, ce, cf, cg, ch) {

            public Gen coarbitrary(P8 p, Gen g)
            {
                return ca.coarbitrary(p._1(), cb.coarbitrary(p._2(), cc.coarbitrary(p._3(), cd.coarbitrary(p._4(), ce.coarbitrary(p._5(), cf.coarbitrary(p._6(), cg.coarbitrary(p._7(), ch.coarbitrary(p._8(), g))))))));
            }

            public volatile Gen coarbitrary(Object obj, Gen gen)
            {
                return coarbitrary((P8)obj, gen);
            }

            final Coarbitrary val$ca;
            final Coarbitrary val$cb;
            final Coarbitrary val$cc;
            final Coarbitrary val$cd;
            final Coarbitrary val$ce;
            final Coarbitrary val$cf;
            final Coarbitrary val$cg;
            final Coarbitrary val$ch;

            
            {
                ca = coarbitrary1;
                cb = coarbitrary2;
                cc = coarbitrary3;
                cd = coarbitrary4;
                ce = coarbitrary5;
                cf = coarbitrary6;
                cg = coarbitrary7;
                ch = coarbitrary8;
                super();
            }
        }
;
    }

    public static final Coarbitrary coarbBoolean = new Coarbitrary() {

        public Gen coarbitrary(Boolean b, Gen g)
        {
            return Variant.variant(b.booleanValue() ? 0L : 1L, g);
        }

        public volatile Gen coarbitrary(Object obj, Gen gen)
        {
            return coarbitrary((Boolean)obj, gen);
        }

    }
;
    public static final Coarbitrary coarbInteger = new Coarbitrary() {

        public Gen coarbitrary(Integer i, Gen g)
        {
            return Variant.variant(i.intValue() < 0 ? -2 * i.intValue() + 1 : 2 * i.intValue(), g);
        }

        public volatile Gen coarbitrary(Object obj, Gen gen)
        {
            return coarbitrary((Integer)obj, gen);
        }

    }
;
    public static final Coarbitrary coarbByte = new Coarbitrary() {

        public Gen coarbitrary(Byte b, Gen g)
        {
            return Variant.variant(b.byteValue() < 0 ? -2 * b.byteValue() + 1 : 2 * b.byteValue(), g);
        }

        public volatile Gen coarbitrary(Object obj, Gen gen)
        {
            return coarbitrary((Byte)obj, gen);
        }

    }
;
    public static final Coarbitrary coarbShort = new Coarbitrary() {

        public Gen coarbitrary(Short s, Gen g)
        {
            return Variant.variant(s.shortValue() < 0 ? -2 * s.shortValue() + 1 : 2 * s.shortValue(), g);
        }

        public volatile Gen coarbitrary(Object obj, Gen gen)
        {
            return coarbitrary((Short)obj, gen);
        }

    }
;
    public static final Coarbitrary coarbLong = new Coarbitrary() {

        public Gen coarbitrary(Long l, Gen g)
        {
            return Variant.variant(l.longValue() < 0L ? -2L * l.longValue() + 1L : 2L * l.longValue(), g);
        }

        public volatile Gen coarbitrary(Object obj, Gen gen)
        {
            return coarbitrary((Long)obj, gen);
        }

    }
;
    public static final Coarbitrary coarbCharacter = new Coarbitrary() {

        public Gen coarbitrary(Character c, Gen g)
        {
            return Variant.variant(c.charValue() << 1, g);
        }

        public volatile Gen coarbitrary(Object obj, Gen gen)
        {
            return coarbitrary((Character)obj, gen);
        }

    }
;
    public static final Coarbitrary coarbFloat = new Coarbitrary() {

        public Gen coarbitrary(Float f, Gen g)
        {
            return coarbInteger.coarbitrary(Integer.valueOf(Float.floatToRawIntBits(f.floatValue())), g);
        }

        public volatile Gen coarbitrary(Object obj, Gen gen)
        {
            return coarbitrary((Float)obj, gen);
        }

    }
;
    public static final Coarbitrary coarbDouble = new Coarbitrary() {

        public Gen coarbitrary(Double d, Gen g)
        {
            return coarbLong.coarbitrary(Long.valueOf(Double.doubleToRawLongBits(d.doubleValue())), g);
        }

        public volatile Gen coarbitrary(Object obj, Gen gen)
        {
            return coarbitrary((Double)obj, gen);
        }

    }
;
    public static final Coarbitrary coarbString;
    public static final Coarbitrary coarbStringBuffer = new Coarbitrary() {

        public Gen coarbitrary(StringBuffer s, Gen g)
        {
            return coarbString.coarbitrary(s.toString(), g);
        }

        public volatile Gen coarbitrary(Object obj, Gen gen)
        {
            return coarbitrary((StringBuffer)obj, gen);
        }

    }
;
    public static final Coarbitrary coarbStringBuilder = new Coarbitrary() {

        public Gen coarbitrary(StringBuilder s, Gen g)
        {
            return coarbString.coarbitrary(s.toString(), g);
        }

        public volatile Gen coarbitrary(Object obj, Gen gen)
        {
            return coarbitrary((StringBuilder)obj, gen);
        }

    }
;
    public static final Coarbitrary coarbThrowable;
    public static final Coarbitrary coarbBitSet = new Coarbitrary() {

        public Gen coarbitrary(BitSet s, Gen g)
        {
            List x = List.nil();
            for(int i = 0; i < s.size(); i++)
                x = x.snoc(Boolean.valueOf(s.get(i)));

            return coarbList(coarbBoolean).coarbitrary(x, g);
        }

        public volatile Gen coarbitrary(Object obj, Gen gen)
        {
            return coarbitrary((BitSet)obj, gen);
        }

    }
;
    public static final Coarbitrary coarbCalendar = new Coarbitrary() {

        public Gen coarbitrary(Calendar c, Gen g)
        {
            return coarbLong.coarbitrary(Long.valueOf(c.getTime().getTime()), g);
        }

        public volatile Gen coarbitrary(Object obj, Gen gen)
        {
            return coarbitrary((Calendar)obj, gen);
        }

    }
;
    public static final Coarbitrary coarbDate = new Coarbitrary() {

        public Gen coarbitrary(java.util.Date d, Gen g)
        {
            return coarbLong.coarbitrary(Long.valueOf(d.getTime()), g);
        }

        public volatile Gen coarbitrary(Object obj, Gen gen)
        {
            return coarbitrary((java.util.Date)obj, gen);
        }

    }
;
    public static final Coarbitrary coarbGregorianCalendar = new Coarbitrary() {

        public Gen coarbitrary(GregorianCalendar c, Gen g)
        {
            return coarbLong.coarbitrary(Long.valueOf(c.getTime().getTime()), g);
        }

        public volatile Gen coarbitrary(Object obj, Gen gen)
        {
            return coarbitrary((GregorianCalendar)obj, gen);
        }

    }
;
    public static final Coarbitrary coarbProperties = new Coarbitrary() {

        public Gen coarbitrary(Properties p, Gen g)
        {
            Hashtable t = new Hashtable();
            Object s;
            for(Iterator iterator = p.keySet().iterator(); iterator.hasNext(); t.put((String)s, p.getProperty((String)s)))
                s = iterator.next();

            return coarbHashtable(coarbString, coarbString).coarbitrary(t, g);
        }

        public volatile Gen coarbitrary(Object obj, Gen gen)
        {
            return coarbitrary((Properties)obj, gen);
        }

    }
;
    public static final Coarbitrary coarbSQLDate = new Coarbitrary() {

        public Gen coarbitrary(Date d, Gen g)
        {
            return coarbLong.coarbitrary(Long.valueOf(d.getTime()), g);
        }

        public volatile Gen coarbitrary(Object obj, Gen gen)
        {
            return coarbitrary((Date)obj, gen);
        }

    }
;
    public static final Coarbitrary coarbTimestamp = new Coarbitrary() {

        public Gen coarbitrary(Timestamp t, Gen g)
        {
            return coarbLong.coarbitrary(Long.valueOf(t.getTime()), g);
        }

        public volatile Gen coarbitrary(Object obj, Gen gen)
        {
            return coarbitrary((Timestamp)obj, gen);
        }

    }
;
    public static final Coarbitrary coarbTime = new Coarbitrary() {

        public Gen coarbitrary(Time t, Gen g)
        {
            return coarbLong.coarbitrary(Long.valueOf(t.getTime()), g);
        }

        public volatile Gen coarbitrary(Object obj, Gen gen)
        {
            return coarbitrary((Time)obj, gen);
        }

    }
;
    public static final Coarbitrary coarbBigInteger = new Coarbitrary() {

        public Gen coarbitrary(BigInteger i, Gen g)
        {
            return Variant.variant((i.compareTo(BigInteger.ZERO) < 0 ? i.multiply(BigInteger.valueOf(-2L).add(BigInteger.ONE)) : i.multiply(BigInteger.valueOf(2L))).longValue(), g);
        }

        public volatile Gen coarbitrary(Object obj, Gen gen)
        {
            return coarbitrary((BigInteger)obj, gen);
        }

    }
;
    public static final Coarbitrary coarbBigDecimal = new Coarbitrary() {

        public Gen coarbitrary(BigDecimal d, Gen g)
        {
            return Variant.variant((d.compareTo(BigDecimal.ZERO) < 0 ? d.multiply(BigDecimal.valueOf(-2L).add(BigDecimal.ONE)) : d.multiply(BigDecimal.valueOf(2L))).longValue(), g);
        }

        public volatile Gen coarbitrary(Object obj, Gen gen)
        {
            return coarbitrary((BigDecimal)obj, gen);
        }

    }
;

    static 
    {
        coarbString = new Coarbitrary() {

            public Gen coarbitrary(String s, Gen g)
            {
                return coarbList(coarbCharacter).coarbitrary(List.fromString(s), g);
            }

            public volatile Gen coarbitrary(Object obj, Gen gen)
            {
                return coarbitrary((String)obj, gen);
            }

        }
;
        coarbThrowable = coarbThrowable(coarbString);
    }
}
