// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ForwardingFuture.java

package com.google.common.util.concurrent;

import com.google.common.base.Preconditions;
import com.google.common.collect.ForwardingObject;
import java.util.concurrent.*;

public abstract class ForwardingFuture extends ForwardingObject
    implements Future
{
    public static abstract class SimpleForwardingFuture extends ForwardingFuture
    {

        protected final Future _mthdelegate()
        {
            return _flddelegate;
        }

        protected volatile Object _mthdelegate()
        {
            return _mthdelegate();
        }

        private final Future _flddelegate;

        protected SimpleForwardingFuture(Future delegate)
        {
            _flddelegate = (Future)Preconditions.checkNotNull(delegate);
        }
    }


    protected ForwardingFuture()
    {
    }

    protected abstract Future _mthdelegate();

    public boolean cancel(boolean mayInterruptIfRunning)
    {
        return _mthdelegate().cancel(mayInterruptIfRunning);
    }

    public boolean isCancelled()
    {
        return _mthdelegate().isCancelled();
    }

    public boolean isDone()
    {
        return _mthdelegate().isDone();
    }

    public Object get()
        throws InterruptedException, ExecutionException
    {
        return _mthdelegate().get();
    }

    public Object get(long timeout, TimeUnit unit)
        throws InterruptedException, ExecutionException, TimeoutException
    {
        return _mthdelegate().get(timeout, unit);
    }

    protected volatile Object _mthdelegate()
    {
        return _mthdelegate();
    }
}
