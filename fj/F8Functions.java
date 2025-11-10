// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   F8Functions.java

package fj;

import java.lang.invoke.MethodHandles;

// Referenced classes of package fj:
//            F8, F7

public class F8Functions
{

    public F8Functions()
    {
    }

    public static F7 f(F8 func, Object a)
    {
        class .Lambda._cls1
            implements F7
        {

            private static F7 get$Lambda(F8 f8, Object obj)
            {
                return new .Lambda._cls1(f8, obj);
            }

            public Object f(Object obj, Object obj1, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6)
            {
                return F8Functions.lambda$f$67(arg$1, arg$2, obj, obj1, obj2, obj3, obj4, obj5, obj6);
            }

            public static F7 lambdaFactory$(F8 f8, Object obj)
            {
                return new .Lambda._cls1(f8, obj);
            }

            private final F8 arg$1;
            private final Object arg$2;

            private .Lambda._cls1(F8 f8, Object obj)
            {
                arg$1 = f8;
                arg$2 = obj;
            }
        }

        return .Lambda._cls1.lambdaFactory.(func, a);
    }

    private static Object lambda$f$67(F8 f8, Object obj, Object b, Object c, Object d, Object e, Object f, Object g, 
            Object h)
    {
        return f8.f(obj, b, c, d, e, f, g, h);
    }

}
