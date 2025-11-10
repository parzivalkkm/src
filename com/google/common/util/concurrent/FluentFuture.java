// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FluentFuture.java

package com.google.common.util.concurrent;

import com.google.common.base.Function;
import java.util.concurrent.*;

// Referenced classes of package com.google.common.util.concurrent:
//            GwtFluentFutureCatchingSpecialization, ForwardingFluentFuture, Futures, Partially, 
//            ListenableFuture, AsyncFunction, FutureCallback, AbstractFuture

public abstract class FluentFuture extends GwtFluentFutureCatchingSpecialization
{
    static abstract class TrustedFuture extends FluentFuture
        implements AbstractFuture.Trusted
    {

        public final Object get()
            throws InterruptedException, ExecutionException
        {
            return get();
        }

        public final Object get(long timeout, TimeUnit unit)
            throws InterruptedException, ExecutionException, TimeoutException
        {
            return get(timeout, unit);
        }

        public final boolean isDone()
        {
            return isDone();
        }

        public final boolean isCancelled()
        {
            return isCancelled();
        }

        public final void addListener(Runnable listener, Executor executor)
        {
            addListener(listener, executor);
        }

        public final boolean cancel(boolean mayInterruptIfRunning)
        {
            return cancel(mayInterruptIfRunning);
        }

        TrustedFuture()
        {
        }
    }


    FluentFuture()
    {
    }

    public static FluentFuture from(ListenableFuture future)
    {
        return ((FluentFuture) ((future instanceof FluentFuture) ? (FluentFuture)future : new ForwardingFluentFuture(future)));
    }

    public final FluentFuture catching(Class exceptionType, Function fallback, Executor executor)
    {
        return (FluentFuture)Futures.catching(this, exceptionType, fallback, executor);
    }

    public final FluentFuture catchingAsync(Class exceptionType, AsyncFunction fallback, Executor executor)
    {
        return (FluentFuture)Futures.catchingAsync(this, exceptionType, fallback, executor);
    }

    public final FluentFuture withTimeout(long timeout, TimeUnit unit, ScheduledExecutorService scheduledExecutor)
    {
        return (FluentFuture)Futures.withTimeout(this, timeout, unit, scheduledExecutor);
    }

    public final FluentFuture transformAsync(AsyncFunction function, Executor executor)
    {
        return (FluentFuture)Futures.transformAsync(this, function, executor);
    }

    public final FluentFuture transform(Function function, Executor executor)
    {
        return (FluentFuture)Futures.transform(this, function, executor);
    }

    public final void addCallback(FutureCallback callback, Executor executor)
    {
        Futures.addCallback(this, callback, executor);
    }
}
