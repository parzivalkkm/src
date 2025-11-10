// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Strategy.java

package fj.control.parallel;

import fj.*;
import fj.data.*;
import fj.function.Effect1;
import java.util.concurrent.*;

// Referenced classes of package fj.control.parallel:
//            Callables

public final class Strategy
{

    private Strategy(F f)
    {
        this.f = f;
    }

    public F f()
    {
        return f;
    }

    public static Strategy strategy(F f)
    {
        return new Strategy(f);
    }

    public P1 par(P1 a)
    {
        return (P1)f().f(a);
    }

    public F concurry(F f)
    {
        return Function.compose(f(), P1.curry(f));
    }

    public F concurry(final F2 f)
    {
        return new F() {

            public F f(Object b)
            {
                return concurry((F)Function.curry(f).f(b));
            }

            public volatile Object f(Object obj)
            {
                return f(obj);
            }

            final F2 val$f;
            final Strategy this$0;

            
            {
                this.this$0 = Strategy.this;
                f = f2;
                super();
            }
        }
;
    }

    public static List mergeAll(List xs)
    {
        return xs.map(obtain());
    }

    public P1 parList(List ps)
    {
        return P1.sequence(ps.map(f()));
    }

    public P1 parMap(F f, List bs)
    {
        return P1.sequence(bs.map(concurry(f)));
    }

    public P1 parMap(F f, Array bs)
    {
        return P1.sequence(bs.map(concurry(f)));
    }

    public List parMap1(F f, List bs)
    {
        return (List)Function.compose(P1.__1(), parMapList(f)).f(bs);
    }

    public Array parMap1(F f, Array bs)
    {
        return (Array)Function.compose(P1.__1(), parMapArray(f)).f(bs);
    }

    public F parMapList(final F f)
    {
        return new F() {

            public P1 f(List as)
            {
                return parMap(f, as);
            }

            public volatile Object f(Object obj)
            {
                return f((List)obj);
            }

            final F val$f;
            final Strategy this$0;

            
            {
                this.this$0 = Strategy.this;
                f = f1;
                super();
            }
        }
;
    }

    public F parMapList()
    {
        return new F() {

            public F f(F f)
            {
                return parMapList(f);
            }

            public volatile Object f(Object obj)
            {
                return f((F)obj);
            }

            final Strategy this$0;

            
            {
                this.this$0 = Strategy.this;
                super();
            }
        }
;
    }

    public F parMapList1()
    {
        return new F() {

            public F f(final F f)
            {
                return new F() {

                    public List f(List bs)
                    {
                        return parMap1(f, bs);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((List)obj);
                    }

                    final F val$f;
                    final _cls4 this$1;

                    
                    {
                        this.this$1 = _cls4.this;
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

            final Strategy this$0;

            
            {
                this.this$0 = Strategy.this;
                super();
            }
        }
;
    }

    public F parMapArray(final F f)
    {
        return new F() {

            public P1 f(Array as)
            {
                return parMap(f, as);
            }

            public volatile Object f(Object obj)
            {
                return f((Array)obj);
            }

            final F val$f;
            final Strategy this$0;

            
            {
                this.this$0 = Strategy.this;
                f = f1;
                super();
            }
        }
;
    }

    public F parMapArray()
    {
        return new F() {

            public F f(F f)
            {
                return parMapArray(f);
            }

            public volatile Object f(Object obj)
            {
                return f((F)obj);
            }

            final Strategy this$0;

            
            {
                this.this$0 = Strategy.this;
                super();
            }
        }
;
    }

    public F parMapArray1()
    {
        return new F() {

            public F f(final F f)
            {
                return new F() {

                    public Array f(Array bs)
                    {
                        return parMap1(f, bs);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Array)obj);
                    }

                    final F val$f;
                    final _cls7 this$1;

                    
                    {
                        this.this$1 = _cls7.this;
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

            final Strategy this$0;

            
            {
                this.this$0 = Strategy.this;
                super();
            }
        }
;
    }

    public static P1 parFlatMap(Strategy s, F f, List as)
    {
        return (P1)P1.fmap(List.join()).f(s.parMap(f, as));
    }

    public static P1 parFlatMap(Strategy s, F f, Array as)
    {
        return (P1)P1.fmap(Array.join()).f(s.parMap(f, as));
    }

    public static P1 parListChunk(Strategy s, int chunkLength, List as)
    {
        return (P1)P1.fmap(List.join()).f(s.parList(as.partition(chunkLength).map(P1.sequenceList())));
    }

    public P1 parZipWith(F2 f, List bs, List cs)
    {
        return P1.sequence(bs.zipWith(cs, concurry(f)));
    }

    public P1 parZipWith(F2 f, Array bs, Array cs)
    {
        return P1.sequence(bs.zipWith(cs, concurry(f)));
    }

    public F2 parZipListWith(final F2 f)
    {
        return new F2() {

            public P1 f(List bs, List cs)
            {
                return parZipWith(f, bs, cs);
            }

            public volatile Object f(Object obj, Object obj1)
            {
                return f((List)obj, (List)obj1);
            }

            final F2 val$f;
            final Strategy this$0;

            
            {
                this.this$0 = Strategy.this;
                f = f2;
                super();
            }
        }
;
    }

    public F2 parZipArrayWith(final F2 f)
    {
        return new F2() {

            public P1 f(Array bs, Array cs)
            {
                return parZipWith(f, bs, cs);
            }

            public volatile Object f(Object obj, Object obj1)
            {
                return f((Array)obj, (Array)obj1);
            }

            final F2 val$f;
            final Strategy this$0;

            
            {
                this.this$0 = Strategy.this;
                f = f2;
                super();
            }
        }
;
    }

    public static F obtain()
    {
        return new F() {

            public P1 f(Future t)
            {
                return Strategy.obtain(t);
            }

            public volatile Object f(Object obj)
            {
                return f((Future)obj);
            }

        }
;
    }

    public static P1 obtain(Future t)
    {
        return new P1(t) {

            public Object _1()
            {
                try
                {
                    return t.get();
                }
                catch(InterruptedException e)
                {
                    Thread.currentThread().interrupt();
                    throw new Error(e);
                }
                catch(ExecutionException e)
                {
                    throw new Error(e);
                }
            }

            final Future val$t;

            
            {
                t = future;
                super();
            }
        }
;
    }

    public static Effect1 discard()
    {
        return new Effect1() {

            public void f(Future a)
            {
                ((P1)Strategy.obtain().f(a))._1();
            }

            public volatile void f(Object obj)
            {
                f((Future)obj);
            }

        }
;
    }

    public static Strategy simpleThreadStrategy()
    {
        return strategy(new F() {

            public P1 f(P1 p)
            {
                FutureTask t = new FutureTask((Callable)Java.P1_Callable().f(p));
                (new Thread(t)).start();
                return Strategy.obtain(t);
            }

            public volatile Object f(Object obj)
            {
                return f((P1)obj);
            }

        }
);
    }

    public static Strategy executorStrategy(ExecutorService s)
    {
        return strategy(new F(s) {

            public P1 f(P1 p)
            {
                return Strategy.obtain(s.submit((Callable)Java.P1_Callable().f(p)));
            }

            public volatile Object f(Object obj)
            {
                return f((P1)obj);
            }

            final ExecutorService val$s;

            
            {
                s = executorservice;
                super();
            }
        }
);
    }

    public static Strategy completionStrategy(CompletionService s)
    {
        return strategy(new F(s) {

            public P1 f(P1 p)
            {
                return Strategy.obtain(s.submit((Callable)Java.P1_Callable().f(p)));
            }

            public volatile Object f(Object obj)
            {
                return f((P1)obj);
            }

            final CompletionService val$s;

            
            {
                s = completionservice;
                super();
            }
        }
);
    }

    public static Strategy seqStrategy()
    {
        return strategy(new F() {

            public P1 f(P1 a)
            {
                return P.p(a._1());
            }

            public volatile Object f(Object obj)
            {
                return f((P1)obj);
            }

        }
);
    }

    public static Strategy idStrategy()
    {
        return strategy(Function.identity());
    }

    public Strategy xmap(F f, F g)
    {
        return strategy(Function.compose(f, Function.compose(f(), g)));
    }

    public Strategy map(F f)
    {
        return xmap(f, Function.identity());
    }

    public Strategy comap(F f)
    {
        return xmap(Function.identity(), f);
    }

    public Strategy errorStrategy(Effect1 e)
    {
        return errorStrategy(this, e);
    }

    public static Strategy errorStrategy(Strategy s, Effect1 e)
    {
        return s.comap(new F(e) {

            public P1 f(final P1 a)
            {
                return new P1() {

                    public Object _1()
                    {
                        try
                        {
                            return a._1();
                        }
                        catch(Throwable t)
                        {
                            Error error = new Error(t);
                            e.f(error);
                            throw error;
                        }
                    }

                    final P1 val$a;
                    final _cls17 this$0;

                    
                    {
                        this.this$0 = _cls17.this;
                        a = p1;
                        super();
                    }
                }
;
            }

            public volatile Object f(Object obj)
            {
                return f((P1)obj);
            }

            final Effect1 val$e;

            
            {
                e = effect1;
                super();
            }
        }
);
    }

    public static Strategy callableStrategy(Strategy s)
    {
        return s.comap(new F() {

            public P1 f(P1 a)
            {
                return (P1)P1.curry(Callables.normalise()).f(a._1());
            }

            public volatile Object f(Object obj)
            {
                return f((P1)obj);
            }

        }
);
    }

    private final F f;
}
