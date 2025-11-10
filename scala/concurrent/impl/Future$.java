// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Future.scala

package scala.concurrent.impl;

import scala.Function0;
import scala.concurrent.ExecutionContext;
import scala.concurrent.Future;

// Referenced classes of package scala.concurrent.impl:
//            Promise, Future

public final class Future$
{

    public Future apply(Function0 body, ExecutionContext executor)
    {
        Future.PromiseCompletingRunnable runnable = new Future.PromiseCompletingRunnable(body);
        executor.execute(runnable);
        return runnable.promise().future();
    }

    private Future$()
    {
    }

    public static final Future$ MODULE$ = this;

    static 
    {
        new Future$();
    }
}
