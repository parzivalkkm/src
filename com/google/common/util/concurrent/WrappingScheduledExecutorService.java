// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   WrappingScheduledExecutorService.java

package com.google.common.util.concurrent;

import java.util.concurrent.*;

// Referenced classes of package com.google.common.util.concurrent:
//            WrappingExecutorService

abstract class WrappingScheduledExecutorService extends WrappingExecutorService
    implements ScheduledExecutorService
{

    protected WrappingScheduledExecutorService(ScheduledExecutorService delegate)
    {
        super(delegate);
        _flddelegate = delegate;
    }

    public final ScheduledFuture schedule(Runnable command, long delay, TimeUnit unit)
    {
        return _flddelegate.schedule(wrapTask(command), delay, unit);
    }

    public final ScheduledFuture schedule(Callable task, long delay, TimeUnit unit)
    {
        return _flddelegate.schedule(wrapTask(task), delay, unit);
    }

    public final ScheduledFuture scheduleAtFixedRate(Runnable command, long initialDelay, long period, TimeUnit unit)
    {
        return _flddelegate.scheduleAtFixedRate(wrapTask(command), initialDelay, period, unit);
    }

    public final ScheduledFuture scheduleWithFixedDelay(Runnable command, long initialDelay, long delay, TimeUnit unit)
    {
        return _flddelegate.scheduleWithFixedDelay(wrapTask(command), initialDelay, delay, unit);
    }

    final ScheduledExecutorService _flddelegate;
}
