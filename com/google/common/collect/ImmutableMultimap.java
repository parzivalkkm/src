// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutableMultimap.java

package com.google.common.collect;

import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.util.*;

// Referenced classes of package com.google.common.collect:
//            BaseImmutableMultimap, ImmutableCollection, ImmutableMultiset, ImmutableListMultimap, 
//            ImmutableMap, Multimap, ImmutableSet, UnmodifiableIterator, 
//            Multiset, ImmutableList, Multisets, Serialization, 
//            Platform, CollectPreconditions, Iterables, Ordering, 
//            Iterators, Maps

public abstract class ImmutableMultimap extends BaseImmutableMultimap
    implements Serializable
{
    private static final class Values extends ImmutableCollection
    {

        public boolean contains(Object object)
        {
            return multimap.containsValue(object);
        }

        public UnmodifiableIterator iterator()
        {
            return multimap.valueIterator();
        }

        int copyIntoArray(Object dst[], int offset)
        {
            for(UnmodifiableIterator unmodifiableiterator = multimap.map.values().iterator(); unmodifiableiterator.hasNext();)
            {
                ImmutableCollection valueCollection = (ImmutableCollection)unmodifiableiterator.next();
                offset = valueCollection.copyIntoArray(dst, offset);
            }

            return offset;
        }

        public int size()
        {
            return multimap.size();
        }

        boolean isPartialView()
        {
            return true;
        }

        public volatile Iterator iterator()
        {
            return iterator();
        }

        private final transient ImmutableMultimap multimap;
        private static final long serialVersionUID = 0L;

        Values(ImmutableMultimap multimap)
        {
            this.multimap = multimap;
        }
    }

    private static final class KeysSerializedForm
        implements Serializable
    {

        Object readResolve()
        {
            return multimap.keys();
        }

        final ImmutableMultimap multimap;

        KeysSerializedForm(ImmutableMultimap multimap)
        {
            this.multimap = multimap;
        }
    }

    class Keys extends ImmutableMultiset
    {

        public boolean contains(Object object)
        {
            return containsKey(object);
        }

        public int count(Object element)
        {
            Collection values = (Collection)map.get(element);
            return values != null ? values.size() : 0;
        }

        public ImmutableSet elementSet()
        {
            return keySet();
        }

        public int size()
        {
            return ImmutableMultimap.this.size();
        }

        Multiset.Entry getEntry(int index)
        {
            java.util.Map.Entry entry = (java.util.Map.Entry)map.entrySet().asList().get(index);
            return Multisets.immutableEntry(entry.getKey(), ((Collection)entry.getValue()).size());
        }

        boolean isPartialView()
        {
            return true;
        }

        Object writeReplace()
        {
            return new KeysSerializedForm(ImmutableMultimap.this);
        }

        public volatile Set elementSet()
        {
            return elementSet();
        }

        final ImmutableMultimap this$0;

        Keys()
        {
            this.this$0 = ImmutableMultimap.this;
            super();
        }
    }

    private static class EntryCollection extends ImmutableCollection
    {

        public UnmodifiableIterator iterator()
        {
            return multimap.entryIterator();
        }

        boolean isPartialView()
        {
            return multimap.isPartialView();
        }

        public int size()
        {
            return multimap.size();
        }

        public boolean contains(Object object)
        {
            if(object instanceof java.util.Map.Entry)
            {
                java.util.Map.Entry entry = (java.util.Map.Entry)object;
                return multimap.containsEntry(entry.getKey(), entry.getValue());
            } else
            {
                return false;
            }
        }

        public volatile Iterator iterator()
        {
            return iterator();
        }

        final ImmutableMultimap multimap;
        private static final long serialVersionUID = 0L;

        EntryCollection(ImmutableMultimap multimap)
        {
            this.multimap = multimap;
        }
    }

    static class FieldSettersHolder
    {

        static final Serialization.FieldSetter MAP_FIELD_SETTER = Serialization.getFieldSetter(com/google/common/collect/ImmutableMultimap, "map");
        static final Serialization.FieldSetter SIZE_FIELD_SETTER = Serialization.getFieldSetter(com/google/common/collect/ImmutableMultimap, "size");


        FieldSettersHolder()
        {
        }
    }

    public static class Builder
    {

        Collection newMutableValueCollection()
        {
            return new ArrayList();
        }

        public Builder put(Object key, Object value)
        {
            CollectPreconditions.checkEntryNotNull(key, value);
            Collection valueCollection = (Collection)builderMap.get(key);
            if(valueCollection == null)
                builderMap.put(key, valueCollection = newMutableValueCollection());
            valueCollection.add(value);
            return this;
        }

        public Builder put(java.util.Map.Entry entry)
        {
            return put(entry.getKey(), entry.getValue());
        }

        public Builder putAll(Iterable entries)
        {
            java.util.Map.Entry entry;
            for(Iterator iterator = entries.iterator(); iterator.hasNext(); put(entry))
                entry = (java.util.Map.Entry)iterator.next();

            return this;
        }

        public Builder putAll(Object key, Iterable values)
        {
            if(key == null)
                throw new NullPointerException((new StringBuilder()).append("null key in entry: null=").append(Iterables.toString(values)).toString());
            Collection valueCollection = (Collection)builderMap.get(key);
            if(valueCollection != null)
            {
                Object value;
                for(Iterator iterator = values.iterator(); iterator.hasNext(); valueCollection.add(value))
                {
                    value = iterator.next();
                    CollectPreconditions.checkEntryNotNull(key, value);
                }

                return this;
            }
            Iterator valuesItr = values.iterator();
            if(!valuesItr.hasNext())
                return this;
            valueCollection = newMutableValueCollection();
            Object value;
            for(; valuesItr.hasNext(); valueCollection.add(value))
            {
                value = valuesItr.next();
                CollectPreconditions.checkEntryNotNull(key, value);
            }

            builderMap.put(key, valueCollection);
            return this;
        }

        public transient Builder putAll(Object key, Object values[])
        {
            return putAll(key, ((Iterable) (Arrays.asList(values))));
        }

        public Builder putAll(Multimap multimap)
        {
            java.util.Map.Entry entry;
            for(Iterator iterator = multimap.asMap().entrySet().iterator(); iterator.hasNext(); putAll(entry.getKey(), (Iterable)entry.getValue()))
                entry = (java.util.Map.Entry)iterator.next();

            return this;
        }

        public Builder orderKeysBy(Comparator keyComparator)
        {
            this.keyComparator = (Comparator)Preconditions.checkNotNull(keyComparator);
            return this;
        }

        public Builder orderValuesBy(Comparator valueComparator)
        {
            this.valueComparator = (Comparator)Preconditions.checkNotNull(valueComparator);
            return this;
        }

        Builder combine(Builder other)
        {
            java.util.Map.Entry entry;
            for(Iterator iterator = other.builderMap.entrySet().iterator(); iterator.hasNext(); putAll(entry.getKey(), (Iterable)entry.getValue()))
                entry = (java.util.Map.Entry)iterator.next();

            return this;
        }

        public ImmutableMultimap build()
        {
            Collection mapEntries = builderMap.entrySet();
            if(keyComparator != null)
                mapEntries = Ordering.from(keyComparator).onKeys().immutableSortedCopy(mapEntries);
            return ImmutableListMultimap.fromMapEntries(mapEntries, valueComparator);
        }

        Map builderMap;
        Comparator keyComparator;
        Comparator valueComparator;

        public Builder()
        {
            builderMap = Platform.preservesInsertionOrderOnPutsMap();
        }
    }


    public static ImmutableMultimap of()
    {
        return ImmutableListMultimap.of();
    }

    public static ImmutableMultimap of(Object k1, Object v1)
    {
        return ImmutableListMultimap.of(k1, v1);
    }

    public static ImmutableMultimap of(Object k1, Object v1, Object k2, Object v2)
    {
        return ImmutableListMultimap.of(k1, v1, k2, v2);
    }

    public static ImmutableMultimap of(Object k1, Object v1, Object k2, Object v2, Object k3, Object v3)
    {
        return ImmutableListMultimap.of(k1, v1, k2, v2, k3, v3);
    }

    public static ImmutableMultimap of(Object k1, Object v1, Object k2, Object v2, Object k3, Object v3, Object k4, Object v4)
    {
        return ImmutableListMultimap.of(k1, v1, k2, v2, k3, v3, k4, v4);
    }

    public static ImmutableMultimap of(Object k1, Object v1, Object k2, Object v2, Object k3, Object v3, Object k4, Object v4, 
            Object k5, Object v5)
    {
        return ImmutableListMultimap.of(k1, v1, k2, v2, k3, v3, k4, v4, k5, v5);
    }

    public static Builder builder()
    {
        return new Builder();
    }

    public static ImmutableMultimap copyOf(Multimap multimap)
    {
        if(multimap instanceof ImmutableMultimap)
        {
            ImmutableMultimap kvMultimap = (ImmutableMultimap)multimap;
            if(!kvMultimap.isPartialView())
                return kvMultimap;
        }
        return ImmutableListMultimap.copyOf(multimap);
    }

    public static ImmutableMultimap copyOf(Iterable entries)
    {
        return ImmutableListMultimap.copyOf(entries);
    }

    ImmutableMultimap(ImmutableMap map, int size)
    {
        this.map = map;
        this.size = size;
    }

    /**
     * @deprecated Method removeAll is deprecated
     */

    public ImmutableCollection removeAll(Object key)
    {
        throw new UnsupportedOperationException();
    }

    /**
     * @deprecated Method replaceValues is deprecated
     */

    public ImmutableCollection replaceValues(Object key, Iterable values)
    {
        throw new UnsupportedOperationException();
    }

    /**
     * @deprecated Method clear is deprecated
     */

    public void clear()
    {
        throw new UnsupportedOperationException();
    }

    public abstract ImmutableCollection get(Object obj);

    public abstract ImmutableMultimap inverse();

    /**
     * @deprecated Method put is deprecated
     */

    public boolean put(Object key, Object value)
    {
        throw new UnsupportedOperationException();
    }

    /**
     * @deprecated Method putAll is deprecated
     */

    public boolean putAll(Object key, Iterable values)
    {
        throw new UnsupportedOperationException();
    }

    /**
     * @deprecated Method putAll is deprecated
     */

    public boolean putAll(Multimap multimap)
    {
        throw new UnsupportedOperationException();
    }

    /**
     * @deprecated Method remove is deprecated
     */

    public boolean remove(Object key, Object value)
    {
        throw new UnsupportedOperationException();
    }

    boolean isPartialView()
    {
        return map.isPartialView();
    }

    public boolean containsKey(Object key)
    {
        return map.containsKey(key);
    }

    public boolean containsValue(Object value)
    {
        return value != null && super.containsValue(value);
    }

    public int size()
    {
        return size;
    }

    public ImmutableSet keySet()
    {
        return map.keySet();
    }

    Set createKeySet()
    {
        throw new AssertionError("unreachable");
    }

    public ImmutableMap asMap()
    {
        return map;
    }

    Map createAsMap()
    {
        throw new AssertionError("should never be called");
    }

    public ImmutableCollection entries()
    {
        return (ImmutableCollection)super.entries();
    }

    ImmutableCollection createEntries()
    {
        return new EntryCollection(this);
    }

    UnmodifiableIterator entryIterator()
    {
        return new UnmodifiableIterator() {

            public boolean hasNext()
            {
                return valueItr.hasNext() || asMapItr.hasNext();
            }

            public java.util.Map.Entry next()
            {
                if(!valueItr.hasNext())
                {
                    java.util.Map.Entry entry = (java.util.Map.Entry)asMapItr.next();
                    currentKey = entry.getKey();
                    valueItr = ((ImmutableCollection)entry.getValue()).iterator();
                }
                return Maps.immutableEntry(currentKey, valueItr.next());
            }

            public volatile Object next()
            {
                return next();
            }

            final Iterator asMapItr;
            Object currentKey;
            Iterator valueItr;
            final ImmutableMultimap this$0;

            
            {
                this.this$0 = ImmutableMultimap.this;
                super();
                asMapItr = map.entrySet().iterator();
                currentKey = null;
                valueItr = Iterators.emptyIterator();
            }
        }
;
    }

    public ImmutableMultiset keys()
    {
        return (ImmutableMultiset)super.keys();
    }

    ImmutableMultiset createKeys()
    {
        return new Keys();
    }

    public ImmutableCollection values()
    {
        return (ImmutableCollection)super.values();
    }

    ImmutableCollection createValues()
    {
        return new Values(this);
    }

    UnmodifiableIterator valueIterator()
    {
        return new UnmodifiableIterator() {

            public boolean hasNext()
            {
                return valueItr.hasNext() || valueCollectionItr.hasNext();
            }

            public Object next()
            {
                if(!valueItr.hasNext())
                    valueItr = ((ImmutableCollection)valueCollectionItr.next()).iterator();
                return valueItr.next();
            }

            Iterator valueCollectionItr;
            Iterator valueItr;
            final ImmutableMultimap this$0;

            
            {
                this.this$0 = ImmutableMultimap.this;
                super();
                valueCollectionItr = map.values().iterator();
                valueItr = Iterators.emptyIterator();
            }
        }
;
    }

    public volatile String toString()
    {
        return super.toString();
    }

    public volatile int hashCode()
    {
        return super.hashCode();
    }

    public volatile boolean equals(Object obj)
    {
        return super.equals(obj);
    }

    public volatile Map asMap()
    {
        return asMap();
    }

    volatile Iterator valueIterator()
    {
        return valueIterator();
    }

    volatile Collection createValues()
    {
        return createValues();
    }

    public volatile Collection values()
    {
        return values();
    }

    volatile Multiset createKeys()
    {
        return createKeys();
    }

    public volatile Multiset keys()
    {
        return keys();
    }

    public volatile Set keySet()
    {
        return keySet();
    }

    volatile Iterator entryIterator()
    {
        return entryIterator();
    }

    volatile Collection createEntries()
    {
        return createEntries();
    }

    public volatile Collection entries()
    {
        return entries();
    }

    public volatile Collection replaceValues(Object obj, Iterable iterable)
    {
        return replaceValues(obj, iterable);
    }

    public volatile boolean containsEntry(Object obj, Object obj1)
    {
        return super.containsEntry(obj, obj1);
    }

    public volatile boolean isEmpty()
    {
        return super.isEmpty();
    }

    public volatile Collection get(Object obj)
    {
        return get(obj);
    }

    public volatile Collection removeAll(Object obj)
    {
        return removeAll(obj);
    }

    final transient ImmutableMap map;
    final transient int size;
    private static final long serialVersionUID = 0L;
}
