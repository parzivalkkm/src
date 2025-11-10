// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ForwardingExecutorService.java

package com.google.common.util.concurrent;

import com.google.common.collect.ForwardingObject;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.*;

public abstract class ForwardingExecutorService extends ForwardingObject
    implements ExecutorService
{

    protected ForwardingExecutorService()
    {
    }

    protected abstract ExecutorService _mthdelegate();

    public boolean awaitTermination(long timeout, TimeUnit unit)
        throws InterruptedException
    {
        return _mthdelegate().awaitTermination(timeout, unit);
    }

    public List invokeAll(Collection tasks)
        throws InterruptedException
    {
        return _mthdelegate().invokeAll(tasks);
    }

    public List invokeAll(Collection tasks, long timeout, TimeUnit unit)
        throws InterruptedException
    {
        return _mthdelegate().invokeAll(tasks, timeout, unit);
    }

    public Object invokeAny(Collection tasks)
        throws InterruptedException, ExecutionException
    {
        return _mthdelegate().invokeAny(tasks);
    }

    public Object invokeAny(Collection tasks, long timeout, TimeUnit unit)
        throws InterruptedException, ExecutionException, TimeoutException
    {
        return _mthdelegate().invokeAny(tasks, timeout, unit);
    }

    public boolean isShutdown()
    {
        return _mthdelegate().isShutdown();
    }

    public boolean isTerminated()
    {
        return _mthdelegate().isTerminated();
    }

    public void shutdown()
    {
        _mthdelegate().shutdown();
    }

    public List shutdownNow()
    {
        return _mthdelegate().shutdownNow();
    }

    public void execute(Runnable command)
    {
        _mthdelegate().execute(command);
    }

    public Future submit(Callable task)
    {
        return _mthdelegate().submit(task);
    }

    public Future submit(Runnable task)
    {
        return _mthdelegate().submit(task);
    }

    public Future submit(Runnable task, Object result)
    {
        return _mthdelegate().submit(task, result);
    }

    protected volatile Object _mthdelegate()
    {
        return _mthdelegate();
    }
}
