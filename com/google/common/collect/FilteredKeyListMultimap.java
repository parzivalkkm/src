// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FilteredKeyListMultimap.java

package com.google.common.collect;

import com.google.common.base.Predicate;
import java.util.Collection;
import java.util.List;

// Referenced classes of package com.google.common.collect:
//            FilteredKeyMultimap, ListMultimap, Multimap

final class FilteredKeyListMultimap extends FilteredKeyMultimap
    implements ListMultimap
{

    FilteredKeyListMultimap(ListMultimap unfiltered, Predicate keyPredicate)
    {
        super(unfiltered, keyPredicate);
    }

    public ListMultimap unfiltered()
    {
        return (ListMultimap)super.unfiltered();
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

    public volatile Collection replaceValues(Object obj, Iterable iterable)
    {
        return replaceValues(obj, iterable);
    }
}
