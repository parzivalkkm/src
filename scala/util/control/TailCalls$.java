// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TailCalls.scala

package scala.util.control;

import scala.Function0;

// Referenced classes of package scala.util.control:
//            TailCalls

public final class TailCalls$
{

    public TailCalls.TailRec tailcall(Function0 rest)
    {
        return new TailCalls.Call(rest);
    }

    public TailCalls.TailRec done(Object result)
    {
        return new TailCalls.Done(result);
    }

    private TailCalls$()
    {
    }

    public static final TailCalls$ MODULE$ = this;

    static 
    {
        new TailCalls$();
    }
}
