// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractLoadingCache.java

package com.google.common.cache;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Maps;
import com.google.common.util.concurrent.UncheckedExecutionException;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ExecutionException;

// Referenced classes of package com.google.common.cache:
//            AbstractCache, LoadingCache

public abstract class AbstractLoadingCache extends AbstractCache
    implements LoadingCache
{

    protected AbstractLoadingCache()
    {
    }

    public Object getUnchecked(Object key)
    {
        try
        {
            return get(key);
        }
        catch(ExecutionException e)
        {
            throw new UncheckedExecutionException(e.getCause());
        }
    }

    public ImmutableMap getAll(Iterable keys)
        throws ExecutionException
    {
        Map result = Maps.newLinkedHashMap();
        Iterator iterator = keys.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Object key = iterator.next();
            if(!result.containsKey(key))
                result.put(key, get(key));
        } while(true);
        return ImmutableMap.copyOf(result);
    }

    public final Object apply(Object key)
    {
        return getUnchecked(key);
    }

    public void refresh(Object key)
    {
        throw new UnsupportedOperationException();
    }
}
