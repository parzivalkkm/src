// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractListeningExecutorService.java

package com.google.common.util.concurrent;

import java.util.concurrent.*;

// Referenced classes of package com.google.common.util.concurrent:
//            ListenableFuture, ListeningExecutorService, TrustedListenableFutureTask

public abstract class AbstractListeningExecutorService extends AbstractExecutorService
    implements ListeningExecutorService
{

    public AbstractListeningExecutorService()
    {
    }

    protected final RunnableFuture newTaskFor(Runnable runnable, Object value)
    {
        return TrustedListenableFutureTask.create(runnable, value);
    }

    protected final RunnableFuture newTaskFor(Callable callable)
    {
        return TrustedListenableFutureTask.create(callable);
    }

    public ListenableFuture submit(Runnable task)
    {
        return (ListenableFuture)super.submit(task);
    }

    public ListenableFuture submit(Runnable task, Object result)
    {
        return (ListenableFuture)super.submit(task, result);
    }

    public ListenableFuture submit(Callable task)
    {
        return (ListenableFuture)super.submit(task);
    }

    public volatile Future submit(Callable callable)
    {
        return submit(callable);
    }

    public volatile Future submit(Runnable runnable, Object obj)
    {
        return submit(runnable, obj);
    }

    public volatile Future submit(Runnable runnable)
    {
        return submit(runnable);
    }
}
