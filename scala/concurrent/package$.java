// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   package.scala

package scala.concurrent;

import scala.Function0;
import scala.concurrent.impl.Future;
import scala.concurrent.impl.Future$;
import scala.concurrent.impl.Promise;

// Referenced classes of package scala.concurrent:
//            Future$, ExecutionContext, Promise$, BlockContext$, 
//            AwaitPermission$, BlockContext, Future, Promise

public final class package$
{

    public scala.concurrent.Future future(Function0 body, ExecutionContext execctx)
    {
        scala.concurrent.Future$ future$ = Future$.MODULE$;
        Future$ future$1 = Future$.MODULE$;
        scala.concurrent.impl.Future.PromiseCompletingRunnable runnable1 = new scala.concurrent.impl.Future.PromiseCompletingRunnable(body);
        execctx.execute(runnable1);
        return runnable1.promise().future();
    }

    public scala.concurrent.Promise promise()
    {
        return Promise$.MODULE$.apply();
    }

    public Object blocking(Function0 body)
        throws Exception
    {
        return BlockContext$.MODULE$.current().blockOn(body, AwaitPermission$.MODULE$);
    }

    private package$()
    {
    }

    public static final package$ MODULE$ = this;

    static 
    {
        new package$();
    }
}
