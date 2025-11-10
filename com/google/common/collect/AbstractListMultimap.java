// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractListMultimap.java

package com.google.common.collect;

import java.util.*;

// Referenced classes of package com.google.common.collect:
//            AbstractMapBasedMultimap, ListMultimap

abstract class AbstractListMultimap extends AbstractMapBasedMultimap
    implements ListMultimap
{

    protected AbstractListMultimap(Map map)
    {
        super(map);
    }

    abstract List createCollection();

    List createUnmodifiableEmptyCollection()
    {
        return Collections.emptyList();
    }

    Collection unmodifiableCollectionSubclass(Collection collection)
    {
        return Collections.unmodifiableList((List)collection);
    }

    Collection wrapCollection(Object key, Collection collection)
    {
        return wrapList(key, (List)collection, null);
    }

    public List get(Object key)
    {
        return (List)super.get(key);
    }

    public List removeAll(Object key)
    {
        return (List)super.removeAll(key);
    }

    public List replaceValues(Object key, Iterable values)
    {
        return (List)super.replaceValues(key, values);
    }

    public boolean put(Object key, Object value)
    {
        return super.put(key, value);
    }

    public Map asMap()
    {
        return super.asMap();
    }

    public boolean equals(Object object)
    {
        return super.equals(object);
    }

    public volatile Collection get(Object obj)
    {
        return get(obj);
    }

    public volatile Collection removeAll(Object obj)
    {
        return removeAll(obj);
    }

    public volatile Collection replaceValues(Object obj, Iterable iterable)
    {
        return replaceValues(obj, iterable);
    }

    volatile Collection createCollection()
    {
        return createCollection();
    }

    volatile Collection createUnmodifiableEmptyCollection()
    {
        return createUnmodifiableEmptyCollection();
    }

    private static final long serialVersionUID = 0x5b6e85fc5d362ea5L;
}
