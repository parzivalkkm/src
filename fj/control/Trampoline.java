// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Trampoline.java

package fj.control;

import fj.*;
import fj.data.Either;
import java.util.Iterator;

public abstract class Trampoline
{
    private static final class Pure extends Normal
    {

        public Object foldNormal(F pure, F k)
        {
            return pure.f(value);
        }

        public Object fold(F n, F gs)
        {
            return n.f(this);
        }

        public Either resume()
        {
            return Either.right(value);
        }

        private final Object value;

        private Pure(Object a)
        {
            value = a;
        }

    }

    private static final class Suspend extends Normal
    {

        public Object foldNormal(F pure, F k)
        {
            return k.f(suspension);
        }

        public Object fold(F n, F gs)
        {
            return n.f(this);
        }

        public Either resume()
        {
            return Either.left(suspension);
        }

        private final P1 suspension;

        private Suspend(P1 s)
        {
            suspension = s;
        }

    }

    private static final class Codense extends Trampoline
    {

        public Object fold(F n, F gs)
        {
            return gs.f(this);
        }

        public Trampoline bind(final F f)
        {
            return codense(sub, new F() {

                public Trampoline f(final Object o)
                {
                    return Trampoline.suspend(new P1() {

                        public Trampoline _1()
                        {
                            return ((Trampoline)cont.f(o)).bind(f);
                        }

                        public volatile Object _1()
                        {
                            return _1();
                        }

                        final Object val$o;
                        final _cls1 this$1;

                        
                        {
                            this.this$1 = _cls1.this;
                            o = obj;
                            super();
                        }
                    }
);
                }

                public volatile Object f(Object obj)
                {
                    return f(obj);
                }

                final F val$f;
                final Codense this$0;

                
                {
                    this.this$0 = Codense.this;
                    f = f1;
                    super();
                }
            }
);
        }

        public Either resume()
        {
            return Either.left(sub.resume().either(new F() {

                public P1 f(P1 p)
                {
                    return p.map(new F() {

                        public Trampoline f(Trampoline ot)
                        {
                            return (Trampoline)ot.fold(new F() {

                                public Trampoline f(Normal o)
                                {
                                    return (Trampoline)o.foldNormal(new F() {

                                        public Trampoline f(Object o)
                                        {
                                            return (Trampoline)cont.f(o);
                                        }

                                        public volatile Object f(Object obj)
                                        {
                                            return f(obj);
                                        }

                                        final _cls1 this$3;

                                
                                {
                                    this.this$3 = _cls1.this;
                                    super();
                                }
                                    }
, new F() {

                                        public Trampoline f(P1 t)
                                        {
                                            return ((Trampoline)t._1()).bind(cont);
                                        }

                                        public volatile Object f(Object obj)
                                        {
                                            return f((P1)obj);
                                        }

                                        final _cls1 this$3;

                                
                                {
                                    this.this$3 = _cls1.this;
                                    super();
                                }
                                    }
);
                                }

                                public volatile Object f(Object obj)
                                {
                                    return f((Normal)obj);
                                }

                                final _cls1 this$2;

                            
                            {
                                this.this$2 = _cls1.this;
                                super();
                            }
                            }
, new F() {

                                public Trampoline f(Codense c)
                                {
                                    return Trampoline.codense(c.sub, c. new F() {

                                        public Trampoline f(Object o)
                                        {
                                            return ((Trampoline)c.cont.f(o)).bind(cont);
                                        }

                                        public volatile Object f(Object obj)
                                        {
                                            return f(obj);
                                        }

                                        final Codense val$c;
                                        final _cls2 this$3;


// JavaClassFileOutputException: Invalid index accessing method local variables table of <init>
                                    }
);
                                }

                                public volatile Object f(Object obj)
                                {
                                    return f((Codense)obj);
                                }

                                final _cls1 this$2;

                            
                            {
                                this.this$2 = _cls1.this;
                                super();
                            }
                            }
);
                        }

                        public volatile Object f(Object obj)
                        {
                            return f((Trampoline)obj);
                        }

                        final _cls2 this$1;

                        
                        {
                            this.this$1 = _cls2.this;
                            super();
                        }
                    }
);
                }

                public volatile Object f(Object obj)
                {
                    return f((P1)obj);
                }

                final Codense this$0;

                
                {
                    this.this$0 = Codense.this;
                    super();
                }
            }
, new F() {

                public P1 f(final Object o)
                {
                    return new P1() {

                        public Trampoline _1()
                        {
                            return (Trampoline)cont.f(o);
                        }

                        public volatile Object _1()
                        {
                            return _1();
                        }

                        final Object val$o;
                        final _cls3 this$1;

                        
                        {
                            this.this$1 = _cls3.this;
                            o = obj;
                            super();
                        }
                    }
;
                }

                public volatile Object f(Object obj)
                {
                    return f(obj);
                }

                final Codense this$0;

                
                {
                    this.this$0 = Codense.this;
                    super();
                }
            }
));
        }

        private final Normal sub;
        private final F cont;



        private Codense(Normal t, F k)
        {
            sub = t;
            cont = k;
        }

    }

    private static abstract class Normal extends Trampoline
    {

        public abstract Object foldNormal(F f, F f1);

        public Trampoline bind(F f)
        {
            return codense(this, f);
        }

        private Normal()
        {
        }

    }


    public Trampoline()
    {
    }

    protected static Codense codense(Normal a, F k)
    {
        return new Codense(a, k);
    }

    public static F pure()
    {
        return new F() {

            public Trampoline f(Object a)
            {
                return Trampoline.pure(a);
            }

            public volatile Object f(Object obj)
            {
                return f(obj);
            }

        }
;
    }

    public static Trampoline pure(Object a)
    {
        return new Pure(a);
    }

    public static Trampoline suspend(P1 a)
    {
        return new Suspend(a);
    }

    public static F suspend_()
    {
        return new F() {

            public Trampoline f(P1 trampolineP1)
            {
                return Trampoline.suspend(trampolineP1);
            }

            public volatile Object f(Object obj)
            {
                return f((P1)obj);
            }

        }
;
    }

    protected abstract Object fold(F f, F f1);

    public abstract Trampoline bind(F f);

    public final Trampoline map(F f)
    {
        return bind(F1Functions.o(pure(), f));
    }

    public static F bind_()
    {
        return new F() {

            public F f(final F f)
            {
                return new F() {

                    public Trampoline f(Trampoline a)
                    {
                        return a.bind(f);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Trampoline)obj);
                    }

                    final F val$f;
                    final _cls3 this$0;

                    
                    {
                        this.this$0 = _cls3.this;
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

    public static F map_()
    {
        return new F() {

            public F f(final F f)
            {
                return new F() {

                    public Trampoline f(Trampoline a)
                    {
                        return a.map(f);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Trampoline)obj);
                    }

                    final F val$f;
                    final _cls4 this$0;

                    
                    {
                        this.this$0 = _cls4.this;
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

    public static F resume_()
    {
        return new F() {

            public Either f(Trampoline aTrampoline)
            {
                return aTrampoline.resume();
            }

            public volatile Object f(Object obj)
            {
                return f((Trampoline)obj);
            }

        }
;
    }

    public abstract Either resume();

    public Object run()
    {
        Trampoline current = this;
        Iterator iterator1;
        do
        {
            Either x = current.resume();
            for(Iterator iterator = x.left().iterator(); iterator.hasNext();)
            {
                P1 t = (P1)iterator.next();
                current = (Trampoline)t._1();
            }

            iterator1 = x.right().iterator();
        } while(!iterator1.hasNext());
        Object a = iterator1.next();
        return a;
    }

    public final Trampoline apply(Trampoline lf)
    {
        return lf.bind(new F() {

            public Trampoline f(F f)
            {
                return map(f);
            }

            public volatile Object f(Object obj)
            {
                return f((F)obj);
            }

            final Trampoline this$0;

            
            {
                this.this$0 = Trampoline.this;
                super();
            }
        }
);
    }

    public final Trampoline bind(Trampoline lb, F f)
    {
        return lb.apply(map(f));
    }

    public static F liftM2(F f)
    {
        return Function.curry(new F2(f) {

            public Trampoline f(Trampoline as, Trampoline bs)
            {
                return as.bind(bs, f);
            }

            public volatile Object f(Object obj, Object obj1)
            {
                return f((Trampoline)obj, (Trampoline)obj1);
            }

            final F val$f;

            
            {
                f = f1;
                super();
            }
        }
);
    }

    public Trampoline zipWith(Trampoline b, final F2 f)
    {
        Either ea = resume();
        Either eb = b.resume();
        for(Iterator iterator = ea.left().iterator(); iterator.hasNext();)
        {
            P1 x = (P1)iterator.next();
            Iterator iterator2 = eb.left().iterator();
            if(iterator2.hasNext())
            {
                P1 y = (P1)iterator2.next();
                return suspend(x.bind(y, F2Functions.curry(new F2() {

                    public Trampoline f(Trampoline ta, final Trampoline tb)
                    {
                        return Trampoline.suspend(ta. new P1() {

                            public Trampoline _1()
                            {
                                return ta.zipWith(tb, f);
                            }

                            public volatile Object _1()
                            {
                                return _1();
                            }

                            final Trampoline val$ta;
                            final Trampoline val$tb;
                            final _cls8 this$1;


// JavaClassFileOutputException: Invalid index accessing method local variables table of <init>
                        }
);
                    }

                    public volatile Object f(Object obj, Object obj1)
                    {
                        return f((Trampoline)obj, (Trampoline)obj1);
                    }

                    final F2 val$f;
                    final Trampoline this$0;

            
            {
                this.this$0 = Trampoline.this;
                f = f2;
                super();
            }
                }
)));
            }
            iterator2 = eb.right().iterator();
            if(iterator2.hasNext())
            {
                final Object y = iterator2.next();
                return suspend(x.map(new F() {

                    public Trampoline f(Trampoline ta)
                    {
                        return ta.map(F2Functions.f(F2Functions.flip(f), y));
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Trampoline)obj);
                    }

                    final F2 val$f;
                    final Object val$y;
                    final Trampoline this$0;

            
            {
                this.this$0 = Trampoline.this;
                f = f2;
                y = obj;
                super();
            }
                }
));
            }
        }

        for(Iterator iterator1 = ea.right().iterator(); iterator1.hasNext();)
        {
            final Object x = iterator1.next();
            Iterator iterator3 = eb.right().iterator();
            if(iterator3.hasNext())
            {
                final Object y = iterator3.next();
                return suspend(new P1() {

                    public Trampoline _1()
                    {
                        return Trampoline.pure(f.f(x, y));
                    }

                    public volatile Object _1()
                    {
                        return _1();
                    }

                    final F2 val$f;
                    final Object val$x;
                    final Object val$y;
                    final Trampoline this$0;

            
            {
                this.this$0 = Trampoline.this;
                f = f2;
                x = obj;
                y = obj1;
                super();
            }
                }
);
            }
            iterator3 = eb.left().iterator();
            if(iterator3.hasNext())
            {
                P1 y = (P1)iterator3.next();
                return suspend(y.map((F)liftM2(F2Functions.curry(f)).f(pure(x))));
            }
        }

        throw Bottom.error("Match error: Trampoline is neither done nor suspended.");
    }
}
