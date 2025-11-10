// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   P5.java

package fj;

import java.lang.invoke.MethodHandles;

// Referenced classes of package fj:
//            F1Functions, F, P1, Show, 
//            Unit

public abstract class P5
{

    public P5()
    {
    }

    public abstract Object _1();

    public abstract Object _2();

    public abstract Object _3();

    public abstract Object _4();

    public abstract Object _5();

    public final P5 map1(final F f)
    {
        return new P5() {

            public Object _1()
            {
                return f.f(P5.this._1());
            }

            public Object _2()
            {
                return P5.this._2();
            }

            public Object _3()
            {
                return P5.this._3();
            }

            public Object _4()
            {
                return P5.this._4();
            }

            public Object _5()
            {
                return P5.this._5();
            }

            final F val$f;
            final P5 this$0;

            
            {
                this.this$0 = P5.this;
                f = f1;
                super();
            }
        }
;
    }

    public final P5 map2(final F f)
    {
        return new P5() {

            public Object _1()
            {
                return P5.this._1();
            }

            public Object _2()
            {
                return f.f(P5.this._2());
            }

            public Object _3()
            {
                return P5.this._3();
            }

            public Object _4()
            {
                return P5.this._4();
            }

            public Object _5()
            {
                return P5.this._5();
            }

            final F val$f;
            final P5 this$0;

            
            {
                this.this$0 = P5.this;
                f = f1;
                super();
            }
        }
;
    }

    public final P5 map3(final F f)
    {
        return new P5() {

            public Object _1()
            {
                return P5.this._1();
            }

            public Object _2()
            {
                return P5.this._2();
            }

            public Object _3()
            {
                return f.f(P5.this._3());
            }

            public Object _4()
            {
                return P5.this._4();
            }

            public Object _5()
            {
                return P5.this._5();
            }

            final F val$f;
            final P5 this$0;

            
            {
                this.this$0 = P5.this;
                f = f1;
                super();
            }
        }
;
    }

    public final P5 map4(final F f)
    {
        return new P5() {

            public Object _1()
            {
                return P5.this._1();
            }

            public Object _2()
            {
                return P5.this._2();
            }

            public Object _3()
            {
                return P5.this._3();
            }

            public Object _4()
            {
                return f.f(P5.this._4());
            }

            public Object _5()
            {
                return P5.this._5();
            }

            final F val$f;
            final P5 this$0;

            
            {
                this.this$0 = P5.this;
                f = f1;
                super();
            }
        }
;
    }

    public final P5 map5(final F f)
    {
        return new P5() {

            public Object _1()
            {
                return P5.this._1();
            }

            public Object _2()
            {
                return P5.this._2();
            }

            public Object _3()
            {
                return P5.this._3();
            }

            public Object _4()
            {
                return P5.this._4();
            }

            public Object _5()
            {
                return f.f(P5.this._5());
            }

            final F val$f;
            final P5 this$0;

            
            {
                this.this$0 = P5.this;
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

    public final P5 memo()
    {
        final P5 self = this;
        return new _cls6();
    }

    public static F __1()
    {
        return new F() {

            public Object f(P5 p)
            {
                return p._1();
            }

            public volatile Object f(Object obj)
            {
                return f((P5)obj);
            }

        }
;
    }

    public static F __2()
    {
        return new F() {

            public Object f(P5 p)
            {
                return p._2();
            }

            public volatile Object f(Object obj)
            {
                return f((P5)obj);
            }

        }
;
    }

    public static F __3()
    {
        return new F() {

            public Object f(P5 p)
            {
                return p._3();
            }

            public volatile Object f(Object obj)
            {
                return f((P5)obj);
            }

        }
;
    }

    public static F __4()
    {
        return new F() {

            public Object f(P5 p)
            {
                return p._4();
            }

            public volatile Object f(Object obj)
            {
                return f((P5)obj);
            }

        }
;
    }

    public static F __5()
    {
        return new F() {

            public Object f(P5 p)
            {
                return p._5();
            }

            public volatile Object f(Object obj)
            {
                return f((P5)obj);
            }

        }
;
    }

    public String toString()
    {
        return Show.p5Show(Show.anyShow(), Show.anyShow(), Show.anyShow(), Show.anyShow(), Show.anyShow()).showS(this);
    }
}
