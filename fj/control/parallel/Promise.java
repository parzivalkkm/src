// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Promise.java

package fj.control.parallel;

import fj.*;
import fj.data.*;
import fj.function.Effect1;
import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.*;

// Referenced classes of package fj.control.parallel:
//            Actor, Strategy, Callables

public final class Promise
{

    private Promise(Strategy s, Actor qa)
    {
        v = Option.none();
        this.s = s;
        actor = qa;
    }

    private static Promise mkPromise(Strategy s)
    {
        Actor q = Actor.queueActor(s, new Effect1() {

            public void f(P2 p)
            {
                Promise snd = (Promise)p._2();
                Queue as = snd.waiting;
                if(((Either)p._1()).isLeft())
                {
                    Object a = ((P1)((Either)p._1()).left().value())._1();
                    snd.v = Option.some(a);
                    snd.l.countDown();
                    for(; !as.isEmpty(); ((Actor)as.remove()).act(a));
                } else
                if(snd.v.isNone())
                    as.add(((Either)p._1()).right().value());
                else
                    ((Actor)((Either)p._1()).right().value()).act(snd.v.some());
            }

            public volatile void f(Object obj)
            {
                f((P2)obj);
            }

        }
);
        return new Promise(s, q);
    }

    public static Promise promise(Strategy s, P1 a)
    {
        Promise p = mkPromise(s);
        p.actor.act(P.p(Either.left(a), p));
        return p;
    }

    public static F promise(Strategy s)
    {
        return new F(s) {

            public Promise f(P1 a)
            {
                return Promise.promise(s, a);
            }

            public volatile Object f(Object obj)
            {
                return f((P1)obj);
            }

            final Strategy val$s;

            
            {
                s = strategy;
                super();
            }
        }
;
    }

    public static Promise promise(Strategy s, Callable a)
    {
        return promise(s, ((P1) (new P1(a) {

            public Callable _1()
            {
                return Callables.normalise(a);
            }

            public volatile Object _1()
            {
                return _1();
            }

            final Callable val$a;

            
            {
                a = callable;
                super();
            }
        }
)));
    }

    public static F promise(Strategy s, F f)
    {
        return new F(s, f) {

            public Promise f(Object a)
            {
                return Promise.promise(s, (P1)P1.curry(f).f(a));
            }

            public volatile Object f(Object obj)
            {
                return f(obj);
            }

            final Strategy val$s;
            final F val$f;

            
            {
                s = strategy;
                f = f1;
                super();
            }
        }
;
    }

    public void to(Actor a)
    {
        actor.act(P.p(Either.right(a), this));
    }

    public Promise fmap(F f)
    {
        return bind(promise(s, f));
    }

    public static F fmap_(F f)
    {
        return new F(f) {

            public Promise f(Promise a)
            {
                return a.fmap(f);
            }

            public volatile Object f(Object obj)
            {
                return f((Promise)obj);
            }

            final F val$f;

            
            {
                f = f1;
                super();
            }
        }
;
    }

    public static Promise join(Promise p)
    {
        F id = Function.identity();
        return p.bind(id);
    }

    public static Promise join(Strategy s, P1 p)
    {
        return join(promise(s, p));
    }

    public Promise bind(F f)
    {
        final Promise r = mkPromise(s);
        Actor ab = Actor.actor(s, new Effect1() {

            public void f(Object b)
            {
                r.actor.act(P.p(Either.left(P.p(b)), r));
            }

            final Promise val$r;
            final Promise this$0;

            
            {
                this.this$0 = Promise.this;
                r = promise1;
                super();
            }
        }
);
        to(ab.promise().comap(f));
        return r;
    }

    public Promise apply(Promise pf)
    {
        return pf.bind(new F() {

            public Promise f(F f)
            {
                return fmap(f);
            }

            public volatile Object f(Object obj)
            {
                return f((F)obj);
            }

            final Promise this$0;

            
            {
                this.this$0 = Promise.this;
                super();
            }
        }
);
    }

    public Promise bind(Promise pb, F f)
    {
        return pb.apply(fmap(f));
    }

    public Promise bind(P1 p, F f)
    {
        return join(s, p).apply(fmap(f));
    }

    public static F liftM2(F f)
    {
        return Function.curry(new F2(f) {

            public Promise f(Promise ca, Promise cb)
            {
                return ca.bind(cb, f);
            }

            public volatile Object f(Object obj, Object obj1)
            {
                return f((Promise)obj, (Promise)obj1);
            }

            final F val$f;

            
            {
                f = f1;
                super();
            }
        }
);
    }

    public static Promise sequence(Strategy s, List as)
    {
        return join((Promise)foldRight(s, liftM2(List.cons()), promise(s, P.p(List.nil()))).f(as));
    }

    public static F sequence(Strategy s)
    {
        return new F(s) {

            public Promise f(List as)
            {
                return Promise.sequence(s, as);
            }

            public volatile Object f(Object obj)
            {
                return f((List)obj);
            }

            final Strategy val$s;

            
            {
                s = strategy;
                super();
            }
        }
;
    }

    public static Promise sequence(Strategy s, Stream as)
    {
        return join((Promise)foldRightS(s, Function.curry(new F2() {

            public Promise f(Promise o, final P1 p)
            {
                return o.bind(new F() {

                    public Promise f(Object a)
                    {
                        return ((Promise)p._1()).fmap((F)Stream.cons_().f(a));
                    }

                    public volatile Object f(Object obj)
                    {
                        return f(obj);
                    }

                    final P1 val$p;
                    final _cls10 this$0;

                    
                    {
                        this.this$0 = _cls10.this;
                        p = p1;
                        super();
                    }
                }
);
            }

            public volatile Object f(Object obj, Object obj1)
            {
                return f((Promise)obj, (P1)obj1);
            }

        }
), promise(s, P.p(Stream.nil()))).f(as));
    }

    public static F sequenceS(Strategy s)
    {
        return new F(s) {

            public Promise f(List as)
            {
                return Promise.sequence(s, as);
            }

            public volatile Object f(Object obj)
            {
                return f((List)obj);
            }

            final Strategy val$s;

            
            {
                s = strategy;
                super();
            }
        }
;
    }

    public static Promise sequence(Strategy s, P1 p)
    {
        return join(promise(s, p)).fmap(P.p1());
    }

    public static F foldRight(Strategy s, F f, Object b)
    {
        return new F(s, b, f) {

            public Promise f(List as)
            {
                return as.isEmpty() ? Promise.promise(s, P.p(b)) : (Promise)((F)Promise.liftM2(f).f(Promise.promise(s, P.p(as.head())))).f(Promise.join(s, (P1)P1.curry(this).f(as.tail())));
            }

            public volatile Object f(Object obj)
            {
                return f((List)obj);
            }

            final Strategy val$s;
            final Object val$b;
            final F val$f;

            
            {
                s = strategy;
                b = obj;
                f = f1;
                super();
            }
        }
;
    }

    public static F foldRightS(Strategy s, F f, Object b)
    {
        return new F(s, b, f) {

            public Promise f(final Stream as)
            {
                return as.isEmpty() ? Promise.promise(s, P.p(b)) : (Promise)((F)Promise.liftM2(f).f(Promise.promise(s, P.p(as.head())))).f(Promise.join(s, new P1() {

                    public Promise _1()
                    {
                        return f((Stream)as.tail()._1()).fmap(P.p1());
                    }

                    public volatile Object _1()
                    {
                        return _1();
                    }

                    final Stream val$as;
                    final _cls13 this$0;

                    
                    {
                        this.this$0 = _cls13.this;
                        as = stream;
                        super();
                    }
                }
));
            }

            public volatile Object f(Object obj)
            {
                return f((Stream)obj);
            }

            final Strategy val$s;
            final Object val$b;
            final F val$f;

            
            {
                s = strategy;
                b = obj;
                f = f1;
                super();
            }
        }
;
    }

    public Object claim()
    {
        try
        {
            l.await();
        }
        catch(InterruptedException e)
        {
            throw new Error(e);
        }
        return v.some();
    }

    public Option claim(long timeout, TimeUnit unit)
    {
        try
        {
            if(l.await(timeout, unit))
                return v;
        }
        catch(InterruptedException e)
        {
            throw new Error(e);
        }
        return Option.none();
    }

    public boolean isFulfilled()
    {
        return v.isSome();
    }

    public Promise cobind(final F f)
    {
        return promise(s, new P1() {

            public Object _1()
            {
                return f.f(Promise.this);
            }

            final F val$f;
            final Promise this$0;

            
            {
                this.this$0 = Promise.this;
                f = f1;
                super();
            }
        }
);
    }

    public Promise cojoin()
    {
        F id = Function.identity();
        return cobind(id);
    }

    public Stream sequenceW(final Stream fs)
    {
        return fs.isEmpty() ? Stream.nil() : Stream.cons(((F)fs.head()).f(this), new P1() {

            public Stream _1()
            {
                return sequenceW((Stream)fs.tail()._1());
            }

            public volatile Object _1()
            {
                return _1();
            }

            final Stream val$fs;
            final Promise this$0;

            
            {
                this.this$0 = Promise.this;
                fs = stream;
                super();
            }
        }
);
    }

    private final Actor actor;
    private final Strategy s;
    private final CountDownLatch l = new CountDownLatch(1);
    private volatile Option v;
    private final Queue waiting = new LinkedList();





}
