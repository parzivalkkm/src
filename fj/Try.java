// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Try.java

package fj;

import fj.data.IO;
import fj.data.IOFunctions;
import fj.data.Validation;
import fj.function.Try0;
import fj.function.Try1;
import fj.function.Try2;
import fj.function.Try3;
import fj.function.Try4;
import fj.function.Try5;
import fj.function.Try6;
import fj.function.Try7;
import fj.function.Try8;
import java.lang.invoke.MethodHandles;

// Referenced classes of package fj:
//            P, P1, F, F2, 
//            F3, F4, F5, F6, 
//            F7, F8, Unit

public class Try
{

    public Try()
    {
    }

    public static P1 f(Try0 t)
    {
        class .Lambda._cls1
            implements F
        {

            private static F get$Lambda(Try0 try0)
            {
                return new .Lambda._cls1(try0);
            }

            public Object f(Object obj)
            {
                return Try.lambda$f$70(arg$1, (Unit)obj);
            }

            public static F lambdaFactory$(Try0 try0)
            {
                return new .Lambda._cls1(try0);
            }

            private final Try0 arg$1;

            private .Lambda._cls1(Try0 try0)
            {
                arg$1 = try0;
            }
        }

        return P.lazy(.Lambda._cls1.lambdaFactory.(t));
    }

    public static F f(Try1 t)
    {
        class .Lambda._cls2
            implements F
        {

            private static F get$Lambda(Try1 try1)
            {
                return new .Lambda._cls2(try1);
            }

            public Object f(Object obj)
            {
                return Try.lambda$f$71(arg$1, obj);
            }

            public static F lambdaFactory$(Try1 try1)
            {
                return new .Lambda._cls2(try1);
            }

            private final Try1 arg$1;

            private .Lambda._cls2(Try1 try1)
            {
                arg$1 = try1;
            }
        }

        return .Lambda._cls2.lambdaFactory.(t);
    }

    public static F2 f(Try2 t)
    {
        class .Lambda._cls3
            implements F2
        {

            private static F2 get$Lambda(Try2 try2)
            {
                return new .Lambda._cls3(try2);
            }

            public Object f(Object obj, Object obj1)
            {
                return Try.lambda$f$72(arg$1, obj, obj1);
            }

            public static F2 lambdaFactory$(Try2 try2)
            {
                return new .Lambda._cls3(try2);
            }

            private final Try2 arg$1;

            private .Lambda._cls3(Try2 try2)
            {
                arg$1 = try2;
            }
        }

        return .Lambda._cls3.lambdaFactory.(t);
    }

    public static F3 f(Try3 t)
    {
        class .Lambda._cls4
            implements F3
        {

            private static F3 get$Lambda(Try3 try3)
            {
                return new .Lambda._cls4(try3);
            }

            public Object f(Object obj, Object obj1, Object obj2)
            {
                return Try.lambda$f$73(arg$1, obj, obj1, obj2);
            }

            public static F3 lambdaFactory$(Try3 try3)
            {
                return new .Lambda._cls4(try3);
            }

            private final Try3 arg$1;

            private .Lambda._cls4(Try3 try3)
            {
                arg$1 = try3;
            }
        }

        return .Lambda._cls4.lambdaFactory.(t);
    }

    public static F4 f(Try4 t)
    {
        class .Lambda._cls5
            implements F4
        {

            private static F4 get$Lambda(Try4 try4)
            {
                return new .Lambda._cls5(try4);
            }

            public Object f(Object obj, Object obj1, Object obj2, Object obj3)
            {
                return Try.lambda$f$74(arg$1, obj, obj1, obj2, obj3);
            }

            public static F4 lambdaFactory$(Try4 try4)
            {
                return new .Lambda._cls5(try4);
            }

            private final Try4 arg$1;

            private .Lambda._cls5(Try4 try4)
            {
                arg$1 = try4;
            }
        }

        return .Lambda._cls5.lambdaFactory.(t);
    }

    public static F5 f(Try5 t)
    {
        class .Lambda._cls6
            implements F5
        {

            private static F5 get$Lambda(Try5 try5)
            {
                return new .Lambda._cls6(try5);
            }

            public Object f(Object obj, Object obj1, Object obj2, Object obj3, Object obj4)
            {
                return Try.lambda$f$75(arg$1, obj, obj1, obj2, obj3, obj4);
            }

            public static F5 lambdaFactory$(Try5 try5)
            {
                return new .Lambda._cls6(try5);
            }

            private final Try5 arg$1;

            private .Lambda._cls6(Try5 try5)
            {
                arg$1 = try5;
            }
        }

        return .Lambda._cls6.lambdaFactory.(t);
    }

    public static F6 f(Try6 t)
    {
        class .Lambda._cls7
            implements F6
        {

            private static F6 get$Lambda(Try6 try6)
            {
                return new .Lambda._cls7(try6);
            }

            public Object f(Object obj, Object obj1, Object obj2, Object obj3, Object obj4, Object obj5)
            {
                return Try.lambda$f$76(arg$1, obj, obj1, obj2, obj3, obj4, obj5);
            }

            public static F6 lambdaFactory$(Try6 try6)
            {
                return new .Lambda._cls7(try6);
            }

            private final Try6 arg$1;

            private .Lambda._cls7(Try6 try6)
            {
                arg$1 = try6;
            }
        }

        return .Lambda._cls7.lambdaFactory.(t);
    }

    public static F7 f(Try7 t)
    {
        class .Lambda._cls8
            implements F7
        {

            private static F7 get$Lambda(Try7 try7)
            {
                return new .Lambda._cls8(try7);
            }

            public Object f(Object obj, Object obj1, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6)
            {
                return Try.lambda$f$77(arg$1, obj, obj1, obj2, obj3, obj4, obj5, obj6);
            }

            public static F7 lambdaFactory$(Try7 try7)
            {
                return new .Lambda._cls8(try7);
            }

            private final Try7 arg$1;

            private .Lambda._cls8(Try7 try7)
            {
                arg$1 = try7;
            }
        }

        return .Lambda._cls8.lambdaFactory.(t);
    }

    public static F8 f(Try8 t)
    {
        class .Lambda._cls9
            implements F8
        {

            private static F8 get$Lambda(Try8 try8)
            {
                return new .Lambda._cls9(try8);
            }

            public Object f(Object obj, Object obj1, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, 
                    Object obj7)
            {
                return Try.lambda$f$78(arg$1, obj, obj1, obj2, obj3, obj4, obj5, obj6, obj7);
            }

            public static F8 lambdaFactory$(Try8 try8)
            {
                return new .Lambda._cls9(try8);
            }

            private final Try8 arg$1;

            private .Lambda._cls9(Try8 try8)
            {
                arg$1 = try8;
            }
        }

        return .Lambda._cls9.lambdaFactory.(t);
    }

    public static IO io(Try0 t)
    {
        return IOFunctions.io(t);
    }

    private static Validation lambda$f$78(Try8 try8, Object a, Object b, Object c, Object d, Object e, Object f, Object g, 
            Object h)
    {
        try
        {
            return Validation.success(try8.f(a, b, c, d, e, f, g, h));
        }
        catch(Exception ex)
        {
            return Validation.fail(ex);
        }
    }

    private static Validation lambda$f$77(Try7 try7, Object a, Object b, Object c, Object d, Object e, Object f, Object g)
    {
        try
        {
            return Validation.success(try7.f(a, b, c, d, e, f, g));
        }
        catch(Exception ex)
        {
            return Validation.fail(ex);
        }
    }

    private static Validation lambda$f$76(Try6 try6, Object a, Object b, Object c, Object d, Object e, Object f)
    {
        try
        {
            return Validation.success(try6.f(a, b, c, d, e, f));
        }
        catch(Exception ex)
        {
            return Validation.fail(ex);
        }
    }

    private static Validation lambda$f$75(Try5 try5, Object a, Object b, Object c, Object d, Object e)
    {
        try
        {
            return Validation.success(try5.f(a, b, c, d, e));
        }
        catch(Exception ex)
        {
            return Validation.fail(ex);
        }
    }

    private static Validation lambda$f$74(Try4 try4, Object a, Object b, Object c, Object d)
    {
        try
        {
            return Validation.success(try4.f(a, b, c, d));
        }
        catch(Exception ex)
        {
            return Validation.fail(ex);
        }
    }

    private static Validation lambda$f$73(Try3 try3, Object a, Object b, Object c)
    {
        try
        {
            return Validation.success(try3.f(a, b, c));
        }
        catch(Exception e)
        {
            return Validation.fail(e);
        }
    }

    private static Validation lambda$f$72(Try2 try2, Object a, Object b)
    {
        try
        {
            return Validation.success(try2.f(a, b));
        }
        catch(Exception e)
        {
            return Validation.fail(e);
        }
    }

    private static Validation lambda$f$71(Try1 try1, Object a)
    {
        try
        {
            return Validation.success(try1.f(a));
        }
        catch(Exception e)
        {
            return Validation.fail(e);
        }
    }

    private static Validation lambda$f$70(Try0 try0, Unit u)
    {
        try
        {
            return Validation.success(try0.f());
        }
        catch(Exception e)
        {
            return Validation.fail(e);
        }
    }









}
