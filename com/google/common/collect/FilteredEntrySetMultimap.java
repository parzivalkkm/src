// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FilteredEntrySetMultimap.java

package com.google.common.collect;

import com.google.common.base.Predicate;
import java.util.*;

// Referenced classes of package com.google.common.collect:
//            FilteredEntryMultimap, SetMultimap, FilteredSetMultimap, Sets, 
//            Multimap

final class FilteredEntrySetMultimap extends FilteredEntryMultimap
    implements FilteredSetMultimap
{

    FilteredEntrySetMultimap(SetMultimap unfiltered, Predicate predicate)
    {
        super(unfiltered, predicate);
    }

    public SetMultimap unfiltered()
    {
        return (SetMultimap)unfiltered;
    }

    public Set get(Object key)
    {
        return (Set)super.get(key);
    }

    public Set removeAll(Object key)
    {
        return (Set)super.removeAll(key);
    }

    public Set replaceValues(Object key, Iterable values)
    {
        return (Set)super.replaceValues(key, values);
    }

    Set createEntries()
    {
        return Sets.filter(unfiltered().entries(), entryPredicate());
    }

    public Set entries()
    {
        return (Set)super.entries();
    }

    volatile Collection createEntries()
    {
        return createEntries();
    }

    public volatile Collection get(Object obj)
    {
        return get(obj);
    }

    public volatile Collection removeAll(Object obj)
    {
        return removeAll(obj);
    }

    public volatile Multimap unfiltered()
    {
        return unfiltered();
    }

    public volatile Collection entries()
    {
        return entries();
    }

    public volatile Collection replaceValues(Object obj, Iterable iterable)
    {
        return replaceValues(obj, iterable);
    }
}
