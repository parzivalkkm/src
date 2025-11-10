// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EvictingQueue.java

package com.google.common.collect;

import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.util.*;

// Referenced classes of package com.google.common.collect:
//            ForwardingQueue, Iterables

public final class EvictingQueue extends ForwardingQueue
    implements Serializable
{

    private EvictingQueue(int maxSize)
    {
        Preconditions.checkArgument(maxSize >= 0, "maxSize (%s) must >= 0", maxSize);
        _flddelegate = new ArrayDeque(maxSize);
        this.maxSize = maxSize;
    }

    public static EvictingQueue create(int maxSize)
    {
        return new EvictingQueue(maxSize);
    }

    public int remainingCapacity()
    {
        return maxSize - size();
    }

    protected Queue _mthdelegate()
    {
        return _flddelegate;
    }

    public boolean offer(Object e)
    {
        return add(e);
    }

    public boolean add(Object e)
    {
        Preconditions.checkNotNull(e);
        if(maxSize == 0)
            return true;
        if(size() == maxSize)
            _flddelegate.remove();
        _flddelegate.add(e);
        return true;
    }

    public boolean addAll(Collection collection)
    {
        int size = collection.size();
        if(size >= maxSize)
        {
            clear();
            return Iterables.addAll(this, Iterables.skip(collection, size - maxSize));
        } else
        {
            return standardAddAll(collection);
        }
    }

    public boolean contains(Object object)
    {
        return _mthdelegate().contains(Preconditions.checkNotNull(object));
    }

    public boolean remove(Object object)
    {
        return _mthdelegate().remove(Preconditions.checkNotNull(object));
    }

    protected volatile Collection _mthdelegate()
    {
        return _mthdelegate();
    }

    protected volatile Object _mthdelegate()
    {
        return _mthdelegate();
    }

    private final Queue _flddelegate;
    final int maxSize;
    private static final long serialVersionUID = 0L;
}
