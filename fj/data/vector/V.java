// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   V.java

package fj.data.vector;

import fj.*;

// Referenced classes of package fj.data.vector:
//            V2, V3, V4, V5

public final class V
{

    private V()
    {
    }

    public static V2 v(Object a1, Object a2)
    {
        return V2.p(P.p(a1, a2));
    }

    public static V2 v(P1 a1, P1 a2)
    {
        return V2.p(new P2(a1, a2) {

            public Object _1()
            {
                return a1._1();
            }

            public Object _2()
            {
                return a2._1();
            }

            final P1 val$a1;
            final P1 val$a2;

            
            {
                a1 = p1;
                a2 = p1_1;
                super();
            }
        }
);
    }

    public static F2 v2()
    {
        return new F2() {

            public V2 f(Object a, Object a1)
            {
                return V.v(a, a1);
            }

            public volatile Object f(Object obj, Object obj1)
            {
                return f(obj, obj1);
            }

        }
;
    }

    public static V3 v(Object a1, Object a2, Object a3)
    {
        return V3.p(P.p(a1, a2, a3));
    }

    public static V3 v(P1 a1, P1 a2, P1 a3)
    {
        return V3.cons(a1, v(a2, a3));
    }

    public static F3 v3()
    {
        return new F3() {

            public V3 f(Object a, Object a1, Object a2)
            {
                return V.v(a, a1, a2);
            }

            public volatile Object f(Object obj, Object obj1, Object obj2)
            {
                return f(obj, obj1, obj2);
            }

        }
;
    }

    public static V4 v(Object a1, Object a2, Object a3, Object a4)
    {
        return V4.p(P.p(a1, a2, a3, a4));
    }

    public static V4 v(P1 a1, P1 a2, P1 a3, P1 a4)
    {
        return V4.cons(a1, v(a2, a3, a4));
    }

    public static F4 v4()
    {
        return new F4() {

            public V4 f(Object a, Object a1, Object a2, Object a3)
            {
                return V.v(a, a1, a2, a3);
            }

            public volatile Object f(Object obj, Object obj1, Object obj2, Object obj3)
            {
                return f(obj, obj1, obj2, obj3);
            }

        }
;
    }

    public static V5 v(Object a1, Object a2, Object a3, Object a4, Object a5)
    {
        return V5.p(P.p(a1, a2, a3, a4, a5));
    }

    public static V5 v(P1 a1, P1 a2, P1 a3, P1 a4, P1 a5)
    {
        return V5.cons(a1, v(a2, a3, a4, a5));
    }

    public static F5 v5()
    {
        return new F5() {

            public V5 f(Object a, Object a1, Object a2, Object a3, Object a4)
            {
                return V.v(a, a1, a2, a3, a4);
            }

            public volatile Object f(Object obj, Object obj1, Object obj2, Object obj3, Object obj4)
            {
                return f(obj, obj1, obj2, obj3, obj4);
            }

        }
;
    }
}
