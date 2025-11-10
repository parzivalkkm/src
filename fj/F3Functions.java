// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   F3Functions.java

package fj;

import java.lang.invoke.MethodHandles;

// Referenced classes of package fj:
//            F3, F2

public class F3Functions
{

    public F3Functions()
    {
    }

    public static F2 f(F3 f, Object a)
    {
        class .Lambda._cls1
            implements F2
        {

            private static F2 get$Lambda(F3 f3, Object obj)
            {
                return new .Lambda._cls1(f3, obj);
            }

            public Object f(Object obj, Object obj1)
            {
                return F3Functions.lambda$f$62(arg$1, arg$2, obj, obj1);
            }

            public static F2 lambdaFactory$(F3 f3, Object obj)
            {
                return new .Lambda._cls1(f3, obj);
            }

            private final F3 arg$1;
            private final Object arg$2;

            private .Lambda._cls1(F3 f3, Object obj)
            {
                arg$1 = f3;
                arg$2 = obj;
            }
        }

        return .Lambda._cls1.lambdaFactory.(f, a);
    }

    private static Object lambda$f$62(F3 f3, Object obj, Object b, Object c)
    {
        return f3.f(obj, b, c);
    }

}
