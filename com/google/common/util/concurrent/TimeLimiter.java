// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TimeLimiter.java

package com.google.common.util.concurrent;

import java.util.concurrent.*;

public interface TimeLimiter
{

    public abstract Object newProxy(Object obj, Class class1, long l, TimeUnit timeunit);

    public abstract Object callWithTimeout(Callable callable, long l, TimeUnit timeunit)
        throws TimeoutException, InterruptedException, ExecutionException;

    public abstract Object callUninterruptiblyWithTimeout(Callable callable, long l, TimeUnit timeunit)
        throws TimeoutException, ExecutionException;

    public abstract void runWithTimeout(Runnable runnable, long l, TimeUnit timeunit)
        throws TimeoutException, InterruptedException;

    public abstract void runUninterruptiblyWithTimeout(Runnable runnable, long l, TimeUnit timeunit)
        throws TimeoutException;
}
