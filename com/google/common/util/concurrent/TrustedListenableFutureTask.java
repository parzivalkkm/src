// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TrustedListenableFutureTask.java

package com.google.common.util.concurrent;

import com.google.common.base.Preconditions;
import java.util.concurrent.*;

// Referenced classes of package com.google.common.util.concurrent:
//            InterruptibleTask, FluentFuture, AsyncCallable, ListenableFuture

class TrustedListenableFutureTask extends FluentFuture.TrustedFuture
    implements RunnableFuture
{
    private final class TrustedFutureInterruptibleAsyncTask extends InterruptibleTask
    {

        final boolean isDone()
        {
            return TrustedListenableFutureTask.this.isDone();
        }

        ListenableFuture runInterruptibly()
            throws Exception
        {
            return (ListenableFuture)Preconditions.checkNotNull(callable.call(), "AsyncCallable.call returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", callable);
        }

        void afterRanInterruptibly(ListenableFuture result, Throwable error)
        {
            if(error == null)
                setFuture(result);
            else
                setException(error);
        }

        String toPendingString()
        {
            return callable.toString();
        }

        volatile void afterRanInterruptibly(Object obj, Throwable throwable)
        {
            afterRanInterruptibly((ListenableFuture)obj, throwable);
        }

        volatile Object runInterruptibly()
            throws Exception
        {
            return runInterruptibly();
        }

        private final AsyncCallable callable;
        final TrustedListenableFutureTask this$0;

        TrustedFutureInterruptibleAsyncTask(AsyncCallable callable)
        {
            this$0 = TrustedListenableFutureTask.this;
            super();
            this.callable = (AsyncCallable)Preconditions.checkNotNull(callable);
        }
    }

    private final class TrustedFutureInterruptibleTask extends InterruptibleTask
    {

        final boolean isDone()
        {
            return TrustedListenableFutureTask.this.isDone();
        }

        Object runInterruptibly()
            throws Exception
        {
            return callable.call();
        }

        void afterRanInterruptibly(Object result, Throwable error)
        {
            if(error == null)
                set(result);
            else
                setException(error);
        }

        String toPendingString()
        {
            return callable.toString();
        }

        private final Callable callable;
        final TrustedListenableFutureTask this$0;

        TrustedFutureInterruptibleTask(Callable callable)
        {
            this$0 = TrustedListenableFutureTask.this;
            super();
            this.callable = (Callable)Preconditions.checkNotNull(callable);
        }
    }


    static TrustedListenableFutureTask create(AsyncCallable callable)
    {
        return new TrustedListenableFutureTask(callable);
    }

    static TrustedListenableFutureTask create(Callable callable)
    {
        return new TrustedListenableFutureTask(callable);
    }

    static TrustedListenableFutureTask create(Runnable runnable, Object result)
    {
        return new TrustedListenableFutureTask(Executors.callable(runnable, result));
    }

    TrustedListenableFutureTask(Callable callable)
    {
        task = new TrustedFutureInterruptibleTask(callable);
    }

    TrustedListenableFutureTask(AsyncCallable callable)
    {
        task = new TrustedFutureInterruptibleAsyncTask(callable);
    }

    public void run()
    {
        InterruptibleTask localTask = task;
        if(localTask != null)
            localTask.run();
        task = null;
    }

    protected void afterDone()
    {
        super.afterDone();
        if(wasInterrupted())
        {
            InterruptibleTask localTask = task;
            if(localTask != null)
                localTask.interruptTask();
        }
        task = null;
    }

    protected String pendingToString()
    {
        InterruptibleTask localTask = task;
        if(localTask != null)
            return (new StringBuilder()).append("task=[").append(localTask).append("]").toString();
        else
            return super.pendingToString();
    }

    private volatile InterruptibleTask task;
}
