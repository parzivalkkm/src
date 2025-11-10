// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractCache.java

package com.google.common.cache;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Maps;
import java.util.*;
import java.util.concurrent.*;

// Referenced classes of package com.google.common.cache:
//            Cache, CacheStats, LongAddables, LongAddable

public abstract class AbstractCache
    implements Cache
{
    public static final class SimpleStatsCounter
        implements StatsCounter
    {

        public void recordHits(int count)
        {
            hitCount.add(count);
        }

        public void recordMisses(int count)
        {
            missCount.add(count);
        }

        public void recordLoadSuccess(long loadTime)
        {
            loadSuccessCount.increment();
            totalLoadTime.add(loadTime);
        }

        public void recordLoadException(long loadTime)
        {
            loadExceptionCount.increment();
            totalLoadTime.add(loadTime);
        }

        public void recordEviction()
        {
            evictionCount.increment();
        }

        public CacheStats snapshot()
        {
            return new CacheStats(hitCount.sum(), missCount.sum(), loadSuccessCount.sum(), loadExceptionCount.sum(), totalLoadTime.sum(), evictionCount.sum());
        }

        public void incrementBy(StatsCounter other)
        {
            CacheStats otherStats = other.snapshot();
            hitCount.add(otherStats.hitCount());
            missCount.add(otherStats.missCount());
            loadSuccessCount.add(otherStats.loadSuccessCount());
            loadExceptionCount.add(otherStats.loadExceptionCount());
            totalLoadTime.add(otherStats.totalLoadTime());
            evictionCount.add(otherStats.evictionCount());
        }

        private final LongAddable hitCount = LongAddables.create();
        private final LongAddable missCount = LongAddables.create();
        private final LongAddable loadSuccessCount = LongAddables.create();
        private final LongAddable loadExceptionCount = LongAddables.create();
        private final LongAddable totalLoadTime = LongAddables.create();
        private final LongAddable evictionCount = LongAddables.create();

        public SimpleStatsCounter()
        {
        }
    }

    public static interface StatsCounter
    {

        public abstract void recordHits(int i);

        public abstract void recordMisses(int i);

        public abstract void recordLoadSuccess(long l);

        public abstract void recordLoadException(long l);

        public abstract void recordEviction();

        public abstract CacheStats snapshot();
    }


    protected AbstractCache()
    {
    }

    public Object get(Object key, Callable valueLoader)
        throws ExecutionException
    {
        throw new UnsupportedOperationException();
    }

    public ImmutableMap getAllPresent(Iterable keys)
    {
        Map result = Maps.newLinkedHashMap();
        Iterator iterator = keys.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Object key = iterator.next();
            if(!result.containsKey(key))
            {
                Object castKey = key;
                Object value = getIfPresent(key);
                if(value != null)
                    result.put(castKey, value);
            }
        } while(true);
        return ImmutableMap.copyOf(result);
    }

    public void put(Object key, Object value)
    {
        throw new UnsupportedOperationException();
    }

    public void putAll(Map m)
    {
        java.util.Map.Entry entry;
        for(Iterator iterator = m.entrySet().iterator(); iterator.hasNext(); put(entry.getKey(), entry.getValue()))
            entry = (java.util.Map.Entry)iterator.next();

    }

    public void cleanUp()
    {
    }

    public long size()
    {
        throw new UnsupportedOperationException();
    }

    public void invalidate(Object key)
    {
        throw new UnsupportedOperationException();
    }

    public void invalidateAll(Iterable keys)
    {
        Object key;
        for(Iterator iterator = keys.iterator(); iterator.hasNext(); invalidate(key))
            key = iterator.next();

    }

    public void invalidateAll()
    {
        throw new UnsupportedOperationException();
    }

    public CacheStats stats()
    {
        throw new UnsupportedOperationException();
    }

    public ConcurrentMap asMap()
    {
        throw new UnsupportedOperationException();
    }
}
