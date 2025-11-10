// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Callables.java

package fj.control.parallel;

import fj.*;
import fj.data.*;
import java.util.concurrent.Callable;

public final class Callables
{

    private Callables()
    {
    }

    public static Callable callable(Object a)
    {
        return new Callable(a) {

            public Object call()
                throws Exception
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

    public static Callable callable(Exception e)
    {
        return new Callable(e) {

            public Object call()
                throws Exception
            {
                throw e;
            }

            final Exception val$e;

            
            {
                e = exception;
                super();
            }
        }
;
    }

    public static F callable()
    {
        return new F() {

            public Callable f(Object a)
            {
                return Callables.callable(a);
            }

            public volatile Object f(Object obj)
            {
                return f(obj);
            }

        }
;
    }

    public static F callable(F f)
    {
        return new F(f) {

            public Callable f(final Object a)
            {
                return new Callable() {

                    public Object call()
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

    public static F arrow()
    {
        return new F() {

            public F f(F f)
            {
                return Callables.callable(f);
            }

            public volatile Object f(Object obj)
            {
                return f((F)obj);
            }

        }
;
    }

    public static Callable bind(Callable a, F f)
    {
        return new Callable(f, a) {

            public Object call()
                throws Exception
            {
                return ((Callable)f.f(a.call())).call();
            }

            final F val$f;
            final Callable val$a;

            
            {
                f = f1;
                a = callable1;
                super();
            }
        }
;
    }

    public static F fmap(F f)
    {
        return new F(f) {

            public Callable f(Callable a)
            {
                return Callables.bind(a, Callables.callable(f));
            }

            public volatile Object f(Object obj)
            {
                return f((Callable)obj);
            }

            final F val$f;

            
            {
                f = f1;
                super();
            }
        }
;
    }

    public static Callable apply(Callable ca, Callable cf)
    {
        return bind(cf, new F(ca) {

            public Callable f(F f)
            {
                return (Callable)Callables.fmap(f).f(ca);
            }

            public volatile Object f(Object obj)
            {
                return f((F)obj);
            }

            final Callable val$ca;

            
            {
                ca = callable1;
                super();
            }
        }
);
    }

    public static Callable bind(Callable ca, Callable cb, F f)
    {
        return apply(cb, (Callable)fmap(f).f(ca));
    }

    public static Callable join(Callable a)
    {
        return bind(a, Function.identity());
    }

    public static F liftM2(F f)
    {
        return Function.curry(new F2(f) {

            public Callable f(Callable ca, Callable cb)
            {
                return Callables.bind(ca, cb, f);
            }

            public volatile Object f(Object obj, Object obj1)
            {
                return f((Callable)obj, (Callable)obj1);
            }

            final F val$f;

            
            {
                f = f1;
                super();
            }
        }
);
    }

    public static Callable sequence(List as)
    {
        return (Callable)as.foldRight(liftM2(List.cons()), callable(List.nil()));
    }

    public static F sequence_()
    {
        return new F() {

            public Callable f(List as)
            {
                return Callables.sequence(as);
            }

            public volatile Object f(Object obj)
            {
                return f((List)obj);
            }

        }
;
    }

    public static P1 option(Callable a)
    {
        return new P1(a) {

            public Option _1()
            {
                try
                {
                    return Option.some(a.call());
                }
                catch(Exception e)
                {
                    return Option.none();
                }
            }

            public volatile Object _1()
            {
                return _1();
            }

            final Callable val$a;

            
            {
                a = callable1;
                super();
            }
        }
;
    }

    public static F option()
    {
        return new F() {

            public P1 f(Callable a)
            {
                return Callables.option(a);
            }

            public volatile Object f(Object obj)
            {
                return f((Callable)obj);
            }

        }
;
    }

    public static P1 either(Callable a)
    {
        return new P1(a) {

            public Either _1()
            {
                try
                {
                    return Either.right(a.call());
                }
                catch(Exception e)
                {
                    return Either.left(e);
                }
            }

            public volatile Object _1()
            {
                return _1();
            }

            final Callable val$a;

            
            {
                a = callable1;
                super();
            }
        }
;
    }

    public static F either()
    {
        return new F() {

            public P1 f(Callable a)
            {
                return Callables.either(a);
            }

            public volatile Object f(Object obj)
            {
                return f((Callable)obj);
            }

        }
;
    }

    public static Callable fromEither(P1 e)
    {
        return new Callable(e) {

            public Object call()
                throws Exception
            {
                Either e1 = (Either)e._1();
                if(e1.isLeft())
                    throw (Exception)e1.left().value();
                else
                    return e1.right().value();
            }

            final P1 val$e;

            
            {
                e = p1;
                super();
            }
        }
;
    }

    public static F fromEither()
    {
        return new F() {

            public Callable f(P1 e)
            {
                return Callables.fromEither(e);
            }

            public volatile Object f(Object obj)
            {
                return f((P1)obj);
            }

        }
;
    }

    public static Callable fromOption(P1 o)
    {
        return new Callable(o) {

            public Object call()
                throws Exception
            {
                Option o1 = (Option)o._1();
                if(o1.isSome())
                    return o1.some();
                else
                    throw new Exception("No value.");
            }

            final P1 val$o;

            
            {
                o = p1;
                super();
            }
        }
;
    }

    public static F fromOption()
    {
        return new F() {

            public Callable f(P1 o)
            {
                return Callables.fromOption(o);
            }

            public volatile Object f(Object obj)
            {
                return f((P1)obj);
            }

        }
;
    }

    public static Callable normalise(Callable a)
    {
        try
        {
            return callable(a.call());
        }
        catch(Exception e)
        {
            return callable(e);
        }
    }

    public static F normalise()
    {
        return new F() {

            public Callable f(Callable a)
            {
                return Callables.normalise(a);
            }

            public volatile Object f(Object obj)
            {
                return f((Callable)obj);
            }

        }
;
    }
}
