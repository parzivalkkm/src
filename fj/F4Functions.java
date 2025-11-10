// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   F4Functions.java

package fj;

import java.lang.invoke.MethodHandles;

// Referenced classes of package fj:
//            F4, F3

public class F4Functions
{

    public F4Functions()
    {
    }

    public static F3 f(F4 f, Object a)
    {
        class .Lambda._cls1
            implements F3
        {

            private static F3 get$Lambda(F4 f4, Object obj)
            {
                return new .Lambda._cls1(f4, obj);
            }

            public Object f(Object obj, Object obj1, Object obj2)
            {
                return F4Functions.lambda$f$63(arg$1, arg$2, obj, obj1, obj2);
            }

            public static F3 lambdaFactory$(F4 f4, Object obj)
            {
                return new .Lambda._cls1(f4, obj);
            }

            private final F4 arg$1;
            private final Object arg$2;

            private .Lambda._cls1(F4 f4, Object obj)
            {
                arg$1 = f4;
                arg$2 = obj;
            }
        }

        return .Lambda._cls1.lambdaFactory.(f, a);
    }

    private static Object lambda$f$63(F4 f4, Object obj, Object b, Object c, Object d)
    {
        return f4.f(obj, b, c, d);
    }

}
