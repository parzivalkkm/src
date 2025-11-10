// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractCatchingFuture.java

package com.google.common.util.concurrent;

import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

// Referenced classes of package com.google.common.util.concurrent:
//            ListenableFuture, MoreExecutors, Futures, Platform, 
//            FluentFuture, AsyncFunction

abstract class AbstractCatchingFuture extends FluentFuture.TrustedFuture
    implements Runnable
{
    private static final class CatchingFuture extends AbstractCatchingFuture
    {

        Object doFallback(Function fallback, Throwable cause)
            throws Exception
        {
            return fallback.apply(cause);
        }

        void setResult(Object result)
        {
            set(result);
        }

        volatile Object doFallback(Object obj, Throwable throwable)
            throws Exception
        {
            return doFallback((Function)obj, throwable);
        }

        CatchingFuture(ListenableFuture input, Class exceptionType, Function fallback)
        {
            super(input, exceptionType, fallback);
        }
    }

    private static final class AsyncCatchingFuture extends AbstractCatchingFuture
    {

        ListenableFuture doFallback(AsyncFunction fallback, Throwable cause)
            throws Exception
        {
            ListenableFuture replacement = fallback.apply(cause);
            Preconditions.checkNotNull(replacement, "AsyncFunction.apply returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", fallback);
            return replacement;
        }

        void setResult(ListenableFuture result)
        {
            setFuture(result);
        }

        volatile void setResult(Object obj)
        {
            setResult((ListenableFuture)obj);
        }

        volatile Object doFallback(Object obj, Throwable throwable)
            throws Exception
        {
            return doFallback((AsyncFunction)obj, throwable);
        }

        AsyncCatchingFuture(ListenableFuture input, Class exceptionType, AsyncFunction fallback)
        {
            super(input, exceptionType, fallback);
        }
    }


    static ListenableFuture create(ListenableFuture input, Class exceptionType, Function fallback, Executor executor)
    {
        CatchingFuture future = new CatchingFuture(input, exceptionType, fallback);
        input.addListener(future, MoreExecutors.rejectionPropagatingExecutor(executor, future));
        return future;
    }

    static ListenableFuture create(ListenableFuture input, Class exceptionType, AsyncFunction fallback, Executor executor)
    {
        AsyncCatchingFuture future = new AsyncCatchingFuture(input, exceptionType, fallback);
        input.addListener(future, MoreExecutors.rejectionPropagatingExecutor(executor, future));
        return future;
    }

    AbstractCatchingFuture(ListenableFuture inputFuture, Class exceptionType, Object fallback)
    {
        this.inputFuture = (ListenableFuture)Preconditions.checkNotNull(inputFuture);
        this.exceptionType = (Class)Preconditions.checkNotNull(exceptionType);
        this.fallback = Preconditions.checkNotNull(fallback);
    }

    public final void run()
    {
        Object localFallback;
        Throwable castThrowable;
        ListenableFuture localInputFuture = inputFuture;
        Class localExceptionType = exceptionType;
        localFallback = fallback;
        if((localInputFuture == null) | (localExceptionType == null) | (localFallback == null) | isCancelled())
            return;
        inputFuture = null;
        Object sourceResult = null;
        Throwable throwable = null;
        try
        {
            sourceResult = Futures.getDone(localInputFuture);
        }
        catch(ExecutionException e)
        {
            throwable = (Throwable)Preconditions.checkNotNull(e.getCause());
        }
        catch(Throwable e)
        {
            throwable = e;
        }
        if(throwable == null)
        {
            set(sourceResult);
            return;
        }
        if(!Platform.isInstanceOfThrowableClass(throwable, localExceptionType))
        {
            setFuture(localInputFuture);
            return;
        }
        castThrowable = throwable;
        Object fallbackResult = doFallback(localFallback, castThrowable);
        exceptionType = null;
        fallback = null;
        break MISSING_BLOCK_LABEL_187;
        Throwable t;
        t;
        setException(t);
        exceptionType = null;
        fallback = null;
        return;
        Exception exception;
        exception;
        exceptionType = null;
        fallback = null;
        throw exception;
        setResult(fallbackResult);
        return;
    }

    protected String pendingToString()
    {
        ListenableFuture localInputFuture = inputFuture;
        Class localExceptionType = exceptionType;
        Object localFallback = fallback;
        String superString = super.pendingToString();
        String resultString = "";
        if(localInputFuture != null)
            resultString = (new StringBuilder()).append("inputFuture=[").append(localInputFuture).append("], ").toString();
        if(localExceptionType != null && localFallback != null)
            return (new StringBuilder()).append(resultString).append("exceptionType=[").append(localExceptionType).append("], fallback=[").append(localFallback).append("]").toString();
        if(superString != null)
            return (new StringBuilder()).append(resultString).append(superString).toString();
        else
            return null;
    }

    abstract Object doFallback(Object obj, Throwable throwable)
        throws Exception;

    abstract void setResult(Object obj);

    protected final void afterDone()
    {
        maybePropagateCancellationTo(inputFuture);
        inputFuture = null;
        exceptionType = null;
        fallback = null;
    }

    ListenableFuture inputFuture;
    Class exceptionType;
    Object fallback;
}
