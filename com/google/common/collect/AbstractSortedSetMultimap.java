// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractSortedSetMultimap.java

package com.google.common.collect;

import java.util.*;

// Referenced classes of package com.google.common.collect:
//            AbstractSetMultimap, SortedSetMultimap, Sets, AbstractMapBasedMultimap

abstract class AbstractSortedSetMultimap extends AbstractSetMultimap
    implements SortedSetMultimap
{

    protected AbstractSortedSetMultimap(Map map)
    {
        super(map);
    }

    abstract SortedSet createCollection();

    SortedSet createUnmodifiableEmptyCollection()
    {
        return unmodifiableCollectionSubclass(createCollection());
    }

    SortedSet unmodifiableCollectionSubclass(Collection collection)
    {
        if(collection instanceof NavigableSet)
            return Sets.unmodifiableNavigableSet((NavigableSet)collection);
        else
            return Collections.unmodifiableSortedSet((SortedSet)collection);
    }

    Collection wrapCollection(Object key, Collection collection)
    {
        if(collection instanceof NavigableSet)
            return new AbstractMapBasedMultimap.WrappedNavigableSet(this, key, (NavigableSet)collection, null);
        else
            return new AbstractMapBasedMultimap.WrappedSortedSet(this, key, (SortedSet)collection, null);
    }

    public SortedSet get(Object key)
    {
        return (SortedSet)super.get(key);
    }

    public SortedSet removeAll(Object key)
    {
        return (SortedSet)super.removeAll(key);
    }

    public SortedSet replaceValues(Object key, Iterable values)
    {
        return (SortedSet)super.replaceValues(key, values);
    }

    public Map asMap()
    {
        return super.asMap();
    }

    public Collection values()
    {
        return super.values();
    }

    public volatile Set replaceValues(Object obj, Iterable iterable)
    {
        return replaceValues(obj, iterable);
    }

    public volatile Set removeAll(Object obj)
    {
        return removeAll(obj);
    }

    public volatile Set get(Object obj)
    {
        return get(obj);
    }

    volatile Collection unmodifiableCollectionSubclass(Collection collection)
    {
        return unmodifiableCollectionSubclass(collection);
    }

    volatile Set createUnmodifiableEmptyCollection()
    {
        return createUnmodifiableEmptyCollection();
    }

    volatile Set createCollection()
    {
        return createCollection();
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

    private static final long serialVersionUID = 0x5faae81de71c4a4L;
}
