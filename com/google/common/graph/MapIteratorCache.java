// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MapIteratorCache.java

package com.google.common.graph;

import com.google.common.base.Preconditions;
import com.google.common.collect.UnmodifiableIterator;
import java.util.*;

class MapIteratorCache
{

    MapIteratorCache(Map backingMap)
    {
        this.backingMap = (Map)Preconditions.checkNotNull(backingMap);
    }

    public Object put(Object key, Object value)
    {
        clearCache();
        return backingMap.put(key, value);
    }

    public Object remove(Object key)
    {
        clearCache();
        return backingMap.remove(key);
    }

    public void clear()
    {
        clearCache();
        backingMap.clear();
    }

    public Object get(Object key)
    {
        Object value = getIfCached(key);
        return value == null ? getWithoutCaching(key) : value;
    }

    public final Object getWithoutCaching(Object key)
    {
        return backingMap.get(key);
    }

    public final boolean containsKey(Object key)
    {
        return getIfCached(key) != null || backingMap.containsKey(key);
    }

    public final Set unmodifiableKeySet()
    {
        return new AbstractSet() {

            public UnmodifiableIterator iterator()
            {
                final Iterator entryIterator = backingMap.entrySet().iterator();
                return new UnmodifiableIterator() {

                    public boolean hasNext()
                    {
                        return entryIterator.hasNext();
                    }

                    public Object next()
                    {
                        java.util.Map.Entry entry = (java.util.Map.Entry)entryIterator.next();
                        entrySetCache = entry;
                        return entry.getKey();
                    }

                    final Iterator val$entryIterator;
                    final _cls1 this$1;

                    
                    {
                        this.this$1 = _cls1.this;
                        entryIterator = iterator1;
                        super();
                    }
                }
;
            }

            public int size()
            {
                return backingMap.size();
            }

            public boolean contains(Object key)
            {
                return containsKey(key);
            }

            public volatile Iterator iterator()
            {
                return iterator();
            }

            final MapIteratorCache this$0;

            
            {
                this.this$0 = MapIteratorCache.this;
                super();
            }
        }
;
    }

    protected Object getIfCached(Object key)
    {
        java.util.Map.Entry entry = entrySetCache;
        if(entry != null && entry.getKey() == key)
            return entry.getValue();
        else
            return null;
    }

    protected void clearCache()
    {
        entrySetCache = null;
    }

    private final Map backingMap;
    private transient java.util.Map.Entry entrySetCache;


}
