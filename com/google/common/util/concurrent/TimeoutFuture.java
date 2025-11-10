// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TimeoutFuture.java

package com.google.common.util.concurrent;

import com.google.common.base.Preconditions;
import java.util.concurrent.*;

// Referenced classes of package com.google.common.util.concurrent:
//            ListenableFuture, MoreExecutors, FluentFuture

final class TimeoutFuture extends FluentFuture.TrustedFuture
{
    private static final class TimeoutFutureException extends TimeoutException
    {

        public synchronized Throwable fillInStackTrace()
        {
            setStackTrace(new StackTraceElement[0]);
            return this;
        }

        private TimeoutFutureException(String message)
        {
            super(message);
        }

    }

    private static final class Fire
        implements Runnable
    {

        public void run()
        {
            TimeoutFuture timeoutFuture;
            ListenableFuture delegate;
            timeoutFuture = timeoutFutureRef;
            if(timeoutFuture == null)
                return;
            delegate = timeoutFuture.delegateRef;
            if(delegate == null)
                return;
            timeoutFutureRef = null;
            if(delegate.isDone())
            {
                timeoutFuture.setFuture(delegate);
                break MISSING_BLOCK_LABEL_178;
            }
            ScheduledFuture timer = timeoutFuture.timer;
            String message = "Timed out";
            if(timer != null)
            {
                long overDelayMs = Math.abs(timer.getDelay(TimeUnit.MILLISECONDS));
                if(overDelayMs > 10L)
                    message = (new StringBuilder()).append(message).append(" (timeout delayed by ").append(overDelayMs).append(" ms after scheduled time)").toString();
            }
            timeoutFuture.timer = null;
            timeoutFuture.setException(new TimeoutFutureException((new StringBuilder()).append(message).append(": ").append(delegate).toString()));
            delegate.cancel(true);
            break MISSING_BLOCK_LABEL_178;
            Exception exception;
            exception;
            delegate.cancel(true);
            throw exception;
        }

        TimeoutFuture timeoutFutureRef;

        Fire(TimeoutFuture timeoutFuture)
        {
            timeoutFutureRef = timeoutFuture;
        }
    }


    static ListenableFuture create(ListenableFuture delegate, long time, TimeUnit unit, ScheduledExecutorService scheduledExecutor)
    {
        TimeoutFuture result = new TimeoutFuture(delegate);
        Fire fire = new Fire(result);
        result.timer = scheduledExecutor.schedule(fire, time, unit);
        delegate.addListener(fire, MoreExecutors.directExecutor());
        return result;
    }

    private TimeoutFuture(ListenableFuture delegate)
    {
        delegateRef = (ListenableFuture)Preconditions.checkNotNull(delegate);
    }

    protected String pendingToString()
    {
        ListenableFuture localInputFuture = delegateRef;
        ScheduledFuture localTimer = timer;
        if(localInputFuture != null)
        {
            String message = (new StringBuilder()).append("inputFuture=[").append(localInputFuture).append("]").toString();
            if(localTimer != null)
            {
                long delay = localTimer.getDelay(TimeUnit.MILLISECONDS);
                if(delay > 0L)
                    message = (new StringBuilder()).append(message).append(", remaining delay=[").append(delay).append(" ms]").toString();
            }
            return message;
        } else
        {
            return null;
        }
    }

    protected void afterDone()
    {
        maybePropagateCancellationTo(delegateRef);
        Future localTimer = timer;
        if(localTimer != null)
            localTimer.cancel(false);
        delegateRef = null;
        timer = null;
    }

    private ListenableFuture delegateRef;
    private ScheduledFuture timer;



}
