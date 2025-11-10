// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   P.java

package fj;


// Referenced classes of package fj:
//            F, P1, P2, P3, 
//            P4, P5, P6, P7, 
//            P8, Unit

public final class P
{

    private P()
    {
        throw new UnsupportedOperationException();
    }

    public static F p1()
    {
        return new F() {

            public P1 f(Object a)
            {
                return P.p(a);
            }

            public volatile Object f(Object obj)
            {
                return f(obj);
            }

        }
;
    }

    public static P1 p(Object a)
    {
        return new P1(a) {

            public Object _1()
            {
                return a;
            }

            final Object val$a;

            
            {
                a = obj;
                super();
            }
        }
;
    }

    public static P1 lazy(P1 pa)
    {
        return pa;
    }

    public static P2 lazy(P1 pa, P1 pb)
    {
        return new P2(pa, pb) {

            public Object _1()
            {
                return pa._1();
            }

            public Object _2()
            {
                return pb._1();
            }

            final P1 val$pa;
            final P1 val$pb;

            
            {
                pa = p1_1;
                pb = p1_2;
                super();
            }
        }
;
    }

    public static P3 lazy(P1 pa, P1 pb, P1 pc)
    {
        return new P3(pa, pb, pc) {

            public Object _1()
            {
                return pa._1();
            }

            public Object _2()
            {
                return pb._1();
            }

            public Object _3()
            {
                return pc._1();
            }

            final P1 val$pa;
            final P1 val$pb;
            final P1 val$pc;

            
            {
                pa = p1_1;
                pb = p1_2;
                pc = p1_3;
                super();
            }
        }
;
    }

    public static P4 lazy(P1 pa, P1 pb, P1 pc, P1 pd)
    {
        return new P4(pa, pb, pc, pd) {

            public Object _1()
            {
                return pa._1();
            }

            public Object _2()
            {
                return pb._1();
            }

            public Object _3()
            {
                return pc._1();
            }

            public Object _4()
            {
                return pd._1();
            }

            final P1 val$pa;
            final P1 val$pb;
            final P1 val$pc;
            final P1 val$pd;

            
            {
                pa = p1_1;
                pb = p1_2;
                pc = p1_3;
                pd = p1_4;
                super();
            }
        }
;
    }

    public static P5 lazy(P1 pa, P1 pb, P1 pc, P1 pd, P1 pe)
    {
        return new P5(pa, pb, pc, pd, pe) {

            public Object _1()
            {
                return pa._1();
            }

            public Object _2()
            {
                return pb._1();
            }

            public Object _3()
            {
                return pc._1();
            }

            public Object _4()
            {
                return pd._1();
            }

            public Object _5()
            {
                return pe._1();
            }

            final P1 val$pa;
            final P1 val$pb;
            final P1 val$pc;
            final P1 val$pd;
            final P1 val$pe;

            
            {
                pa = p1_1;
                pb = p1_2;
                pc = p1_3;
                pd = p1_4;
                pe = p1_5;
                super();
            }
        }
;
    }

    public static P6 lazy(P1 pa, P1 pb, P1 pc, P1 pd, P1 pe, P1 pf)
    {
        return new P6(pa, pb, pc, pd, pe, pf) {

            public Object _1()
            {
                return pa._1();
            }

            public Object _2()
            {
                return pb._1();
            }

            public Object _3()
            {
                return pc._1();
            }

            public Object _4()
            {
                return pd._1();
            }

            public Object _5()
            {
                return pe._1();
            }

            public Object _6()
            {
                return pf._1();
            }

            final P1 val$pa;
            final P1 val$pb;
            final P1 val$pc;
            final P1 val$pd;
            final P1 val$pe;
            final P1 val$pf;

            
            {
                pa = p1_1;
                pb = p1_2;
                pc = p1_3;
                pd = p1_4;
                pe = p1_5;
                pf = p1_6;
                super();
            }
        }
;
    }

    public static P7 lazy(P1 pa, P1 pb, P1 pc, P1 pd, P1 pe, P1 pf, P1 pg)
    {
        return new P7(pa, pb, pc, pd, pe, pf, pg) {

            public Object _1()
            {
                return pa._1();
            }

            public Object _2()
            {
                return pb._1();
            }

            public Object _3()
            {
                return pc._1();
            }

            public Object _4()
            {
                return pd._1();
            }

            public Object _5()
            {
                return pe._1();
            }

            public Object _6()
            {
                return pf._1();
            }

            public Object _7()
            {
                return pg._1();
            }

            final P1 val$pa;
            final P1 val$pb;
            final P1 val$pc;
            final P1 val$pd;
            final P1 val$pe;
            final P1 val$pf;
            final P1 val$pg;

            
            {
                pa = p1_1;
                pb = p1_2;
                pc = p1_3;
                pd = p1_4;
                pe = p1_5;
                pf = p1_6;
                pg = p1_7;
                super();
            }
        }
;
    }

    public static P8 lazy(P1 pa, P1 pb, P1 pc, P1 pd, P1 pe, P1 pf, P1 pg, P1 ph)
    {
        return new P8(pa, pb, pc, pd, pe, pf, pg, ph) {

            public Object _1()
            {
                return pa._1();
            }

            public Object _2()
            {
                return pb._1();
            }

            public Object _3()
            {
                return pc._1();
            }

            public Object _4()
            {
                return pd._1();
            }

            public Object _5()
            {
                return pe._1();
            }

            public Object _6()
            {
                return pf._1();
            }

            public Object _7()
            {
                return pg._1();
            }

            public Object _8()
            {
                return ph._1();
            }

            final P1 val$pa;
            final P1 val$pb;
            final P1 val$pc;
            final P1 val$pd;
            final P1 val$pe;
            final P1 val$pf;
            final P1 val$pg;
            final P1 val$ph;

            
            {
                pa = p1_1;
                pb = p1_2;
                pc = p1_3;
                pd = p1_4;
                pe = p1_5;
                pf = p1_6;
                pg = p1_7;
                ph = p1_8;
                super();
            }
        }
;
    }

    public static F p2()
    {
        return new F() {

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
                    final _cls10 this$0;

                    
                    {
                        this.this$0 = _cls10.this;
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
;
    }

    public static P2 p(Object a, Object b)
    {
        return new P2(a, b) {

            public Object _1()
            {
                return a;
            }

            public Object _2()
            {
                return b;
            }

            final Object val$a;
            final Object val$b;

            
            {
                a = obj;
                b = obj1;
                super();
            }
        }
;
    }

    public static F p3()
    {
        return new F() {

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
                    final _cls12 this$0;

                    
                    {
                        this.this$0 = _cls12.this;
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
;
    }

    public static P3 p(Object a, Object b, Object c)
    {
        return new P3(a, b, c) {

            public Object _1()
            {
                return a;
            }

            public Object _2()
            {
                return b;
            }

            public Object _3()
            {
                return c;
            }

            final Object val$a;
            final Object val$b;
            final Object val$c;

            
            {
                a = obj;
                b = obj1;
                c = obj2;
                super();
            }
        }
;
    }

    public static F p4()
    {
        return new F() {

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
                    final _cls14 this$0;

                    
                    {
                        this.this$0 = _cls14.this;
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
;
    }

    public static P4 p(Object a, Object b, Object c, Object d)
    {
        return new P4(a, b, c, d) {

            public Object _1()
            {
                return a;
            }

            public Object _2()
            {
                return b;
            }

            public Object _3()
            {
                return c;
            }

            public Object _4()
            {
                return d;
            }

            final Object val$a;
            final Object val$b;
            final Object val$c;
            final Object val$d;

            
            {
                a = obj;
                b = obj1;
                c = obj2;
                d = obj3;
                super();
            }
        }
;
    }

    public static F p5()
    {
        return new F() {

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
                    final _cls16 this$0;

                    
                    {
                        this.this$0 = _cls16.this;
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
;
    }

    public static P5 p(Object a, Object b, Object c, Object d, Object e)
    {
        return new P5(a, b, c, d, e) {

            public Object _1()
            {
                return a;
            }

            public Object _2()
            {
                return b;
            }

            public Object _3()
            {
                return c;
            }

            public Object _4()
            {
                return d;
            }

            public Object _5()
            {
                return e;
            }

            final Object val$a;
            final Object val$b;
            final Object val$c;
            final Object val$d;
            final Object val$e;

            
            {
                a = obj;
                b = obj1;
                c = obj2;
                d = obj3;
                e = obj4;
                super();
            }
        }
;
    }

    public static F p6()
    {
        return new F() {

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
                    final _cls18 this$0;

                    
                    {
                        this.this$0 = _cls18.this;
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
;
    }

    public static P6 p(Object a, Object b, Object c, Object d, Object e, Object f)
    {
        return new P6(a, b, c, d, e, f) {

            public Object _1()
            {
                return a;
            }

            public Object _2()
            {
                return b;
            }

            public Object _3()
            {
                return c;
            }

            public Object _4()
            {
                return d;
            }

            public Object _5()
            {
                return e;
            }

            public Object _6()
            {
                return f;
            }

            final Object val$a;
            final Object val$b;
            final Object val$c;
            final Object val$d;
            final Object val$e;
            final Object val$f;

            
            {
                a = obj;
                b = obj1;
                c = obj2;
                d = obj3;
                e = obj4;
                f = obj5;
                super();
            }
        }
;
    }

    public static F p7()
    {
        return new F() {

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
                    final _cls20 this$0;

                    
                    {
                        this.this$0 = _cls20.this;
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
;
    }

    public static P7 p(Object a, Object b, Object c, Object d, Object e, Object f, Object g)
    {
        return new P7(a, b, c, d, e, f, g) {

            public Object _1()
            {
                return a;
            }

            public Object _2()
            {
                return b;
            }

            public Object _3()
            {
                return c;
            }

            public Object _4()
            {
                return d;
            }

            public Object _5()
            {
                return e;
            }

            public Object _6()
            {
                return f;
            }

            public Object _7()
            {
                return g;
            }

            final Object val$a;
            final Object val$b;
            final Object val$c;
            final Object val$d;
            final Object val$e;
            final Object val$f;
            final Object val$g;

            
            {
                a = obj;
                b = obj1;
                c = obj2;
                d = obj3;
                e = obj4;
                f = obj5;
                g = obj6;
                super();
            }
        }
;
    }

    public static F p8()
    {
        return new F() {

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
                    final _cls22 this$0;

                    
                    {
                        this.this$0 = _cls22.this;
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
;
    }

    public static P8 p(Object a, Object b, Object c, Object d, Object e, Object f, Object g, Object h)
    {
        return new P8(a, b, c, d, e, f, g, h) {

            public Object _1()
            {
                return a;
            }

            public Object _2()
            {
                return b;
            }

            public Object _3()
            {
                return c;
            }

            public Object _4()
            {
                return d;
            }

            public Object _5()
            {
                return e;
            }

            public Object _6()
            {
                return f;
            }

            public Object _7()
            {
                return g;
            }

            public Object _8()
            {
                return h;
            }

            final Object val$a;
            final Object val$b;
            final Object val$c;
            final Object val$d;
            final Object val$e;
            final Object val$f;
            final Object val$g;
            final Object val$h;

            
            {
                a = obj;
                b = obj1;
                c = obj2;
                d = obj3;
                e = obj4;
                f = obj5;
                g = obj6;
                h = obj7;
                super();
            }
        }
;
    }

    public static P1 lazy(F f)
    {
        return new P1(f) {

            public Object _1()
            {
                return f.f(Unit.unit());
            }

            final F val$f;

            
            {
                f = f1;
                super();
            }
        }
;
    }

    public static P2 lazy(F fa, F fb)
    {
        return new P2(fa, fb) {

            public Object _1()
            {
                return fa.f(Unit.unit());
            }

            public Object _2()
            {
                return fb.f(Unit.unit());
            }

            final F val$fa;
            final F val$fb;

            
            {
                fa = f;
                fb = f1;
                super();
            }
        }
;
    }

    public static P3 lazy(F fa, F fb, F fc)
    {
        return new P3(fa, fb, fc) {

            public Object _1()
            {
                return fa.f(Unit.unit());
            }

            public Object _2()
            {
                return fb.f(Unit.unit());
            }

            public Object _3()
            {
                return fc.f(Unit.unit());
            }

            final F val$fa;
            final F val$fb;
            final F val$fc;

            
            {
                fa = f;
                fb = f1;
                fc = f2;
                super();
            }
        }
;
    }

    public static P4 lazy(F fa, F fb, F fc, F fd)
    {
        return new P4(fa, fb, fc, fd) {

            public Object _1()
            {
                return fa.f(Unit.unit());
            }

            public Object _2()
            {
                return fb.f(Unit.unit());
            }

            public Object _3()
            {
                return fc.f(Unit.unit());
            }

            public Object _4()
            {
                return fd.f(Unit.unit());
            }

            final F val$fa;
            final F val$fb;
            final F val$fc;
            final F val$fd;

            
            {
                fa = f;
                fb = f1;
                fc = f2;
                fd = f3;
                super();
            }
        }
;
    }

    public static P5 lazy(F fa, F fb, F fc, F fd, F fe)
    {
        return new P5(fa, fb, fc, fd, fe) {

            public Object _1()
            {
                return fa.f(Unit.unit());
            }

            public Object _2()
            {
                return fb.f(Unit.unit());
            }

            public Object _3()
            {
                return fc.f(Unit.unit());
            }

            public Object _4()
            {
                return fd.f(Unit.unit());
            }

            public Object _5()
            {
                return fe.f(Unit.unit());
            }

            final F val$fa;
            final F val$fb;
            final F val$fc;
            final F val$fd;
            final F val$fe;

            
            {
                fa = f;
                fb = f1;
                fc = f2;
                fd = f3;
                fe = f4;
                super();
            }
        }
;
    }

    public static P6 lazy(F fa, F fb, F fc, F fd, F fe, F ff)
    {
        return new P6(fa, fb, fc, fd, fe, ff) {

            public Object _1()
            {
                return fa.f(Unit.unit());
            }

            public Object _2()
            {
                return fb.f(Unit.unit());
            }

            public Object _3()
            {
                return fc.f(Unit.unit());
            }

            public Object _4()
            {
                return fd.f(Unit.unit());
            }

            public Object _5()
            {
                return fe.f(Unit.unit());
            }

            public Object _6()
            {
                return ff.f(Unit.unit());
            }

            final F val$fa;
            final F val$fb;
            final F val$fc;
            final F val$fd;
            final F val$fe;
            final F val$ff;

            
            {
                fa = f;
                fb = f1;
                fc = f2;
                fd = f3;
                fe = f4;
                ff = f5;
                super();
            }
        }
;
    }

    public static P7 lazy(F fa, F fb, F fc, F fd, F fe, F ff, F fg)
    {
        return new P7(fa, fb, fc, fd, fe, ff, fg) {

            public Object _1()
            {
                return fa.f(Unit.unit());
            }

            public Object _2()
            {
                return fb.f(Unit.unit());
            }

            public Object _3()
            {
                return fc.f(Unit.unit());
            }

            public Object _4()
            {
                return fd.f(Unit.unit());
            }

            public Object _5()
            {
                return fe.f(Unit.unit());
            }

            public Object _6()
            {
                return ff.f(Unit.unit());
            }

            public Object _7()
            {
                return fg.f(Unit.unit());
            }

            final F val$fa;
            final F val$fb;
            final F val$fc;
            final F val$fd;
            final F val$fe;
            final F val$ff;
            final F val$fg;

            
            {
                fa = f;
                fb = f1;
                fc = f2;
                fd = f3;
                fe = f4;
                ff = f5;
                fg = f6;
                super();
            }
        }
;
    }

    public static P8 lazy(F fa, F fb, F fc, F fd, F fe, F ff, F fg, F fh)
    {
        return new P8(fa, fb, fc, fd, fe, ff, fg, fh) {

            public Object _1()
            {
                return fa.f(Unit.unit());
            }

            public Object _2()
            {
                return fb.f(Unit.unit());
            }

            public Object _3()
            {
                return fc.f(Unit.unit());
            }

            public Object _4()
            {
                return fd.f(Unit.unit());
            }

            public Object _5()
            {
                return fe.f(Unit.unit());
            }

            public Object _6()
            {
                return ff.f(Unit.unit());
            }

            public Object _7()
            {
                return fg.f(Unit.unit());
            }

            public Object _8()
            {
                return fh.f(Unit.unit());
            }

            final F val$fa;
            final F val$fb;
            final F val$fc;
            final F val$fd;
            final F val$fe;
            final F val$ff;
            final F val$fg;
            final F val$fh;

            
            {
                fa = f;
                fb = f1;
                fc = f2;
                fd = f3;
                fe = f4;
                ff = f5;
                fg = f6;
                fh = f7;
                super();
            }
        }
;
    }
}
