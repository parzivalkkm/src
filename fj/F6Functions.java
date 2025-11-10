// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   F6Functions.java

package fj;

import java.lang.invoke.MethodHandles;

// Referenced classes of package fj:
//            F6, F5

public class F6Functions
{

    public F6Functions()
    {
    }

    public static F5 f(F6 func, Object a)
    {
        class .Lambda._cls1
            implements F5
        {

            private static F5 get$Lambda(F6 f6, Object obj)
            {
                return new .Lambda._cls1(f6, obj);
            }

            public Object f(Object obj, Object obj1, Object obj2, Object obj3, Object obj4)
            {
                return F6Functions.lambda$f$65(arg$1, arg$2, obj, obj1, obj2, obj3, obj4);
            }

            public static F5 lambdaFactory$(F6 f6, Object obj)
            {
                return new .Lambda._cls1(f6, obj);
            }

            private final F6 arg$1;
            private final Object arg$2;

            private .Lambda._cls1(F6 f6, Object obj)
            {
                arg$1 = f6;
                arg$2 = obj;
            }
        }

        return .Lambda._cls1.lambdaFactory.(func, a);
    }

    private static Object lambda$f$65(F6 f6, Object obj, Object b, Object c, Object d, Object e, Object f)
    {
        return f6.f(obj, b, c, d, e, f);
    }

}
