// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   P1.java

package fj;

import fj.data.Array;
import fj.data.List;
import fj.data.Stream;
import java.lang.ref.SoftReference;

// Referenced classes of package fj:
//            F, Function, P, Show, 
//            F2

public abstract class P1
{

    public P1()
    {
    }

    public abstract Object _1();

    public static F __1()
    {
        return new F() {

            public Object f(P1 p)
            {
                return p._1();
            }

            public volatile Object f(Object obj)
            {
                return f((P1)obj);
            }

        }
;
    }

    public static F fmap(F f)
    {
        return new F(f) {

            public P1 f(P1 a)
            {
                return a.map(f);
            }

            public volatile Object f(Object obj)
            {
                return f((P1)obj);
            }

            final F val$f;

            
            {
                f = f1;
                super();
            }
        }
;
    }

    public P1 bind(final F f)
    {
        final P1 self = this;
        return new P1() {

            public Object _1()
            {
                return ((P1)f.f(self._1()))._1();
            }

            final F val$f;
            final P1 val$self;
            final P1 this$0;

            
            {
                this.this$0 = P1.this;
                f = f1;
                self = p1;
                super();
            }
        }
;
    }

    public static F curry(F f)
    {
        return new F(f) {

            public P1 f(final Object a)
            {
                return new P1() {

                    public Object _1()
                    {
                        return f.f(a);
                    }

                    final Object val$a;
                    final _cls4 this$0;

                    
                    {
                        this.this$0 = _cls4.this;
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

            final F val$f;

            
            {
                f = f1;
                super();
            }
        }
;
    }

    public P1 apply(P1 cf)
    {
        final P1 self = this;
        return cf.bind(new F() {

            public P1 f(F f)
            {
                return (P1)P1.fmap(f).f(self);
            }

            public volatile Object f(Object obj)
            {
                return f((F)obj);
            }

            final P1 val$self;
            final P1 this$0;

            
            {
                this.this$0 = P1.this;
                self = p1;
                super();
            }
        }
);
    }

    public P1 bind(P1 cb, F f)
    {
        return cb.apply((P1)fmap(f).f(this));
    }

    public static P1 join(P1 a)
    {
        return a.bind(Function.identity());
    }

    public static F liftM2(F f)
    {
        return Function.curry(new F2(f) {

            public P1 f(P1 pa, P1 pb)
            {
                return pa.bind(pb, f);
            }

            public volatile Object f(Object obj, Object obj1)
            {
                return f((P1)obj, (P1)obj1);
            }

            final F val$f;

            
            {
                f = f1;
                super();
            }
        }
);
    }

    public static P1 sequence(List as)
    {
        return (P1)as.foldRight(liftM2(List.cons()), P.p(List.nil()));
    }

    public static F sequenceList()
    {
        return new F() {

            public P1 f(List as)
            {
                return P1.sequence(as);
            }

            public volatile Object f(Object obj)
            {
                return f((List)obj);
            }

        }
;
    }

    public static P1 sequence(Stream as)
    {
        return (P1)as.foldRight(liftM2(Stream.cons()), P.p(Stream.nil()));
    }

    public static P1 sequence(Array as)
    {
        return new P1(as) {

            public Array _1()
            {
                return as.map(P1.__1());
            }

            public volatile Object _1()
            {
                return _1();
            }

            final Array val$as;

            
            {
                as = array;
                super();
            }
        }
;
    }

    public P1 map(final F f)
    {
        final P1 self = this;
        return new P1() {

            public Object _1()
            {
                return f.f(self._1());
            }

            final F val$f;
            final P1 val$self;
            final P1 this$0;

            
            {
                this.this$0 = P1.this;
                f = f1;
                self = p1;
                super();
            }
        }
;
    }

    public P1 memo()
    {
        final P1 self = this;
        return new P1() {

            public Object _1()
            {
                Object a = v == null ? null : v.get();
                if(a == null)
                    synchronized(latch)
                    {
                        if(v == null || v.get() == null)
                            a = self._1();
                        v = new SoftReference(a);
                    }
                return a;
            }

            private final Object latch = new Object();
            private volatile SoftReference v;
            final P1 val$self;
            final P1 this$0;

            
            {
                this.this$0 = P1.this;
                self = p1;
                super();
            }
        }
;
    }

    static P1 memo(F f)
    {
        return P.lazy(f).memo();
    }

    public F constant()
    {
        return new F() {

            public Object f(Object b)
            {
                return _1();
            }

            final P1 this$0;

            
            {
                this.this$0 = P1.this;
                super();
            }
        }
;
    }

    public String toString()
    {
        return Show.p1Show(Show.anyShow()).showS(this);
    }
}
