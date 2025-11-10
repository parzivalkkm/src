// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FilteredKeySetMultimap.java

package com.google.common.collect;

import com.google.common.base.Predicate;
import java.util.*;

// Referenced classes of package com.google.common.collect:
//            FilteredKeyMultimap, SetMultimap, FilteredSetMultimap, Multimap, 
//            Sets

final class FilteredKeySetMultimap extends FilteredKeyMultimap
    implements FilteredSetMultimap
{
    class EntrySet extends FilteredKeyMultimap.Entries
        implements Set
    {

        public int hashCode()
        {
            return Sets.hashCodeImpl(this);
        }

        public boolean equals(Object o)
        {
            return Sets.equalsImpl(this, o);
        }

        final FilteredKeySetMultimap this$0;

        EntrySet()
        {
            this.this$0 = FilteredKeySetMultimap.this;
            super(FilteredKeySetMultimap.this);
        }
    }


    FilteredKeySetMultimap(SetMultimap unfiltered, Predicate keyPredicate)
    {
        super(unfiltered, keyPredicate);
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

    public Set entries()
    {
        return (Set)super.entries();
    }

    Set createEntries()
    {
        return new EntrySet();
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
