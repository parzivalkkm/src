// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ForwardingCache.java

package com.google.common.cache;

import com.google.common.base.Preconditions;
import com.google.common.collect.ForwardingObject;
import com.google.common.collect.ImmutableMap;
import java.util.Map;
import java.util.concurrent.*;

// Referenced classes of package com.google.common.cache:
//            Cache, CacheStats

public abstract class ForwardingCache extends ForwardingObject
    implements Cache
{
    public static abstract class SimpleForwardingCache extends ForwardingCache
    {

        protected final Cache _mthdelegate()
        {
            return _flddelegate;
        }

        protected volatile Object _mthdelegate()
        {
            return _mthdelegate();
        }

        private final Cache _flddelegate;

        protected SimpleForwardingCache(Cache delegate)
        {
            _flddelegate = (Cache)Preconditions.checkNotNull(delegate);
        }
    }


    protected ForwardingCache()
    {
    }

    protected abstract Cache _mthdelegate();

    public Object getIfPresent(Object key)
    {
        return _mthdelegate().getIfPresent(key);
    }

    public Object get(Object key, Callable valueLoader)
        throws ExecutionException
    {
        return _mthdelegate().get(key, valueLoader);
    }

    public ImmutableMap getAllPresent(Iterable keys)
    {
        return _mthdelegate().getAllPresent(keys);
    }

    public void put(Object key, Object value)
    {
        _mthdelegate().put(key, value);
    }

    public void putAll(Map m)
    {
        _mthdelegate().putAll(m);
    }

    public void invalidate(Object key)
    {
        _mthdelegate().invalidate(key);
    }

    public void invalidateAll(Iterable keys)
    {
        _mthdelegate().invalidateAll(keys);
    }

    public void invalidateAll()
    {
        _mthdelegate().invalidateAll();
    }

    public long size()
    {
        return _mthdelegate().size();
    }

    public CacheStats stats()
    {
        return _mthdelegate().stats();
    }

    public ConcurrentMap asMap()
    {
        return _mthdelegate().asMap();
    }

    public void cleanUp()
    {
        _mthdelegate().cleanUp();
    }

    protected volatile Object _mthdelegate()
    {
        return _mthdelegate();
    }
}
