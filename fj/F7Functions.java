// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   F7Functions.java

package fj;

import java.lang.invoke.MethodHandles;

// Referenced classes of package fj:
//            F7, F6

public class F7Functions
{

    public F7Functions()
    {
    }

    public static F6 f(F7 func, Object a)
    {
        class .Lambda._cls1
            implements F6
        {

            private static F6 get$Lambda(F7 f7, Object obj)
            {
                return new .Lambda._cls1(f7, obj);
            }

            public Object f(Object obj, Object obj1, Object obj2, Object obj3, Object obj4, Object obj5)
            {
                return F7Functions.lambda$f$66(arg$1, arg$2, obj, obj1, obj2, obj3, obj4, obj5);
            }

            public static F6 lambdaFactory$(F7 f7, Object obj)
            {
                return new .Lambda._cls1(f7, obj);
            }

            private final F7 arg$1;
            private final Object arg$2;

            private .Lambda._cls1(F7 f7, Object obj)
            {
                arg$1 = f7;
                arg$2 = obj;
            }
        }

        return .Lambda._cls1.lambdaFactory.(func, a);
    }

    private static Object lambda$f$66(F7 f7, Object obj, Object b, Object c, Object d, Object e, Object f, Object g)
    {
        return f7.f(obj, b, c, d, e, f, g);
    }

}
