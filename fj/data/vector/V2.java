// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   V2.java

package fj.data.vector;

import fj.*;
import fj.data.*;
import java.util.Iterator;

// Referenced classes of package fj.data.vector:
//            V

public final class V2
    implements Iterable
{

    private V2(P2 inner)
    {
        this.inner = inner;
    }

    public static V2 p(P2 p)
    {
        return new V2(p);
    }

    public Object _1()
    {
        return inner._1();
    }

    public Object _2()
    {
        return inner._2();
    }

    public static F __1()
    {
        return new F() {

            public Object f(V2 v)
            {
                return v._1();
            }

            public volatile Object f(Object obj)
            {
                return f((V2)obj);
            }

        }
;
    }

    public static F __2()
    {
        return new F() {

            public Object f(V2 v)
            {
                return v._2();
            }

            public volatile Object f(Object obj)
            {
                return f((V2)obj);
            }

        }
;
    }

    public Iterator iterator()
    {
        return toStream().iterator();
    }

    public P2 p()
    {
        return inner;
    }

    public NonEmptyList toNonEmptyList()
    {
        return NonEmptyList.nel(_1(), List.single(_2()));
    }

    public Stream toStream()
    {
        return Stream.cons(_1(), new P1() {

            public Stream _1()
            {
                return Stream.single(_2());
            }

            public volatile Object _1()
            {
                return _1();
            }

            final V2 this$0;

            
            {
                this.this$0 = V2.this;
                super();
            }
        }
);
    }

    public static F toStream_()
    {
        return new F() {

            public Stream f(V2 v)
            {
                return v.toStream();
            }

            public volatile Object f(Object obj)
            {
                return f((V2)obj);
            }

        }
;
    }

    public static F p_()
    {
        return new F() {

            public P2 f(V2 v)
            {
                return v.p();
            }

            public volatile Object f(Object obj)
            {
                return f((V2)obj);
            }

        }
;
    }

    public Array toArray()
    {
        return Array.array(new Object[] {
            _1(), _2()
        });
    }

    public V2 map(F f)
    {
        return p(inner.split(f, f));
    }

    public V2 apply(V2 vf)
    {
        return p(inner.split((F)vf._1(), (F)vf._2()));
    }

    public V2 zipWith(F f, V2 bs)
    {
        return bs.apply(map(f));
    }

    public V2 zip(V2 bs)
    {
        F __2 = P.p2();
        return zipWith(__2, bs);
    }

    public V2 vzip(V2 bs)
    {
        fj.F2 __2 = V.v2();
        return zipWith(Function.curry(__2), bs);
    }

    public P1 head()
    {
        return new P1() {

            public Object _1()
            {
                return V2.this._1();
            }

            final V2 this$0;

            
            {
                this.this$0 = V2.this;
                super();
            }
        }
;
    }

    private final P2 inner;
}
