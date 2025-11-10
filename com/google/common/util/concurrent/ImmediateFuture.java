// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmediateFuture.java

package com.google.common.util.concurrent;

import com.google.common.base.Preconditions;
import java.util.concurrent.*;
import java.util.logging.Level;
import java.util.logging.Logger;

// Referenced classes of package com.google.common.util.concurrent:
//            ListenableFuture, CheckedFuture, AbstractFuture

abstract class ImmediateFuture
    implements ListenableFuture
{
    static class ImmediateFailedCheckedFuture extends ImmediateFuture
        implements CheckedFuture
    {

        public Object get()
            throws ExecutionException
        {
            throw new ExecutionException(thrown);
        }

        public Object checkedGet()
            throws Exception
        {
            throw thrown;
        }

        public Object checkedGet(long timeout, TimeUnit unit)
            throws Exception
        {
            Preconditions.checkNotNull(unit);
            throw thrown;
        }

        public String toString()
        {
            return (new StringBuilder()).append(super.toString()).append("[status=FAILURE, cause=[").append(thrown).append("]]").toString();
        }

        private final Exception thrown;

        ImmediateFailedCheckedFuture(Exception thrown)
        {
            this.thrown = thrown;
        }
    }

    static final class ImmediateCancelledFuture extends AbstractFuture.TrustedFuture
    {

        ImmediateCancelledFuture()
        {
            cancel(false);
        }
    }

    static final class ImmediateFailedFuture extends AbstractFuture.TrustedFuture
    {

        ImmediateFailedFuture(Throwable thrown)
        {
            setException(thrown);
        }
    }

    static class ImmediateSuccessfulCheckedFuture extends ImmediateFuture
        implements CheckedFuture
    {

        public Object get()
        {
            return value;
        }

        public Object checkedGet()
        {
            return value;
        }

        public Object checkedGet(long timeout, TimeUnit unit)
        {
            Preconditions.checkNotNull(unit);
            return value;
        }

        public String toString()
        {
            return (new StringBuilder()).append(super.toString()).append("[status=SUCCESS, result=[").append(value).append("]]").toString();
        }

        private final Object value;

        ImmediateSuccessfulCheckedFuture(Object value)
        {
            this.value = value;
        }
    }

    static class ImmediateSuccessfulFuture extends ImmediateFuture
    {

        public Object get()
        {
            return value;
        }

        public String toString()
        {
            return (new StringBuilder()).append(super.toString()).append("[status=SUCCESS, result=[").append(value).append("]]").toString();
        }

        static final ImmediateSuccessfulFuture NULL = new ImmediateSuccessfulFuture(null);
        private final Object value;


        ImmediateSuccessfulFuture(Object value)
        {
            this.value = value;
        }
    }


    ImmediateFuture()
    {
    }

    public void addListener(Runnable listener, Executor executor)
    {
        Preconditions.checkNotNull(listener, "Runnable was null.");
        Preconditions.checkNotNull(executor, "Executor was null.");
        try
        {
            executor.execute(listener);
        }
        catch(RuntimeException e)
        {
            log.log(Level.SEVERE, (new StringBuilder()).append("RuntimeException while executing runnable ").append(listener).append(" with executor ").append(executor).toString(), e);
        }
    }

    public boolean cancel(boolean mayInterruptIfRunning)
    {
        return false;
    }

    public abstract Object get()
        throws ExecutionException;

    public Object get(long timeout, TimeUnit unit)
        throws ExecutionException
    {
        Preconditions.checkNotNull(unit);
        return get();
    }

    public boolean isCancelled()
    {
        return false;
    }

    public boolean isDone()
    {
        return true;
    }

    private static final Logger log = Logger.getLogger(com/google/common/util/concurrent/ImmediateFuture.getName());

}
