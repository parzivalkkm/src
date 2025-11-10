// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TrieMap.scala

package scala.collection.concurrent;

import scala.util.control.ControlThrowable;

public final class RestartException$ extends Throwable
    implements ControlThrowable
{

    public Throwable scala$util$control$NoStackTrace$$super$fillInStackTrace()
    {
        return super.fillInStackTrace();
    }

    public Throwable fillInStackTrace()
    {
        return scala.util.control.NoStackTrace.class.fillInStackTrace(this);
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    private RestartException$()
    {
        scala.util.control.NoStackTrace.class.$init$(this);
    }

    public static final RestartException$ MODULE$ = this;

    static 
    {
        new RestartException$();
    }
}
