// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ForwardingFluentFuture.java

package com.google.common.util.concurrent;

import com.google.common.base.Preconditions;
import java.util.concurrent.*;

// Referenced classes of package com.google.common.util.concurrent:
//            FluentFuture, ListenableFuture

final class ForwardingFluentFuture extends FluentFuture
{

    ForwardingFluentFuture(ListenableFuture delegate)
    {
        _flddelegate = (ListenableFuture)Preconditions.checkNotNull(delegate);
    }

    public void addListener(Runnable listener, Executor executor)
    {
        _flddelegate.addListener(listener, executor);
    }

    public boolean cancel(boolean mayInterruptIfRunning)
    {
        return _flddelegate.cancel(mayInterruptIfRunning);
    }

    public boolean isCancelled()
    {
        return _flddelegate.isCancelled();
    }

    public boolean isDone()
    {
        return _flddelegate.isDone();
    }

    public Object get()
        throws InterruptedException, ExecutionException
    {
        return _flddelegate.get();
    }

    public Object get(long timeout, TimeUnit unit)
        throws InterruptedException, ExecutionException, TimeoutException
    {
        return _flddelegate.get(timeout, unit);
    }

    private final ListenableFuture _flddelegate;
}
