// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   V6.java

package fj.data.vector;

import fj.*;
import fj.data.*;
import java.util.Iterator;

// Referenced classes of package fj.data.vector:
//            V5, V

public final class V6
    implements Iterable
{

    private V6(P1 head, V5 tail)
    {
        this.head = head;
        this.tail = tail;
    }

    public static V6 p(P6 p)
    {
        return new V6(new P1(p) {

            public Object _1()
            {
                return p._1();
            }

            final P6 val$p;

            
            {
                p = p6;
                super();
            }
        }
, V5.p(new P5(p) {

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

            public Object _5()
            {
                return p._6();
            }

            final P6 val$p;

            
            {
                p = p6;
                super();
            }
        }
));
    }

    public static V6 cons(P1 head, V5 tail)
    {
        return new V6(head, tail);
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

    public Object _6()
    {
        return tail._5();
    }

    public V5 tail()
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

    public P6 p()
    {
        return new P6() {

            public Object _1()
            {
                return V6.this._1();
            }

            public Object _2()
            {
                return V6.this._2();
            }

            public Object _3()
            {
                return V6.this._3();
            }

            public Object _4()
            {
                return V6.this._4();
            }

            public Object _5()
            {
                return V6.this._5();
            }

            public Object _6()
            {
                return V6.this._6();
            }

            final V6 this$0;

            
            {
                this.this$0 = V6.this;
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

            final V6 this$0;

            
            {
                this.this$0 = V6.this;
                super();
            }
        }
);
    }

    public Array toArray()
    {
        return Array.array(new Object[] {
            _1(), _2(), _3(), _4(), _5(), _6()
        });
    }

    public V6 map(F f)
    {
        return new V6(head.map(f), tail.map(f));
    }

    public V6 apply(V6 vf)
    {
        return new V6(head.apply(vf.head()), tail.apply(vf.tail()));
    }

    public V6 zipWith(F f, V6 bs)
    {
        return bs.apply(map(f));
    }

    public V6 zip(V6 bs)
    {
        F __2 = P.p2();
        return zipWith(__2, bs);
    }

    public V6 vzip(V6 bs)
    {
        fj.F2 __2 = V.v2();
        return zipWith(Function.curry(__2), bs);
    }

    public static F toStream_()
    {
        return new F() {

            public Stream f(V6 v)
            {
                return v.toStream();
            }

            public volatile Object f(Object obj)
            {
                return f((V6)obj);
            }

        }
;
    }

    public static F p_()
    {
        return new F() {

            public P6 f(V6 v)
            {
                return v.p();
            }

            public volatile Object f(Object obj)
            {
                return f((V6)obj);
            }

        }
;
    }

    public static F __1()
    {
        return new F() {

            public Object f(V6 v)
            {
                return v._1();
            }

            public volatile Object f(Object obj)
            {
                return f((V6)obj);
            }

        }
;
    }

    public static F __2()
    {
        return new F() {

            public Object f(V6 v)
            {
                return v._2();
            }

            public volatile Object f(Object obj)
            {
                return f((V6)obj);
            }

        }
;
    }

    public static F __3()
    {
        return new F() {

            public Object f(V6 v)
            {
                return v._3();
            }

            public volatile Object f(Object obj)
            {
                return f((V6)obj);
            }

        }
;
    }

    public static F __4()
    {
        return new F() {

            public Object f(V6 v)
            {
                return v._4();
            }

            public volatile Object f(Object obj)
            {
                return f((V6)obj);
            }

        }
;
    }

    public static F __5()
    {
        return new F() {

            public Object f(V6 v)
            {
                return v._5();
            }

            public volatile Object f(Object obj)
            {
                return f((V6)obj);
            }

        }
;
    }

    public static F __6()
    {
        return new F() {

            public Object f(V6 v)
            {
                return v._6();
            }

            public volatile Object f(Object obj)
            {
                return f((V6)obj);
            }

        }
;
    }

    private final V5 tail;
    private final P1 head;

}
