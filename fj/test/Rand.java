// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Rand.java

package fj.test;

import fj.F;
import fj.data.Option;
import java.util.Random;

public final class Rand
{

    private Rand(F f, F g)
    {
        this.f = f;
        this.g = g;
    }

    public int choose(long seed, int from, int to)
    {
        return ((Integer)((F)((F)f.f(Option.some(Long.valueOf(seed)))).f(Integer.valueOf(from))).f(Integer.valueOf(to))).intValue();
    }

    public int choose(int from, int to)
    {
        return ((Integer)((F)((F)f.f(Option.none())).f(Integer.valueOf(from))).f(Integer.valueOf(to))).intValue();
    }

    public double choose(long seed, double from, double to)
    {
        return ((Double)((F)((F)g.f(Option.some(Long.valueOf(seed)))).f(Double.valueOf(from))).f(Double.valueOf(to))).doubleValue();
    }

    public double choose(double from, double to)
    {
        return ((Double)((F)((F)g.f(Option.none())).f(Double.valueOf(from))).f(Double.valueOf(to))).doubleValue();
    }

    public Rand reseed(final long seed)
    {
        return new Rand(new F() {

            public F f(Option old)
            {
                return new F() {

                    public F f(final Integer from)
                    {
                        return new F() {

                            public Integer f(Integer to)
                            {
                                return (Integer)((F)((F)_fld0.f.f(Option.some(Long.valueOf(seed)))).f(from)).f(to);
                            }

                            public volatile Object f(Object obj)
                            {
                                return f((Integer)obj);
                            }

                            final Integer val$from;
                            final _cls1 this$2;

                        
                        {
                            this.this$2 = _cls1.this;
                            from = integer;
                            super();
                        }
                        }
;
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Integer)obj);
                    }

                    final _cls1 this$1;

                    
                    {
                        this.this$1 = _cls1.this;
                        super();
                    }
                }
;
            }

            public volatile Object f(Object obj)
            {
                return f((Option)obj);
            }

            final long val$seed;
            final Rand this$0;

            
            {
                this.this$0 = Rand.this;
                seed = l;
                super();
            }
        }
, new F() {

            public F f(Option old)
            {
                return new F() {

                    public F f(final Double from)
                    {
                        return new F() {

                            public Double f(Double to)
                            {
                                return (Double)((F)((F)g.f(Option.some(Long.valueOf(seed)))).f(from)).f(to);
                            }

                            public volatile Object f(Object obj)
                            {
                                return f((Double)obj);
                            }

                            final Double val$from;
                            final _cls1 this$2;

                        
                        {
                            this.this$2 = _cls1.this;
                            from = double1;
                            super();
                        }
                        }
;
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Double)obj);
                    }

                    final _cls2 this$1;

                    
                    {
                        this.this$1 = _cls2.this;
                        super();
                    }
                }
;
            }

            public volatile Object f(Object obj)
            {
                return f((Option)obj);
            }

            final long val$seed;
            final Rand this$0;

            
            {
                this.this$0 = Rand.this;
                seed = l;
                super();
            }
        }
);
    }

    public static Rand rand(F f, F g)
    {
        return new Rand(f, g);
    }

    private final F f;
    private final F g;
    private static final F fr = new F() {

        public Random f(Long x)
        {
            return new Random(x.longValue());
        }

        public volatile Object f(Object obj)
        {
            return f((Long)obj);
        }

    }
;
    public static final Rand standard = new Rand(new F() {

        public F f(final Option seed)
        {
            return new F() {

                public F f(final Integer from)
                {
                    return new F() {

                        public Integer f(Integer to)
                        {
                            int f = Math.min(from.intValue(), to.intValue());
                            int t = Math.max(from.intValue(), to.intValue());
                            return Integer.valueOf(f + ((Random)seed.map(Rand.fr).orSome(new Random())).nextInt((t - f) + 1));
                        }

                        public volatile Object f(Object obj)
                        {
                            return f((Integer)obj);
                        }

                        final Integer val$from;
                        final _cls1 this$1;

                        
                        {
                            this.this$1 = _cls1.this;
                            from = integer;
                            super();
                        }
                    }
;
                }

                public volatile Object f(Object obj)
                {
                    return f((Integer)obj);
                }

                final Option val$seed;
                final _cls4 this$0;

                    
                    {
                        this.this$0 = _cls4.this;
                        seed = option;
                        super();
                    }
            }
;
        }

        public volatile Object f(Object obj)
        {
            return f((Option)obj);
        }

    }
, new F() {

        public F f(final Option seed)
        {
            return new F() {

                public F f(final Double from)
                {
                    return new F() {

                        public Double f(Double to)
                        {
                            double f = Math.min(from.doubleValue(), to.doubleValue());
                            double t = Math.max(from.doubleValue(), to.doubleValue());
                            return Double.valueOf(((Random)seed.map(Rand.fr).orSome(new Random())).nextDouble() * (t - f) + f);
                        }

                        public volatile Object f(Object obj)
                        {
                            return f((Double)obj);
                        }

                        final Double val$from;
                        final _cls1 this$1;

                        
                        {
                            this.this$1 = _cls1.this;
                            from = double1;
                            super();
                        }
                    }
;
                }

                public volatile Object f(Object obj)
                {
                    return f((Double)obj);
                }

                final Option val$seed;
                final _cls5 this$0;

                    
                    {
                        this.this$0 = _cls5.this;
                        seed = option;
                        super();
                    }
            }
;
        }

        public volatile Object f(Object obj)
        {
            return f((Option)obj);
        }

    }
);




}
