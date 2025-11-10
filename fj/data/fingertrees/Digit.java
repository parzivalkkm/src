// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Digit.java

package fj.data.fingertrees;

import fj.*;
import fj.data.vector.*;

// Referenced classes of package fj.data.fingertrees:
//            Measured, FingerTree, Four, MakeTree, 
//            Empty, Three, Two, One

public abstract class Digit
{

    public abstract Object foldRight(F f, Object obj);

    public abstract Object foldLeft(F f, Object obj);

    public final Object reduceRight(final F f)
    {
        return match(new F() {

            public Object f(One one)
            {
                return one.value();
            }

            public volatile Object f(Object obj)
            {
                return f((One)obj);
            }

            final Digit this$0;

            
            {
                this.this$0 = Digit.this;
                super();
            }
        }
, new F() {

            public Object f(Two two)
            {
                V2 v = two.values();
                return ((F)f.f(v._1())).f(v._2());
            }

            public volatile Object f(Object obj)
            {
                return f((Two)obj);
            }

            final F val$f;
            final Digit this$0;

            
            {
                this.this$0 = Digit.this;
                f = f1;
                super();
            }
        }
, new F() {

            public Object f(Three three)
            {
                V3 v = three.values();
                return ((F)f.f(v._1())).f(((F)f.f(v._2())).f(v._3()));
            }

            public volatile Object f(Object obj)
            {
                return f((Three)obj);
            }

            final F val$f;
            final Digit this$0;

            
            {
                this.this$0 = Digit.this;
                f = f1;
                super();
            }
        }
, new F() {

            public Object f(Four four)
            {
                V4 v = four.values();
                return ((F)f.f(v._1())).f(((F)f.f(v._2())).f(((F)f.f(v._3())).f(v._4())));
            }

            public volatile Object f(Object obj)
            {
                return f((Four)obj);
            }

            final F val$f;
            final Digit this$0;

            
            {
                this.this$0 = Digit.this;
                f = f1;
                super();
            }
        }
);
    }

    public final Object reduceLeft(final F f)
    {
        return match(new F() {

            public Object f(One one)
            {
                return one.value();
            }

            public volatile Object f(Object obj)
            {
                return f((One)obj);
            }

            final Digit this$0;

            
            {
                this.this$0 = Digit.this;
                super();
            }
        }
, new F() {

            public Object f(Two two)
            {
                V2 v = two.values();
                return ((F)f.f(v._1())).f(v._2());
            }

            public volatile Object f(Object obj)
            {
                return f((Two)obj);
            }

            final F val$f;
            final Digit this$0;

            
            {
                this.this$0 = Digit.this;
                f = f1;
                super();
            }
        }
, new F() {

            public Object f(Three three)
            {
                V3 v = three.values();
                return ((F)f.f(((F)f.f(v._1())).f(v._2()))).f(v._3());
            }

            public volatile Object f(Object obj)
            {
                return f((Three)obj);
            }

            final F val$f;
            final Digit this$0;

            
            {
                this.this$0 = Digit.this;
                f = f1;
                super();
            }
        }
, new F() {

            public Object f(Four four)
            {
                V4 v = four.values();
                return ((F)f.f(((F)f.f(((F)f.f(v._1())).f(v._2()))).f(v._3()))).f(v._4());
            }

            public volatile Object f(Object obj)
            {
                return f((Four)obj);
            }

            final F val$f;
            final Digit this$0;

            
            {
                this.this$0 = Digit.this;
                f = f1;
                super();
            }
        }
);
    }

    public final Digit map(final F f, final Measured m)
    {
        return (Digit)match(new F() {

            public Digit f(One one)
            {
                return new One(m, f.f(one.value()));
            }

            public volatile Object f(Object obj)
            {
                return f((One)obj);
            }

            final Measured val$m;
            final F val$f;
            final Digit this$0;

            
            {
                this.this$0 = Digit.this;
                m = measured;
                f = f1;
                super();
            }
        }
, new F() {

            public Digit f(Two two)
            {
                return new Two(m, two.values().map(f));
            }

            public volatile Object f(Object obj)
            {
                return f((Two)obj);
            }

            final Measured val$m;
            final F val$f;
            final Digit this$0;

            
            {
                this.this$0 = Digit.this;
                m = measured;
                f = f1;
                super();
            }
        }
, new F() {

            public Digit f(Three three)
            {
                return new Three(m, three.values().map(f));
            }

            public volatile Object f(Object obj)
            {
                return f((Three)obj);
            }

            final Measured val$m;
            final F val$f;
            final Digit this$0;

            
            {
                this.this$0 = Digit.this;
                m = measured;
                f = f1;
                super();
            }
        }
, new F() {

            public Digit f(Four four)
            {
                return new Four(m, four.values().map(f));
            }

            public volatile Object f(Object obj)
            {
                return f((Four)obj);
            }

            final Measured val$m;
            final F val$f;
            final Digit this$0;

            
            {
                this.this$0 = Digit.this;
                m = measured;
                f = f1;
                super();
            }
        }
);
    }

    public abstract Object match(F f, F f1, F f2, F f3);

    Digit(Measured m)
    {
        this.m = m;
    }

    public final Object measure()
    {
        return foldLeft(Function.curry(new F2() {

            public Object f(Object v, Object a)
            {
                return m.sum(v, m.measure(a));
            }

            final Digit this$0;

            
            {
                this.this$0 = Digit.this;
                super();
            }
        }
), m.zero());
    }

    public final FingerTree toTree()
    {
        final MakeTree mk = FingerTree.mkTree(m);
        return (FingerTree)match(new F() {

            public FingerTree f(One one)
            {
                return mk.single(one.value());
            }

            public volatile Object f(Object obj)
            {
                return f((One)obj);
            }

            final MakeTree val$mk;
            final Digit this$0;

            
            {
                this.this$0 = Digit.this;
                mk = maketree;
                super();
            }
        }
, new F() {

            public FingerTree f(Two two)
            {
                return mk.deep(mk.one(two.values()._1()), new Empty(m.nodeMeasured()), mk.one(two.values()._2()));
            }

            public volatile Object f(Object obj)
            {
                return f((Two)obj);
            }

            final MakeTree val$mk;
            final Digit this$0;

            
            {
                this.this$0 = Digit.this;
                mk = maketree;
                super();
            }
        }
, new F() {

            public FingerTree f(Three three)
            {
                return mk.deep(mk.two(three.values()._1(), three.values()._2()), new Empty(m.nodeMeasured()), mk.one(three.values()._3()));
            }

            public volatile Object f(Object obj)
            {
                return f((Three)obj);
            }

            final MakeTree val$mk;
            final Digit this$0;

            
            {
                this.this$0 = Digit.this;
                mk = maketree;
                super();
            }
        }
, new F() {

            public FingerTree f(Four four)
            {
                return mk.deep(mk.two(four.values()._1(), four.values()._2()), new Empty(m.nodeMeasured()), mk.two(four.values()._3(), four.values()._4()));
            }

            public volatile Object f(Object obj)
            {
                return f((Four)obj);
            }

            final MakeTree val$mk;
            final Digit this$0;

            
            {
                this.this$0 = Digit.this;
                mk = maketree;
                super();
            }
        }
);
    }

    private final Measured m;

}
