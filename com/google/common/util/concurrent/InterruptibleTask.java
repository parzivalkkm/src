// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InterruptibleTask.java

package com.google.common.util.concurrent;

import com.google.j2objc.annotations.ReflectionSupport;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.LockSupport;

abstract class InterruptibleTask extends AtomicReference
    implements Runnable
{
    private static final class DoNothingRunnable
        implements Runnable
    {

        public void run()
        {
        }

        private DoNothingRunnable()
        {
        }

    }


    InterruptibleTask()
    {
    }

    public final void run()
    {
        Thread currentThread;
        boolean run;
        Object result;
        Throwable error;
        currentThread = Thread.currentThread();
        if(!compareAndSet(null, currentThread))
            return;
        run = !isDone();
        result = null;
        error = null;
        if(run)
            result = runInterruptibly();
        if(!compareAndSet(currentThread, DONE))
        {
            boolean restoreInterruptedBit = false;
            int spinCount = 0;
            for(Runnable state = (Runnable)get(); state == INTERRUPTING || state == PARKED; state = (Runnable)get())
                if(++spinCount > 1000)
                {
                    if(state == PARKED || compareAndSet(INTERRUPTING, PARKED))
                    {
                        restoreInterruptedBit = Thread.interrupted() || restoreInterruptedBit;
                        LockSupport.park(this);
                    }
                } else
                {
                    Thread.yield();
                }

            if(restoreInterruptedBit)
                currentThread.interrupt();
        }
        if(run)
            afterRanInterruptibly(result, error);
        break MISSING_BLOCK_LABEL_460;
        Throwable t;
        t;
        error = t;
        if(!compareAndSet(currentThread, DONE))
        {
            boolean restoreInterruptedBit = false;
            int spinCount = 0;
            for(Runnable state = (Runnable)get(); state == INTERRUPTING || state == PARKED; state = (Runnable)get())
                if(++spinCount > 1000)
                {
                    if(state == PARKED || compareAndSet(INTERRUPTING, PARKED))
                    {
                        restoreInterruptedBit = Thread.interrupted() || restoreInterruptedBit;
                        LockSupport.park(this);
                    }
                } else
                {
                    Thread.yield();
                }

            if(restoreInterruptedBit)
                currentThread.interrupt();
        }
        if(run)
            afterRanInterruptibly(result, error);
        break MISSING_BLOCK_LABEL_460;
        Exception exception;
        exception;
        if(!compareAndSet(currentThread, DONE))
        {
            boolean restoreInterruptedBit = false;
            int spinCount = 0;
            for(Runnable state = (Runnable)get(); state == INTERRUPTING || state == PARKED; state = (Runnable)get())
                if(++spinCount > 1000)
                {
                    if(state == PARKED || compareAndSet(INTERRUPTING, PARKED))
                    {
                        restoreInterruptedBit = Thread.interrupted() || restoreInterruptedBit;
                        LockSupport.park(this);
                    }
                } else
                {
                    Thread.yield();
                }

            if(restoreInterruptedBit)
                currentThread.interrupt();
        }
        if(run)
            afterRanInterruptibly(result, error);
        throw exception;
    }

    abstract boolean isDone();

    abstract Object runInterruptibly()
        throws Exception;

    abstract void afterRanInterruptibly(Object obj, Throwable throwable);

    final void interruptTask()
    {
        Runnable currentRunner;
        currentRunner = (Runnable)get();
        if(!(currentRunner instanceof Thread) || !compareAndSet(currentRunner, INTERRUPTING))
            break MISSING_BLOCK_LABEL_91;
        ((Thread)currentRunner).interrupt();
        Runnable prev = (Runnable)getAndSet(DONE);
        if(prev == PARKED)
            LockSupport.unpark((Thread)currentRunner);
        break MISSING_BLOCK_LABEL_91;
        Exception exception;
        exception;
        Runnable prev = (Runnable)getAndSet(DONE);
        if(prev == PARKED)
            LockSupport.unpark((Thread)currentRunner);
        throw exception;
    }

    public final String toString()
    {
        Runnable state = (Runnable)get();
        String result;
        if(state == DONE)
            result = "running=[DONE]";
        else
        if(state == INTERRUPTING)
            result = "running=[INTERRUPTED]";
        else
        if(state instanceof Thread)
            result = (new StringBuilder()).append("running=[RUNNING ON ").append(((Thread)state).getName()).append("]").toString();
        else
            result = "running=[NOT STARTED YET]";
        return (new StringBuilder()).append(result).append(", ").append(toPendingString()).toString();
    }

    abstract String toPendingString();

    private static final Runnable DONE = new DoNothingRunnable();
    private static final Runnable INTERRUPTING = new DoNothingRunnable();
    private static final Runnable PARKED = new DoNothingRunnable();
    private static final int MAX_BUSY_WAIT_SPINS = 1000;

    static 
    {
        /*<invalid signature>*/java.lang.Object local = java/util/concurrent/locks/LockSupport;
    }
}
