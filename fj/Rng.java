// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Rng.java

package fj;

import java.lang.invoke.MethodHandles;

// Referenced classes of package fj:
//            P2

public abstract class Rng
{

    public Rng()
    {
    }

    public abstract P2 nextInt();

    public abstract P2 nextLong();

    public P2 range(int low, int high)
    {
        class .Lambda._cls1
            implements F
        {

            private static F get$Lambda(int i, int j)
            {
                return new .Lambda._cls1(i, j);
            }

            public Object f(Object obj)
            {
                return Rng.lambda$range$68(arg$1, arg$2, (Integer)obj);
            }

            public static F lambdaFactory$(int i, int j)
            {
                return new .Lambda._cls1(i, j);
            }

            private final int arg$1;
            private final int arg$2;

            private .Lambda._cls1(int i, int j)
            {
                arg$1 = i;
                arg$2 = j;
            }
        }

        return nextNatural().map2(.Lambda._cls1.lambdaFactory.(high, low));
    }

    public P2 nextNatural()
    {
        class .Lambda._cls2
            implements F
        {

            public Object f(Object obj)
            {
                return Rng.lambda$nextNatural$69((Integer)obj);
            }

            public static F lambdaFactory$()
            {
                return instance;
            }

            private static final .Lambda._cls2 instance = new .Lambda._cls2();


            private .Lambda._cls2()
            {
            }
        }

        return nextInt().map2(.Lambda._cls2.lambdaFactory.());
    }

    private static Integer lambda$nextNatural$69(Integer x)
    {
        return Integer.valueOf(x.intValue() >= 0 ? x.intValue() : -(x.intValue() + 1));
    }

    private static Integer lambda$range$68(int i, int j, Integer x)
    {
        return Integer.valueOf(x.intValue() % ((i - j) + 1) + j);
    }


}
