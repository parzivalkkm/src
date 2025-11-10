// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractSetMultimap.java

package com.google.common.collect;

import java.util.*;

// Referenced classes of package com.google.common.collect:
//            AbstractMapBasedMultimap, SetMultimap

abstract class AbstractSetMultimap extends AbstractMapBasedMultimap
    implements SetMultimap
{

    protected AbstractSetMultimap(Map map)
    {
        super(map);
    }

    abstract Set createCollection();

    Set createUnmodifiableEmptyCollection()
    {
        return Collections.emptySet();
    }

    Collection unmodifiableCollectionSubclass(Collection collection)
    {
        return Collections.unmodifiableSet((Set)collection);
    }

    Collection wrapCollection(Object key, Collection collection)
    {
        return new AbstractMapBasedMultimap.WrappedSet(this, key, (Set)collection);
    }

    public Set get(Object key)
    {
        return (Set)super.get(key);
    }

    public Set entries()
    {
        return (Set)super.entries();
    }

    public Set removeAll(Object key)
    {
        return (Set)super.removeAll(key);
    }

    public Set replaceValues(Object key, Iterable values)
    {
        return (Set)super.replaceValues(key, values);
    }

    public Map asMap()
    {
        return super.asMap();
    }

    public boolean put(Object key, Object value)
    {
        return super.put(key, value);
    }

    public boolean equals(Object object)
    {
        return super.equals(object);
    }

    public volatile Collection entries()
    {
        return entries();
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

    private static final long serialVersionUID = 0x67226fd4cd0928d8L;
}
