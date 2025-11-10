// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   V4.java

package fj.data.vector;

import fj.*;
import fj.data.*;
import java.util.Iterator;

// Referenced classes of package fj.data.vector:
//            V3, V

public final class V4
    implements Iterable
{

    private V4(P1 head, V3 tail)
    {
        this.head = head;
        this.tail = tail;
    }

    public static V4 p(P4 p)
    {
        return new V4(new P1(p) {

            public Object _1()
            {
                return p._1();
            }

            final P4 val$p;

            
            {
                p = p4;
                super();
            }
        }
, V3.p(new P3(p) {

            public Object _1()
            {
                return p._2();
            }

            public Object _2()
            {
                return p._3();
            }

            public Object _3()
            {
                return p._4();
            }

            final P4 val$p;

            
            {
                p = p4;
                super();
            }
        }
));
    }

    public static V4 cons(P1 head, V3 tail)
    {
        return new V4(head, tail);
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

    public Object _4()
    {
        return tail._3();
    }

    public V3 tail()
    {
        return tail;
    }

    public P1 head()
    {
        return head;
    }

    public Iterator iterator()
    {
        return toStream().iterator();
    }

    public P4 p()
    {
        return new P4() {

            public Object _1()
            {
                return V4.this._1();
            }

            public Object _2()
            {
                return V4.this._2();
            }

            public Object _3()
            {
                return V4.this._3();
            }

            public Object _4()
            {
                return V4.this._4();
            }

            final V4 this$0;

            
            {
                this.this$0 = V4.this;
                super();
            }
        }
;
    }

    public NonEmptyList toNonEmptyList()
    {
        return NonEmptyList.nel(_1(), tail.toNonEmptyList().toList());
    }

    public Stream toStream()
    {
        return Stream.cons(head._1(), new P1() {

            public Stream _1()
            {
                return tail.toStream();
            }

            public volatile Object _1()
            {
                return _1();
            }

            final V4 this$0;

            
            {
                this.this$0 = V4.this;
                super();
            }
        }
);
    }

    public Array toArray()
    {
        return Array.array(new Object[] {
            _1(), _2(), _3(), _4()
        });
    }

    public V4 map(F f)
    {
        return new V4(head.map(f), tail.map(f));
    }

    public V4 apply(V4 vf)
    {
        return new V4(head.apply(vf.head()), tail.apply(vf.tail()));
    }

    public V4 zipWith(F f, V4 bs)
    {
        return bs.apply(map(f));
    }

    public V4 zip(V4 bs)
    {
        F __2 = P.p2();
        return zipWith(__2, bs);
    }

    public V4 vzip(V4 bs)
    {
        fj.F2 __2 = V.v2();
        return zipWith(Function.curry(__2), bs);
    }

    public static F toStream_()
    {
        return new F() {

            public Stream f(V4 v)
            {
                return v.toStream();
            }

            public volatile Object f(Object obj)
            {
                return f((V4)obj);
            }

        }
;
    }

    public static F p_()
    {
        return new F() {

            public P4 f(V4 v)
            {
                return v.p();
            }

            public volatile Object f(Object obj)
            {
                return f((V4)obj);
            }

        }
;
    }

    public static F __1()
    {
        return new F() {

            public Object f(V4 v)
            {
                return v._1();
            }

            public volatile Object f(Object obj)
            {
                return f((V4)obj);
            }

        }
;
    }

    public static F __2()
    {
        return new F() {

            public Object f(V4 v)
            {
                return v._2();
            }

            public volatile Object f(Object obj)
            {
                return f((V4)obj);
            }

        }
;
    }

    public static F __3()
    {
        return new F() {

            public Object f(V4 v)
            {
                return v._3();
            }

            public volatile Object f(Object obj)
            {
                return f((V4)obj);
            }

        }
;
    }

    public static F __4()
    {
        return new F() {

            public Object f(V4 v)
            {
                return v._4();
            }

            public volatile Object f(Object obj)
            {
                return f((V4)obj);
            }

        }
;
    }

    private final V3 tail;
    private final P1 head;

}
