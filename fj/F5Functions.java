// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   F5Functions.java

package fj;

import java.lang.invoke.MethodHandles;

// Referenced classes of package fj:
//            F5, F4

public class F5Functions
{

    public F5Functions()
    {
    }

    public static F4 f(F5 f, Object a)
    {
        class .Lambda._cls1
            implements F4
        {

            private static F4 get$Lambda(F5 f5, Object obj)
            {
                return new .Lambda._cls1(f5, obj);
            }

            public Object f(Object obj, Object obj1, Object obj2, Object obj3)
            {
                return F5Functions.lambda$f$64(arg$1, arg$2, obj, obj1, obj2, obj3);
            }

            public static F4 lambdaFactory$(F5 f5, Object obj)
            {
                return new .Lambda._cls1(f5, obj);
            }

            private final F5 arg$1;
            private final Object arg$2;

            private .Lambda._cls1(F5 f5, Object obj)
            {
                arg$1 = f5;
                arg$2 = obj;
            }
        }

        return .Lambda._cls1.lambdaFactory.(f, a);
    }

    private static Object lambda$f$64(F5 f5, Object obj, Object b, Object c, Object d, Object e)
    {
        return f5.f(obj, b, c, d, e);
    }

}
