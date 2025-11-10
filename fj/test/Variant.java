// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Variant.java

package fj.test;

import fj.F;
import java.util.HashMap;

// Referenced classes of package fj.test:
//            Gen, Rand

public final class Variant
{
    private static final class LongGen
    {

        public boolean equals(Object o)
        {
            return o != null && o.getClass() == fj/test/Variant$LongGen && n == ((LongGen)o).n && gen == ((LongGen)o).gen;
        }

        public int hashCode()
        {
            int p = 419;
            int result = 239;
            result = 419 * result + (int)(n ^ n >>> 32);
            result = 419 * result + gen.hashCode();
            return result;
        }

        private final long n;
        private final Gen gen;

        LongGen(long n, Gen gen)
        {
            this.n = n;
            this.gen = gen;
        }
    }


    private Variant()
    {
        throw new UnsupportedOperationException();
    }

    public static Gen variant(long n, Gen g)
    {
        LongGen p = new LongGen(n, g);
        Gen gx = (Gen)variantMemo.get(p);
        if(gx == null)
        {
            Gen t = Gen.gen(new F(g, n) {

                public F f(final Integer i)
                {
                    return new F() {

                        public Object f(Rand r)
                        {
                            return g.gen(i.intValue(), r.reseed(n));
                        }

                        public volatile Object f(Object obj)
                        {
                            return f((Rand)obj);
                        }

                        final Integer val$i;
                        final _cls1 this$0;

                    
                    {
                        this.this$0 = _cls1.this;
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
                final long val$n;

            
            {
                g = gen;
                n = l;
                super();
            }
            }
);
            variantMemo.put(p, t);
            return t;
        } else
        {
            return Gen.gen(new F(gx) {

                public F f(final Integer i)
                {
                    return new F() {

                        public Object f(Rand r)
                        {
                            return gx.gen(i.intValue(), r);
                        }

                        public volatile Object f(Object obj)
                        {
                            return f((Rand)obj);
                        }

                        final Integer val$i;
                        final _cls2 this$0;

                    
                    {
                        this.this$0 = _cls2.this;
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

                final Gen val$gx;

            
            {
                gx = gen;
                super();
            }
            }
);
        }
    }

    public static F variant(long n)
    {
        return new F(n) {

            public Gen f(Gen g)
            {
                return Variant.variant(n, g);
            }

            public volatile Object f(Object obj)
            {
                return f((Gen)obj);
            }

            final long val$n;

            
            {
                n = l;
                super();
            }
        }
;
    }

    private static final HashMap variantMemo = new HashMap();

}
