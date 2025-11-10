// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ForwardingBlockingQueue.java

package com.google.common.util.concurrent;

import com.google.common.collect.ForwardingQueue;
import java.util.Collection;
import java.util.Queue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.TimeUnit;

public abstract class ForwardingBlockingQueue extends ForwardingQueue
    implements BlockingQueue
{

    protected ForwardingBlockingQueue()
    {
    }

    protected abstract BlockingQueue _mthdelegate();

    public int drainTo(Collection c, int maxElements)
    {
        return _mthdelegate().drainTo(c, maxElements);
    }

    public int drainTo(Collection c)
    {
        return _mthdelegate().drainTo(c);
    }

    public boolean offer(Object e, long timeout, TimeUnit unit)
        throws InterruptedException
    {
        return _mthdelegate().offer(e, timeout, unit);
    }

    public Object poll(long timeout, TimeUnit unit)
        throws InterruptedException
    {
        return _mthdelegate().poll(timeout, unit);
    }

    public void put(Object e)
        throws InterruptedException
    {
        _mthdelegate().put(e);
    }

    public int remainingCapacity()
    {
        return _mthdelegate().remainingCapacity();
    }

    public Object take()
        throws InterruptedException
    {
        return _mthdelegate().take();
    }

    protected volatile Queue _mthdelegate()
    {
        return _mthdelegate();
    }

    protected volatile Collection _mthdelegate()
    {
        return _mthdelegate();
    }

    protected volatile Object _mthdelegate()
    {
        return _mthdelegate();
    }
}
