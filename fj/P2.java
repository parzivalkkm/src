// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   P2.java

package fj;

import fj.data.List;
import fj.data.Stream;
import java.lang.invoke.MethodHandles;
import java.util.Iterator;

// Referenced classes of package fj:
//            Function, F, F1Functions, P1, 
//            P, Show, F2, Unit

public abstract class P2
{

    public P2()
    {
    }

    public abstract Object _1();

    public abstract Object _2();

    public final P2 swap()
    {
        return new P2() {

            public Object _1()
            {
                return P2.this._2();
            }

            public Object _2()
            {
                return P2.this._1();
            }

            final P2 this$0;

            
            {
                this.this$0 = P2.this;
                super();
            }
        }
;
    }

    public final P2 map1(final F f)
    {
        return new P2() {

            public Object _1()
            {
                return f.f(P2.this._1());
            }

            public Object _2()
            {
                return P2.this._2();
            }

            final F val$f;
            final P2 this$0;

            
            {
                this.this$0 = P2.this;
                f = f1;
                super();
            }
        }
;
    }

    public final P2 map2(final F f)
    {
        return new P2() {

            public Object _1()
            {
                return P2.this._1();
            }

            public Object _2()
            {
                return f.f(P2.this._2());
            }

            final F val$f;
            final P2 this$0;

            
            {
                this.this$0 = P2.this;
                f = f1;
                super();
            }
        }
;
    }

    public final P2 split(F f, F g)
    {
        F ff = map1_(f);
        F gg = map2_(g);
        return (P2)Function.compose(ff, gg).f(this);
    }

    public final P2 cobind(final F k)
    {
        return new P2() {

            public Object _1()
            {
                return k.f(P2.this);
            }

            public Object _2()
            {
                return P2.this._2();
            }

            final F val$k;
            final P2 this$0;

            
            {
                this.this$0 = P2.this;
                k = f;
                super();
            }
        }
;
    }

    public final P2 duplicate()
    {
        F id = Function.identity();
        return cobind(id);
    }

    public final P2 inject(Object c)
    {
        F co = Function.constant(c);
        return cobind(co);
    }

    public final List sequenceW(List fs)
    {
        fj.data.List.Buffer cs = fj.data.List.Buffer.empty();
        for(Iterator iterator = fs.iterator(); iterator.hasNext();)
        {
            F f = (F)iterator.next();
            cs = cs.snoc(f.f(this));
        }

        return cs.toList();
    }

    public final Stream sequenceW(final Stream fs)
    {
        return fs.isEmpty() ? Stream.nil() : Stream.cons(((F)fs.head()).f(this), new P1() {

            public Stream _1()
            {
                return sequenceW((Stream)fs.tail()._1());
            }

            public volatile Object _1()
            {
                return _1();
            }

            final Stream val$fs;
            final P2 this$0;

            
            {
                this.this$0 = P2.this;
                fs = stream;
                super();
            }
        }
);
    }

    public final P1 _1_()
    {
        return (P1)F1Functions.lazy(__1()).f(this);
    }

    public final P1 _2_()
    {
        return (P1)F1Functions.lazy(__2()).f(this);
    }

    public final P2 memo()
    {
        final P2 self = this;
        return new _cls6();
    }

    public static F split_(F f, F g)
    {
        return new F(f, g) {

            public P2 f(P2 p)
            {
                return p.split(f, g);
            }

            public volatile Object f(Object obj)
            {
                return f((P2)obj);
            }

            final F val$f;
            final F val$g;

            
            {
                f = f1;
                g = f2;
                super();
            }
        }
;
    }

    public static F map1_(F f)
    {
        return new F(f) {

            public P2 f(P2 p)
            {
                return p.map1(f);
            }

            public volatile Object f(Object obj)
            {
                return f((P2)obj);
            }

            final F val$f;

            
            {
                f = f1;
                super();
            }
        }
;
    }

    public static F map2_(F f)
    {
        return new F(f) {

            public P2 f(P2 p)
            {
                return p.map2(f);
            }

            public volatile Object f(Object obj)
            {
                return f((P2)obj);
            }

            final F val$f;

            
            {
                f = f1;
                super();
            }
        }
;
    }

    public static P2 fanout(F f, F g, Object b)
    {
        return ((P2)Function.join(P.p2()).f(b)).split(f, g);
    }

    public static P2 map(F f, P2 p)
    {
        return p.split(f, f);
    }

    public static F swap_()
    {
        return new F() {

            public P2 f(P2 p)
            {
                return p.swap();
            }

            public volatile Object f(Object obj)
            {
                return f((P2)obj);
            }

        }
;
    }

    public static F __1()
    {
        return new F() {

            public Object f(P2 p)
            {
                return p._1();
            }

            public volatile Object f(Object obj)
            {
                return f((P2)obj);
            }

        }
;
    }

    public static F __2()
    {
        return new F() {

            public Object f(P2 p)
            {
                return p._2();
            }

            public volatile Object f(Object obj)
            {
                return f((P2)obj);
            }

        }
;
    }

    public static F tuple(F f)
    {
        return new F(f) {

            public Object f(P2 p)
            {
                return ((F)f.f(p._1())).f(p._2());
            }

            public volatile Object f(Object obj)
            {
                return f((P2)obj);
            }

            final F val$f;

            
            {
                f = f1;
                super();
            }
        }
;
    }

    public static F tuple(F2 f)
    {
        return tuple(Function.curry(f));
    }

    public static F2 untuple(F f)
    {
        return new F2(f) {

            public Object f(Object a, Object b)
            {
                return f.f(P.p(a, b));
            }

            final F val$f;

            
            {
                f = f1;
                super();
            }
        }
;
    }

    public String toString()
    {
        return Show.p2Show(Show.anyShow(), Show.anyShow()).showS(this);
    }
}
