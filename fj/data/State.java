// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   State.java

package fj.data;

import fj.*;
import java.lang.invoke.MethodHandles;

// Referenced classes of package fj.data:
//            List

public class State
{

    private State(F f)
    {
        run = f;
    }

    public P2 run(Object s)
    {
        return (P2)run.f(s);
    }

    public static State unit(F f)
    {
        return new State(f);
    }

    public static State units(F f)
    {
        class .Lambda._cls1
            implements F
        {

            private static F get$Lambda(F f1)
            {
                return new .Lambda._cls1(f1);
            }

            public Object f(Object obj)
            {
                return State.lambda$units$136(arg$1, obj);
            }

            public static F lambdaFactory$(F f1)
            {
                return new .Lambda._cls1(f1);
            }

            private final F arg$1;

            private .Lambda._cls1(F f1)
            {
                arg$1 = f1;
            }
        }

        return unit(.Lambda._cls1.lambdaFactory.(f));
    }

    public static State constant(Object a)
    {
        class .Lambda._cls2
            implements F
        {

            private static F get$Lambda(Object obj)
            {
                return new .Lambda._cls2(obj);
            }

            public Object f(Object obj)
            {
                return State.lambda$constant$137(arg$1, obj);
            }

            public static F lambdaFactory$(Object obj)
            {
                return new .Lambda._cls2(obj);
            }

            private final Object arg$1;

            private .Lambda._cls2(Object obj)
            {
                arg$1 = obj;
            }
        }

        return unit(.Lambda._cls2.lambdaFactory.(a));
    }

    public State map(F f)
    {
        class .Lambda._cls3
            implements F
        {

            private static F get$Lambda(State state, F f1)
            {
                return state. new .Lambda._cls3(f1);
            }

            public Object f(Object obj)
            {
                return arg$1.lambda$map$138(arg$2, obj);
            }

            public static F lambdaFactory$(State state, F f1)
            {
                return state. new .Lambda._cls3(f1);
            }

            private final State arg$1;
            private final F arg$2;

            private .Lambda._cls3(F f1)
            {
                arg$1 = State.this;
                arg$2 = f1;
            }
        }

        return unit(.Lambda._cls3.lambdaFactory.(this, f));
    }

    public static State modify(F f)
    {
        class .Lambda._cls4
            implements F
        {

            private static F get$Lambda(F f1)
            {
                return new .Lambda._cls4(f1);
            }

            public Object f(Object obj)
            {
                return State.lambda$modify$140(arg$1, obj);
            }

            public static F lambdaFactory$(F f1)
            {
                return new .Lambda._cls4(f1);
            }

            private final F arg$1;

            private .Lambda._cls4(F f1)
            {
                arg$1 = f1;
            }
        }

        return init().flatMap(.Lambda._cls4.lambdaFactory.(f));
    }

    public State mapState(F f)
    {
        class .Lambda._cls5
            implements F
        {

            private static F get$Lambda(State state, F f1)
            {
                return state. new .Lambda._cls5(f1);
            }

            public Object f(Object obj)
            {
                return arg$1.lambda$mapState$141(arg$2, obj);
            }

            public static F lambdaFactory$(State state, F f1)
            {
                return state. new .Lambda._cls5(f1);
            }

            private final State arg$1;
            private final F arg$2;

            private .Lambda._cls5(F f1)
            {
                arg$1 = State.this;
                arg$2 = f1;
            }
        }

        return unit(.Lambda._cls5.lambdaFactory.(this, f));
    }

    public static State flatMap(State mb, F f)
    {
        return mb.flatMap(f);
    }

    public State flatMap(F f)
    {
        class .Lambda._cls6
            implements F
        {

            private static F get$Lambda(State state, F f1)
            {
                return state. new .Lambda._cls6(f1);
            }

            public Object f(Object obj)
            {
                return arg$1.lambda$flatMap$142(arg$2, obj);
            }

            public static F lambdaFactory$(State state, F f1)
            {
                return state. new .Lambda._cls6(f1);
            }

            private final State arg$1;
            private final F arg$2;

            private .Lambda._cls6(F f1)
            {
                arg$1 = State.this;
                arg$2 = f1;
            }
        }

        return unit(.Lambda._cls6.lambdaFactory.(this, f));
    }

    public static State init()
    {
        class .Lambda._cls7
            implements F
        {

            public Object f(Object obj)
            {
                return State.lambda$init$143(obj);
            }

            public static F lambdaFactory$()
            {
                return instance;
            }

            private static final .Lambda._cls7 instance = new .Lambda._cls7();


            private .Lambda._cls7()
            {
            }
        }

        return unit(.Lambda._cls7.lambdaFactory.());
    }

    public State gets()
    {
        class .Lambda._cls8
            implements F
        {

            private static F get$Lambda(State state)
            {
                return state. new .Lambda._cls8();
            }

            public Object f(Object obj)
            {
                return arg$1.lambda$gets$144(obj);
            }

            public static F lambdaFactory$(State state)
            {
                return state. new .Lambda._cls8();
            }

            private final State arg$1;

            private .Lambda._cls8()
            {
                arg$1 = State.this;
            }
        }

        return unit(.Lambda._cls8.lambdaFactory.(this));
    }

    public static State put(Object s)
    {
        class .Lambda._cls9
            implements F
        {

            private static F get$Lambda(Object obj)
            {
                return new .Lambda._cls9(obj);
            }

            public Object f(Object obj)
            {
                return State.lambda$put$145(arg$1, obj);
            }

            public static F lambdaFactory$(Object obj)
            {
                return new .Lambda._cls9(obj);
            }

            private final Object arg$1;

            private .Lambda._cls9(Object obj)
            {
                arg$1 = obj;
            }
        }

        return unit(.Lambda._cls9.lambdaFactory.(s));
    }

    public Object eval(Object s)
    {
        return run(s)._2();
    }

    public Object exec(Object s)
    {
        return run(s)._1();
    }

    public State withs(F f)
    {
        return unit(F1Functions.andThen(f, run));
    }

    public static State gets(F f)
    {
        class .Lambda._cls10
            implements F
        {

            private static F get$Lambda(F f1)
            {
                return new .Lambda._cls10(f1);
            }

            public Object f(Object obj)
            {
                return State.lambda$gets$146(arg$1, obj);
            }

            public static F lambdaFactory$(F f1)
            {
                return new .Lambda._cls10(f1);
            }

            private final F arg$1;

            private .Lambda._cls10(F f1)
            {
                arg$1 = f1;
            }
        }

        return init().map(.Lambda._cls10.lambdaFactory.(f));
    }

    public static State sequence(List list)
    {
        class .Lambda._cls11
            implements F2
        {

            public Object f(Object obj, Object obj1)
            {
                return State.lambda$sequence$149((State)obj, (State)obj1);
            }

            public static F2 lambdaFactory$()
            {
                return instance;
            }

            private static final .Lambda._cls11 instance = new .Lambda._cls11();


            private .Lambda._cls11()
            {
            }
        }

        return (State)list.foldLeft(.Lambda._cls11.lambdaFactory.(), constant(List.nil()));
    }

    public static State traverse(List list, F f)
    {
        class .Lambda._cls12
            implements F2
        {

            private static F2 get$Lambda(F f1)
            {
                return new .Lambda._cls12(f1);
            }

            public Object f(Object obj, Object obj1)
            {
                return State.lambda$traverse$152(arg$1, (State)obj, obj1);
            }

            public static F2 lambdaFactory$(F f1)
            {
                return new .Lambda._cls12(f1);
            }

            private final F arg$1;

            private .Lambda._cls12(F f1)
            {
                arg$1 = f1;
            }
        }

        return (State)list.foldLeft(.Lambda._cls12.lambdaFactory.(f), constant(List.nil()));
    }

    private static State lambda$traverse$152(F f, State acc, Object a)
    {
        class .Lambda._cls13
            implements F
        {

            private static F get$Lambda(F f1, Object obj)
            {
                return new .Lambda._cls13(f1, obj);
            }

            public Object f(Object obj)
            {
                return State.lambda$null$151(arg$1, arg$2, (List)obj);
            }

            public static F lambdaFactory$(F f1, Object obj)
            {
                return new .Lambda._cls13(f1, obj);
            }

            private final F arg$1;
            private final Object arg$2;

            private .Lambda._cls13(F f1, Object obj)
            {
                arg$1 = f1;
                arg$2 = obj;
            }
        }

        return acc.flatMap(.Lambda._cls13.lambdaFactory.(f, a));
    }

    private static State lambda$null$151(F f, Object obj, List bs)
    {
        class .Lambda._cls14
            implements F
        {

            private static F get$Lambda(List list)
            {
                return new .Lambda._cls14(list);
            }

            public Object f(Object obj1)
            {
                return State.lambda$null$150(arg$1, obj1);
            }

            public static F lambdaFactory$(List list)
            {
                return new .Lambda._cls14(list);
            }

            private final List arg$1;

            private .Lambda._cls14(List list)
            {
                arg$1 = list;
            }
        }

        return ((State)f.f(obj)).map(.Lambda._cls14.lambdaFactory.(bs));
    }

    private static List lambda$null$150(List list, Object b)
    {
        return list.snoc(b);
    }

    private static State lambda$sequence$149(State acc, State ma)
    {
        class .Lambda._cls15
            implements F
        {

            private static F get$Lambda(State state)
            {
                return state. new .Lambda._cls15();
            }

            public Object f(Object obj)
            {
                return State.lambda$null$148(arg$1, (List)obj);
            }

            public static F lambdaFactory$(State state)
            {
                return state. new .Lambda._cls15();
            }

            private final State arg$1;

            private .Lambda._cls15()
            {
                arg$1 = State.this;
            }
        }

        return acc.flatMap(.Lambda._cls15.lambdaFactory.(ma));
    }

    private static State lambda$null$148(State state, List xs)
    {
        class .Lambda._cls16
            implements F
        {

            private static F get$Lambda(List list)
            {
                return new .Lambda._cls16(list);
            }

            public Object f(Object obj)
            {
                return State.lambda$null$147(arg$1, obj);
            }

            public static F lambdaFactory$(List list)
            {
                return new .Lambda._cls16(list);
            }

            private final List arg$1;

            private .Lambda._cls16(List list)
            {
                arg$1 = list;
            }
        }

        return state.map(.Lambda._cls16.lambdaFactory.(xs));
    }

    private static List lambda$null$147(List list, Object x)
    {
        return list.snoc(x);
    }

    private static Object lambda$gets$146(F f, Object s)
    {
        return f.f(s);
    }

    private static P2 lambda$put$145(Object obj, Object z)
    {
        return P.p(obj, Unit.unit());
    }

    private P2 lambda$gets$144(Object s)
    {
        P2 p = run(s);
        Object s2 = p._1();
        return P.p(s2, s2);
    }

    private static P2 lambda$init$143(Object s)
    {
        return P.p(s, s);
    }

    private P2 lambda$flatMap$142(F f, Object s)
    {
        P2 p = run(s);
        Object a = p._2();
        Object s2 = p._1();
        State smb = (State)f.f(a);
        return smb.run(s2);
    }

    private P2 lambda$mapState$141(F f, Object s)
    {
        return (P2)f.f(run(s));
    }

    private static State lambda$modify$140(F f, Object s)
    {
        class .Lambda._cls17
            implements F
        {

            private static F get$Lambda(F f1, Object obj)
            {
                return new .Lambda._cls17(f1, obj);
            }

            public Object f(Object obj)
            {
                return State.lambda$null$139(arg$1, arg$2, obj);
            }

            public static F lambdaFactory$(F f1, Object obj)
            {
                return new .Lambda._cls17(f1, obj);
            }

            private final F arg$1;
            private final Object arg$2;

            private .Lambda._cls17(F f1, Object obj)
            {
                arg$1 = f1;
                arg$2 = obj;
            }
        }

        return unit(.Lambda._cls17.lambdaFactory.(f, s));
    }

    private static P2 lambda$null$139(F f, Object obj, Object s2)
    {
        return P.p(f.f(obj), Unit.unit());
    }

    private P2 lambda$map$138(F f, Object s)
    {
        P2 p2 = run(s);
        Object b = f.f(p2._2());
        return P.p(p2._1(), b);
    }

    private static P2 lambda$constant$137(Object obj, Object s)
    {
        return P.p(s, obj);
    }

    private static P2 lambda$units$136(F f, Object s)
    {
        Object s2 = f.f(s);
        return P.p(s2, s2);
    }

    private F run;

















}
