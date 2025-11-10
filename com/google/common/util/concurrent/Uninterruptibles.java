// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Uninterruptibles.java

package com.google.common.util.concurrent;

import com.google.common.base.Preconditions;
import java.util.concurrent.*;
import java.util.concurrent.locks.Condition;

public final class Uninterruptibles
{

    public static void awaitUninterruptibly(CountDownLatch latch)
    {
        boolean interrupted = false;
_L2:
        latch.await();
        if(interrupted)
            Thread.currentThread().interrupt();
        return;
        InterruptedException e;
        e;
        interrupted = true;
        if(true) goto _L2; else goto _L1
_L1:
        Exception exception;
        exception;
        if(interrupted)
            Thread.currentThread().interrupt();
        throw exception;
    }

    public static boolean awaitUninterruptibly(CountDownLatch latch, long timeout, TimeUnit unit)
    {
        boolean interrupted = false;
        long remainingNanos;
        long end;
        remainingNanos = unit.toNanos(timeout);
        end = System.nanoTime() + remainingNanos;
_L2:
        boolean flag = latch.await(remainingNanos, TimeUnit.NANOSECONDS);
        if(interrupted)
            Thread.currentThread().interrupt();
        return flag;
        InterruptedException e;
        e;
        interrupted = true;
        remainingNanos = end - System.nanoTime();
        if(true) goto _L2; else goto _L1
_L1:
        Exception exception;
        exception;
        if(interrupted)
            Thread.currentThread().interrupt();
        throw exception;
    }

    public static boolean awaitUninterruptibly(Condition condition, long timeout, TimeUnit unit)
    {
        boolean interrupted = false;
        long remainingNanos;
        long end;
        remainingNanos = unit.toNanos(timeout);
        end = System.nanoTime() + remainingNanos;
_L2:
        boolean flag = condition.await(remainingNanos, TimeUnit.NANOSECONDS);
        if(interrupted)
            Thread.currentThread().interrupt();
        return flag;
        InterruptedException e;
        e;
        interrupted = true;
        remainingNanos = end - System.nanoTime();
        if(true) goto _L2; else goto _L1
_L1:
        Exception exception;
        exception;
        if(interrupted)
            Thread.currentThread().interrupt();
        throw exception;
    }

    public static void joinUninterruptibly(Thread toJoin)
    {
        boolean interrupted = false;
_L2:
        toJoin.join();
        if(interrupted)
            Thread.currentThread().interrupt();
        return;
        InterruptedException e;
        e;
        interrupted = true;
        if(true) goto _L2; else goto _L1
_L1:
        Exception exception;
        exception;
        if(interrupted)
            Thread.currentThread().interrupt();
        throw exception;
    }

    public static void joinUninterruptibly(Thread toJoin, long timeout, TimeUnit unit)
    {
        boolean interrupted;
        Preconditions.checkNotNull(toJoin);
        interrupted = false;
        long remainingNanos;
        long end;
        remainingNanos = unit.toNanos(timeout);
        end = System.nanoTime() + remainingNanos;
_L2:
        TimeUnit.NANOSECONDS.timedJoin(toJoin, remainingNanos);
        if(interrupted)
            Thread.currentThread().interrupt();
        return;
        InterruptedException e;
        e;
        interrupted = true;
        remainingNanos = end - System.nanoTime();
        if(true) goto _L2; else goto _L1
_L1:
        Exception exception;
        exception;
        if(interrupted)
            Thread.currentThread().interrupt();
        throw exception;
    }

    public static Object getUninterruptibly(Future future)
        throws ExecutionException
    {
        boolean interrupted = false;
_L2:
        Object obj = future.get();
        if(interrupted)
            Thread.currentThread().interrupt();
        return obj;
        InterruptedException e;
        e;
        interrupted = true;
        if(true) goto _L2; else goto _L1
_L1:
        Exception exception;
        exception;
        if(interrupted)
            Thread.currentThread().interrupt();
        throw exception;
    }

    public static Object getUninterruptibly(Future future, long timeout, TimeUnit unit)
        throws ExecutionException, TimeoutException
    {
        boolean interrupted = false;
        long remainingNanos;
        long end;
        remainingNanos = unit.toNanos(timeout);
        end = System.nanoTime() + remainingNanos;
_L2:
        Object obj = future.get(remainingNanos, TimeUnit.NANOSECONDS);
        if(interrupted)
            Thread.currentThread().interrupt();
        return obj;
        InterruptedException e;
        e;
        interrupted = true;
        remainingNanos = end - System.nanoTime();
        if(true) goto _L2; else goto _L1
_L1:
        Exception exception;
        exception;
        if(interrupted)
            Thread.currentThread().interrupt();
        throw exception;
    }

    public static Object takeUninterruptibly(BlockingQueue queue)
    {
        boolean interrupted = false;
_L2:
        Object obj = queue.take();
        if(interrupted)
            Thread.currentThread().interrupt();
        return obj;
        InterruptedException e;
        e;
        interrupted = true;
        if(true) goto _L2; else goto _L1
_L1:
        Exception exception;
        exception;
        if(interrupted)
            Thread.currentThread().interrupt();
        throw exception;
    }

    public static void putUninterruptibly(BlockingQueue queue, Object element)
    {
        boolean interrupted = false;
_L2:
        queue.put(element);
        if(interrupted)
            Thread.currentThread().interrupt();
        return;
        InterruptedException e;
        e;
        interrupted = true;
        if(true) goto _L2; else goto _L1
_L1:
        Exception exception;
        exception;
        if(interrupted)
            Thread.currentThread().interrupt();
        throw exception;
    }

    public static void sleepUninterruptibly(long sleepFor, TimeUnit unit)
    {
        boolean interrupted = false;
        long remainingNanos;
        long end;
        remainingNanos = unit.toNanos(sleepFor);
        end = System.nanoTime() + remainingNanos;
_L2:
        TimeUnit.NANOSECONDS.sleep(remainingNanos);
        if(interrupted)
            Thread.currentThread().interrupt();
        return;
        InterruptedException e;
        e;
        interrupted = true;
        remainingNanos = end - System.nanoTime();
        if(true) goto _L2; else goto _L1
_L1:
        Exception exception;
        exception;
        if(interrupted)
            Thread.currentThread().interrupt();
        throw exception;
    }

    public static boolean tryAcquireUninterruptibly(Semaphore semaphore, long timeout, TimeUnit unit)
    {
        return tryAcquireUninterruptibly(semaphore, 1, timeout, unit);
    }

    public static boolean tryAcquireUninterruptibly(Semaphore semaphore, int permits, long timeout, TimeUnit unit)
    {
        boolean interrupted = false;
        long remainingNanos;
        long end;
        remainingNanos = unit.toNanos(timeout);
        end = System.nanoTime() + remainingNanos;
_L2:
        boolean flag = semaphore.tryAcquire(permits, remainingNanos, TimeUnit.NANOSECONDS);
        if(interrupted)
            Thread.currentThread().interrupt();
        return flag;
        InterruptedException e;
        e;
        interrupted = true;
        remainingNanos = end - System.nanoTime();
        if(true) goto _L2; else goto _L1
_L1:
        Exception exception;
        exception;
        if(interrupted)
            Thread.currentThread().interrupt();
        throw exception;
    }

    private Uninterruptibles()
    {
    }
}
