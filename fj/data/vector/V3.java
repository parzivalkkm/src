// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   V3.java

package fj.data.vector;

import fj.*;
import fj.data.*;
import java.util.Iterator;

// Referenced classes of package fj.data.vector:
//            V2, V

public final class V3
    implements Iterable
{

    private V3(P1 head, V2 tail)
    {
        this.head = head;
        this.tail = tail;
    }

    public static V3 p(P3 p)
    {
        return new V3(new P1(p) {

            public Object _1()
            {
                return p._1();
            }

            final P3 val$p;

            
            {
                p = p3;
                super();
            }
        }
, V2.p(new P2(p) {

            public Object _1()
            {
                return p._2();
            }

            public Object _2()
            {
                return p._3();
            }

            final P3 val$p;

            
            {
                p = p3;
                super();
            }
        }
));
    }

    public static V3 cons(P1 head, V2 tail)
    {
        return new V3(head, tail);
    }

    public Object _1()
    {
        return head._1();
    }

    public Object _2()
    {
        return tail._1();
    }

    public Object _3()
    {
        return tail._2();
    }

    public V2 tail()
    {
        return tail;
    }

    public P1 head()
    {
        return head;
    }

    public P3 p()
    {
        return new P3() {

            public Object _1()
            {
                return V3.this._1();
            }

            public Object _2()
            {
                return V3.this._2();
            }

            public Object _3()
            {
                return V3.this._3();
            }

            final V3 this$0;

            
            {
                this.this$0 = V3.this;
                super();
            }
        }
;
    }

    public Array toArray()
    {
        return Array.array(new Object[] {
            _1(), _2(), _3()
        });
    }

    public V3 apply(V3 vf)
    {
        return new V3(head.apply(vf.head()), tail.apply(vf.tail()));
    }

    public V3 zipWith(F f, V3 bs)
    {
        return bs.apply(map(f));
    }

    public V3 zip(V3 bs)
    {
        F __2 = P.p2();
        return zipWith(__2, bs);
    }

    public V3 vzip(V3 bs)
    {
        fj.F2 __2 = V.v2();
        return zipWith(Function.curry(__2), bs);
    }

    public Iterator iterator()
    {
        return toStream().iterator();
    }

    public NonEmptyList toNonEmptyList()
    {
        return NonEmptyList.nel(head()._1(), tail().toNonEmptyList().toList());
    }

    public Stream toStream()
    {
        return Stream.cons(head()._1(), new P1() {

            public Stream _1()
            {
                return tail().toStream();
            }

            public volatile Object _1()
            {
                return _1();
            }

            final V3 this$0;

            
            {
                this.this$0 = V3.this;
                super();
            }
        }
);
    }

    public V3 map(F f)
    {
        return new V3(head().map(f), tail().map(f));
    }

    public static F toStream_()
    {
        return new F() {

            public Stream f(V3 v)
            {
                return v.toStream();
            }

            public volatile Object f(Object obj)
            {
                return f((V3)obj);
            }

        }
;
    }

    public static F p_()
    {
        return new F() {

            public P3 f(V3 v)
            {
                return v.p();
            }

            public volatile Object f(Object obj)
            {
                return f((V3)obj);
            }

        }
;
    }

    public static F __1()
    {
        return new F() {

            public Object f(V3 v)
            {
                return v._1();
            }

            public volatile Object f(Object obj)
            {
                return f((V3)obj);
            }

        }
;
    }

    public static F __2()
    {
        return new F() {

            public Object f(V3 v)
            {
                return v._2();
            }

            public volatile Object f(Object obj)
            {
                return f((V3)obj);
            }

        }
;
    }

    public static F __3()
    {
        return new F() {

            public Object f(V3 v)
            {
                return v._3();
            }

            public volatile Object f(Object obj)
            {
                return f((V3)obj);
            }

        }
;
    }

    private final V2 tail;
    private final P1 head;
}
