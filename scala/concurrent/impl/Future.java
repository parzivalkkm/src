// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Future.scala

package scala.concurrent.impl;

import scala.Function0;
import scala.Option;
import scala.concurrent.ExecutionContext;
import scala.concurrent.Promise;
import scala.util.Failure;
import scala.util.Success;
import scala.util.Try;
import scala.util.control.NonFatal$;

// Referenced classes of package scala.concurrent.impl:
//            Future$, Promise

public final class Future
{
    public static class PromiseCompletingRunnable
        implements Runnable
    {

        public Promise.DefaultPromise promise()
        {
            return promise;
        }

        public void run()
        {
            promise().complete(liftedTree1$1());
        }

        private final Try liftedTree1$1()
        {
            new Success(body.apply());
              goto _L1
            Exception exception;
            exception;
            Option option;
            option = NonFatal$.MODULE$.unapply(exception);
            if(option.isEmpty())
                throw exception;
            new Failure((Throwable)option.get());
_L1:
            return;
        }

        private final Function0 body;
        private final Promise.DefaultPromise promise = new Promise.DefaultPromise();

        public PromiseCompletingRunnable(Function0 body)
        {
            this.body = body;
            super();
        }
    }


    public static scala.concurrent.Future apply(Function0 function0, ExecutionContext executioncontext)
    {
        return Future$.MODULE$.apply(function0, executioncontext);
    }
}
