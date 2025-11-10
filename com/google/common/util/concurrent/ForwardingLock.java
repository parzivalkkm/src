// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ForwardingLock.java

package com.google.common.util.concurrent;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;

abstract class ForwardingLock
    implements Lock
{

    ForwardingLock()
    {
    }

    abstract Lock _mthdelegate();

    public void lock()
    {
        _mthdelegate().lock();
    }

    public void lockInterruptibly()
        throws InterruptedException
    {
        _mthdelegate().lockInterruptibly();
    }

    public boolean tryLock()
    {
        return _mthdelegate().tryLock();
    }

    public boolean tryLock(long time, TimeUnit unit)
        throws InterruptedException
    {
        return _mthdelegate().tryLock(time, unit);
    }

    public void unlock()
    {
        _mthdelegate().unlock();
    }

    public Condition newCondition()
    {
        return _mthdelegate().newCondition();
    }
}
