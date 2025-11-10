// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   V8.java

package fj.data.vector;

import fj.*;
import fj.data.*;
import java.util.Iterator;

// Referenced classes of package fj.data.vector:
//            V7, V

public final class V8
    implements Iterable
{

    private V8(P1 head, V7 tail)
    {
        this.head = head;
        this.tail = tail;
    }

    public static V8 p(P8 p)
    {
        return new V8(new P1(p) {

            public Object _1()
            {
                return p._1();
            }

            final P8 val$p;

            
            {
                p = p8;
                super();
            }
        }
, V7.p(new P7(p) {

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

            public Object _6()
            {
                return p._7();
            }

            public Object _7()
            {
                return p._8();
            }

            final P8 val$p;

            
            {
                p = p8;
                super();
            }
        }
));
    }

    public static V8 cons(P1 head, V7 tail)
    {
        return new V8(head, tail);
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

    public Object _7()
    {
        return tail._6();
    }

    public Object _8()
    {
        return tail._7();
    }

    public V7 tail()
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

    public P8 p()
    {
        return new P8() {

            public Object _1()
            {
                return V8.this._1();
            }

            public Object _2()
            {
                return V8.this._2();
            }

            public Object _3()
            {
                return V8.this._3();
            }

            public Object _4()
            {
                return V8.this._4();
            }

            public Object _5()
            {
                return V8.this._5();
            }

            public Object _6()
            {
                return V8.this._6();
            }

            public Object _7()
            {
                return V8.this._7();
            }

            public Object _8()
            {
                return V8.this._8();
            }

            final V8 this$0;

            
            {
                this.this$0 = V8.this;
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

            final V8 this$0;

            
            {
                this.this$0 = V8.this;
                super();
            }
        }
);
    }

    public Array toArray()
    {
        return Array.array(new Object[] {
            _1(), _2(), _3(), _4(), _5(), _6(), _7(), _8()
        });
    }

    public V8 map(F f)
    {
        return new V8(head.map(f), tail.map(f));
    }

    public V8 apply(V8 vf)
    {
        return new V8(head.apply(vf.head()), tail.apply(vf.tail()));
    }

    public V8 zipWith(F f, V8 bs)
    {
        return bs.apply(map(f));
    }

    public V8 zip(V8 bs)
    {
        F __2 = P.p2();
        return zipWith(__2, bs);
    }

    public V8 vzip(V8 bs)
    {
        fj.F2 __2 = V.v2();
        return zipWith(Function.curry(__2), bs);
    }

    public static F toStream_()
    {
        return new F() {

            public Stream f(V8 v)
            {
                return v.toStream();
            }

            public volatile Object f(Object obj)
            {
                return f((V8)obj);
            }

        }
;
    }

    public static F p_()
    {
        return new F() {

            public P8 f(V8 v)
            {
                return v.p();
            }

            public volatile Object f(Object obj)
            {
                return f((V8)obj);
            }

        }
;
    }

    public static F __1()
    {
        return new F() {

            public Object f(V8 v)
            {
                return v._1();
            }

            public volatile Object f(Object obj)
            {
                return f((V8)obj);
            }

        }
;
    }

    public static F __2()
    {
        return new F() {

            public Object f(V8 v)
            {
                return v._2();
            }

            public volatile Object f(Object obj)
            {
                return f((V8)obj);
            }

        }
;
    }

    public static F __3()
    {
        return new F() {

            public Object f(V8 v)
            {
                return v._3();
            }

            public volatile Object f(Object obj)
            {
                return f((V8)obj);
            }

        }
;
    }

    public static F __4()
    {
        return new F() {

            public Object f(V8 v)
            {
                return v._4();
            }

            public volatile Object f(Object obj)
            {
                return f((V8)obj);
            }

        }
;
    }

    public static F __5()
    {
        return new F() {

            public Object f(V8 v)
            {
                return v._5();
            }

            public volatile Object f(Object obj)
            {
                return f((V8)obj);
            }

        }
;
    }

    public static F __6()
    {
        return new F() {

            public Object f(V8 v)
            {
                return v._6();
            }

            public volatile Object f(Object obj)
            {
                return f((V8)obj);
            }

        }
;
    }

    public static F __7()
    {
        return new F() {

            public Object f(V8 v)
            {
                return v._7();
            }

            public volatile Object f(Object obj)
            {
                return f((V8)obj);
            }

        }
;
    }

    public static F __8()
    {
        return new F() {

            public Object f(V8 v)
            {
                return v._8();
            }

            public volatile Object f(Object obj)
            {
                return f((V8)obj);
            }

        }
;
    }

    private final V7 tail;
    private final P1 head;

}
