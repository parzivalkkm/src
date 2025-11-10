// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Gen.java

package fj.test;

import fj.*;
import fj.data.Array;
import fj.data.List;
import fj.function.Effect1;

// Referenced classes of package fj.test:
//            Rand

public final class Gen
{

    private Gen(F f)
    {
        this.f = f;
    }

    public Object gen(int i, Rand r)
    {
        return ((F)f.f(Integer.valueOf(i))).f(r);
    }

    public Gen map(final F f)
    {
        return new Gen(new F() {

            public F f(final Integer i)
            {
                return new F() {

                    public Object f(Rand r)
                    {
                        return _cls1.this.f.f(gen(i.intValue(), r));
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Rand)obj);
                    }

                    final Integer val$i;
                    final _cls1 this$1;

                    
                    {
                        this.this$1 = _cls1.this;
                        i = integer;
                        super();
                    }
                }
;
            }

            public volatile Object f(Object obj)
            {
                return f((Integer)obj);
            }

            final F val$f;
            final Gen this$0;

            
            {
                this.this$0 = Gen.this;
                f = f1;
                super();
            }
        }
);
    }

    public Gen filter(final F f)
    {
        return gen(Function.curry(new F2() {

            public Object f(Integer i, Rand r)
            {
                Object a;
                do
                    a = gen(i.intValue(), r);
                while(!((Boolean)f.f(a)).booleanValue());
                return a;
            }

            public volatile Object f(Object obj, Object obj1)
            {
                return f((Integer)obj, (Rand)obj1);
            }

            final F val$f;
            final Gen this$0;

            
            {
                this.this$0 = Gen.this;
                f = f1;
                super();
            }
        }
));
    }

    public Unit foreach(Integer i, Rand r, F f)
    {
        return (Unit)f.f(((F)this.f.f(i)).f(r));
    }

    public void foreachDoEffect(Integer i, Rand r, Effect1 f)
    {
        f.f(((F)this.f.f(i)).f(r));
    }

    public Gen bind(final F f)
    {
        return new Gen(new F() {

            public F f(final Integer i)
            {
                return new F() {

                    public Object f(Rand r)
                    {
                        return ((F)((Gen)_cls3.this.f.f(gen(i.intValue(), r))).f.f(i)).f(r);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Rand)obj);
                    }

                    final Integer val$i;
                    final _cls3 this$1;

                    
                    {
                        this.this$1 = _cls3.this;
                        i = integer;
                        super();
                    }
                }
;
            }

            public volatile Object f(Object obj)
            {
                return f((Integer)obj);
            }

            final F val$f;
            final Gen this$0;

            
            {
                this.this$0 = Gen.this;
                f = f1;
                super();
            }
        }
);
    }

    public Gen bind(Gen gb, F f)
    {
        return gb.apply(map(f));
    }

    public Gen bind(Gen gb, Gen gc, F f)
    {
        return gc.apply(bind(gb, f));
    }

    public Gen bind(Gen gb, Gen gc, Gen gd, F f)
    {
        return gd.apply(bind(gb, gc, f));
    }

    public Gen bind(Gen gb, Gen gc, Gen gd, Gen ge, F f)
    {
        return ge.apply(bind(gb, gc, gd, f));
    }

    public Gen bind(Gen gb, Gen gc, Gen gd, Gen ge, Gen gf, F f)
    {
        return gf.apply(bind(gb, gc, gd, ge, f));
    }

    public Gen bind(Gen gb, Gen gc, Gen gd, Gen ge, Gen gf, Gen gg, F f)
    {
        return gg.apply(bind(gb, gc, gd, ge, gf, f));
    }

    public Gen bind(Gen gb, Gen gc, Gen gd, Gen ge, Gen gf, Gen gg, Gen gh, 
            F f)
    {
        return gh.apply(bind(gb, gc, gd, ge, gf, gg, f));
    }

    public Gen apply(Gen gf)
    {
        return gf.bind(new F() {

            public Gen f(final F f)
            {
                return map(new F() {

                    public Object f(Object a)
                    {
                        return f.f(a);
                    }

                    final F val$f;
                    final _cls4 this$1;

                    
                    {
                        this.this$1 = _cls4.this;
                        f = f1;
                        super();
                    }
                }
);
            }

            public volatile Object f(Object obj)
            {
                return f((F)obj);
            }

            final Gen this$0;

            
            {
                this.this$0 = Gen.this;
                super();
            }
        }
);
    }

    public Gen resize(final int s)
    {
        return new Gen(new F() {

            public F f(Integer i)
            {
                return new F() {

                    public Object f(Rand r)
                    {
                        return ((F)_fld0.f.f(Integer.valueOf(s))).f(r);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Rand)obj);
                    }

                    final _cls5 this$1;

                    
                    {
                        this.this$1 = _cls5.this;
                        super();
                    }
                }
;
            }

            public volatile Object f(Object obj)
            {
                return f((Integer)obj);
            }

            final int val$s;
            final Gen this$0;

            
            {
                this.this$0 = Gen.this;
                s = i;
                super();
            }
        }
);
    }

    public static Gen gen(F f)
    {
        return new Gen(f);
    }

    public static Gen sequence(List gs)
    {
        return (Gen)gs.foldRight(new F() {

            public F f(Gen ga)
            {
                return ga. new F() {

                    public Gen f(Gen gas)
                    {
                        return ga.bind(gas, List.cons());
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Gen)obj);
                    }

                    final Gen val$ga;
                    final _cls6 this$0;


// JavaClassFileOutputException: Invalid index accessing method local variables table of <init>
                }
;
            }

            public volatile Object f(Object obj)
            {
                return f((Gen)obj);
            }

        }
, value(List.nil()));
    }

    public static Gen sequenceN(int n, Gen g)
    {
        return sequence(List.replicate(n, g));
    }

    public static Gen parameterised(F f)
    {
        return new Gen(Function.curry(new F2(f) {

            public Object f(Integer i, Rand r)
            {
                return ((Gen)((F)f.f(i)).f(r)).gen(i.intValue(), r);
            }

            public volatile Object f(Object obj, Object obj1)
            {
                return f((Integer)obj, (Rand)obj1);
            }

            final F val$f;

            
            {
                f = f1;
                super();
            }
        }
));
    }

    public static Gen sized(F f)
    {
        return parameterised(Function.flip(Function.constant(f)));
    }

    public static Gen value(Object a)
    {
        return new Gen(new F(a) {

            public F f(Integer i)
            {
                return new F() {

                    public Object f(Rand r)
                    {
                        return a;
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Rand)obj);
                    }

                    final _cls8 this$0;

                    
                    {
                        this.this$0 = _cls8.this;
                        super();
                    }
                }
;
            }

            public volatile Object f(Object obj)
            {
                return f((Integer)obj);
            }

            final Object val$a;

            
            {
                a = obj;
                super();
            }
        }
);
    }

    public static Gen choose(int from, int to)
    {
        int f = Math.min(from, to);
        int t = Math.max(from, to);
        return parameterised(Function.curry(new F2(f, t) {

            public Gen f(Integer i, Rand r)
            {
                return Gen.value(Integer.valueOf(r.choose(f, t)));
            }

            public volatile Object f(Object obj, Object obj1)
            {
                return f((Integer)obj, (Rand)obj1);
            }

            final int val$f;
            final int val$t;

            
            {
                f = i;
                t = j;
                super();
            }
        }
));
    }

    public static Gen choose(double from, double to)
    {
        double f = Math.min(from, to);
        double t = Math.max(from, to);
        return parameterised(new F(f, t) {

            public F f(Integer i)
            {
                return new F() {

                    public Gen f(Rand r)
                    {
                        return Gen.value(Double.valueOf(r.choose(_cls10.this.f, t)));
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Rand)obj);
                    }

                    final _cls10 this$0;

                    
                    {
                        this.this$0 = _cls10.this;
                        super();
                    }
                }
;
            }

            public volatile Object f(Object obj)
            {
                return f((Integer)obj);
            }

            final double val$f;
            final double val$t;

            
            {
                f = d;
                t = d1;
                super();
            }
        }
);
    }

    public static Gen fail()
    {
        return new Gen(new F() {

            public F f(Integer i)
            {
                return new F() {

                    public Object f(Rand r)
                    {
                        throw Bottom.error("Failing generator");
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Rand)obj);
                    }

                    final _cls11 this$0;

                    
                    {
                        this.this$0 = _cls11.this;
                        super();
                    }
                }
;
            }

            public volatile Object f(Object obj)
            {
                return f((Integer)obj);
            }

        }
);
    }

    public static Gen join(Gen g)
    {
        return g.bind(Function.identity());
    }

    public static Gen frequency(List gs)
    {
        F f = P2.__1();
        return choose(1, ((Integer)Monoid.intAdditionMonoid.sumLeft(gs.map(f))).intValue()).bind(new F(gs) {

            public Gen f(Integer i)
            {
                final class _cls1Pick
                {

                    Gen pick(int n, List gs)
                    {
                        if(gs.isEmpty())
                        {
                            return Gen.fail();
                        } else
                        {
                            int k = ((Integer)((P2)gs.head())._1()).intValue();
                            return n > k ? pick(n - k, gs.tail()) : (Gen)((P2)gs.head())._2();
                        }
                    }

            _cls1Pick()
            {
            }
                }

                return (new _cls1Pick()).pick(i.intValue(), gs);
            }

            public volatile Object f(Object obj)
            {
                return f((Integer)obj);
            }

            final List val$gs;

            
            {
                gs = list;
                super();
            }
        }
);
    }

    public static Gen elemFrequency(List as)
    {
        return frequency(as.map(new F() {

            public P2 f(P2 p)
            {
                return p.map2(new F() {

                    public Gen f(Object a)
                    {
                        return Gen.value(a);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f(obj);
                    }

                    final _cls13 this$0;

                    
                    {
                        this.this$0 = _cls13.this;
                        super();
                    }
                }
);
            }

            public volatile Object f(Object obj)
            {
                return f((P2)obj);
            }

        }
));
    }

    public static transient Gen elements(Object as[])
    {
        return Array.array(as).isEmpty() ? fail() : choose(0, as.length - 1).map(new F(as) {

            public Object f(Integer i)
            {
                return as[i.intValue()];
            }

            public volatile Object f(Object obj)
            {
                return f((Integer)obj);
            }

            final Object val$as[];

            
            {
                as = aobj;
                super();
            }
        }
);
    }

    public static Gen oneOf(List gs)
    {
        return gs.isEmpty() ? fail() : choose(0, gs.length() - 1).bind(new F(gs) {

            public Gen f(Integer i)
            {
                return (Gen)gs.index(i.intValue());
            }

            public volatile Object f(Object obj)
            {
                return f((Integer)obj);
            }

            final List val$gs;

            
            {
                gs = list;
                super();
            }
        }
);
    }

    public static Gen listOf(Gen g, int x)
    {
        return sized(new F(x, g) {

            public Gen f(Integer size)
            {
                return Gen.choose(x, size.intValue()).bind(new F() {

                    public Gen f(Integer n)
                    {
                        return Gen.sequenceN(n.intValue(), g);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Integer)obj);
                    }

                    final _cls16 this$0;

                    
                    {
                        this.this$0 = _cls16.this;
                        super();
                    }
                }
);
            }

            public volatile Object f(Object obj)
            {
                return f((Integer)obj);
            }

            final int val$x;
            final Gen val$g;

            
            {
                x = i;
                g = gen1;
                super();
            }
        }
);
    }

    public static Gen listOf(Gen g)
    {
        return listOf(g, 0);
    }

    public static Gen listOf1(Gen g)
    {
        return listOf(g, 1);
    }

    public static Gen pick(int n, List as)
    {
        return n >= 0 && n <= as.length() ? sequenceN(n, choose(0, as.length() - 1)).map(new F(as) {

            public List f(List is)
            {
                List r = List.nil();
                List iis = is.sort(Ord.intOrd);
                for(List aas = as.zipIndex(); iis.isNotEmpty() && aas.isNotEmpty(); aas = aas.tail())
                    if(((Integer)iis.head()).equals(((P2)aas.head())._2()))
                        iis = iis.tail();
                    else
                        r = r.snoc(((P2)aas.head())._1());

                return r;
            }

            public volatile Object f(Object obj)
            {
                return f((List)obj);
            }

            final List val$as;

            
            {
                as = list;
                super();
            }
        }
) : fail();
    }

    public static Gen someOf(List as)
    {
        return choose(0, as.length()).bind(new F(as) {

            public Gen f(Integer i)
            {
                return Gen.pick(i.intValue(), as);
            }

            public volatile Object f(Object obj)
            {
                return f((Integer)obj);
            }

            final List val$as;

            
            {
                as = list;
                super();
            }
        }
);
    }

    public static Gen promote(F f)
    {
        return new Gen(new F(f) {

            public F f(final Integer i)
            {
                return new F() {

                    public F f(final Rand r)
                    {
                        return new F() {

                            public Object f(Object a)
                            {
                                return ((F)((Gen)_fld0.f.f(a)).f.f(i)).f(r);
                            }

                            final Rand val$r;
                            final _cls1 this$1;

                        
                        {
                            this.this$1 = _cls1.this;
                            r = rand;
                            super();
                        }
                        }
;
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Rand)obj);
                    }

                    final Integer val$i;
                    final _cls19 this$0;

                    
                    {
                        this.this$0 = _cls19.this;
                        i = integer;
                        super();
                    }
                }
;
            }

            public volatile Object f(Object obj)
            {
                return f((Integer)obj);
            }

            final F val$f;

            
            {
                f = f1;
                super();
            }
        }
);
    }

    private final F f;

}
