// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   WrappingExecutorService.java

package com.google.common.util.concurrent;

import com.google.common.base.Preconditions;
import com.google.common.base.Throwables;
import com.google.common.collect.ImmutableList;
import java.util.*;
import java.util.concurrent.*;

abstract class WrappingExecutorService
    implements ExecutorService
{

    protected WrappingExecutorService(ExecutorService delegate)
    {
        _flddelegate = (ExecutorService)Preconditions.checkNotNull(delegate);
    }

    protected abstract Callable wrapTask(Callable callable);

    protected Runnable wrapTask(Runnable command)
    {
        final Callable wrapped = wrapTask(Executors.callable(command, null));
        return new Runnable() {

            public void run()
            {
                try
                {
                    wrapped.call();
                }
                catch(Exception e)
                {
                    Throwables.throwIfUnchecked(e);
                    throw new RuntimeException(e);
                }
            }

            final Callable val$wrapped;
            final WrappingExecutorService this$0;

            
            {
                this.this$0 = WrappingExecutorService.this;
                wrapped = callable;
                super();
            }
        }
;
    }

    private ImmutableList wrapTasks(Collection tasks)
    {
        com.google.common.collect.ImmutableList.Builder builder = ImmutableList.builder();
        Callable task;
        for(Iterator iterator = tasks.iterator(); iterator.hasNext(); builder.add(wrapTask(task)))
            task = (Callable)iterator.next();

        return builder.build();
    }

    public final void execute(Runnable command)
    {
        _flddelegate.execute(wrapTask(command));
    }

    public final Future submit(Callable task)
    {
        return _flddelegate.submit(wrapTask((Callable)Preconditions.checkNotNull(task)));
    }

    public final Future submit(Runnable task)
    {
        return _flddelegate.submit(wrapTask(task));
    }

    public final Future submit(Runnable task, Object result)
    {
        return _flddelegate.submit(wrapTask(task), result);
    }

    public final List invokeAll(Collection tasks)
        throws InterruptedException
    {
        return _flddelegate.invokeAll(wrapTasks(tasks));
    }

    public final List invokeAll(Collection tasks, long timeout, TimeUnit unit)
        throws InterruptedException
    {
        return _flddelegate.invokeAll(wrapTasks(tasks), timeout, unit);
    }

    public final Object invokeAny(Collection tasks)
        throws InterruptedException, ExecutionException
    {
        return _flddelegate.invokeAny(wrapTasks(tasks));
    }

    public final Object invokeAny(Collection tasks, long timeout, TimeUnit unit)
        throws InterruptedException, ExecutionException, TimeoutException
    {
        return _flddelegate.invokeAny(wrapTasks(tasks), timeout, unit);
    }

    public final void shutdown()
    {
        _flddelegate.shutdown();
    }

    public final List shutdownNow()
    {
        return _flddelegate.shutdownNow();
    }

    public final boolean isShutdown()
    {
        return _flddelegate.isShutdown();
    }

    public final boolean isTerminated()
    {
        return _flddelegate.isTerminated();
    }

    public final boolean awaitTermination(long timeout, TimeUnit unit)
        throws InterruptedException
    {
        return _flddelegate.awaitTermination(timeout, unit);
    }

    private final ExecutorService _flddelegate;
}
