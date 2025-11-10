// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FilteredMultimapValues.java

package com.google.common.collect;

import com.google.common.base.*;
import java.util.*;

// Referenced classes of package com.google.common.collect:
//            FilteredMultimap, Maps, Multimap, Iterables

final class FilteredMultimapValues extends AbstractCollection
{

    FilteredMultimapValues(FilteredMultimap multimap)
    {
        this.multimap = (FilteredMultimap)Preconditions.checkNotNull(multimap);
    }

    public Iterator iterator()
    {
        return Maps.valueIterator(multimap.entries().iterator());
    }

    public boolean contains(Object o)
    {
        return multimap.containsValue(o);
    }

    public int size()
    {
        return multimap.size();
    }

    public boolean remove(Object o)
    {
        Predicate entryPredicate = multimap.entryPredicate();
        for(Iterator unfilteredItr = multimap.unfiltered().entries().iterator(); unfilteredItr.hasNext();)
        {
            java.util.Map.Entry entry = (java.util.Map.Entry)unfilteredItr.next();
            if(entryPredicate.apply(entry) && Objects.equal(entry.getValue(), o))
            {
                unfilteredItr.remove();
                return true;
            }
        }

        return false;
    }

    public boolean removeAll(Collection c)
    {
        return Iterables.removeIf(multimap.unfiltered().entries(), Predicates.and(multimap.entryPredicate(), Maps.valuePredicateOnEntries(Predicates.in(c))));
    }

    public boolean retainAll(Collection c)
    {
        return Iterables.removeIf(multimap.unfiltered().entries(), Predicates.and(multimap.entryPredicate(), Maps.valuePredicateOnEntries(Predicates.not(Predicates.in(c)))));
    }

    public void clear()
    {
        multimap.clear();
    }

    private final FilteredMultimap multimap;
}
