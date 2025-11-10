// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   P6.java

package fj;

import java.lang.invoke.MethodHandles;

// Referenced classes of package fj:
//            F1Functions, F, P1, Show, 
//            Unit

public abstract class P6
{

    public P6()
    {
    }

    public abstract Object _1();

    public abstract Object _2();

    public abstract Object _3();

    public abstract Object _4();

    public abstract Object _5();

    public abstract Object _6();

    public final P6 map1(final F f)
    {
        return new P6() {

            public Object _1()
            {
                return f.f(P6.this._1());
            }

            public Object _2()
            {
                return P6.this._2();
            }

            public Object _3()
            {
                return P6.this._3();
            }

            public Object _4()
            {
                return P6.this._4();
            }

            public Object _5()
            {
                return P6.this._5();
            }

            public Object _6()
            {
                return P6.this._6();
            }

            final F val$f;
            final P6 this$0;

            
            {
                this.this$0 = P6.this;
                f = f1;
                super();
            }
        }
;
    }

    public final P6 map2(final F f)
    {
        return new P6() {

            public Object _1()
            {
                return P6.this._1();
            }

            public Object _2()
            {
                return f.f(P6.this._2());
            }

            public Object _3()
            {
                return P6.this._3();
            }

            public Object _4()
            {
                return P6.this._4();
            }

            public Object _5()
            {
                return P6.this._5();
            }

            public Object _6()
            {
                return P6.this._6();
            }

            final F val$f;
            final P6 this$0;

            
            {
                this.this$0 = P6.this;
                f = f1;
                super();
            }
        }
;
    }

    public final P6 map3(final F f)
    {
        return new P6() {

            public Object _1()
            {
                return P6.this._1();
            }

            public Object _2()
            {
                return P6.this._2();
            }

            public Object _3()
            {
                return f.f(P6.this._3());
            }

            public Object _4()
            {
                return P6.this._4();
            }

            public Object _5()
            {
                return P6.this._5();
            }

            public Object _6()
            {
                return P6.this._6();
            }

            final F val$f;
            final P6 this$0;

            
            {
                this.this$0 = P6.this;
                f = f1;
                super();
            }
        }
;
    }

    public final P6 map4(final F f)
    {
        return new P6() {

            public Object _1()
            {
                return P6.this._1();
            }

            public Object _2()
            {
                return P6.this._2();
            }

            public Object _3()
            {
                return P6.this._3();
            }

            public Object _4()
            {
                return f.f(P6.this._4());
            }

            public Object _5()
            {
                return P6.this._5();
            }

            public Object _6()
            {
                return P6.this._6();
            }

            final F val$f;
            final P6 this$0;

            
            {
                this.this$0 = P6.this;
                f = f1;
                super();
            }
        }
;
    }

    public final P6 map5(final F f)
    {
        return new P6() {

            public Object _1()
            {
                return P6.this._1();
            }

            public Object _2()
            {
                return P6.this._2();
            }

            public Object _3()
            {
                return P6.this._3();
            }

            public Object _4()
            {
                return P6.this._4();
            }

            public Object _5()
            {
                return f.f(P6.this._5());
            }

            public Object _6()
            {
                return P6.this._6();
            }

            final F val$f;
            final P6 this$0;

            
            {
                this.this$0 = P6.this;
                f = f1;
                super();
            }
        }
;
    }

    public final P6 map6(final F f)
    {
        return new P6() {

            public Object _1()
            {
                return P6.this._1();
            }

            public Object _2()
            {
                return P6.this._2();
            }

            public Object _3()
            {
                return P6.this._3();
            }

            public Object _4()
            {
                return P6.this._4();
            }

            public Object _5()
            {
                return P6.this._5();
            }

            public Object _6()
            {
                return f.f(P6.this._6());
            }

            final F val$f;
            final P6 this$0;

            
            {
                this.this$0 = P6.this;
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

    public final P1 _4_()
    {
        return (P1)F1Functions.lazy(__4()).f(this);
    }

    public final P1 _5_()
    {
        return (P1)F1Functions.lazy(__5()).f(this);
    }

    public final P1 _6_()
    {
        return (P1)F1Functions.lazy(__6()).f(this);
    }

    public final P6 memo()
    {
        final P6 self = this;
        return new _cls7();
    }

    public static F __1()
    {
        return new F() {

            public Object f(P6 p)
            {
                return p._1();
            }

            public volatile Object f(Object obj)
            {
                return f((P6)obj);
            }

        }
;
    }

    public static F __2()
    {
        return new F() {

            public Object f(P6 p)
            {
                return p._2();
            }

            public volatile Object f(Object obj)
            {
                return f((P6)obj);
            }

        }
;
    }

    public static F __3()
    {
        return new F() {

            public Object f(P6 p)
            {
                return p._3();
            }

            public volatile Object f(Object obj)
            {
                return f((P6)obj);
            }

        }
;
    }

    public static F __4()
    {
        return new F() {

            public Object f(P6 p)
            {
                return p._4();
            }

            public volatile Object f(Object obj)
            {
                return f((P6)obj);
            }

        }
;
    }

    public static F __5()
    {
        return new F() {

            public Object f(P6 p)
            {
                return p._5();
            }

            public volatile Object f(Object obj)
            {
                return f((P6)obj);
            }

        }
;
    }

    public static F __6()
    {
        return new F() {

            public Object f(P6 p)
            {
                return p._6();
            }

            public volatile Object f(Object obj)
            {
                return f((P6)obj);
            }

        }
;
    }

    public String toString()
    {
        return Show.p6Show(Show.anyShow(), Show.anyShow(), Show.anyShow(), Show.anyShow(), Show.anyShow(), Show.anyShow()).showS(this);
    }
}
