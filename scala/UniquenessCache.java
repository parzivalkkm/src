// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Symbol.scala

package scala;

import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import java.util.concurrent.locks.ReentrantReadWriteLock;

// Referenced classes of package scala:
//            Option

public abstract class UniquenessCache
{

    private ReentrantReadWriteLock rwl()
    {
        return rwl;
    }

    private java.util.concurrent.locks.ReentrantReadWriteLock.ReadLock rlock()
    {
        return rlock;
    }

    private java.util.concurrent.locks.ReentrantReadWriteLock.WriteLock wlock()
    {
        return wlock;
    }

    private WeakHashMap map()
    {
        return map;
    }

    public abstract Object valueFromKey(Object obj);

    public abstract Option keyFromValue(Object obj);

    public Object apply(Object name)
    {
        Object res = cached$1(name);
        return res != null ? res : updateCache$1(name);
    }

    public Option unapply(Object other)
    {
        return keyFromValue(other);
    }

    private final Object cached$1(Object name$1)
    {
        rlock().lock();
        WeakReference reference = (WeakReference)map().get(name$1);
        rlock().unlock();
        return reference != null ? reference.get() : null;
        Exception exception;
        exception;
        rlock().unlock();
        throw exception;
    }

    private final Object updateCache$1(Object name$1)
    {
        wlock().lock();
        Object res = cached$1(name$1);
        if(res != null) goto _L2; else goto _L1
_L1:
        Object sym;
        map().remove(name$1);
        sym = valueFromKey(name$1);
        map().put(name$1, new WeakReference(sym));
        sym;
          goto _L3
_L2:
        res;
_L3:
        wlock().unlock();
        return;
        Exception exception;
        exception;
        wlock().unlock();
        throw exception;
    }

    public UniquenessCache()
    {
    }

    private final ReentrantReadWriteLock rwl = new ReentrantReadWriteLock();
    private final java.util.concurrent.locks.ReentrantReadWriteLock.ReadLock rlock = rwl().readLock();
    private final java.util.concurrent.locks.ReentrantReadWriteLock.WriteLock wlock = rwl().writeLock();
    private final WeakHashMap map = new WeakHashMap();
}
