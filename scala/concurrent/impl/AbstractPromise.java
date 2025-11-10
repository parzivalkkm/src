// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package scala.concurrent.impl;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import scala.concurrent.util.Unsafe;

abstract class AbstractPromise
{

    AbstractPromise()
    {
    }

    protected final boolean updateState(Object obj, Object obj1)
    {
        return Unsafe.instance.compareAndSwapObject(this, _refoffset, obj, obj1);
    }

    protected final Object getState()
    {
        return _ref;
    }

    private volatile Object _ref;
    static final long _refoffset;
    protected static final AtomicReferenceFieldUpdater updater = AtomicReferenceFieldUpdater.newUpdater(scala/concurrent/impl/AbstractPromise, java/lang/Object, "_ref");

    static 
    {
        try
        {
            _refoffset = Unsafe.instance.objectFieldOffset(scala/concurrent/impl/AbstractPromise.getDeclaredField("_ref"));
        }
        catch(Throwable throwable)
        {
            throw new ExceptionInInitializerError(throwable);
        }
    }
}
