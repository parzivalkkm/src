// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ForwardingCondition.java

package com.google.common.util.concurrent;

import java.util.Date;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;

abstract class ForwardingCondition
    implements Condition
{

    ForwardingCondition()
    {
    }

    abstract Condition _mthdelegate();

    public void await()
        throws InterruptedException
    {
        _mthdelegate().await();
    }

    public boolean await(long time, TimeUnit unit)
        throws InterruptedException
    {
        return _mthdelegate().await(time, unit);
    }

    public void awaitUninterruptibly()
    {
        _mthdelegate().awaitUninterruptibly();
    }

    public long awaitNanos(long nanosTimeout)
        throws InterruptedException
    {
        return _mthdelegate().awaitNanos(nanosTimeout);
    }

    public boolean awaitUntil(Date deadline)
        throws InterruptedException
    {
        return _mthdelegate().awaitUntil(deadline);
    }

    public void signal()
    {
        _mthdelegate().signal();
    }

    public void signalAll()
    {
        _mthdelegate().signalAll();
    }
}
