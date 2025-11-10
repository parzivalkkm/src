// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ForwardingListeningExecutorService.java

package com.google.common.util.concurrent;

import java.util.concurrent.*;

// Referenced classes of package com.google.common.util.concurrent:
//            ForwardingExecutorService, ListeningExecutorService, ListenableFuture

public abstract class ForwardingListeningExecutorService extends ForwardingExecutorService
    implements ListeningExecutorService
{

    protected ForwardingListeningExecutorService()
    {
    }

    protected abstract ListeningExecutorService _mthdelegate();

    public ListenableFuture submit(Callable task)
    {
        return _mthdelegate().submit(task);
    }

    public ListenableFuture submit(Runnable task)
    {
        return _mthdelegate().submit(task);
    }

    public ListenableFuture submit(Runnable task, Object result)
    {
        return _mthdelegate().submit(task, result);
    }

    public volatile Future submit(Runnable runnable, Object obj)
    {
        return submit(runnable, obj);
    }

    public volatile Future submit(Runnable runnable)
    {
        return submit(runnable);
    }

    public volatile Future submit(Callable callable)
    {
        return submit(callable);
    }

    protected volatile ExecutorService _mthdelegate()
    {
        return _mthdelegate();
    }

    protected volatile Object _mthdelegate()
    {
        return _mthdelegate();
    }
}
