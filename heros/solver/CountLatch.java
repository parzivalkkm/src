// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CountLatch.java

package heros.solver;

import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.AbstractQueuedSynchronizer;

public class CountLatch
{
    private static final class Sync extends AbstractQueuedSynchronizer
    {

        int getCount()
        {
            return getState();
        }

        void reset()
        {
            setState(0);
        }

        protected int tryAcquireShared(int acquires)
        {
            return getState() != 0 ? -1 : 1;
        }

        protected int acquireNonBlocking(int acquires)
        {
            int c;
            int nextc;
            do
            {
                c = getState();
                nextc = c + 1;
            } while(!compareAndSetState(c, nextc));
            return 1;
        }

        protected boolean tryReleaseShared(int releases)
        {
            int c;
            int nextc;
            do
            {
                c = getState();
                if(c == 0)
                    return false;
                nextc = c - 1;
            } while(!compareAndSetState(c, nextc));
            return nextc == 0;
        }

        Sync(int count)
        {
            setState(count);
        }
    }


    public CountLatch(int count)
    {
        sync = new Sync(count);
    }

    public void awaitZero()
        throws InterruptedException
    {
        sync.acquireShared(1);
    }

    public boolean awaitZero(long timeout, TimeUnit unit)
        throws InterruptedException
    {
        return sync.tryAcquireSharedNanos(1, unit.toNanos(timeout));
    }

    public void increment()
    {
        sync.acquireNonBlocking(1);
    }

    public void decrement()
    {
        sync.releaseShared(1);
    }

    public void resetAndInterrupt()
    {
        sync.reset();
        for(int i = 0; i < 3; i++)
        {
            Thread t;
            for(Iterator iterator = sync.getQueuedThreads().iterator(); iterator.hasNext(); t.interrupt())
                t = (Thread)iterator.next();

        }

        sync.reset();
    }

    public String toString()
    {
        return (new StringBuilder()).append(super.toString()).append("[Count = ").append(sync.getCount()).append("]").toString();
    }

    public boolean isAtZero()
    {
        return sync.getCount() == 0;
    }

    private final Sync sync;
}
