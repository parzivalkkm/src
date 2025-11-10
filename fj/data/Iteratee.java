// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Iteratee.java

package fj.data;

import fj.*;

// Referenced classes of package fj.data:
//            List, Option

public final class Iteratee
{
    public static abstract class IterV
    {

        public static IterV cont(F f)
        {
            return new IterV(f) {

                public Object fold(F done, F cont)
                {
                    return cont.f(f);
                }

                final F val$f;

                
                {
                    f = f1;
                    super();
                }
            }
;
        }

        public abstract Object fold(F f, F f1);

        public static IterV done(Object a, Input i)
        {
            P2 p = P.p(a, i);
            return new IterV(p) {

                public Object fold(F done, F cont)
                {
                    return done.f(p);
                }

                final P2 val$p;

                
                {
                    p = p2;
                    super();
                }
            }
;
        }

        public final Object run()
        {
            final F runCont = new F() {

                public Option f(IterV i)
                {
                    return (Option)i.fold(done, cont);
                }

                public volatile Object f(Object obj)
                {
                    return f((IterV)obj);
                }

                final F done = F1Functions.andThen(P2.__1(), Option.some_());
                final F cont = Function.constant(Option.none());
                final IterV this$0;

                
                {
                    this.this$0 = IterV.this;
                    super();
                }
            }
;
            F done = P2.__1();
            F cont = new F() {

                public Object f(F k)
                {
                    return ((Option)runCont.f(k.f(Input.eof()))).valueE("diverging iteratee");
                }

                public volatile Object f(Object obj)
                {
                    return f((F)obj);
                }

                final F val$runCont;
                final IterV this$0;

                
                {
                    this.this$0 = IterV.this;
                    runCont = f1;
                    super();
                }
            }
;
            return fold(done, cont);
        }

        public final IterV bind(final F f)
        {
            F done = new F() {

                public IterV f(P2 xe)
                {
                    final Input e = (Input)xe._2();
                    F done = new F() {

                        public IterV f(P2 y_)
                        {
                            Object y = y_._1();
                            return IterV.done(y, e);
                        }

                        public volatile Object f(Object obj)
                        {
                            return f((P2)obj);
                        }

                        final Input val$e;
                        final _cls5 this$1;

                        
                        {
                            this.this$1 = _cls5.this;
                            e = input;
                            super();
                        }
                    }
;
                    F cont = new F() {

                        public IterV f(F k)
                        {
                            return (IterV)k.f(e);
                        }

                        public volatile Object f(Object obj)
                        {
                            return f((F)obj);
                        }

                        final Input val$e;
                        final _cls5 this$1;

                        
                        {
                            this.this$1 = _cls5.this;
                            e = input;
                            super();
                        }
                    }
;
                    Object x = xe._1();
                    return (IterV)((IterV)f.f(x)).fold(done, cont);
                }

                public volatile Object f(Object obj)
                {
                    return f((P2)obj);
                }

                final F val$f;
                final IterV this$0;

                
                {
                    this.this$0 = IterV.this;
                    f = f1;
                    super();
                }
            }
;
            F cont = new F() {

                public IterV f(final F k)
                {
                    return IterV.cont(new F() {

                        public IterV f(Input e)
                        {
                            return ((IterV)k.f(e)).bind(_cls6.this.f);
                        }

                        public volatile Object f(Object obj)
                        {
                            return f((Input)obj);
                        }

                        final F val$k;
                        final _cls6 this$1;

                        
                        {
                            this.this$1 = _cls6.this;
                            k = f1;
                            super();
                        }
                    }
);
                }

                public volatile Object f(Object obj)
                {
                    return f((F)obj);
                }

                final F val$f;
                final IterV this$0;

                
                {
                    this.this$0 = IterV.this;
                    f = f1;
                    super();
                }
            }
;
            return (IterV)fold(done, cont);
        }

        public static final IterV length()
        {
            F step = new F() {

                public F f(final Integer acc)
                {
                    final P1 empty = new P1() {

                        public IterV _1()
                        {
                            return IterV.cont((F)step.f(acc));
                        }

                        public volatile Object _1()
                        {
                            return _1();
                        }

                        final Integer val$acc;
                        final _cls7 this$0;

                        
                        {
                            this.this$0 = _cls7.this;
                            acc = integer;
                            super();
                        }
                    }
;
                    final P1 el = new P1() {

                        public F _1()
                        {
                            return P.p(IterV.cont((F)step.f(Integer.valueOf(acc.intValue() + 1)))).constant();
                        }

                        public volatile Object _1()
                        {
                            return _1();
                        }

                        final Integer val$acc;
                        final _cls7 this$0;

                        
                        {
                            this.this$0 = _cls7.this;
                            acc = integer;
                            super();
                        }
                    }
;
                    final P1 eof = new P1() {

                        public IterV _1()
                        {
                            return IterV.done(acc, Input.eof());
                        }

                        public volatile Object _1()
                        {
                            return _1();
                        }

                        final Integer val$acc;
                        final _cls7 this$0;

                        
                        {
                            this.this$0 = _cls7.this;
                            acc = integer;
                            super();
                        }
                    }
;
                    return new F() {

                        public IterV f(Input s)
                        {
                            return (IterV)s.apply(empty, el, eof);
                        }

                        public volatile Object f(Object obj)
                        {
                            return f((Input)obj);
                        }

                        final P1 val$empty;
                        final P1 val$el;
                        final P1 val$eof;
                        final _cls7 this$0;

                        
                        {
                            this.this$0 = _cls7.this;
                            empty = p1;
                            el = p1_1;
                            eof = p1_2;
                            super();
                        }
                    }
;
                }

                public volatile Object f(Object obj)
                {
                    return f((Integer)obj);
                }

                final F step = this;

            }
;
            return cont((F)step.f(Integer.valueOf(0)));
        }

        public static final IterV drop(int n)
        {
            F step = new F(n) {

                public IterV f(Input s)
                {
                    return (IterV)s.apply(empty, el, eof);
                }

                public volatile Object f(Object obj)
                {
                    return f((Input)obj);
                }

                final F step = this;
                final P1 empty = new P1() {

                    public IterV _1()
                    {
                        return IterV.cont(step);
                    }

                    public volatile Object _1()
                    {
                        return _1();
                    }

                    final _cls8 this$0;

                        
                        {
                            this.this$0 = _cls8.this;
                            super();
                        }
                }
;
                final P1 el = new P1() {

                    public F _1()
                    {
                        return P.p(IterV.drop(n - 1)).constant();
                    }

                    public volatile Object _1()
                    {
                        return _1();
                    }

                    final _cls8 this$0;

                        
                        {
                            this.this$0 = _cls8.this;
                            super();
                        }
                }
;
                final P1 eof = new P1() {

                    public IterV _1()
                    {
                        return IterV.done(Unit.unit(), Input.eof());
                    }

                    public volatile Object _1()
                    {
                        return _1();
                    }

                    final _cls8 this$0;

                        
                        {
                            this.this$0 = _cls8.this;
                            super();
                        }
                }
;
                final int val$n;

                
                {
                    n = i;
                    super();
                }
            }
;
            return n != 0 ? cont(step) : done(Unit.unit(), Input.empty());
        }

        public static final IterV head()
        {
            F step = new F() {

                public IterV f(Input s)
                {
                    return (IterV)s.apply(empty, el, eof);
                }

                public volatile Object f(Object obj)
                {
                    return f((Input)obj);
                }

                final F step = this;
                final P1 empty = new P1() {

                    public IterV _1()
                    {
                        return IterV.cont(step);
                    }

                    public volatile Object _1()
                    {
                        return _1();
                    }

                    final _cls9 this$0;

                        
                        {
                            this.this$0 = _cls9.this;
                            super();
                        }
                }
;
                final P1 el = new P1() {

                    public F _1()
                    {
                        return new F() {

                            public IterV f(Object e)
                            {
                                return IterV.done(Option.some(e), Input.empty());
                            }

                            public volatile Object f(Object obj)
                            {
                                return f(obj);
                            }

                            final _cls2 this$1;

                            
                            {
                                this.this$1 = _cls2.this;
                                super();
                            }
                        }
;
                    }

                    public volatile Object _1()
                    {
                        return _1();
                    }

                    final _cls9 this$0;

                        
                        {
                            this.this$0 = _cls9.this;
                            super();
                        }
                }
;
                final P1 eof = new P1() {

                    public IterV _1()
                    {
                        return IterV.done(Option.none(), Input.eof());
                    }

                    public volatile Object _1()
                    {
                        return _1();
                    }

                    final _cls9 this$0;

                        
                        {
                            this.this$0 = _cls9.this;
                            super();
                        }
                }
;

            }
;
            return cont(step);
        }

        public static final IterV peek()
        {
            F step = new F() {

                public IterV f(Input s)
                {
                    return (IterV)s.apply(empty, el, eof);
                }

                public volatile Object f(Object obj)
                {
                    return f((Input)obj);
                }

                final F step = this;
                final P1 empty = new P1() {

                    public IterV _1()
                    {
                        return IterV.cont(step);
                    }

                    public volatile Object _1()
                    {
                        return _1();
                    }

                    final _cls10 this$0;

                        
                        {
                            this.this$0 = _cls10.this;
                            super();
                        }
                }
;
                final P1 el = new P1() {

                    public F _1()
                    {
                        return new F() {

                            public IterV f(Object e)
                            {
                                return IterV.done(Option.some(e), Input.el(e));
                            }

                            public volatile Object f(Object obj)
                            {
                                return f(obj);
                            }

                            final _cls2 this$1;

                            
                            {
                                this.this$1 = _cls2.this;
                                super();
                            }
                        }
;
                    }

                    public volatile Object _1()
                    {
                        return _1();
                    }

                    final _cls10 this$0;

                        
                        {
                            this.this$0 = _cls10.this;
                            super();
                        }
                }
;
                final P1 eof = new P1() {

                    public IterV _1()
                    {
                        return IterV.done(Option.none(), Input.eof());
                    }

                    public volatile Object _1()
                    {
                        return _1();
                    }

                    final _cls10 this$0;

                        
                        {
                            this.this$0 = _cls10.this;
                            super();
                        }
                }
;

            }
;
            return cont(step);
        }

        public static final IterV list()
        {
            F step = new F() {

                public F f(final List acc)
                {
                    final P1 empty = new P1() {

                        public IterV _1()
                        {
                            return IterV.cont((F)step.f(acc));
                        }

                        public volatile Object _1()
                        {
                            return _1();
                        }

                        final List val$acc;
                        final _cls11 this$0;

                        
                        {
                            this.this$0 = _cls11.this;
                            acc = list1;
                            super();
                        }
                    }
;
                    final P1 el = new P1() {

                        public F _1()
                        {
                            return new F() {

                                public IterV f(Object e)
                                {
                                    return IterV.cont((F)step.f(acc.cons(e)));
                                }

                                public volatile Object f(Object obj)
                                {
                                    return f(obj);
                                }

                                final _cls2 this$1;

                            
                            {
                                this.this$1 = _cls2.this;
                                super();
                            }
                            }
;
                        }

                        public volatile Object _1()
                        {
                            return _1();
                        }

                        final List val$acc;
                        final _cls11 this$0;

                        
                        {
                            this.this$0 = _cls11.this;
                            acc = list1;
                            super();
                        }
                    }
;
                    final P1 eof = new P1() {

                        public IterV _1()
                        {
                            return IterV.done(acc, Input.eof());
                        }

                        public volatile Object _1()
                        {
                            return _1();
                        }

                        final List val$acc;
                        final _cls11 this$0;

                        
                        {
                            this.this$0 = _cls11.this;
                            acc = list1;
                            super();
                        }
                    }
;
                    return new F() {

                        public IterV f(Input s)
                        {
                            return (IterV)s.apply(empty, el, eof);
                        }

                        public volatile Object f(Object obj)
                        {
                            return f((Input)obj);
                        }

                        final P1 val$empty;
                        final P1 val$el;
                        final P1 val$eof;
                        final _cls11 this$0;

                        
                        {
                            this.this$0 = _cls11.this;
                            empty = p1;
                            el = p1_1;
                            eof = p1_2;
                            super();
                        }
                    }
;
                }

                public volatile Object f(Object obj)
                {
                    return f((List)obj);
                }

                final F step = this;

            }
;
            return cont((F)step.f(List.nil()));
        }

        IterV()
        {
        }
    }

    public static abstract class Input
    {

        public abstract Object apply(P1 p1, P1 p1_1, P1 p1_2);

        public static final Input empty()
        {
            return new Input() {

                public Object apply(P1 empty, P1 el, P1 eof)
                {
                    return empty._1();
                }

            }
;
        }

        public static final Input eof()
        {
            return new Input() {

                public Object apply(P1 empty, P1 el, P1 eof)
                {
                    return eof._1();
                }

            }
;
        }

        public static final Input el(Object element)
        {
            return new Input(element) {

                public Object apply(P1 empty, P1 el, P1 eof)
                {
                    return ((F)el._1()).f(element);
                }

                final Object val$element;

                
                {
                    element = obj;
                    super();
                }
            }
;
        }

        Input()
        {
        }
    }


    private Iteratee()
    {
        throw new UnsupportedOperationException();
    }
}
