// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractMultimap.java

package com.google.common.collect;

import com.google.common.base.Preconditions;
import java.util.*;

// Referenced classes of package com.google.common.collect:
//            Multimap, Multiset, Iterators, Maps, 
//            Multimaps, Sets

abstract class AbstractMultimap
    implements Multimap
{
    class Values extends AbstractCollection
    {

        public Iterator iterator()
        {
            return valueIterator();
        }

        public int size()
        {
            return AbstractMultimap.this.size();
        }

        public boolean contains(Object o)
        {
            return containsValue(o);
        }

        public void clear()
        {
            AbstractMultimap.this.clear();
        }

        final AbstractMultimap this$0;

        Values()
        {
            this.this$0 = AbstractMultimap.this;
            super();
        }
    }

    class EntrySet extends Entries
        implements Set
    {

        public int hashCode()
        {
            return Sets.hashCodeImpl(this);
        }

        public boolean equals(Object obj)
        {
            return Sets.equalsImpl(this, obj);
        }

        final AbstractMultimap this$0;

        EntrySet()
        {
            this.this$0 = AbstractMultimap.this;
            super();
        }
    }

    class Entries extends Multimaps.Entries
    {

        Multimap multimap()
        {
            return AbstractMultimap.this;
        }

        public Iterator iterator()
        {
            return entryIterator();
        }

        final AbstractMultimap this$0;

        Entries()
        {
            this.this$0 = AbstractMultimap.this;
            super();
        }
    }


    AbstractMultimap()
    {
    }

    public boolean isEmpty()
    {
        return size() == 0;
    }

    public boolean containsValue(Object value)
    {
        for(Iterator iterator = asMap().values().iterator(); iterator.hasNext();)
        {
            Collection collection = (Collection)iterator.next();
            if(collection.contains(value))
                return true;
        }

        return false;
    }

    public boolean containsEntry(Object key, Object value)
    {
        Collection collection = (Collection)asMap().get(key);
        return collection != null && collection.contains(value);
    }

    public boolean remove(Object key, Object value)
    {
        Collection collection = (Collection)asMap().get(key);
        return collection != null && collection.remove(value);
    }

    public boolean put(Object key, Object value)
    {
        return get(key).add(value);
    }

    public boolean putAll(Object key, Iterable values)
    {
        Preconditions.checkNotNull(values);
        if(values instanceof Collection)
        {
            Collection valueCollection = (Collection)values;
            return !valueCollection.isEmpty() && get(key).addAll(valueCollection);
        } else
        {
            Iterator valueItr = values.iterator();
            return valueItr.hasNext() && Iterators.addAll(get(key), valueItr);
        }
    }

    public boolean putAll(Multimap multimap)
    {
        boolean changed = false;
        for(Iterator iterator = multimap.entries().iterator(); iterator.hasNext();)
        {
            java.util.Map.Entry entry = (java.util.Map.Entry)iterator.next();
            changed |= put(entry.getKey(), entry.getValue());
        }

        return changed;
    }

    public Collection replaceValues(Object key, Iterable values)
    {
        Preconditions.checkNotNull(values);
        Collection result = removeAll(key);
        putAll(key, values);
        return result;
    }

    public Collection entries()
    {
        Collection result = entries;
        return result != null ? result : (entries = createEntries());
    }

    abstract Collection createEntries();

    abstract Iterator entryIterator();

    public Set keySet()
    {
        Set result = keySet;
        return result != null ? result : (keySet = createKeySet());
    }

    abstract Set createKeySet();

    public Multiset keys()
    {
        Multiset result = keys;
        return result != null ? result : (keys = createKeys());
    }

    abstract Multiset createKeys();

    public Collection values()
    {
        Collection result = values;
        return result != null ? result : (values = createValues());
    }

    abstract Collection createValues();

    Iterator valueIterator()
    {
        return Maps.valueIterator(entries().iterator());
    }

    public Map asMap()
    {
        Map result = asMap;
        return result != null ? result : (asMap = createAsMap());
    }

    abstract Map createAsMap();

    public boolean equals(Object object)
    {
        return Multimaps.equalsImpl(this, object);
    }

    public int hashCode()
    {
        return asMap().hashCode();
    }

    public String toString()
    {
        return asMap().toString();
    }

    private transient Collection entries;
    private transient Set keySet;
    private transient Multiset keys;
    private transient Collection values;
    private transient Map asMap;
}
