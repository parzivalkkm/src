// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutableMap.java

package com.google.common.collect;

import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.util.*;

// Referenced classes of package com.google.common.collect:
//            ImmutableSetMultimap, ImmutableSet, ImmutableCollection, RegularImmutableMap, 
//            CollectPreconditions, Maps, Sets, UnmodifiableIterator, 
//            Ordering, ImmutableMapKeySet, ImmutableMapValues, ImmutableMapEntrySet, 
//            AbstractMapEntry

public abstract class ImmutableMap
    implements Map, Serializable
{
    static class SerializedForm
        implements Serializable
    {

        Object readResolve()
        {
            Builder builder = new Builder(keys.length);
            return createMap(builder);
        }

        Object createMap(Builder builder)
        {
            for(int i = 0; i < keys.length; i++)
                builder.put(keys[i], values[i]);

            return builder.build();
        }

        private final Object keys[];
        private final Object values[];
        private static final long serialVersionUID = 0L;

        SerializedForm(ImmutableMap map)
        {
            keys = new Object[map.size()];
            values = new Object[map.size()];
            int i = 0;
            for(UnmodifiableIterator unmodifiableiterator = map.entrySet().iterator(); unmodifiableiterator.hasNext();)
            {
                java.util.Map.Entry entry = (java.util.Map.Entry)unmodifiableiterator.next();
                keys[i] = entry.getKey();
                values[i] = entry.getValue();
                i++;
            }

        }
    }

    private final class MapViewOfValuesAsSingletonSets extends IteratorBasedImmutableMap
    {

        public int size()
        {
            return ImmutableMap.this.size();
        }

        ImmutableSet createKeySet()
        {
            return keySet();
        }

        public boolean containsKey(Object key)
        {
            return ImmutableMap.this.containsKey(key);
        }

        public ImmutableSet get(Object key)
        {
            Object outerValue = ImmutableMap.this.get(key);
            return outerValue != null ? ImmutableSet.of(outerValue) : null;
        }

        boolean isPartialView()
        {
            return ImmutableMap.this.isPartialView();
        }

        public int hashCode()
        {
            return ImmutableMap.this.hashCode();
        }

        boolean isHashCodeFast()
        {
            return ImmutableMap.this.isHashCodeFast();
        }

        UnmodifiableIterator entryIterator()
        {
            final Iterator backingIterator = entrySet().iterator();
            return new UnmodifiableIterator() {

                public boolean hasNext()
                {
                    return backingIterator.hasNext();
                }

                public java.util.Map.Entry next()
                {
                    final java.util.Map.Entry backingEntry = (java.util.Map.Entry)backingIterator.next();
                    return new AbstractMapEntry() {

                        public Object getKey()
                        {
                            return backingEntry.getKey();
                        }

                        public ImmutableSet getValue()
                        {
                            return ImmutableSet.of(backingEntry.getValue());
                        }

                        public volatile Object getValue()
                        {
                            return getValue();
                        }

                        final java.util.Map.Entry val$backingEntry;
                        final _cls1 this$2;

                        
                        {
                            this.this$2 = _cls1.this;
                            backingEntry = entry;
                            super();
                        }
                    }
;
                }

                public volatile Object next()
                {
                    return next();
                }

                final Iterator val$backingIterator;
                final MapViewOfValuesAsSingletonSets this$1;

                
                {
                    this.this$1 = MapViewOfValuesAsSingletonSets.this;
                    backingIterator = iterator;
                    super();
                }
            }
;
        }

        public volatile Object get(Object obj)
        {
            return get(obj);
        }

        final ImmutableMap this$0;

        private MapViewOfValuesAsSingletonSets()
        {
            this$0 = ImmutableMap.this;
            super();
        }

    }

    static abstract class IteratorBasedImmutableMap extends ImmutableMap
    {

        abstract UnmodifiableIterator entryIterator();

        ImmutableSet createKeySet()
        {
            return new ImmutableMapKeySet(this);
        }

        ImmutableSet createEntrySet()
        {
            class _cls1EntrySetImpl extends ImmutableMapEntrySet
            {

                ImmutableMap map()
                {
                    return IteratorBasedImmutableMap.this;
                }

                public UnmodifiableIterator iterator()
                {
                    return entryIterator();
                }

                public volatile Iterator iterator()
                {
                    return iterator();
                }

                final IteratorBasedImmutableMap this$0;

                _cls1EntrySetImpl()
                {
                    this.this$0 = IteratorBasedImmutableMap.this;
                    super();
                }
            }

            return new _cls1EntrySetImpl();
        }

        ImmutableCollection createValues()
        {
            return new ImmutableMapValues(this);
        }

        public volatile Set entrySet()
        {
            return entrySet();
        }

        public volatile Collection values()
        {
            return values();
        }

        public volatile Set keySet()
        {
            return keySet();
        }

        IteratorBasedImmutableMap()
        {
        }
    }

    public static class Builder
    {

        private void ensureCapacity(int minCapacity)
        {
            if(minCapacity * 2 > alternatingKeysAndValues.length)
            {
                alternatingKeysAndValues = Arrays.copyOf(alternatingKeysAndValues, ImmutableCollection.Builder.expandedCapacity(alternatingKeysAndValues.length, minCapacity * 2));
                entriesUsed = false;
            }
        }

        public Builder put(Object key, Object value)
        {
            ensureCapacity(size + 1);
            CollectPreconditions.checkEntryNotNull(key, value);
            alternatingKeysAndValues[2 * size] = key;
            alternatingKeysAndValues[2 * size + 1] = value;
            size++;
            return this;
        }

        public Builder put(java.util.Map.Entry entry)
        {
            return put(entry.getKey(), entry.getValue());
        }

        public Builder putAll(Map map)
        {
            return putAll(((Iterable) (map.entrySet())));
        }

        public Builder putAll(Iterable entries)
        {
            if(entries instanceof Collection)
                ensureCapacity(size + ((Collection)entries).size());
            java.util.Map.Entry entry;
            for(Iterator iterator = entries.iterator(); iterator.hasNext(); put(entry))
                entry = (java.util.Map.Entry)iterator.next();

            return this;
        }

        public Builder orderEntriesByValue(Comparator valueComparator)
        {
            Preconditions.checkState(this.valueComparator == null, "valueComparator was already set");
            this.valueComparator = (Comparator)Preconditions.checkNotNull(valueComparator, "valueComparator");
            return this;
        }

        public ImmutableMap build()
        {
            sortEntries();
            entriesUsed = true;
            return RegularImmutableMap.create(size, alternatingKeysAndValues);
        }

        void sortEntries()
        {
            if(valueComparator != null)
            {
                if(entriesUsed)
                    alternatingKeysAndValues = Arrays.copyOf(alternatingKeysAndValues, 2 * size);
                java.util.Map.Entry entries[] = new java.util.Map.Entry[size];
                for(int i = 0; i < size; i++)
                    entries[i] = new java.util.AbstractMap.SimpleImmutableEntry(alternatingKeysAndValues[2 * i], alternatingKeysAndValues[2 * i + 1]);

                Arrays.sort(entries, 0, size, Ordering.from(valueComparator).onResultOf(Maps.valueFunction()));
                for(int i = 0; i < size; i++)
                {
                    alternatingKeysAndValues[2 * i] = entries[i].getKey();
                    alternatingKeysAndValues[2 * i + 1] = entries[i].getValue();
                }

            }
        }

        Comparator valueComparator;
        Object alternatingKeysAndValues[];
        int size;
        boolean entriesUsed;

        public Builder()
        {
            this(4);
        }

        Builder(int initialCapacity)
        {
            alternatingKeysAndValues = new Object[2 * initialCapacity];
            size = 0;
            entriesUsed = false;
        }
    }


    public static ImmutableMap of()
    {
        return RegularImmutableMap.EMPTY;
    }

    public static ImmutableMap of(Object k1, Object v1)
    {
        CollectPreconditions.checkEntryNotNull(k1, v1);
        return RegularImmutableMap.create(1, new Object[] {
            k1, v1
        });
    }

    public static ImmutableMap of(Object k1, Object v1, Object k2, Object v2)
    {
        CollectPreconditions.checkEntryNotNull(k1, v1);
        CollectPreconditions.checkEntryNotNull(k2, v2);
        return RegularImmutableMap.create(2, new Object[] {
            k1, v1, k2, v2
        });
    }

    public static ImmutableMap of(Object k1, Object v1, Object k2, Object v2, Object k3, Object v3)
    {
        CollectPreconditions.checkEntryNotNull(k1, v1);
        CollectPreconditions.checkEntryNotNull(k2, v2);
        CollectPreconditions.checkEntryNotNull(k3, v3);
        return RegularImmutableMap.create(3, new Object[] {
            k1, v1, k2, v2, k3, v3
        });
    }

    public static ImmutableMap of(Object k1, Object v1, Object k2, Object v2, Object k3, Object v3, Object k4, Object v4)
    {
        CollectPreconditions.checkEntryNotNull(k1, v1);
        CollectPreconditions.checkEntryNotNull(k2, v2);
        CollectPreconditions.checkEntryNotNull(k3, v3);
        CollectPreconditions.checkEntryNotNull(k4, v4);
        return RegularImmutableMap.create(4, new Object[] {
            k1, v1, k2, v2, k3, v3, k4, v4
        });
    }

    public static ImmutableMap of(Object k1, Object v1, Object k2, Object v2, Object k3, Object v3, Object k4, Object v4, 
            Object k5, Object v5)
    {
        CollectPreconditions.checkEntryNotNull(k1, v1);
        CollectPreconditions.checkEntryNotNull(k2, v2);
        CollectPreconditions.checkEntryNotNull(k3, v3);
        CollectPreconditions.checkEntryNotNull(k4, v4);
        CollectPreconditions.checkEntryNotNull(k5, v5);
        return RegularImmutableMap.create(5, new Object[] {
            k1, v1, k2, v2, k3, v3, k4, v4, k5, v5
        });
    }

    static java.util.Map.Entry entryOf(Object key, Object value)
    {
        CollectPreconditions.checkEntryNotNull(key, value);
        return new java.util.AbstractMap.SimpleImmutableEntry(key, value);
    }

    public static Builder builder()
    {
        return new Builder();
    }

    public static Builder builderWithExpectedSize(int expectedSize)
    {
        CollectPreconditions.checkNonnegative(expectedSize, "expectedSize");
        return new Builder(expectedSize);
    }

    static void checkNoConflict(boolean safe, String conflictDescription, java.util.Map.Entry entry1, java.util.Map.Entry entry2)
    {
        if(!safe)
            throw conflictException(conflictDescription, entry1, entry2);
        else
            return;
    }

    static IllegalArgumentException conflictException(String conflictDescription, Object entry1, Object entry2)
    {
        return new IllegalArgumentException((new StringBuilder()).append("Multiple entries with same ").append(conflictDescription).append(": ").append(entry1).append(" and ").append(entry2).toString());
    }

    public static ImmutableMap copyOf(Map map)
    {
        if((map instanceof ImmutableMap) && !(map instanceof SortedMap))
        {
            ImmutableMap kvMap = (ImmutableMap)map;
            if(!kvMap.isPartialView())
                return kvMap;
        }
        return copyOf(((Iterable) (map.entrySet())));
    }

    public static ImmutableMap copyOf(Iterable entries)
    {
        int initialCapacity = (entries instanceof Collection) ? ((Collection)entries).size() : 4;
        Builder builder = new Builder(initialCapacity);
        builder.putAll(entries);
        return builder.build();
    }

    ImmutableMap()
    {
    }

    /**
     * @deprecated Method put is deprecated
     */

    public final Object put(Object k, Object v)
    {
        throw new UnsupportedOperationException();
    }

    /**
     * @deprecated Method remove is deprecated
     */

    public final Object remove(Object o)
    {
        throw new UnsupportedOperationException();
    }

    /**
     * @deprecated Method putAll is deprecated
     */

    public final void putAll(Map map)
    {
        throw new UnsupportedOperationException();
    }

    /**
     * @deprecated Method clear is deprecated
     */

    public final void clear()
    {
        throw new UnsupportedOperationException();
    }

    public boolean isEmpty()
    {
        return size() == 0;
    }

    public boolean containsKey(Object key)
    {
        return get(key) != null;
    }

    public boolean containsValue(Object value)
    {
        return values().contains(value);
    }

    public abstract Object get(Object obj);

    public final Object getOrDefault(Object key, Object defaultValue)
    {
        Object result = get(key);
        return result == null ? defaultValue : result;
    }

    public ImmutableSet entrySet()
    {
        ImmutableSet result = entrySet;
        return result != null ? result : (entrySet = createEntrySet());
    }

    abstract ImmutableSet createEntrySet();

    public ImmutableSet keySet()
    {
        ImmutableSet result = keySet;
        return result != null ? result : (keySet = createKeySet());
    }

    abstract ImmutableSet createKeySet();

    UnmodifiableIterator keyIterator()
    {
        final UnmodifiableIterator entryIterator = entrySet().iterator();
        return new UnmodifiableIterator() {

            public boolean hasNext()
            {
                return entryIterator.hasNext();
            }

            public Object next()
            {
                return ((java.util.Map.Entry)entryIterator.next()).getKey();
            }

            final UnmodifiableIterator val$entryIterator;
            final ImmutableMap this$0;

            
            {
                this.this$0 = ImmutableMap.this;
                entryIterator = unmodifiableiterator;
                super();
            }
        }
;
    }

    public ImmutableCollection values()
    {
        ImmutableCollection result = values;
        return result != null ? result : (values = createValues());
    }

    abstract ImmutableCollection createValues();

    public ImmutableSetMultimap asMultimap()
    {
        if(isEmpty())
        {
            return ImmutableSetMultimap.of();
        } else
        {
            ImmutableSetMultimap result = multimapView;
            return result != null ? result : (multimapView = new ImmutableSetMultimap(new MapViewOfValuesAsSingletonSets(), size(), null));
        }
    }

    public boolean equals(Object object)
    {
        return Maps.equalsImpl(this, object);
    }

    abstract boolean isPartialView();

    public int hashCode()
    {
        return Sets.hashCodeImpl(entrySet());
    }

    boolean isHashCodeFast()
    {
        return false;
    }

    public String toString()
    {
        return Maps.toStringImpl(this);
    }

    Object writeReplace()
    {
        return new SerializedForm(this);
    }

    public volatile Set entrySet()
    {
        return entrySet();
    }

    public volatile Collection values()
    {
        return values();
    }

    public volatile Set keySet()
    {
        return keySet();
    }

    static final java.util.Map.Entry EMPTY_ENTRY_ARRAY[] = new java.util.Map.Entry[0];
    private transient ImmutableSet entrySet;
    private transient ImmutableSet keySet;
    private transient ImmutableCollection values;
    private transient ImmutableSetMultimap multimapView;

}
