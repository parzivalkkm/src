// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ForwardingSortedSetMultimap.java

package com.google.common.collect;

import java.util.*;

// Referenced classes of package com.google.common.collect:
//            ForwardingSetMultimap, SortedSetMultimap, SetMultimap, Multimap

public abstract class ForwardingSortedSetMultimap extends ForwardingSetMultimap
    implements SortedSetMultimap
{

    protected ForwardingSortedSetMultimap()
    {
    }

    protected abstract SortedSetMultimap _mthdelegate();

    public SortedSet get(Object key)
    {
        return _mthdelegate().get(key);
    }

    public SortedSet removeAll(Object key)
    {
        return _mthdelegate().removeAll(key);
    }

    public SortedSet replaceValues(Object key, Iterable values)
    {
        return _mthdelegate().replaceValues(key, values);
    }

    public Comparator valueComparator()
    {
        return _mthdelegate().valueComparator();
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

    protected volatile SetMultimap _mthdelegate()
    {
        return _mthdelegate();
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

    protected volatile Multimap _mthdelegate()
    {
        return _mthdelegate();
    }

    protected volatile Object _mthdelegate()
    {
        return _mthdelegate();
    }
}
