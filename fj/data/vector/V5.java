// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   V5.java

package fj.data.vector;

import fj.*;
import fj.data.*;
import java.util.Iterator;

// Referenced classes of package fj.data.vector:
//            V4, V

public final class V5
    implements Iterable
{

    private V5(P1 head, V4 tail)
    {
        this.head = head;
        this.tail = tail;
    }

    public static V5 p(P5 p)
    {
        return new V5(new P1(p) {

            public Object _1()
            {
                return p._1();
            }

            final P5 val$p;

            
            {
                p = p5;
                super();
            }
        }
, V4.p(new P4(p) {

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

            public Object _4()
            {
                return p._5();
            }

            final P5 val$p;

            
            {
                p = p5;
                super();
            }
        }
));
    }

    public static V5 cons(P1 head, V4 tail)
    {
        return new V5(head, tail);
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

    public Object _5()
    {
        return tail._4();
    }

    public V4 tail()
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

    public P5 p()
    {
        return new P5() {

            public Object _1()
            {
                return V5.this._1();
            }

            public Object _2()
            {
                return V5.this._2();
            }

            public Object _3()
            {
                return V5.this._3();
            }

            public Object _4()
            {
                return V5.this._4();
            }

            public Object _5()
            {
                return V5.this._5();
            }

            final V5 this$0;

            
            {
                this.this$0 = V5.this;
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

            final V5 this$0;

            
            {
                this.this$0 = V5.this;
                super();
            }
        }
);
    }

    public Array toArray()
    {
        return Array.array(new Object[] {
            _1(), _2(), _3(), _4(), _5()
        });
    }

    public V5 map(F f)
    {
        return new V5(head.map(f), tail.map(f));
    }

    public V5 apply(V5 vf)
    {
        return new V5(head.apply(vf.head()), tail.apply(vf.tail()));
    }

    public V5 zipWith(F f, V5 bs)
    {
        return bs.apply(map(f));
    }

    public V5 zip(V5 bs)
    {
        F __2 = P.p2();
        return zipWith(__2, bs);
    }

    public V5 vzip(V5 bs)
    {
        fj.F2 __2 = V.v2();
        return zipWith(Function.curry(__2), bs);
    }

    public static F toStream_()
    {
        return new F() {

            public Stream f(V5 v)
            {
                return v.toStream();
            }

            public volatile Object f(Object obj)
            {
                return f((V5)obj);
            }

        }
;
    }

    public static F p_()
    {
        return new F() {

            public P5 f(V5 v)
            {
                return v.p();
            }

            public volatile Object f(Object obj)
            {
                return f((V5)obj);
            }

        }
;
    }

    public static F __1()
    {
        return new F() {

            public Object f(V5 v)
            {
                return v._1();
            }

            public volatile Object f(Object obj)
            {
                return f((V5)obj);
            }

        }
;
    }

    public static F __2()
    {
        return new F() {

            public Object f(V5 v)
            {
                return v._2();
            }

            public volatile Object f(Object obj)
            {
                return f((V5)obj);
            }

        }
;
    }

    public static F __3()
    {
        return new F() {

            public Object f(V5 v)
            {
                return v._3();
            }

            public volatile Object f(Object obj)
            {
                return f((V5)obj);
            }

        }
;
    }

    public static F __4()
    {
        return new F() {

            public Object f(V5 v)
            {
                return v._4();
            }

            public volatile Object f(Object obj)
            {
                return f((V5)obj);
            }

        }
;
    }

    public static F __5()
    {
        return new F() {

            public Object f(V5 v)
            {
                return v._5();
            }

            public volatile Object f(Object obj)
            {
                return f((V5)obj);
            }

        }
;
    }

    private final V4 tail;
    private final P1 head;

}
