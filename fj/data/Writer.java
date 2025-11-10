// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Writer.java

package fj.data;

import fj.*;
import java.lang.invoke.MethodHandles;

public class Writer
{

    private Writer(Object a, Object w, Monoid m)
    {
        val = a;
        logValue = w;
        monoid = m;
    }

    public P2 run()
    {
        return P.p(logValue, val);
    }

    public Object value()
    {
        return val;
    }

    public Object log()
    {
        return logValue;
    }

    public Monoid monoid()
    {
        return monoid;
    }

    public static Writer unit(Object a, Object w, Monoid m)
    {
        return new Writer(a, w, m);
    }

    public static Writer unit(Object a, Monoid m)
    {
        return new Writer(a, m.zero(), m);
    }

    public Writer tell(Object w)
    {
        return unit(val, monoid.sum(logValue, w), monoid);
    }

    public Writer map(F f)
    {
        return unit(f.f(val), logValue, monoid);
    }

    public Writer flatMap(F f)
    {
        Writer writer = (Writer)f.f(val);
        return unit(writer.val, writer.monoid.sum(logValue, writer.logValue), writer.monoid);
    }

    public static Writer unit(Object b)
    {
        return unit(b, Monoid.stringMonoid);
    }

    public static F stringLogger()
    {
        class .Lambda._cls1
            implements F
        {

            public Object f(Object obj)
            {
                return Writer.lambda$stringLogger$51(obj);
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

        return .Lambda._cls1.lambdaFactory.();
    }

    private static Writer lambda$stringLogger$51(Object a)
    {
        return unit(a, Monoid.stringMonoid);
    }

    private Object val;
    private Object logValue;
    private Monoid monoid;

}
