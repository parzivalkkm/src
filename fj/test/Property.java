// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Property.java

package fj.test;

import fj.*;
import fj.data.*;

// Referenced classes of package fj.test:
//            Result, Gen, CheckResult, Rand, 
//            Arbitrary, Shrink, Arg

public final class Property
{

    private Property(F f)
    {
        this.f = f;
    }

    public Result prop(int i, Rand r)
    {
        return (Result)((F)f.f(Integer.valueOf(i))).f(r);
    }

    public Gen gen()
    {
        return Gen.gen(new F() {

            public F f(final Integer i)
            {
                return new F() {

                    public Result f(Rand r)
                    {
                        return (Result)((F)_fld0.f.f(i)).f(r);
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

            final Property this$0;

            
            {
                this.this$0 = Property.this;
                super();
            }
        }
);
    }

    public Property and(Property p)
    {
        return fromGen(gen().bind(p.gen(), new F() {

            public F f(final Result res1)
            {
                return new F() {

                    public Result f(Result res2)
                    {
                        return !res1.isException() && !res1.isFalsified() ? !res2.isException() && !res2.isFalsified() ? !res1.isProven() && !res1.isUnfalsified() ? !res2.isProven() && !res2.isUnfalsified() ? Result.noResult() : res1 : res2 : res2 : res1;
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Result)obj);
                    }

                    final Result val$res1;
                    final _cls2 this$1;

                    
                    {
                        this.this$1 = _cls2.this;
                        res1 = result;
                        super();
                    }
                }
;
            }

            public volatile Object f(Object obj)
            {
                return f((Result)obj);
            }

            final Property this$0;

            
            {
                this.this$0 = Property.this;
                super();
            }
        }
));
    }

    public Property or(Property p)
    {
        return fromGen(gen().bind(p.gen(), new F() {

            public F f(final Result res1)
            {
                return new F() {

                    public Result f(Result res2)
                    {
                        return !res1.isException() && !res1.isFalsified() ? !res2.isException() && !res2.isFalsified() ? !res1.isProven() && !res1.isUnfalsified() ? !res2.isProven() && !res2.isUnfalsified() ? Result.noResult() : res2 : res1 : res2 : res1;
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Result)obj);
                    }

                    final Result val$res1;
                    final _cls3 this$1;

                    
                    {
                        this.this$1 = _cls3.this;
                        res1 = result;
                        super();
                    }
                }
;
            }

            public volatile Object f(Object obj)
            {
                return f((Result)obj);
            }

            final Property this$0;

            
            {
                this.this$0 = Property.this;
                super();
            }
        }
));
    }

    public Property sequence(Property p)
    {
        return fromGen(gen().bind(p.gen(), new F() {

            public F f(final Result res1)
            {
                return new F() {

                    public Result f(Result res2)
                    {
                        return !res1.isException() && !res1.isProven() && !res1.isUnfalsified() ? !res2.isException() && !res2.isProven() && !res2.isUnfalsified() ? res1.isFalsified() ? res2 : res2.isFalsified() ? res1 : Result.noResult() : res2 : res1;
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Result)obj);
                    }

                    final Result val$res1;
                    final _cls4 this$1;

                    
                    {
                        this.this$1 = _cls4.this;
                        res1 = result;
                        super();
                    }
                }
;
            }

            public volatile Object f(Object obj)
            {
                return f((Result)obj);
            }

            final Property this$0;

            
            {
                this.this$0 = Property.this;
                super();
            }
        }
));
    }

    public CheckResult check(Rand r, int minSuccessful, int maxDiscarded, int minSize, int maxSize)
    {
        int s;
        int d;
        float sz;
        s = 0;
        d = 0;
        sz = minSize;
_L2:
        float size = s != 0 || d != 0 ? sz + ((float)maxSize - sz) / (float)(minSuccessful - s) : minSize;
        CheckResult res;
        Result x;
        x = (Result)((F)f.f(Integer.valueOf(Math.round(size)))).f(r);
        if(!x.isNoResult())
            break MISSING_BLOCK_LABEL_115;
        if(d + 1 >= maxDiscarded)
        {
            res = CheckResult.exhausted(s, d + 1);
            break MISSING_BLOCK_LABEL_283;
        }
        sz = size;
        d++;
        continue; /* Loop/switch isn't completed */
        if(x.isProven())
        {
            res = CheckResult.proven((List)x.args().some(), s + 1, d);
            break MISSING_BLOCK_LABEL_283;
        }
        if(!x.isUnfalsified())
            break; /* Loop/switch isn't completed */
        if(s + 1 >= minSuccessful)
        {
            res = CheckResult.passed(s + 1, d);
            break MISSING_BLOCK_LABEL_283;
        }
        sz = size;
        s++;
        if(true) goto _L2; else goto _L1
_L1:
        if(x.isFalsified())
        {
            res = CheckResult.falsified((List)x.args().some(), s, d);
            break MISSING_BLOCK_LABEL_283;
        }
        if(!x.isException()) goto _L2; else goto _L3
_L3:
        res = CheckResult.propException((List)x.args().some(), (Throwable)x.exception().some(), s, d);
        break MISSING_BLOCK_LABEL_283;
        Throwable t;
        t;
        res = CheckResult.genException(t, s, d);
        return res;
    }

    public CheckResult check(int minSuccessful, int maxDiscarded, int minSize, int maxSize)
    {
        return check(Rand.standard, minSuccessful, maxDiscarded, minSize, maxSize);
    }

    public CheckResult check(Rand r)
    {
        return check(r, 100, 500, 0, 100);
    }

    public CheckResult check(Rand r, int minSize, int maxSize)
    {
        return check(r, 100, 500, minSize, maxSize);
    }

    public CheckResult check(int minSize, int maxSize)
    {
        return check(100, 500, minSize, maxSize);
    }

    public CheckResult check()
    {
        return check(0, 100);
    }

    public CheckResult minSuccessful(int minSuccessful)
    {
        return check(minSuccessful, 500, 0, 100);
    }

    public CheckResult minSuccessful(Rand r, int minSuccessful)
    {
        return check(r, minSuccessful, 500, 0, 100);
    }

    public CheckResult maxDiscarded(int maxDiscarded)
    {
        return check(100, maxDiscarded, 0, 100);
    }

    public CheckResult maxDiscarded(Rand r, int maxDiscarded)
    {
        return check(r, 100, maxDiscarded, 0, 100);
    }

    public CheckResult minSize(int minSize)
    {
        return check(100, 500, minSize, 100);
    }

    public CheckResult minSize(Rand r, int minSize)
    {
        return check(r, 100, 500, minSize, 100);
    }

    public CheckResult maxSize(int maxSize)
    {
        return check(100, 500, 0, maxSize);
    }

    public CheckResult maxSize(Rand r, int maxSize)
    {
        return check(r, 100, 500, 0, maxSize);
    }

    public static Property implies(boolean b, P1 p)
    {
        return b ? (Property)p._1() : new Property(new F() {

            public F f(Integer i)
            {
                return new F() {

                    public Result f(Rand r)
                    {
                        return Result.noResult();
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Rand)obj);
                    }

                    final _cls5 this$0;

                    
                    {
                        this.this$0 = _cls5.this;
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

    public static Property prop(F f)
    {
        return new Property(f);
    }

    public static Property prop(Result r)
    {
        return new Property(new F(r) {

            public F f(Integer integer)
            {
                return new F() {

                    public Result f(Rand x)
                    {
                        return r;
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Rand)obj);
                    }

                    final _cls6 this$0;

                    
                    {
                        this.this$0 = _cls6.this;
                        super();
                    }
                }
;
            }

            public volatile Object f(Object obj)
            {
                return f((Integer)obj);
            }

            final Result val$r;

            
            {
                r = result;
                super();
            }
        }
);
    }

    public static Property prop(boolean b)
    {
        return b ? prop(Result.proven(List.nil())) : prop(Result.falsified(List.nil()));
    }

    public static Property fromGen(Gen g)
    {
        return prop(new F(g) {

            public F f(final Integer i)
            {
                return new F() {

                    public Result f(Rand r)
                    {
                        return (Result)g.gen(i.intValue(), r);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Rand)obj);
                    }

                    final Integer val$i;
                    final _cls7 this$0;

                    
                    {
                        this.this$0 = _cls7.this;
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

            final Gen val$g;

            
            {
                g = gen1;
                super();
            }
        }
);
    }

    public static Property forall(Gen g, Shrink shrink, F f)
    {
        return prop(new F(f, g, shrink) {

            public F f(final Integer i)
            {
                return new F() {

                    public Result f(final Rand r)
                    {
                        final class _cls1Util
                        {

                            Option first(Stream as, final int shrinks)
                            {
                                final Stream results = as.map(new F() {

                                    public Option f(final Object a)
                                    {
                                        Result result = Property.exception((P1)_fld0.f.f(a)).prop(i.intValue(), r);
                                        return result.toOption().map(new F() {

                                            public P2 f(Result result)
                                            {
                                                return P.p(a, result.provenAsUnfalsified().addArg(Arg.arg(a, shrinks)));
                                            }

                                            public volatile Object f(Object obj)
                                            {
                                                return f((Result)obj);
                                            }

                                            final Object val$a;
                                            final _cls1 this$3;

                                
                                {
                                    this.this$3 = _cls1.this;
                                    a = obj;
                                    super();
                                }
                                        }
);
                                    }

                                    public volatile Object f(Object obj)
                                    {
                                        return f(obj);
                                    }

                                    final int val$shrinks;
                                    final _cls1Util this$2;

                            
                            {
                                this.this$2 = _cls1Util.this;
                                shrinks = j;
                                super();
                            }
                                }
);
                                if(results.isEmpty())
                                    return Option.none();
                                else
                                    return (Option)results.find(new F() {

                                        public Boolean f(Option o)
                                        {
                                            return Boolean.valueOf(failed(o));
                                        }

                                        public volatile Object f(Object obj)
                                        {
                                            return f((Option)obj);
                                        }

                                        final _cls1Util this$2;

                            
                            {
                                this.this$2 = _cls1Util.this;
                                super();
                            }
                                    }
).orSome(new P1() {

                                        public Option _1()
                                        {
                                            return (Option)results.head();
                                        }

                                        public volatile Object _1()
                                        {
                                            return _1();
                                        }

                                        final Stream val$results;
                                        final _cls1Util this$2;

                            
                            {
                                this.this$2 = _cls1Util.this;
                                results = stream;
                                super();
                            }
                                    }
);
                            }

                            public boolean failed(Option o)
                            {
                                return o.isSome() && ((Result)((P2)o.some())._2()).failed();
                            }

                            final Rand val$r;
                            final _cls1 this$1;

                        _cls1Util()
                        {
                            this.this$1 = _cls1.this;
                            r = rand;
                            super();
                        }
                        }

                        _cls1Util u = new _cls1Util();
                        Option x = u.first(Stream.single(g.gen(i.intValue(), r)), 0);
                        F __2 = P2.__2();
                        if(u.failed(x))
                        {
                            int shrinks = 0;
                            Option or;
                            do
                            {
                                shrinks++;
                                or = x.map(__2);
                                x = u.first(shrink.shrink(((P2)x.some())._1()), shrinks);
                            } while(u.failed(x));
                            return Result.noResult(or);
                        } else
                        {
                            return Result.noResult(x.map(__2));
                        }
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Rand)obj);
                    }

                    final Integer val$i;
                    final _cls8 this$0;

                    
                    {
                        this.this$0 = _cls8.this;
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
            final Gen val$g;
            final Shrink val$shrink;

            
            {
                f = f1;
                g = gen1;
                shrink = shrink1;
                super();
            }
        }
);
    }

    public static Property propertyP(Arbitrary aa, Shrink sa, F f)
    {
        return forall(aa.gen, sa, f);
    }

    public static Property property(Arbitrary aa, Shrink sa, F f)
    {
        return propertyP(aa, sa, P1.curry(f));
    }

    public static Property propertyP(Arbitrary aa, F f)
    {
        return propertyP(aa, Shrink.empty(), f);
    }

    public static Property property(Arbitrary aa, F f)
    {
        return propertyP(aa, P1.curry(f));
    }

    public static Property propertyP(Arbitrary aa, Arbitrary ab, Shrink sa, Shrink sb, F f)
    {
        return property(aa, sa, new F(ab, sb, f) {

            public Property f(final Object a)
            {
                return Property.propertyP(ab, sb, new F() {

                    public P1 f(Object b)
                    {
                        return (P1)((F)_cls9.this.f.f(a)).f(b);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f(obj);
                    }

                    final Object val$a;
                    final _cls9 this$0;

                    
                    {
                        this.this$0 = _cls9.this;
                        a = obj;
                        super();
                    }
                }
);
            }

            public volatile Object f(Object obj)
            {
                return f(obj);
            }

            final Arbitrary val$ab;
            final Shrink val$sb;
            final F val$f;

            
            {
                ab = arbitrary;
                sb = shrink;
                f = f1;
                super();
            }
        }
);
    }

    public static Property property(Arbitrary aa, Arbitrary ab, Shrink sa, Shrink sb, F f)
    {
        return propertyP(aa, ab, sa, sb, Function.compose2(P.p1(), f));
    }

    public static Property propertyP(Arbitrary aa, Arbitrary ab, F f)
    {
        return property(aa, new F(ab, f) {

            public Property f(final Object a)
            {
                return Property.propertyP(ab, new F() {

                    public P1 f(Object b)
                    {
                        return (P1)((F)_cls10.this.f.f(a)).f(b);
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
);
            }

            public volatile Object f(Object obj)
            {
                return f(obj);
            }

            final Arbitrary val$ab;
            final F val$f;

            
            {
                ab = arbitrary;
                f = f1;
                super();
            }
        }
);
    }

    public static Property property(Arbitrary aa, Arbitrary ab, F f)
    {
        return propertyP(aa, ab, Function.compose2(P.p1(), f));
    }

    public static Property propertyP(Arbitrary aa, Arbitrary ab, Shrink sa, Shrink sb, F2 f)
    {
        return propertyP(aa, ab, sa, sb, Function.curry(f));
    }

    public static Property property(Arbitrary aa, Arbitrary ab, Shrink sa, Shrink sb, F2 f)
    {
        return propertyP(aa, ab, sa, sb, Function.compose2(P.p1(), Function.curry(f)));
    }

    public static Property propertyP(Arbitrary aa, Arbitrary ab, F2 f)
    {
        return propertyP(aa, ab, Function.curry(f));
    }

    public static Property property(Arbitrary aa, Arbitrary ab, F2 f)
    {
        return propertyP(aa, ab, Function.compose2(P.p1(), Function.curry(f)));
    }

    public static Property property(Arbitrary aa, Arbitrary ab, Arbitrary ac, Shrink sa, Shrink sb, Shrink sc, F f)
    {
        return property(aa, ab, sa, sb, new F(ac, sc, f) {

            public F f(final Object a)
            {
                return new F() {

                    public Property f(final Object b)
                    {
                        return Property.property(ac, sc, new F() {

                            public Property f(Object c)
                            {
                                return (Property)((F)((F)_fld0.f.f(a)).f(b)).f(c);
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
);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f(obj);
                    }

                    final Object val$a;
                    final _cls11 this$0;

                    
                    {
                        this.this$0 = _cls11.this;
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

            final Arbitrary val$ac;
            final Shrink val$sc;
            final F val$f;

            
            {
                ac = arbitrary;
                sc = shrink;
                f = f1;
                super();
            }
        }
);
    }

    public static Property property(Arbitrary aa, Arbitrary ab, Arbitrary ac, F f)
    {
        return property(aa, ab, new F(ac, f) {

            public F f(final Object a)
            {
                return new F() {

                    public Property f(final Object b)
                    {
                        return Property.property(ac, new F() {

                            public Property f(Object c)
                            {
                                return (Property)((F)((F)_fld0.f.f(a)).f(b)).f(c);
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
);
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

            final Arbitrary val$ac;
            final F val$f;

            
            {
                ac = arbitrary;
                f = f1;
                super();
            }
        }
);
    }

    public static Property property(Arbitrary aa, Arbitrary ab, Arbitrary ac, Shrink sa, Shrink sb, Shrink sc, F3 f)
    {
        return property(aa, ab, ac, sa, sb, sc, Function.curry(f));
    }

    public static Property property(Arbitrary aa, Arbitrary ab, Arbitrary ac, F3 f)
    {
        return property(aa, ab, ac, Function.curry(f));
    }

    public static Property property(Arbitrary aa, Arbitrary ab, Arbitrary ac, Arbitrary ad, Shrink sa, Shrink sb, Shrink sc, Shrink sd, 
            F f)
    {
        return property(aa, ab, ac, sa, sb, sc, new F(ad, sd, f) {

            public F f(final Object a)
            {
                return new F() {

                    public F f(final Object b)
                    {
                        return new F() {

                            public Property f(final Object c)
                            {
                                return Property.property(ad, sd, new F() {

                                    public Property f(Object d)
                                    {
                                        return (Property)((F)((F)((F)_fld0.f.f(a)).f(b)).f(c)).f(d);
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
);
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
                    final _cls13 this$0;

                    
                    {
                        this.this$0 = _cls13.this;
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

            final Arbitrary val$ad;
            final Shrink val$sd;
            final F val$f;

            
            {
                ad = arbitrary;
                sd = shrink;
                f = f1;
                super();
            }
        }
);
    }

    public static Property property(Arbitrary aa, Arbitrary ab, Arbitrary ac, Arbitrary ad, F f)
    {
        return property(aa, ab, ac, new F(ad, f) {

            public F f(final Object a)
            {
                return new F() {

                    public F f(final Object b)
                    {
                        return new F() {

                            public Property f(final Object c)
                            {
                                return Property.property(ad, new F() {

                                    public Property f(Object d)
                                    {
                                        return (Property)((F)((F)((F)_fld0.f.f(a)).f(b)).f(c)).f(d);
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
);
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

            final Arbitrary val$ad;
            final F val$f;

            
            {
                ad = arbitrary;
                f = f1;
                super();
            }
        }
);
    }

    public static Property property(Arbitrary aa, Arbitrary ab, Arbitrary ac, Arbitrary ad, Shrink sa, Shrink sb, Shrink sc, Shrink sd, 
            F4 f)
    {
        return property(aa, ab, ac, ad, sa, sb, sc, sd, Function.curry(f));
    }

    public static Property property(Arbitrary aa, Arbitrary ab, Arbitrary ac, Arbitrary ad, F4 f)
    {
        return property(aa, ab, ac, ad, Function.curry(f));
    }

    public static Property property(Arbitrary aa, Arbitrary ab, Arbitrary ac, Arbitrary ad, Arbitrary ae, Shrink sa, Shrink sb, Shrink sc, 
            Shrink sd, Shrink se, F f)
    {
        return property(aa, ab, ac, ad, sa, sb, sc, sd, new F(ae, se, f) {

            public F f(final Object a)
            {
                return new F() {

                    public F f(final Object b)
                    {
                        return new F() {

                            public F f(final Object c)
                            {
                                return new F() {

                                    public Property f(final Object d)
                                    {
                                        return Property.property(ae, se, new F() {

                                            public Property f(Object e)
                                            {
                                                return (Property)((F)((F)((F)((F)_fld0.f.f(a)).f(b)).f(c)).f(d)).f(e);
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
);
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
                    final _cls15 this$0;

                    
                    {
                        this.this$0 = _cls15.this;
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

            final Arbitrary val$ae;
            final Shrink val$se;
            final F val$f;

            
            {
                ae = arbitrary;
                se = shrink;
                f = f1;
                super();
            }
        }
);
    }

    public static Property property(Arbitrary aa, Arbitrary ab, Arbitrary ac, Arbitrary ad, Arbitrary ae, F f)
    {
        return property(aa, ab, ac, ad, new F(ae, f) {

            public F f(final Object a)
            {
                return new F() {

                    public F f(final Object b)
                    {
                        return new F() {

                            public F f(final Object c)
                            {
                                return new F() {

                                    public Property f(final Object d)
                                    {
                                        return Property.property(ae, new F() {

                                            public Property f(Object e)
                                            {
                                                return (Property)((F)((F)((F)((F)_fld0.f.f(a)).f(b)).f(c)).f(d)).f(e);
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
);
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

            final Arbitrary val$ae;
            final F val$f;

            
            {
                ae = arbitrary;
                f = f1;
                super();
            }
        }
);
    }

    public static Property property(Arbitrary aa, Arbitrary ab, Arbitrary ac, Arbitrary ad, Arbitrary ae, Shrink sa, Shrink sb, Shrink sc, 
            Shrink sd, Shrink se, F5 f)
    {
        return property(aa, ab, ac, ad, ae, sa, sb, sc, sd, se, Function.curry(f));
    }

    public static Property property(Arbitrary aa, Arbitrary ab, Arbitrary ac, Arbitrary ad, Arbitrary ae, F5 f)
    {
        return property(aa, ab, ac, ad, ae, Function.curry(f));
    }

    public static Property property(Arbitrary aa, Arbitrary ab, Arbitrary ac, Arbitrary ad, Arbitrary ae, Arbitrary af, Shrink sa, Shrink sb, 
            Shrink sc, Shrink sd, Shrink se, Shrink sf, F f)
    {
        return property(aa, ab, ac, ad, ae, sa, sb, sc, sd, se, new F(af, sf, f) {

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

                                            public Property f(final Object e)
                                            {
                                                return Property.property(af, sf, new F() {

                                                    public Property f(Object f$)
                                                    {
                                                        return (Property)((F)((F)((F)((F)((F)_fld0.f.f(a)).f(b)).f(c)).f(d)).f(e)).f(f$);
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
);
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

            final Arbitrary val$af;
            final Shrink val$sf;
            final F val$f;

            
            {
                af = arbitrary;
                sf = shrink;
                f = f1;
                super();
            }
        }
);
    }

    public static Property property(Arbitrary aa, Arbitrary ab, Arbitrary ac, Arbitrary ad, Arbitrary ae, Arbitrary af, F f)
    {
        return property(aa, ab, ac, ad, ae, new F(af, f) {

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

                                            public Property f(final Object e)
                                            {
                                                return Property.property(af, new F() {

                                                    public Property f(Object f$)
                                                    {
                                                        return (Property)((F)((F)((F)((F)((F)_fld0.f.f(a)).f(b)).f(c)).f(d)).f(e)).f(f$);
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
);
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

            final Arbitrary val$af;
            final F val$f;

            
            {
                af = arbitrary;
                f = f1;
                super();
            }
        }
);
    }

    public static Property property(Arbitrary aa, Arbitrary ab, Arbitrary ac, Arbitrary ad, Arbitrary ae, Arbitrary af, Shrink sa, Shrink sb, 
            Shrink sc, Shrink sd, Shrink se, Shrink sf, F6 f)
    {
        return property(aa, ab, ac, ad, ae, af, sa, sb, sc, sd, se, sf, Function.curry(f));
    }

    public static Property property(Arbitrary aa, Arbitrary ab, Arbitrary ac, Arbitrary ad, Arbitrary ae, Arbitrary af, F6 f)
    {
        return property(aa, ab, ac, ad, ae, af, Function.curry(f));
    }

    public static Property property(Arbitrary aa, Arbitrary ab, Arbitrary ac, Arbitrary ad, Arbitrary ae, Arbitrary af, Arbitrary ag, Shrink sa, 
            Shrink sb, Shrink sc, Shrink sd, Shrink se, Shrink sf, Shrink sg, F f)
    {
        return property(aa, ab, ac, ad, ae, af, sa, sb, sc, sd, se, sf, new F(ag, sg, f) {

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

                                                    public Property f(final Object f$)
                                                    {
                                                        return Property.property(ag, sg, new F() {

                                                            public Property f(Object g)
                                                            {
                                                                return (Property)((F)((F)((F)((F)((F)((F)_fld0.f.f(a)).f(b)).f(c)).f(d)).f(e)).f(f$)).f(g);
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
);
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
                    final _cls19 this$0;

                    
                    {
                        this.this$0 = _cls19.this;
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

            final Arbitrary val$ag;
            final Shrink val$sg;
            final F val$f;

            
            {
                ag = arbitrary;
                sg = shrink;
                f = f1;
                super();
            }
        }
);
    }

    public static Property property(Arbitrary aa, Arbitrary ab, Arbitrary ac, Arbitrary ad, Arbitrary ae, Arbitrary af, Arbitrary ag, F f)
    {
        return property(aa, ab, ac, ad, ae, af, new F(ag, f) {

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

                                                    public Property f(final Object f$)
                                                    {
                                                        return Property.property(ag, new F() {

                                                            public Property f(Object g)
                                                            {
                                                                return (Property)((F)((F)((F)((F)((F)((F)_fld0.f.f(a)).f(b)).f(c)).f(d)).f(e)).f(f$)).f(g);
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
);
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

            final Arbitrary val$ag;
            final F val$f;

            
            {
                ag = arbitrary;
                f = f1;
                super();
            }
        }
);
    }

    public static Property property(Arbitrary aa, Arbitrary ab, Arbitrary ac, Arbitrary ad, Arbitrary ae, Arbitrary af, Arbitrary ag, Shrink sa, 
            Shrink sb, Shrink sc, Shrink sd, Shrink se, Shrink sf, Shrink sg, F7 f)
    {
        return property(aa, ab, ac, ad, ae, af, ag, sa, sb, sc, sd, se, sf, sg, Function.curry(f));
    }

    public static Property property(Arbitrary aa, Arbitrary ab, Arbitrary ac, Arbitrary ad, Arbitrary ae, Arbitrary af, Arbitrary ag, F7 f)
    {
        return property(aa, ab, ac, ad, ae, af, ag, Function.curry(f));
    }

    public static Property property(Arbitrary aa, Arbitrary ab, Arbitrary ac, Arbitrary ad, Arbitrary ae, Arbitrary af, Arbitrary ag, Arbitrary ah, 
            Shrink sa, Shrink sb, Shrink sc, Shrink sd, Shrink se, Shrink sf, Shrink sg, 
            Shrink sh, F f)
    {
        return property(aa, ab, ac, ad, ae, af, ag, sa, sb, sc, sd, se, sf, sg, new F(ah, sh, f) {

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

                                                            public Property f(final Object g)
                                                            {
                                                                return Property.property(ah, sh, new F() {

                                                                    public Property f(Object h)
                                                                    {
                                                                        return (Property)((F)((F)((F)((F)((F)((F)((F)_fld0.f.f(a)).f(b)).f(c)).f(d)).f(e)).f()).f(g)).f(h);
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
);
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
                    final _cls21 this$0;

                    
                    {
                        this.this$0 = _cls21.this;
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

            final Arbitrary val$ah;
            final Shrink val$sh;
            final F val$f;

            
            {
                ah = arbitrary;
                sh = shrink;
                f = f1;
                super();
            }
        }
);
    }

    public static Property property(Arbitrary aa, Arbitrary ab, Arbitrary ac, Arbitrary ad, Arbitrary ae, Arbitrary af, Arbitrary ag, Arbitrary ah, 
            F f)
    {
        return property(aa, ab, ac, ad, ae, af, ag, new F(ah, f) {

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

                                                            public Property f(final Object g)
                                                            {
                                                                return Property.property(ah, new F() {

                                                                    public Property f(Object h)
                                                                    {
                                                                        return (Property)((F)((F)((F)((F)((F)((F)((F)_fld0.f.f(a)).f(b)).f(c)).f(d)).f(e)).f()).f(g)).f(h);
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
);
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

            final Arbitrary val$ah;
            final F val$f;

            
            {
                ah = arbitrary;
                f = f1;
                super();
            }
        }
);
    }

    public static Property property(Arbitrary aa, Arbitrary ab, Arbitrary ac, Arbitrary ad, Arbitrary ae, Arbitrary af, Arbitrary ag, Arbitrary ah, 
            Shrink sa, Shrink sb, Shrink sc, Shrink sd, Shrink se, Shrink sf, Shrink sg, 
            Shrink sh, F8 f)
    {
        return property(aa, ab, ac, ad, ae, af, ag, ah, sa, sb, sc, sd, se, sf, sg, sh, Function.curry(f));
    }

    public static Property property(Arbitrary aa, Arbitrary ab, Arbitrary ac, Arbitrary ad, Arbitrary ae, Arbitrary af, Arbitrary ag, Arbitrary ah, 
            F8 f)
    {
        return property(aa, ab, ac, ad, ae, af, ag, ah, Function.curry(f));
    }

    public static Property exception(P1 p)
    {
        try
        {
            return (Property)p._1();
        }
        catch(Throwable t)
        {
            return new Property(new F(t) {

                public F f(Integer i)
                {
                    return new F() {

                        public Result f(Rand r)
                        {
                            return Result.exception(List.nil(), t);
                        }

                        public volatile Object f(Object obj)
                        {
                            return f((Rand)obj);
                        }

                        final _cls23 this$0;

                    
                    {
                        this.this$0 = _cls23.this;
                        super();
                    }
                    }
;
                }

                public volatile Object f(Object obj)
                {
                    return f((Integer)obj);
                }

                final Throwable val$t;

            
            {
                t = throwable;
                super();
            }
            }
);
        }
    }

    private final F f;

}
