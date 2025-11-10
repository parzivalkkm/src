// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Effect.java

package fj;

import fj.function.Effect0;
import fj.function.Effect1;
import fj.function.Effect2;
import fj.function.Effect3;
import fj.function.Effect4;
import fj.function.Effect5;
import fj.function.Effect6;
import fj.function.Effect7;
import fj.function.Effect8;
import java.lang.invoke.MethodHandles;

// Referenced classes of package fj:
//            P, Unit, P1, F, 
//            F2, F3, F4, F5, 
//            F6, F7, F8

public class Effect
{

    private Effect()
    {
    }

    public static P1 f(Effect0 e)
    {
        class .Lambda._cls1
            implements F
        {

            public Object f(Object obj)
            {
                return Effect.lambda$f$52((Unit)obj);
            }

            public static F lambdaFactory$()
            {
                return instance;
            }

            private static final .Lambda._cls1 instance = new .Lambda._cls1();


            private .Lambda._cls1()
            {
            }
        }

        return P.lazy(.Lambda._cls1.lambdaFactory.());
    }

    public static final F f(Effect1 e1)
    {
        class .Lambda._cls2
            implements F
        {

            private static F get$Lambda(Effect1 effect1)
            {
                return new .Lambda._cls2(effect1);
            }

            public Object f(Object obj)
            {
                return Effect.lambda$f$53(arg$1, obj);
            }

            public static F lambdaFactory$(Effect1 effect1)
            {
                return new .Lambda._cls2(effect1);
            }

            private final Effect1 arg$1;

            private .Lambda._cls2(Effect1 effect1)
            {
                arg$1 = effect1;
            }
        }

        return .Lambda._cls2.lambdaFactory.(e1);
    }

    public static F2 f(Effect2 e)
    {
        class .Lambda._cls3
            implements F2
        {

            private static F2 get$Lambda(Effect2 effect2)
            {
                return new .Lambda._cls3(effect2);
            }

            public Object f(Object obj, Object obj1)
            {
                return Effect.lambda$f$54(arg$1, obj, obj1);
            }

            public static F2 lambdaFactory$(Effect2 effect2)
            {
                return new .Lambda._cls3(effect2);
            }

            private final Effect2 arg$1;

            private .Lambda._cls3(Effect2 effect2)
            {
                arg$1 = effect2;
            }
        }

        return .Lambda._cls3.lambdaFactory.(e);
    }

    public static F3 f(Effect3 e)
    {
        class .Lambda._cls4
            implements F3
        {

            private static F3 get$Lambda(Effect3 effect3)
            {
                return new .Lambda._cls4(effect3);
            }

            public Object f(Object obj, Object obj1, Object obj2)
            {
                return Effect.lambda$f$55(arg$1, obj, obj1, obj2);
            }

            public static F3 lambdaFactory$(Effect3 effect3)
            {
                return new .Lambda._cls4(effect3);
            }

            private final Effect3 arg$1;

            private .Lambda._cls4(Effect3 effect3)
            {
                arg$1 = effect3;
            }
        }

        return .Lambda._cls4.lambdaFactory.(e);
    }

    public static F4 f(Effect4 e)
    {
        class .Lambda._cls5
            implements F4
        {

            private static F4 get$Lambda(Effect4 effect4)
            {
                return new .Lambda._cls5(effect4);
            }

            public Object f(Object obj, Object obj1, Object obj2, Object obj3)
            {
                return Effect.lambda$f$56(arg$1, obj, obj1, obj2, obj3);
            }

            public static F4 lambdaFactory$(Effect4 effect4)
            {
                return new .Lambda._cls5(effect4);
            }

            private final Effect4 arg$1;

            private .Lambda._cls5(Effect4 effect4)
            {
                arg$1 = effect4;
            }
        }

        return .Lambda._cls5.lambdaFactory.(e);
    }

    public static F5 f(Effect5 z)
    {
        class .Lambda._cls6
            implements F5
        {

            private static F5 get$Lambda(Effect5 effect5)
            {
                return new .Lambda._cls6(effect5);
            }

            public Object f(Object obj, Object obj1, Object obj2, Object obj3, Object obj4)
            {
                return Effect.lambda$f$57(arg$1, obj, obj1, obj2, obj3, obj4);
            }

            public static F5 lambdaFactory$(Effect5 effect5)
            {
                return new .Lambda._cls6(effect5);
            }

            private final Effect5 arg$1;

            private .Lambda._cls6(Effect5 effect5)
            {
                arg$1 = effect5;
            }
        }

        return .Lambda._cls6.lambdaFactory.(z);
    }

    public static F6 f(Effect6 z)
    {
        class .Lambda._cls7
            implements F6
        {

            private static F6 get$Lambda(Effect6 effect6)
            {
                return new .Lambda._cls7(effect6);
            }

            public Object f(Object obj, Object obj1, Object obj2, Object obj3, Object obj4, Object obj5)
            {
                return Effect.lambda$f$58(arg$1, obj, obj1, obj2, obj3, obj4, obj5);
            }

            public static F6 lambdaFactory$(Effect6 effect6)
            {
                return new .Lambda._cls7(effect6);
            }

            private final Effect6 arg$1;

            private .Lambda._cls7(Effect6 effect6)
            {
                arg$1 = effect6;
            }
        }

        return .Lambda._cls7.lambdaFactory.(z);
    }

    public static F7 f(Effect7 z)
    {
        class .Lambda._cls8
            implements F7
        {

            private static F7 get$Lambda(Effect7 effect7)
            {
                return new .Lambda._cls8(effect7);
            }

            public Object f(Object obj, Object obj1, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6)
            {
                return Effect.lambda$f$59(arg$1, obj, obj1, obj2, obj3, obj4, obj5, obj6);
            }

            public static F7 lambdaFactory$(Effect7 effect7)
            {
                return new .Lambda._cls8(effect7);
            }

            private final Effect7 arg$1;

            private .Lambda._cls8(Effect7 effect7)
            {
                arg$1 = effect7;
            }
        }

        return .Lambda._cls8.lambdaFactory.(z);
    }

    public static F8 f(Effect8 z)
    {
        class .Lambda._cls9
            implements F8
        {

            private static F8 get$Lambda(Effect8 effect8)
            {
                return new .Lambda._cls9(effect8);
            }

            public Object f(Object obj, Object obj1, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, 
                    Object obj7)
            {
                return Effect.lambda$f$60(arg$1, obj, obj1, obj2, obj3, obj4, obj5, obj6, obj7);
            }

            public static F8 lambdaFactory$(Effect8 effect8)
            {
                return new .Lambda._cls9(effect8);
            }

            private final Effect8 arg$1;

            private .Lambda._cls9(Effect8 effect8)
            {
                arg$1 = effect8;
            }
        }

        return .Lambda._cls9.lambdaFactory.(z);
    }

    public final Effect1 comap(final Effect1 e1, final F f)
    {
        return new Effect1() {

            public void f(Object b)
            {
                e1.f(f.f(b));
            }

            final Effect1 val$e1;
            final F val$f;
            final Effect this$0;

            
            {
                this.this$0 = Effect.this;
                e1 = effect1;
                f = f1;
                super();
            }
        }
;
    }

    public static Effect1 lazy(F f)
    {
        return new Effect1(f) {

            public void f(Object a)
            {
                f.f(a);
            }

            final F val$f;

            
            {
                f = f1;
                super();
            }
        }
;
    }

    private static Unit lambda$f$60(Effect8 effect8, Object a, Object b, Object c, Object d, Object e, Object f, Object g, 
            Object h)
    {
        effect8.f(a, b, c, d, e, f, g, h);
        return Unit.unit();
    }

    private static Unit lambda$f$59(Effect7 effect7, Object a, Object b, Object c, Object d, Object e, Object f, Object g)
    {
        effect7.f(a, b, c, d, e, f, g);
        return Unit.unit();
    }

    private static Unit lambda$f$58(Effect6 effect6, Object a, Object b, Object c, Object d, Object e, Object f)
    {
        effect6.f(a, b, c, d, e, f);
        return Unit.unit();
    }

    private static Unit lambda$f$57(Effect5 effect5, Object a, Object b, Object c, Object d, Object e)
    {
        effect5.f(a, b, c, d, e);
        return Unit.unit();
    }

    private static Unit lambda$f$56(Effect4 effect4, Object a, Object b, Object c, Object d)
    {
        effect4.f(a, b, c, d);
        return Unit.unit();
    }

    private static Unit lambda$f$55(Effect3 effect3, Object a, Object b, Object c)
    {
        effect3.f(a, b, c);
        return Unit.unit();
    }

    private static Unit lambda$f$54(Effect2 effect2, Object a, Object b)
    {
        effect2.f(a, b);
        return Unit.unit();
    }

    private static Unit lambda$f$53(Effect1 effect1, Object a)
    {
        effect1.f(a);
        return Unit.unit();
    }

    private static Unit lambda$f$52(Unit u)
    {
        return Unit.unit();
    }









}
