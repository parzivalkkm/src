// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Monitor.java

package com.google.common.util.concurrent;

import com.google.common.base.Preconditions;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

public final class Monitor
{
    public static abstract class Guard
    {

        public abstract boolean isSatisfied();

        final Monitor monitor;
        final Condition condition;
        int waiterCount;
        Guard next;

        protected Guard(Monitor monitor)
        {
            waiterCount = 0;
            this.monitor = (Monitor)Preconditions.checkNotNull(monitor, "monitor");
            condition = monitor.lock.newCondition();
        }
    }


    public Monitor()
    {
        this(false);
    }

    public Monitor(boolean fair)
    {
        activeGuards = null;
        this.fair = fair;
        lock = new ReentrantLock(fair);
    }

    public void enter()
    {
        lock.lock();
    }

    public boolean enter(long time, TimeUnit unit)
    {
        long timeoutNanos;
        ReentrantLock lock;
        boolean interrupted;
        timeoutNanos = toSafeNanos(time, unit);
        lock = this.lock;
        if(!fair && lock.tryLock())
            return true;
        interrupted = Thread.interrupted();
        long startTime;
        long remainingNanos;
        startTime = System.nanoTime();
        remainingNanos = timeoutNanos;
_L2:
        boolean flag = lock.tryLock(remainingNanos, TimeUnit.NANOSECONDS);
        if(interrupted)
            Thread.currentThread().interrupt();
        return flag;
        InterruptedException interrupt;
        interrupt;
        interrupted = true;
        remainingNanos = remainingNanos(startTime, timeoutNanos);
        if(true) goto _L2; else goto _L1
_L1:
        Exception exception;
        exception;
        if(interrupted)
            Thread.currentThread().interrupt();
        throw exception;
    }

    public void enterInterruptibly()
        throws InterruptedException
    {
        lock.lockInterruptibly();
    }

    public boolean enterInterruptibly(long time, TimeUnit unit)
        throws InterruptedException
    {
        return lock.tryLock(time, unit);
    }

    public boolean tryEnter()
    {
        return lock.tryLock();
    }

    public void enterWhen(Guard guard)
        throws InterruptedException
    {
        boolean signalBeforeWaiting;
        boolean satisfied;
        if(guard.monitor != this)
            throw new IllegalMonitorStateException();
        ReentrantLock lock = this.lock;
        signalBeforeWaiting = lock.isHeldByCurrentThread();
        lock.lockInterruptibly();
        satisfied = false;
        if(!guard.isSatisfied())
            await(guard, signalBeforeWaiting);
        satisfied = true;
        if(!satisfied)
            leave();
        break MISSING_BLOCK_LABEL_75;
        Exception exception;
        exception;
        if(!satisfied)
            leave();
        throw exception;
    }

    public boolean enterWhen(Guard guard, long time, TimeUnit unit)
        throws InterruptedException
    {
        long timeoutNanos;
        ReentrantLock lock;
        boolean reentrant;
        long startTime;
        boolean satisfied;
        boolean threw;
label0:
        {
            timeoutNanos = toSafeNanos(time, unit);
            if(guard.monitor != this)
                throw new IllegalMonitorStateException();
            lock = this.lock;
            reentrant = lock.isHeldByCurrentThread();
            startTime = 0L;
            if(!fair)
            {
                if(Thread.interrupted())
                    throw new InterruptedException();
                if(lock.tryLock())
                    break label0;
            }
            startTime = initNanoTime(timeoutNanos);
            if(!lock.tryLock(time, unit))
                return false;
        }
        satisfied = false;
        threw = true;
        boolean flag;
        satisfied = guard.isSatisfied() || awaitNanos(guard, startTime != 0L ? remainingNanos(startTime, timeoutNanos) : timeoutNanos, reentrant);
        threw = false;
        flag = satisfied;
        if(satisfied)
            break MISSING_BLOCK_LABEL_185;
        if(threw && !reentrant)
            signalNextWaiter();
        lock.unlock();
        break MISSING_BLOCK_LABEL_185;
        Exception exception;
        exception;
        lock.unlock();
        throw exception;
        return flag;
        Exception exception1;
        exception1;
        if(satisfied)
            break MISSING_BLOCK_LABEL_227;
        if(threw && !reentrant)
            signalNextWaiter();
        lock.unlock();
        break MISSING_BLOCK_LABEL_227;
        Exception exception2;
        exception2;
        lock.unlock();
        throw exception2;
        throw exception1;
    }

    public void enterWhenUninterruptibly(Guard guard)
    {
        boolean signalBeforeWaiting;
        boolean satisfied;
        if(guard.monitor != this)
            throw new IllegalMonitorStateException();
        ReentrantLock lock = this.lock;
        signalBeforeWaiting = lock.isHeldByCurrentThread();
        lock.lock();
        satisfied = false;
        if(!guard.isSatisfied())
            awaitUninterruptibly(guard, signalBeforeWaiting);
        satisfied = true;
        if(!satisfied)
            leave();
        break MISSING_BLOCK_LABEL_75;
        Exception exception;
        exception;
        if(!satisfied)
            leave();
        throw exception;
    }

    public boolean enterWhenUninterruptibly(Guard guard, long time, TimeUnit unit)
    {
        long timeoutNanos;
        ReentrantLock lock;
        long startTime;
        boolean signalBeforeWaiting;
        boolean interrupted;
        timeoutNanos = toSafeNanos(time, unit);
        if(guard.monitor != this)
            throw new IllegalMonitorStateException();
        lock = this.lock;
        startTime = 0L;
        signalBeforeWaiting = lock.isHeldByCurrentThread();
        interrupted = Thread.interrupted();
        long remainingNanos;
        if(!fair && lock.tryLock())
            break MISSING_BLOCK_LABEL_121;
        startTime = initNanoTime(timeoutNanos);
        remainingNanos = timeoutNanos;
_L1:
        if(lock.tryLock(remainingNanos, TimeUnit.NANOSECONDS))
            break MISSING_BLOCK_LABEL_121;
        boolean flag1 = false;
        if(interrupted)
            Thread.currentThread().interrupt();
        return flag1;
        InterruptedException interrupt;
        interrupt;
        interrupted = true;
        remainingNanos = remainingNanos(startTime, timeoutNanos);
          goto _L1
        boolean satisfied = false;
_L3:
        boolean flag;
        if(guard.isSatisfied())
        {
            satisfied = true;
        } else
        {
            long remainingNanos;
            if(startTime == 0L)
            {
                startTime = initNanoTime(timeoutNanos);
                remainingNanos = timeoutNanos;
            } else
            {
                remainingNanos = remainingNanos(startTime, timeoutNanos);
            }
            satisfied = awaitNanos(guard, remainingNanos, signalBeforeWaiting);
        }
        flag = satisfied;
        if(!satisfied)
            lock.unlock();
        if(interrupted)
            Thread.currentThread().interrupt();
        return flag;
        InterruptedException interrupt;
        interrupt;
        interrupted = true;
        signalBeforeWaiting = false;
        if(true) goto _L3; else goto _L2
_L2:
        Exception exception;
        exception;
        if(!satisfied)
            lock.unlock();
        throw exception;
        Exception exception1;
        exception1;
        if(interrupted)
            Thread.currentThread().interrupt();
        throw exception1;
    }

    public boolean enterIf(Guard guard)
    {
        ReentrantLock lock;
        boolean satisfied;
        if(guard.monitor != this)
            throw new IllegalMonitorStateException();
        lock = this.lock;
        lock.lock();
        satisfied = false;
        boolean flag = satisfied = guard.isSatisfied();
        if(!satisfied)
            lock.unlock();
        return flag;
        Exception exception;
        exception;
        if(!satisfied)
            lock.unlock();
        throw exception;
    }

    public boolean enterIf(Guard guard, long time, TimeUnit unit)
    {
        boolean satisfied;
        if(guard.monitor != this)
            throw new IllegalMonitorStateException();
        if(!enter(time, unit))
            return false;
        satisfied = false;
        boolean flag = satisfied = guard.isSatisfied();
        if(!satisfied)
            lock.unlock();
        return flag;
        Exception exception;
        exception;
        if(!satisfied)
            lock.unlock();
        throw exception;
    }

    public boolean enterIfInterruptibly(Guard guard)
        throws InterruptedException
    {
        ReentrantLock lock;
        boolean satisfied;
        if(guard.monitor != this)
            throw new IllegalMonitorStateException();
        lock = this.lock;
        lock.lockInterruptibly();
        satisfied = false;
        boolean flag = satisfied = guard.isSatisfied();
        if(!satisfied)
            lock.unlock();
        return flag;
        Exception exception;
        exception;
        if(!satisfied)
            lock.unlock();
        throw exception;
    }

    public boolean enterIfInterruptibly(Guard guard, long time, TimeUnit unit)
        throws InterruptedException
    {
        ReentrantLock lock;
        boolean satisfied;
        if(guard.monitor != this)
            throw new IllegalMonitorStateException();
        lock = this.lock;
        if(!lock.tryLock(time, unit))
            return false;
        satisfied = false;
        boolean flag = satisfied = guard.isSatisfied();
        if(!satisfied)
            lock.unlock();
        return flag;
        Exception exception;
        exception;
        if(!satisfied)
            lock.unlock();
        throw exception;
    }

    public boolean tryEnterIf(Guard guard)
    {
        ReentrantLock lock;
        boolean satisfied;
        if(guard.monitor != this)
            throw new IllegalMonitorStateException();
        lock = this.lock;
        if(!lock.tryLock())
            return false;
        satisfied = false;
        boolean flag = satisfied = guard.isSatisfied();
        if(!satisfied)
            lock.unlock();
        return flag;
        Exception exception;
        exception;
        if(!satisfied)
            lock.unlock();
        throw exception;
    }

    public void waitFor(Guard guard)
        throws InterruptedException
    {
        if(!((guard.monitor == this) & lock.isHeldByCurrentThread()))
            throw new IllegalMonitorStateException();
        if(!guard.isSatisfied())
            await(guard, true);
    }

    public boolean waitFor(Guard guard, long time, TimeUnit unit)
        throws InterruptedException
    {
        long timeoutNanos = toSafeNanos(time, unit);
        if(!((guard.monitor == this) & lock.isHeldByCurrentThread()))
            throw new IllegalMonitorStateException();
        if(guard.isSatisfied())
            return true;
        if(Thread.interrupted())
            throw new InterruptedException();
        else
            return awaitNanos(guard, timeoutNanos, true);
    }

    public void waitForUninterruptibly(Guard guard)
    {
        if(!((guard.monitor == this) & lock.isHeldByCurrentThread()))
            throw new IllegalMonitorStateException();
        if(!guard.isSatisfied())
            awaitUninterruptibly(guard, true);
    }

    public boolean waitForUninterruptibly(Guard guard, long time, TimeUnit unit)
    {
        long timeoutNanos;
        boolean signalBeforeWaiting;
        long startTime;
        boolean interrupted;
        timeoutNanos = toSafeNanos(time, unit);
        if(!((guard.monitor == this) & lock.isHeldByCurrentThread()))
            throw new IllegalMonitorStateException();
        if(guard.isSatisfied())
            return true;
        signalBeforeWaiting = true;
        startTime = initNanoTime(timeoutNanos);
        interrupted = Thread.interrupted();
        long remainingNanos = timeoutNanos;
_L2:
        boolean flag = awaitNanos(guard, remainingNanos, signalBeforeWaiting);
        if(interrupted)
            Thread.currentThread().interrupt();
        return flag;
        InterruptedException interrupt;
        interrupt;
        boolean flag1;
        interrupted = true;
        if(!guard.isSatisfied())
            break MISSING_BLOCK_LABEL_122;
        flag1 = true;
        if(interrupted)
            Thread.currentThread().interrupt();
        return flag1;
        signalBeforeWaiting = false;
        remainingNanos = remainingNanos(startTime, timeoutNanos);
        if(true) goto _L2; else goto _L1
_L1:
        Exception exception;
        exception;
        if(interrupted)
            Thread.currentThread().interrupt();
        throw exception;
    }

    public void leave()
    {
        ReentrantLock lock = this.lock;
        if(lock.getHoldCount() == 1)
            signalNextWaiter();
        lock.unlock();
        break MISSING_BLOCK_LABEL_31;
        Exception exception;
        exception;
        lock.unlock();
        throw exception;
    }

    public boolean isFair()
    {
        return fair;
    }

    public boolean isOccupied()
    {
        return lock.isLocked();
    }

    public boolean isOccupiedByCurrentThread()
    {
        return lock.isHeldByCurrentThread();
    }

    public int getOccupiedDepth()
    {
        return lock.getHoldCount();
    }

    public int getQueueLength()
    {
        return lock.getQueueLength();
    }

    public boolean hasQueuedThreads()
    {
        return lock.hasQueuedThreads();
    }

    public boolean hasQueuedThread(Thread thread)
    {
        return lock.hasQueuedThread(thread);
    }

    public boolean hasWaiters(Guard guard)
    {
        return getWaitQueueLength(guard) > 0;
    }

    public int getWaitQueueLength(Guard guard)
    {
        if(guard.monitor != this)
            throw new IllegalMonitorStateException();
        lock.lock();
        int i = guard.waiterCount;
        lock.unlock();
        return i;
        Exception exception;
        exception;
        lock.unlock();
        throw exception;
    }

    private static long toSafeNanos(long time, TimeUnit unit)
    {
        long timeoutNanos = unit.toNanos(time);
        return timeoutNanos > 0L ? timeoutNanos <= 0x5ffffffffffffffdL ? timeoutNanos : 0x5ffffffffffffffdL : 0L;
    }

    private static long initNanoTime(long timeoutNanos)
    {
        if(timeoutNanos <= 0L)
        {
            return 0L;
        } else
        {
            long startTime = System.nanoTime();
            return startTime != 0L ? startTime : 1L;
        }
    }

    private static long remainingNanos(long startTime, long timeoutNanos)
    {
        return timeoutNanos > 0L ? timeoutNanos - (System.nanoTime() - startTime) : 0L;
    }

    private void signalNextWaiter()
    {
        Guard guard = activeGuards;
        do
        {
            if(guard == null)
                break;
            if(isSatisfied(guard))
            {
                guard.condition.signal();
                break;
            }
            guard = guard.next;
        } while(true);
    }

    private boolean isSatisfied(Guard guard)
    {
        try
        {
            return guard.isSatisfied();
        }
        catch(Throwable throwable)
        {
            signalAllWaiters();
            throw throwable;
        }
    }

    private void signalAllWaiters()
    {
        for(Guard guard = activeGuards; guard != null; guard = guard.next)
            guard.condition.signalAll();

    }

    private void beginWaitingFor(Guard guard)
    {
        int waiters = guard.waiterCount++;
        if(waiters == 0)
        {
            guard.next = activeGuards;
            activeGuards = guard;
        }
    }

    private void endWaitingFor(Guard guard)
    {
        int waiters = --guard.waiterCount;
        if(waiters == 0)
        {
            Guard p = activeGuards;
            Guard pred = null;
            do
            {
                if(p == guard)
                {
                    if(pred == null)
                        activeGuards = p.next;
                    else
                        pred.next = p.next;
                    p.next = null;
                    break;
                }
                pred = p;
                p = p.next;
            } while(true);
        }
    }

    private void await(Guard guard, boolean signalBeforeWaiting)
        throws InterruptedException
    {
        if(signalBeforeWaiting)
            signalNextWaiter();
        beginWaitingFor(guard);
        do
            guard.condition.await();
        while(!guard.isSatisfied());
        endWaitingFor(guard);
        break MISSING_BLOCK_LABEL_45;
        Exception exception;
        exception;
        endWaitingFor(guard);
        throw exception;
    }

    private void awaitUninterruptibly(Guard guard, boolean signalBeforeWaiting)
    {
        if(signalBeforeWaiting)
            signalNextWaiter();
        beginWaitingFor(guard);
        do
            guard.condition.awaitUninterruptibly();
        while(!guard.isSatisfied());
        endWaitingFor(guard);
        break MISSING_BLOCK_LABEL_45;
        Exception exception;
        exception;
        endWaitingFor(guard);
        throw exception;
    }

    private boolean awaitNanos(Guard guard, long nanos, boolean signalBeforeWaiting)
        throws InterruptedException
    {
        boolean firstTime = true;
_L2:
        boolean flag;
        if(nanos > 0L)
            break MISSING_BLOCK_LABEL_25;
        flag = false;
        if(!firstTime)
            endWaitingFor(guard);
        return flag;
        if(firstTime)
        {
            if(signalBeforeWaiting)
                signalNextWaiter();
            beginWaitingFor(guard);
            firstTime = false;
        }
        nanos = guard.condition.awaitNanos(nanos);
        if(!guard.isSatisfied()) goto _L2; else goto _L1
_L1:
        flag = true;
        if(!firstTime)
            endWaitingFor(guard);
        return flag;
        Exception exception;
        exception;
        if(!firstTime)
            endWaitingFor(guard);
        throw exception;
    }

    private final boolean fair;
    private final ReentrantLock lock;
    private Guard activeGuards;

}
