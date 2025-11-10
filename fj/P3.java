// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   P3.java

package fj;

import java.lang.invoke.MethodHandles;

// Referenced classes of package fj:
//            F1Functions, F, P1, Show, 
//            Unit

public abstract class P3
{

    public P3()
    {
    }

    public abstract Object _1();

    public abstract Object _2();

    public abstract Object _3();

    public final P3 map1(final F f)
    {
        return new P3() {

            public Object _1()
            {
                return f.f(P3.this._1());
            }

            public Object _2()
            {
                return P3.this._2();
            }

            public Object _3()
            {
                return P3.this._3();
            }

            final F val$f;
            final P3 this$0;

            
            {
                this.this$0 = P3.this;
                f = f1;
                super();
            }
        }
;
    }

    public final P3 map2(final F f)
    {
        return new P3() {

            public Object _1()
            {
                return P3.this._1();
            }

            public Object _2()
            {
                return f.f(P3.this._2());
            }

            public Object _3()
            {
                return P3.this._3();
            }

            final F val$f;
            final P3 this$0;

            
            {
                this.this$0 = P3.this;
                f = f1;
                super();
            }
        }
;
    }

    public final P3 map3(final F f)
    {
        return new P3() {

            public Object _1()
            {
                return P3.this._1();
            }

            public Object _2()
            {
                return P3.this._2();
            }

            public Object _3()
            {
                return f.f(P3.this._3());
            }

            final F val$f;
            final P3 this$0;

            
            {
                this.this$0 = P3.this;
                f = f1;
                super();
            }
        }
;
    }

    public final P1 _1_()
    {
        return (P1)F1Functions.lazy(__1()).f(this);
    }

    public final P1 _2_()
    {
        return (P1)F1Functions.lazy(__2()).f(this);
    }

    public final P1 _3_()
    {
        return (P1)F1Functions.lazy(__3()).f(this);
    }

    public final P3 memo()
    {
        final P3 self = this;
        return new _cls4();
    }

    public static F __1()
    {
        return new F() {

            public Object f(P3 p)
            {
                return p._1();
            }

            public volatile Object f(Object obj)
            {
                return f((P3)obj);
            }

        }
;
    }

    public static F __2()
    {
        return new F() {

            public Object f(P3 p)
            {
                return p._2();
            }

            public volatile Object f(Object obj)
            {
                return f((P3)obj);
            }

        }
;
    }

    public static F __3()
    {
        return new F() {

            public Object f(P3 p)
            {
                return p._3();
            }

            public volatile Object f(Object obj)
            {
                return f((P3)obj);
            }

        }
;
    }

    public String toString()
    {
        return Show.p3Show(Show.anyShow(), Show.anyShow(), Show.anyShow()).showS(this);
    }
}
