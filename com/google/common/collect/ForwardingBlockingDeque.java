// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ForwardingBlockingDeque.java

package com.google.common.collect;

import java.util.*;
import java.util.concurrent.BlockingDeque;
import java.util.concurrent.TimeUnit;

// Referenced classes of package com.google.common.collect:
//            ForwardingDeque

/**
 * @deprecated Class ForwardingBlockingDeque is deprecated
 */

public abstract class ForwardingBlockingDeque extends ForwardingDeque
    implements BlockingDeque
{

    protected ForwardingBlockingDeque()
    {
    }

    protected abstract BlockingDeque _mthdelegate();

    public int remainingCapacity()
    {
        return _mthdelegate().remainingCapacity();
    }

    public void putFirst(Object e)
        throws InterruptedException
    {
        _mthdelegate().putFirst(e);
    }

    public void putLast(Object e)
        throws InterruptedException
    {
        _mthdelegate().putLast(e);
    }

    public boolean offerFirst(Object e, long timeout, TimeUnit unit)
        throws InterruptedException
    {
        return _mthdelegate().offerFirst(e, timeout, unit);
    }

    public boolean offerLast(Object e, long timeout, TimeUnit unit)
        throws InterruptedException
    {
        return _mthdelegate().offerLast(e, timeout, unit);
    }

    public Object takeFirst()
        throws InterruptedException
    {
        return _mthdelegate().takeFirst();
    }

    public Object takeLast()
        throws InterruptedException
    {
        return _mthdelegate().takeLast();
    }

    public Object pollFirst(long timeout, TimeUnit unit)
        throws InterruptedException
    {
        return _mthdelegate().pollFirst(timeout, unit);
    }

    public Object pollLast(long timeout, TimeUnit unit)
        throws InterruptedException
    {
        return _mthdelegate().pollLast(timeout, unit);
    }

    public void put(Object e)
        throws InterruptedException
    {
        _mthdelegate().put(e);
    }

    public boolean offer(Object e, long timeout, TimeUnit unit)
        throws InterruptedException
    {
        return _mthdelegate().offer(e, timeout, unit);
    }

    public Object take()
        throws InterruptedException
    {
        return _mthdelegate().take();
    }

    public Object poll(long timeout, TimeUnit unit)
        throws InterruptedException
    {
        return _mthdelegate().poll(timeout, unit);
    }

    public int drainTo(Collection c)
    {
        return _mthdelegate().drainTo(c);
    }

    public int drainTo(Collection c, int maxElements)
    {
        return _mthdelegate().drainTo(c, maxElements);
    }

    protected volatile Deque _mthdelegate()
    {
        return _mthdelegate();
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
