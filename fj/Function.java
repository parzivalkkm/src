// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Function.java

package fj;

import fj.data.Option;

// Referenced classes of package fj:
//            F, F2, F3, F4, 
//            F5, F6, F7, F8

public final class Function
{

    private Function()
    {
        throw new UnsupportedOperationException();
    }

    public static F apply(Object a)
    {
        return new F(a) {

            public Object f(F k)
            {
                return k.f(a);
            }

            public volatile Object f(Object obj)
            {
                return f((F)obj);
            }

            final Object val$a;

            
            {
                a = obj;
                super();
            }
        }
;
    }

    public static F compose()
    {
        return new F() {

            public F f(final F f)
            {
                return new F() {

                    public F f(F g)
                    {
                        return Function.compose(f, g);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((F)obj);
                    }

                    final F val$f;
                    final _cls2 this$0;

                    
                    {
                        this.this$0 = _cls2.this;
                        f = f1;
                        super();
                    }
                }
;
            }

            public volatile Object f(Object obj)
            {
                return f((F)obj);
            }

        }
;
    }

    public static F compose(F f, F g)
    {
        return new F(f, g) {

            public Object f(Object a)
            {
                return f.f(g.f(a));
            }

            final F val$f;
            final F val$g;

            
            {
                f = f1;
                g = f2;
                super();
            }
        }
;
    }

    public static F compose2(F f, F g)
    {
        return new F(f, g) {

            public F f(final Object a)
            {
                return new F() {

                    public Object f(Object b)
                    {
                        return _cls4.this.f.f(((F)g.f(a)).f(b));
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
            final F val$g;

            
            {
                f = f1;
                g = f2;
                super();
            }
        }
;
    }

    public static F andThen()
    {
        return new F() {

            public F f(final F g)
            {
                return new F() {

                    public F f(F f)
                    {
                        return Function.andThen(g, f);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((F)obj);
                    }

                    final F val$g;
                    final _cls5 this$0;

                    
                    {
                        this.this$0 = _cls5.this;
                        g = f1;
                        super();
                    }
                }
;
            }

            public volatile Object f(Object obj)
            {
                return f((F)obj);
            }

        }
;
    }

    public static F andThen(F g, F f)
    {
        return new F(f, g) {

            public Object f(Object a)
            {
                return f.f(g.f(a));
            }

            final F val$f;
            final F val$g;

            
            {
                f = f1;
                g = f2;
                super();
            }
        }
;
    }

    public static F identity()
    {
        return new F() {

            public Object f(Object a)
            {
                return a;
            }

        }
;
    }

    public static F constant()
    {
        return new F() {

            public F f(Object b)
            {
                return Function.constant(b);
            }

            public volatile Object f(Object obj)
            {
                return f(obj);
            }

        }
;
    }

    public static F constant(Object b)
    {
        return new F(b) {

            public Object f(Object a)
            {
                return b;
            }

            final Object val$b;

            
            {
                b = obj;
                super();
            }
        }
;
    }

    public static F vary(F f)
    {
        return new F(f) {

            public Object f(Object a)
            {
                return f.f(a);
            }

            final F val$f;

            
            {
                f = f1;
                super();
            }
        }
;
    }

    public static F vary()
    {
        return new F() {

            public F f(F f)
            {
                return Function.vary(f);
            }

            public volatile Object f(Object obj)
            {
                return f((F)obj);
            }

        }
;
    }

    public static F flip()
    {
        return new F() {

            public F f(F f)
            {
                return Function.flip(f);
            }

            public volatile Object f(Object obj)
            {
                return f((F)obj);
            }

        }
;
    }

    public static F flip(F f)
    {
        return new F(f) {

            public F f(final Object b)
            {
                return new F() {

                    public Object f(Object a)
                    {
                        return ((F)_cls13.this.f.f(a)).f(b);
                    }

                    final Object val$b;
                    final _cls13 this$0;

                    
                    {
                        this.this$0 = _cls13.this;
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

            final F val$f;

            
            {
                f = f1;
                super();
            }
        }
;
    }

    public static F2 flip(F2 f)
    {
        return new F2(f) {

            public Object f(Object b, Object a)
            {
                return f.f(a, b);
            }

            final F2 val$f;

            
            {
                f = f2;
                super();
            }
        }
;
    }

    public static F flip2()
    {
        return new F() {

            public F2 f(F2 f)
            {
                return Function.flip(f);
            }

            public volatile Object f(Object obj)
            {
                return f((F2)obj);
            }

        }
;
    }

    public static F nullable(F f)
    {
        return new F(f) {

            public Option f(Object a)
            {
                return a != null ? Option.some(f.f(a)) : Option.none();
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

    public static F curry(F2 f)
    {
        return new F(f) {

            public F f(final Object a)
            {
                return new F() {

                    public Object f(Object b)
                    {
                        return _cls17.this.f.f(a, b);
                    }

                    final Object val$a;
                    final _cls17 this$0;

                    
                    {
                        this.this$0 = _cls17.this;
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

            final F2 val$f;

            
            {
                f = f2;
                super();
            }
        }
;
    }

    public static F curry(F2 f, Object a)
    {
        return (F)curry(f).f(a);
    }

    public static F uncurryF2()
    {
        return new F() {

            public F2 f(F f)
            {
                return Function.uncurryF2(f);
            }

            public volatile Object f(Object obj)
            {
                return f((F)obj);
            }

        }
;
    }

    public static F2 uncurryF2(F f)
    {
        return new F2(f) {

            public Object f(Object a, Object b)
            {
                return ((F)f.f(a)).f(b);
            }

            final F val$f;

            
            {
                f = f1;
                super();
            }
        }
;
    }

    public static F curry(F3 f)
    {
        return new F(f) {

            public F f(final Object a)
            {
                return new F() {

                    public F f(final Object b)
                    {
                        return new F() {

                            public Object f(Object c)
                            {
                                return _fld0.f.f(a, b, c);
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

            final F3 val$f;

            
            {
                f = f3;
                super();
            }
        }
;
    }

    public static F curry(F3 f, Object a)
    {
        return (F)curry(f).f(a);
    }

    public static F curry(F3 f, Object a, Object b)
    {
        return (F)curry(f, a).f(b);
    }

    public static F uncurryF3()
    {
        return new F() {

            public F3 f(F f)
            {
                return Function.uncurryF3(f);
            }

            public volatile Object f(Object obj)
            {
                return f((F)obj);
            }

        }
;
    }

    public static F3 uncurryF3(F f)
    {
        return new F3(f) {

            public Object f(Object a, Object b, Object c)
            {
                return ((F)((F)f.f(a)).f(b)).f(c);
            }

            final F val$f;

            
            {
                f = f1;
                super();
            }
        }
;
    }

    public static F curry(F4 f)
    {
        return new F(f) {

            public F f(final Object a)
            {
                return new F() {

                    public F f(final Object b)
                    {
                        return new F() {

                            public F f(final Object c)
                            {
                                return new F() {

                                    public Object f(Object d)
                                    {
                                        return _fld0.f.f(a, b, c, d);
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
                    final _cls23 this$0;

                    
                    {
                        this.this$0 = _cls23.this;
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

            final F4 val$f;

            
            {
                f = f4;
                super();
            }
        }
;
    }

    public static F curry(F4 f, Object a)
    {
        return (F)curry(f).f(a);
    }

    public static F curry(F4 f, Object a, Object b)
    {
        return (F)((F)curry(f).f(a)).f(b);
    }

    public static F curry(F4 f, Object a, Object b, Object c)
    {
        return (F)((F)((F)curry(f).f(a)).f(b)).f(c);
    }

    public static F uncurryF4()
    {
        return new F() {

            public F4 f(F f)
            {
                return Function.uncurryF4(f);
            }

            public volatile Object f(Object obj)
            {
                return f((F)obj);
            }

        }
;
    }

    public static F4 uncurryF4(F f)
    {
        return new F4(f) {

            public Object f(Object a, Object b, Object c, Object d)
            {
                return ((F)((F)((F)f.f(a)).f(b)).f(c)).f(d);
            }

            final F val$f;

            
            {
                f = f1;
                super();
            }
        }
;
    }

    public static F curry(F5 f)
    {
        return new F(f) {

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

                                            public Object f(Object e)
                                            {
                                                return _fld0.f.f(a, b, c, d, e);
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
                    final _cls26 this$0;

                    
                    {
                        this.this$0 = _cls26.this;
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

            final F5 val$f;

            
            {
                f = f5;
                super();
            }
        }
;
    }

    public static F curry(F5 f, Object a)
    {
        return (F)curry(f).f(a);
    }

    public static F curry(F5 f, Object a, Object b)
    {
        return (F)((F)curry(f).f(a)).f(b);
    }

    public static F curry(F5 f, Object a, Object b, Object c)
    {
        return (F)((F)((F)curry(f).f(a)).f(b)).f(c);
    }

    public static F curry(F5 f, Object a, Object b, Object c, Object d)
    {
        return (F)((F)((F)((F)curry(f).f(a)).f(b)).f(c)).f(d);
    }

    public static F uncurryF5()
    {
        return new F() {

            public F5 f(F f)
            {
                return Function.uncurryF5(f);
            }

            public volatile Object f(Object obj)
            {
                return f((F)obj);
            }

        }
;
    }

    public static F5 uncurryF5(F f)
    {
        return new F5(f) {

            public Object f(Object a, Object b, Object c, Object d, Object e)
            {
                return ((F)((F)((F)((F)f.f(a)).f(b)).f(c)).f(d)).f(e);
            }

            final F val$f;

            
            {
                f = f1;
                super();
            }
        }
;
    }

    public static F curry(F6 f)
    {
        return new F(f) {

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

                                                    public Object f(Object f$)
                                                    {
                                                        return _fld0.f.f(a, b, c, d, e, f$);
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
                    final _cls29 this$0;

                    
                    {
                        this.this$0 = _cls29.this;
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

            final F6 val$f;

            
            {
                f = f6;
                super();
            }
        }
;
    }

    public static F uncurryF6()
    {
        return new F() {

            public F6 f(F f)
            {
                return Function.uncurryF6(f);
            }

            public volatile Object f(Object obj)
            {
                return f((F)obj);
            }

        }
;
    }

    public static F6 uncurryF6(F f)
    {
        return new F6(f) {

            public Object f(Object a, Object b, Object c, Object d, Object e, Object f$)
            {
                return ((F)((F)((F)((F)((F)f.f(a)).f(b)).f(c)).f(d)).f(e)).f(f$);
            }

            final F val$f;

            
            {
                f = f1;
                super();
            }
        }
;
    }

    public static F curry(F7 f)
    {
        return new F(f) {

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

                                                    public F f(final Object f$)
                                                    {
                                                        return new F() {

                                                            public Object f(Object g)
                                                            {
                                                                return _fld0.f.f(a, b, c, d, e, f$, g);
                                                            }

                                                            final Object val$f$;
                                                            final _cls1 this$5;

                                        
                                        {
                                            this.this$5 = _cls1.this;
                                            f$ = obj;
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
                    final _cls32 this$0;

                    
                    {
                        this.this$0 = _cls32.this;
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

            final F7 val$f;

            
            {
                f = f7;
                super();
            }
        }
;
    }

    public static F curry(F7 f, Object a)
    {
        return (F)curry(f).f(a);
    }

    public static F curry(F7 f, Object a, Object b)
    {
        return (F)((F)curry(f).f(a)).f(b);
    }

    public static F curry(F7 f, Object a, Object b, Object c)
    {
        return (F)((F)((F)curry(f).f(a)).f(b)).f(c);
    }

    public static F curry(F7 f, Object a, Object b, Object c, Object d)
    {
        return (F)((F)((F)((F)curry(f).f(a)).f(b)).f(c)).f(d);
    }

    public static F curry(F7 f, Object a, Object b, Object c, Object d, Object e)
    {
        return (F)((F)((F)((F)((F)curry(f).f(a)).f(b)).f(c)).f(d)).f(e);
    }

    public static F curry(F7 f, Object a, Object b, Object c, Object d, Object e, Object f$)
    {
        return (F)((F)((F)((F)((F)((F)curry(f).f(a)).f(b)).f(c)).f(d)).f(e)).f(f$);
    }

    public static F uncurryF7()
    {
        return new F() {

            public F7 f(F f)
            {
                return Function.uncurryF7(f);
            }

            public volatile Object f(Object obj)
            {
                return f((F)obj);
            }

        }
;
    }

    public static F7 uncurryF7(F f)
    {
        return new F7(f) {

            public Object f(Object a, Object b, Object c, Object d, Object e, Object f$, Object g)
            {
                return ((F)((F)((F)((F)((F)((F)f.f(a)).f(b)).f(c)).f(d)).f(e)).f(f$)).f(g);
            }

            final F val$f;

            
            {
                f = f1;
                super();
            }
        }
;
    }

    public static F curry(F8 f)
    {
        return new F(f) {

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

                                                    public F f(final Object f$)
                                                    {
                                                        return new F() {

                                                            public F f(final Object g)
                                                            {
                                                                return new F() {

                                                                    public Object f(Object h)
                                                                    {
                                                                        return _fld0.f.f(a, b, c, d, e, , g, h);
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

                                                            final Object val$f$;
                                                            final _cls1 this$5;

                                        
                                        {
                                            this.this$5 = _cls1.this;
                                            f$ = obj;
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
                    final _cls35 this$0;

                    
                    {
                        this.this$0 = _cls35.this;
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

            final F8 val$f;

            
            {
                f = f8;
                super();
            }
        }
;
    }

    public static F curry(F8 f, Object a)
    {
        return (F)curry(f).f(a);
    }

    public static F curry(F8 f, Object a, Object b)
    {
        return (F)((F)curry(f).f(a)).f(b);
    }

    public static F curry(F8 f, Object a, Object b, Object c)
    {
        return (F)((F)((F)curry(f).f(a)).f(b)).f(c);
    }

    public static F curry(F8 f, Object a, Object b, Object c, Object d)
    {
        return (F)((F)((F)((F)curry(f).f(a)).f(b)).f(c)).f(d);
    }

    public static F curry(F8 f, Object a, Object b, Object c, Object d, Object e)
    {
        return (F)((F)((F)((F)((F)curry(f).f(a)).f(b)).f(c)).f(d)).f(e);
    }

    public static F curry(F8 f, Object a, Object b, Object c, Object d, Object e, Object f$)
    {
        return (F)((F)((F)((F)((F)((F)curry(f).f(a)).f(b)).f(c)).f(d)).f(e)).f(f$);
    }

    public static F curry(F8 f, Object a, Object b, Object c, Object d, Object e, Object f$, Object g)
    {
        return (F)((F)((F)((F)((F)((F)((F)curry(f).f(a)).f(b)).f(c)).f(d)).f(e)).f(f$)).f(g);
    }

    public static F uncurryF8()
    {
        return new F() {

            public F8 f(F f)
            {
                return Function.uncurryF8(f);
            }

            public volatile Object f(Object obj)
            {
                return f((F)obj);
            }

        }
;
    }

    public static F8 uncurryF8(F f)
    {
        return new F8(f) {

            public Object f(Object a, Object b, Object c, Object d, Object e, Object f$, Object g, 
                    Object h)
            {
                return ((F)((F)((F)((F)((F)((F)((F)f.f(a)).f(b)).f(c)).f(d)).f(e)).f(f$)).f(g)).f(h);
            }

            final F val$f;

            
            {
                f = f1;
                super();
            }
        }
;
    }

    public static F bind(F ma, F f)
    {
        return new F(f, ma) {

            public Object f(Object m)
            {
                return ((F)f.f(ma.f(m))).f(m);
            }

            final F val$f;
            final F val$ma;

            
            {
                f = f1;
                ma = f2;
                super();
            }
        }
;
    }

    public static F apply(F cab, F ca)
    {
        return bind(cab, new F(ca) {

            public F f(final F f)
            {
                return Function.compose(new F() {

                    public Object f(Object a)
                    {
                        return f.f(a);
                    }

                    final F val$f;
                    final _cls39 this$0;

                    
                    {
                        this.this$0 = _cls39.this;
                        f = f1;
                        super();
                    }
                }
, ca);
            }

            public volatile Object f(Object obj)
            {
                return f((F)obj);
            }

            final F val$ca;

            
            {
                ca = f1;
                super();
            }
        }
);
    }

    public static F bind(F ca, F cb, F f)
    {
        return apply(compose(f, ca), cb);
    }

    public static F on(F a, F f)
    {
        return compose(compose((F)andThen().f(f), a), f);
    }

    public static F lift(F f)
    {
        return curry(new F2(f) {

            public F f(F ca, F cb)
            {
                return Function.bind(ca, cb, f);
            }

            public volatile Object f(Object obj, Object obj1)
            {
                return f((F)obj, (F)obj1);
            }

            final F val$f;

            
            {
                f = f1;
                super();
            }
        }
);
    }

    public static F join(F f)
    {
        return bind(f, identity());
    }

    public static F partialApply2(F f, Object b)
    {
        return new F(f, b) {

            public Object f(Object a)
            {
                return Function.uncurryF2(f).f(a, b);
            }

            final F val$f;
            final Object val$b;

            
            {
                f = f1;
                b = obj;
                super();
            }
        }
;
    }

    public static F partialApply3(F f, Object c)
    {
        return new F(f, c) {

            public F f(final Object a)
            {
                return new F() {

                    public Object f(Object b)
                    {
                        return Function.uncurryF3(_cls42.this.f).f(a, b, c);
                    }

                    final Object val$a;
                    final _cls42 this$0;

                    
                    {
                        this.this$0 = _cls42.this;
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
            final Object val$c;

            
            {
                f = f1;
                c = obj;
                super();
            }
        }
;
    }

    public static F partialApply4(F f, Object d)
    {
        return new F(f, d) {

            public F f(final Object a)
            {
                return new F() {

                    public F f(final Object b)
                    {
                        return new F() {

                            public Object f(Object c)
                            {
                                return Function.uncurryF4(_fld0.f).f(a, b, c, d);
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
                    final _cls43 this$0;

                    
                    {
                        this.this$0 = _cls43.this;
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
            final Object val$d;

            
            {
                f = f1;
                d = obj;
                super();
            }
        }
;
    }

    public static F partialApply5(F f, Object e)
    {
        return new F(f, e) {

            public F f(final Object a)
            {
                return new F() {

                    public F f(final Object b)
                    {
                        return new F() {

                            public F f(final Object c)
                            {
                                return new F() {

                                    public Object f(Object d)
                                    {
                                        return Function.uncurryF5(_fld0.f).f(a, b, c, d, e);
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
                    final _cls44 this$0;

                    
                    {
                        this.this$0 = _cls44.this;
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
            final Object val$e;

            
            {
                f = f1;
                e = obj;
                super();
            }
        }
;
    }

    public static F partialApply6(F f, Object f$)
    {
        return new F(f, f$) {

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

                                            public Object f(Object e)
                                            {
                                                return Function.uncurryF6(_fld0.f).f(a, b, c, d, e, );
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
                    final _cls45 this$0;

                    
                    {
                        this.this$0 = _cls45.this;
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
            final Object val$f$;

            
            {
                f = f1;
                f$ = obj;
                super();
            }
        }
;
    }

    public static F partialApply7(F f, Object g)
    {
        return new F(f, g) {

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

                                                    public Object f(Object f$)
                                                    {
                                                        return Function.uncurryF7(_fld0.f).f(a, b, c, d, e, f$, g);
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
                    final _cls46 this$0;

                    
                    {
                        this.this$0 = _cls46.this;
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
            final Object val$g;

            
            {
                f = f1;
                g = obj;
                super();
            }
        }
;
    }

    public static F partialApply8(F f, Object h)
    {
        return new F(f, h) {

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

                                                    public F f(final Object f$)
                                                    {
                                                        return new F() {

                                                            public Object f(Object g)
                                                            {
                                                                return Function.uncurryF8(_fld0.f).f(a, b, c, d, e, f$, g, h);
                                                            }

                                                            final Object val$f$;
                                                            final _cls1 this$5;

                                        
                                        {
                                            this.this$5 = _cls1.this;
                                            f$ = obj;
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
                    final _cls47 this$0;

                    
                    {
                        this.this$0 = _cls47.this;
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
            final Object val$h;

            
            {
                f = f1;
                h = obj;
                super();
            }
        }
;
    }
}
