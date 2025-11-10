// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   P4.java

package fj;

import java.lang.invoke.MethodHandles;

// Referenced classes of package fj:
//            F1Functions, F, P1, Show, 
//            Unit

public abstract class P4
{

    public P4()
    {
    }

    public abstract Object _1();

    public abstract Object _2();

    public abstract Object _3();

    public abstract Object _4();

    public final P4 map1(final F f)
    {
        return new P4() {

            public Object _1()
            {
                return f.f(P4.this._1());
            }

            public Object _2()
            {
                return P4.this._2();
            }

            public Object _3()
            {
                return P4.this._3();
            }

            public Object _4()
            {
                return P4.this._4();
            }

            final F val$f;
            final P4 this$0;

            
            {
                this.this$0 = P4.this;
                f = f1;
                super();
            }
        }
;
    }

    public final P4 map2(final F f)
    {
        return new P4() {

            public Object _1()
            {
                return P4.this._1();
            }

            public Object _2()
            {
                return f.f(P4.this._2());
            }

            public Object _3()
            {
                return P4.this._3();
            }

            public Object _4()
            {
                return P4.this._4();
            }

            final F val$f;
            final P4 this$0;

            
            {
                this.this$0 = P4.this;
                f = f1;
                super();
            }
        }
;
    }

    public final P4 map3(final F f)
    {
        return new P4() {

            public Object _1()
            {
                return P4.this._1();
            }

            public Object _2()
            {
                return P4.this._2();
            }

            public Object _3()
            {
                return f.f(P4.this._3());
            }

            public Object _4()
            {
                return P4.this._4();
            }

            final F val$f;
            final P4 this$0;

            
            {
                this.this$0 = P4.this;
                f = f1;
                super();
            }
        }
;
    }

    public final P4 map4(final F f)
    {
        return new P4() {

            public Object _1()
            {
                return P4.this._1();
            }

            public Object _2()
            {
                return P4.this._2();
            }

            public Object _3()
            {
                return P4.this._3();
            }

            public Object _4()
            {
                return f.f(P4.this._4());
            }

            final F val$f;
            final P4 this$0;

            
            {
                this.this$0 = P4.this;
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

    public final P4 memo()
    {
        final P4 self = this;
        return new _cls5();
    }

    public static F __1()
    {
        return new F() {

            public Object f(P4 p)
            {
                return p._1();
            }

            public volatile Object f(Object obj)
            {
                return f((P4)obj);
            }

        }
;
    }

    public static F __2()
    {
        return new F() {

            public Object f(P4 p)
            {
                return p._2();
            }

            public volatile Object f(Object obj)
            {
                return f((P4)obj);
            }

        }
;
    }

    public static F __3()
    {
        return new F() {

            public Object f(P4 p)
            {
                return p._3();
            }

            public volatile Object f(Object obj)
            {
                return f((P4)obj);
            }

        }
;
    }

    public static F __4()
    {
        return new F() {

            public Object f(P4 p)
            {
                return p._4();
            }

            public volatile Object f(Object obj)
            {
                return f((P4)obj);
            }

        }
;
    }

    public String toString()
    {
        return Show.p4Show(Show.anyShow(), Show.anyShow(), Show.anyShow(), Show.anyShow()).showS(this);
    }
}
