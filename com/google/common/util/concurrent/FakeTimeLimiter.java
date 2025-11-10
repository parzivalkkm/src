// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FakeTimeLimiter.java

package com.google.common.util.concurrent;

import com.google.common.base.Preconditions;
import java.util.concurrent.*;

// Referenced classes of package com.google.common.util.concurrent:
//            UncheckedExecutionException, ExecutionError, TimeLimiter

public final class FakeTimeLimiter
    implements TimeLimiter
{

    public FakeTimeLimiter()
    {
    }

    public Object newProxy(Object target, Class interfaceType, long timeoutDuration, TimeUnit timeoutUnit)
    {
        Preconditions.checkNotNull(target);
        Preconditions.checkNotNull(interfaceType);
        Preconditions.checkNotNull(timeoutUnit);
        return target;
    }

    public Object callWithTimeout(Callable callable, long timeoutDuration, TimeUnit timeoutUnit)
        throws ExecutionException
    {
        Preconditions.checkNotNull(callable);
        Preconditions.checkNotNull(timeoutUnit);
        try
        {
            return callable.call();
        }
        catch(RuntimeException e)
        {
            throw new UncheckedExecutionException(e);
        }
        catch(Exception e)
        {
            throw new ExecutionException(e);
        }
        catch(Error e)
        {
            throw new ExecutionError(e);
        }
        catch(Throwable e)
        {
            throw new ExecutionException(e);
        }
    }

    public Object callUninterruptiblyWithTimeout(Callable callable, long timeoutDuration, TimeUnit timeoutUnit)
        throws ExecutionException
    {
        return callWithTimeout(callable, timeoutDuration, timeoutUnit);
    }

    public void runWithTimeout(Runnable runnable, long timeoutDuration, TimeUnit timeoutUnit)
    {
        Preconditions.checkNotNull(runnable);
        Preconditions.checkNotNull(timeoutUnit);
        try
        {
            runnable.run();
        }
        catch(RuntimeException e)
        {
            throw new UncheckedExecutionException(e);
        }
        catch(Error e)
        {
            throw new ExecutionError(e);
        }
        catch(Throwable e)
        {
            throw new UncheckedExecutionException(e);
        }
    }

    public void runUninterruptiblyWithTimeout(Runnable runnable, long timeoutDuration, TimeUnit timeoutUnit)
    {
        runWithTimeout(runnable, timeoutDuration, timeoutUnit);
    }
}
