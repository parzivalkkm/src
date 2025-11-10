// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ForwardingLoadingCache.java

package com.google.common.cache;

import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableMap;
import java.util.concurrent.ExecutionException;

// Referenced classes of package com.google.common.cache:
//            ForwardingCache, LoadingCache, Cache

public abstract class ForwardingLoadingCache extends ForwardingCache
    implements LoadingCache
{
    public static abstract class SimpleForwardingLoadingCache extends ForwardingLoadingCache
    {

        protected final LoadingCache _mthdelegate()
        {
            return _flddelegate;
        }

        protected volatile Cache _mthdelegate()
        {
            return _mthdelegate();
        }

        protected volatile Object _mthdelegate()
        {
            return _mthdelegate();
        }

        private final LoadingCache _flddelegate;

        protected SimpleForwardingLoadingCache(LoadingCache delegate)
        {
            _flddelegate = (LoadingCache)Preconditions.checkNotNull(delegate);
        }
    }


    protected ForwardingLoadingCache()
    {
    }

    protected abstract LoadingCache _mthdelegate();

    public Object get(Object key)
        throws ExecutionException
    {
        return _mthdelegate().get(key);
    }

    public Object getUnchecked(Object key)
    {
        return _mthdelegate().getUnchecked(key);
    }

    public ImmutableMap getAll(Iterable keys)
        throws ExecutionException
    {
        return _mthdelegate().getAll(keys);
    }

    public Object apply(Object key)
    {
        return _mthdelegate().apply(key);
    }

    public void refresh(Object key)
    {
        _mthdelegate().refresh(key);
    }

    protected volatile Cache _mthdelegate()
    {
        return _mthdelegate();
    }

    protected volatile Object _mthdelegate()
    {
        return _mthdelegate();
    }
}
