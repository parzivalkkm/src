// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Reader.java

package fj.data;

import fj.F;
import fj.F1Functions;
import java.lang.invoke.MethodHandles;

public class Reader
{

    public Reader(F f)
    {
        function = f;
    }

    public F getFunction()
    {
        return function;
    }

    public static Reader unit(F f)
    {
        return new Reader(f);
    }

    public static Reader constant(Object b)
    {
        class .Lambda._cls1
            implements F
        {

            private static F get$Lambda(Object obj)
            {
                return new .Lambda._cls1(obj);
            }

            public Object f(Object obj)
            {
                return Reader.lambda$constant$154(arg$1, obj);
            }

            public static F lambdaFactory$(Object obj)
            {
                return new .Lambda._cls1(obj);
            }

            private final Object arg$1;

            private .Lambda._cls1(Object obj)
            {
                arg$1 = obj;
            }
        }

        return unit(.Lambda._cls1.lambdaFactory.(b));
    }

    public Object f(Object a)
    {
        return function.f(a);
    }

    public Reader map(F f)
    {
        return unit(F1Functions.andThen(function, f));
    }

    public Reader andThen(F f)
    {
        return map(f);
    }

    public Reader flatMap(F f)
    {
        class .Lambda._cls2
            implements F
        {

            private static F get$Lambda(Reader reader, F f1)
            {
                return reader. new .Lambda._cls2(f1);
            }

            public Object f(Object obj)
            {
                return arg$1.lambda$flatMap$155(arg$2, obj);
            }

            public static F lambdaFactory$(Reader reader, F f1)
            {
                return reader. new .Lambda._cls2(f1);
            }

            private final Reader arg$1;
            private final F arg$2;

            private .Lambda._cls2(F f1)
            {
                arg$1 = Reader.this;
                arg$2 = f1;
            }
        }

        return unit(.Lambda._cls2.lambdaFactory.(this, f));
    }

    public Reader bind(F f)
    {
        return flatMap(f);
    }

    private Object lambda$flatMap$155(F f1, Object a)
    {
        return ((Reader)f1.f(function.f(a))).f(a);
    }

    private static Object lambda$constant$154(Object obj, Object a)
    {
        return obj;
    }

    private F function;


}
