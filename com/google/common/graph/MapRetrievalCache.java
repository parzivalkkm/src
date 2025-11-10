// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MapRetrievalCache.java

package com.google.common.graph;

import java.util.Map;

// Referenced classes of package com.google.common.graph:
//            MapIteratorCache

class MapRetrievalCache extends MapIteratorCache
{
    private static final class CacheEntry
    {

        final Object key;
        final Object value;

        CacheEntry(Object key, Object value)
        {
            this.key = key;
            this.value = value;
        }
    }


    MapRetrievalCache(Map backingMap)
    {
        super(backingMap);
    }

    public Object get(Object key)
    {
        Object value = getIfCached(key);
        if(value != null)
            return value;
        value = getWithoutCaching(key);
        if(value != null)
            addToCache(key, value);
        return value;
    }

    protected Object getIfCached(Object key)
    {
        Object value = super.getIfCached(key);
        if(value != null)
            return value;
        CacheEntry entry = cacheEntry1;
        if(entry != null && entry.key == key)
            return entry.value;
        entry = cacheEntry2;
        if(entry != null && entry.key == key)
        {
            addToCache(entry);
            return entry.value;
        } else
        {
            return null;
        }
    }

    protected void clearCache()
    {
        super.clearCache();
        cacheEntry1 = null;
        cacheEntry2 = null;
    }

    private void addToCache(Object key, Object value)
    {
        addToCache(new CacheEntry(key, value));
    }

    private void addToCache(CacheEntry entry)
    {
        cacheEntry2 = cacheEntry1;
        cacheEntry1 = entry;
    }

    private transient CacheEntry cacheEntry1;
    private transient CacheEntry cacheEntry2;
}
