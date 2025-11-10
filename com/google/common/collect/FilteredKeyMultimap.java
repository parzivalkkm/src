// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FilteredKeyMultimap.java

package com.google.common.collect;

import com.google.common.base.Preconditions;
import com.google.common.base.Predicate;
import java.util.*;

// Referenced classes of package com.google.common.collect:
//            AbstractMultimap, Multimap, SetMultimap, FilteredMultimapValues, 
//            FilteredMultimap, Maps, ImmutableSet, ImmutableList, 
//            Sets, Multisets, Multiset, ForwardingCollection, 
//            Collections2, ForwardingList, ForwardingSet

class FilteredKeyMultimap extends AbstractMultimap
    implements FilteredMultimap
{
    class Entries extends ForwardingCollection
    {

        protected Collection _mthdelegate()
        {
            return Collections2.filter(unfiltered.entries(), entryPredicate());
        }

        public boolean remove(Object o)
        {
            if(o instanceof java.util.Map.Entry)
            {
                java.util.Map.Entry entry = (java.util.Map.Entry)o;
                if(unfiltered.containsKey(entry.getKey()) && keyPredicate.apply(entry.getKey()))
                    return unfiltered.remove(entry.getKey(), entry.getValue());
            }
            return false;
        }

        protected volatile Object _mthdelegate()
        {
            return _mthdelegate();
        }

        final FilteredKeyMultimap this$0;

        Entries()
        {
            this.this$0 = FilteredKeyMultimap.this;
            super();
        }
    }

    static class AddRejectingList extends ForwardingList
    {

        public boolean add(Object v)
        {
            add(0, v);
            return true;
        }

        public void add(int index, Object element)
        {
            Preconditions.checkPositionIndex(index, 0);
            throw new IllegalArgumentException((new StringBuilder()).append("Key does not satisfy predicate: ").append(key).toString());
        }

        public boolean addAll(Collection collection)
        {
            addAll(0, collection);
            return true;
        }

        public boolean addAll(int index, Collection elements)
        {
            Preconditions.checkNotNull(elements);
            Preconditions.checkPositionIndex(index, 0);
            throw new IllegalArgumentException((new StringBuilder()).append("Key does not satisfy predicate: ").append(key).toString());
        }

        protected List _mthdelegate()
        {
            return Collections.emptyList();
        }

        protected volatile Collection _mthdelegate()
        {
            return _mthdelegate();
        }

        protected volatile Object _mthdelegate()
        {
            return _mthdelegate();
        }

        final Object key;

        AddRejectingList(Object key)
        {
            this.key = key;
        }
    }

    static class AddRejectingSet extends ForwardingSet
    {

        public boolean add(Object element)
        {
            throw new IllegalArgumentException((new StringBuilder()).append("Key does not satisfy predicate: ").append(key).toString());
        }

        public boolean addAll(Collection collection)
        {
            Preconditions.checkNotNull(collection);
            throw new IllegalArgumentException((new StringBuilder()).append("Key does not satisfy predicate: ").append(key).toString());
        }

        protected Set _mthdelegate()
        {
            return Collections.emptySet();
        }

        protected volatile Collection _mthdelegate()
        {
            return _mthdelegate();
        }

        protected volatile Object _mthdelegate()
        {
            return _mthdelegate();
        }

        final Object key;

        AddRejectingSet(Object key)
        {
            this.key = key;
        }
    }


    FilteredKeyMultimap(Multimap unfiltered, Predicate keyPredicate)
    {
        this.unfiltered = (Multimap)Preconditions.checkNotNull(unfiltered);
        this.keyPredicate = (Predicate)Preconditions.checkNotNull(keyPredicate);
    }

    public Multimap unfiltered()
    {
        return unfiltered;
    }

    public Predicate entryPredicate()
    {
        return Maps.keyPredicateOnEntries(keyPredicate);
    }

    public int size()
    {
        int size = 0;
        for(Iterator iterator = asMap().values().iterator(); iterator.hasNext();)
        {
            Collection collection = (Collection)iterator.next();
            size += collection.size();
        }

        return size;
    }

    public boolean containsKey(Object key)
    {
        if(unfiltered.containsKey(key))
        {
            Object k = key;
            return keyPredicate.apply(k);
        } else
        {
            return false;
        }
    }

    public Collection removeAll(Object key)
    {
        return containsKey(key) ? unfiltered.removeAll(key) : unmodifiableEmptyCollection();
    }

    Collection unmodifiableEmptyCollection()
    {
        if(unfiltered instanceof SetMultimap)
            return ImmutableSet.of();
        else
            return ImmutableList.of();
    }

    public void clear()
    {
        keySet().clear();
    }

    Set createKeySet()
    {
        return Sets.filter(unfiltered.keySet(), keyPredicate);
    }

    public Collection get(Object key)
    {
        if(keyPredicate.apply(key))
            return unfiltered.get(key);
        if(unfiltered instanceof SetMultimap)
            return new AddRejectingSet(key);
        else
            return new AddRejectingList(key);
    }

    Iterator entryIterator()
    {
        throw new AssertionError("should never be called");
    }

    Collection createEntries()
    {
        return new Entries();
    }

    Collection createValues()
    {
        return new FilteredMultimapValues(this);
    }

    Map createAsMap()
    {
        return Maps.filterKeys(unfiltered.asMap(), keyPredicate);
    }

    Multiset createKeys()
    {
        return Multisets.filter(unfiltered.keys(), keyPredicate);
    }

    final Multimap unfiltered;
    final Predicate keyPredicate;
}
