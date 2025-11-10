// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutableSortedMap.java

package com.google.common.collect;

import com.google.common.base.Preconditions;
import java.util.*;

// Referenced classes of package com.google.common.collect:
//            ImmutableSortedMapFauxverideShim, RegularImmutableSortedSet, Ordering, ImmutableSet, 
//            ImmutableSortedSet, ImmutableList, Iterables, CollectPreconditions, 
//            Maps, ImmutableCollection, ImmutableMap, ImmutableMapEntrySet, 
//            UnmodifiableIterator

public final class ImmutableSortedMap extends ImmutableSortedMapFauxverideShim
    implements NavigableMap
{
    private static class SerializedForm extends ImmutableMap.SerializedForm
    {

        Object readResolve()
        {
            Builder builder = new Builder(comparator);
            return createMap(builder);
        }

        private final Comparator comparator;
        private static final long serialVersionUID = 0L;

        SerializedForm(ImmutableSortedMap sortedMap)
        {
            super(sortedMap);
            comparator = sortedMap.comparator();
        }
    }

    public static class Builder extends ImmutableMap.Builder
    {

        private void ensureCapacity(int minCapacity)
        {
            if(minCapacity > keys.length)
            {
                int newCapacity = ImmutableCollection.Builder.expandedCapacity(keys.length, minCapacity);
                keys = Arrays.copyOf(keys, newCapacity);
                values = Arrays.copyOf(values, newCapacity);
            }
        }

        public Builder put(Object key, Object value)
        {
            ensureCapacity(size + 1);
            CollectPreconditions.checkEntryNotNull(key, value);
            keys[size] = key;
            values[size] = value;
            size++;
            return this;
        }

        public Builder put(java.util.Map.Entry entry)
        {
            super.put(entry);
            return this;
        }

        public Builder putAll(Map map)
        {
            super.putAll(map);
            return this;
        }

        public Builder putAll(Iterable entries)
        {
            super.putAll(entries);
            return this;
        }

        /**
         * @deprecated Method orderEntriesByValue is deprecated
         */

        public Builder orderEntriesByValue(Comparator valueComparator)
        {
            throw new UnsupportedOperationException("Not available on ImmutableSortedMap.Builder");
        }

        public ImmutableSortedMap build()
        {
            switch(size)
            {
            case 0: // '\0'
                return ImmutableSortedMap.emptyMap(comparator);

            case 1: // '\001'
                return ImmutableSortedMap.of(comparator, keys[0], values[0]);
            }
            Object sortedKeys[] = Arrays.copyOf(keys, size);
            Arrays.sort((Object[])sortedKeys, comparator);
            Object sortedValues[] = new Object[size];
            for(int i = 0; i < size; i++)
            {
                if(i > 0 && comparator.compare(sortedKeys[i - 1], sortedKeys[i]) == 0)
                    throw new IllegalArgumentException((new StringBuilder()).append("keys required to be distinct but compared as equal: ").append(sortedKeys[i - 1]).append(" and ").append(sortedKeys[i]).toString());
                int index = Arrays.binarySearch((Object[])sortedKeys, keys[i], comparator);
                sortedValues[index] = values[i];
            }

            return new ImmutableSortedMap(new RegularImmutableSortedSet(ImmutableList.asImmutableList(sortedKeys), comparator), ImmutableList.asImmutableList(sortedValues));
        }

        public volatile ImmutableMap build()
        {
            return build();
        }

        public volatile ImmutableMap.Builder orderEntriesByValue(Comparator comparator1)
        {
            return orderEntriesByValue(comparator1);
        }

        public volatile ImmutableMap.Builder putAll(Iterable iterable)
        {
            return putAll(iterable);
        }

        public volatile ImmutableMap.Builder putAll(Map map)
        {
            return putAll(map);
        }

        public volatile ImmutableMap.Builder put(java.util.Map.Entry entry)
        {
            return put(entry);
        }

        public volatile ImmutableMap.Builder put(Object obj, Object obj1)
        {
            return put(obj, obj1);
        }

        private transient Object keys[];
        private transient Object values[];
        private final Comparator comparator;

        public Builder(Comparator comparator)
        {
            this(comparator, 4);
        }

        private Builder(Comparator comparator, int initialCapacity)
        {
            this.comparator = (Comparator)Preconditions.checkNotNull(comparator);
            keys = new Object[initialCapacity];
            values = new Object[initialCapacity];
        }
    }


    static ImmutableSortedMap emptyMap(Comparator comparator)
    {
        if(Ordering.natural().equals(comparator))
            return of();
        else
            return new ImmutableSortedMap(ImmutableSortedSet.emptySet(comparator), ImmutableList.of());
    }

    public static ImmutableSortedMap of()
    {
        return NATURAL_EMPTY_MAP;
    }

    public static ImmutableSortedMap of(Comparable k1, Object v1)
    {
        return of(((Comparator) (Ordering.natural())), k1, v1);
    }

    private static ImmutableSortedMap of(Comparator comparator, Object k1, Object v1)
    {
        return new ImmutableSortedMap(new RegularImmutableSortedSet(ImmutableList.of(k1), (Comparator)Preconditions.checkNotNull(comparator)), ImmutableList.of(v1));
    }

    public static ImmutableSortedMap of(Comparable k1, Object v1, Comparable k2, Object v2)
    {
        return ofEntries(new java.util.Map.Entry[] {
            entryOf(k1, v1), entryOf(k2, v2)
        });
    }

    public static ImmutableSortedMap of(Comparable k1, Object v1, Comparable k2, Object v2, Comparable k3, Object v3)
    {
        return ofEntries(new java.util.Map.Entry[] {
            entryOf(k1, v1), entryOf(k2, v2), entryOf(k3, v3)
        });
    }

    public static ImmutableSortedMap of(Comparable k1, Object v1, Comparable k2, Object v2, Comparable k3, Object v3, Comparable k4, Object v4)
    {
        return ofEntries(new java.util.Map.Entry[] {
            entryOf(k1, v1), entryOf(k2, v2), entryOf(k3, v3), entryOf(k4, v4)
        });
    }

    public static ImmutableSortedMap of(Comparable k1, Object v1, Comparable k2, Object v2, Comparable k3, Object v3, Comparable k4, Object v4, 
            Comparable k5, Object v5)
    {
        return ofEntries(new java.util.Map.Entry[] {
            entryOf(k1, v1), entryOf(k2, v2), entryOf(k3, v3), entryOf(k4, v4), entryOf(k5, v5)
        });
    }

    private static transient ImmutableSortedMap ofEntries(java.util.Map.Entry entries[])
    {
        return fromEntries(Ordering.natural(), false, entries, entries.length);
    }

    public static ImmutableSortedMap copyOf(Map map)
    {
        Ordering naturalOrder = (Ordering)NATURAL_ORDER;
        return copyOfInternal(map, naturalOrder);
    }

    public static ImmutableSortedMap copyOf(Map map, Comparator comparator)
    {
        return copyOfInternal(map, (Comparator)Preconditions.checkNotNull(comparator));
    }

    public static ImmutableSortedMap copyOf(Iterable entries)
    {
        Ordering naturalOrder = (Ordering)NATURAL_ORDER;
        return copyOf(entries, ((Comparator) (naturalOrder)));
    }

    public static ImmutableSortedMap copyOf(Iterable entries, Comparator comparator)
    {
        return fromEntries((Comparator)Preconditions.checkNotNull(comparator), false, entries);
    }

    public static ImmutableSortedMap copyOfSorted(SortedMap map)
    {
        Comparator comparator = map.comparator();
        if(comparator == null)
            comparator = NATURAL_ORDER;
        if(map instanceof ImmutableSortedMap)
        {
            ImmutableSortedMap kvMap = (ImmutableSortedMap)map;
            if(!kvMap.isPartialView())
                return kvMap;
        }
        return fromEntries(comparator, true, map.entrySet());
    }

    private static ImmutableSortedMap copyOfInternal(Map map, Comparator comparator)
    {
        boolean sameComparator = false;
        if(map instanceof SortedMap)
        {
            SortedMap sortedMap = (SortedMap)map;
            Comparator comparator2 = sortedMap.comparator();
            sameComparator = comparator2 != null ? comparator.equals(comparator2) : comparator == NATURAL_ORDER;
        }
        if(sameComparator && (map instanceof ImmutableSortedMap))
        {
            ImmutableSortedMap kvMap = (ImmutableSortedMap)map;
            if(!kvMap.isPartialView())
                return kvMap;
        }
        return fromEntries(comparator, sameComparator, map.entrySet());
    }

    private static ImmutableSortedMap fromEntries(Comparator comparator, boolean sameComparator, Iterable entries)
    {
        java.util.Map.Entry entryArray[] = (java.util.Map.Entry[])(java.util.Map.Entry[])Iterables.toArray(entries, EMPTY_ENTRY_ARRAY);
        return fromEntries(comparator, sameComparator, entryArray, entryArray.length);
    }

    private static ImmutableSortedMap fromEntries(Comparator comparator, boolean sameComparator, java.util.Map.Entry entryArray[], int size)
    {
        switch(size)
        {
        case 0: // '\0'
            return emptyMap(comparator);

        case 1: // '\001'
            return of(comparator, entryArray[0].getKey(), entryArray[0].getValue());
        }
        Object keys[] = new Object[size];
        Object values[] = new Object[size];
        if(sameComparator)
        {
            for(int i = 0; i < size; i++)
            {
                Object key = entryArray[i].getKey();
                Object value = entryArray[i].getValue();
                CollectPreconditions.checkEntryNotNull(key, value);
                keys[i] = key;
                values[i] = value;
            }

        } else
        {
            Arrays.sort(entryArray, 0, size, new Comparator(comparator) {

                public int compare(java.util.Map.Entry e1, java.util.Map.Entry e2)
                {
                    return comparator.compare(e1.getKey(), e2.getKey());
                }

                public volatile int compare(Object obj, Object obj1)
                {
                    return compare((java.util.Map.Entry)obj, (java.util.Map.Entry)obj1);
                }

                final Comparator val$comparator;

            
            {
                comparator = comparator1;
                super();
            }
            }
);
            Object prevKey = entryArray[0].getKey();
            keys[0] = prevKey;
            values[0] = entryArray[0].getValue();
            CollectPreconditions.checkEntryNotNull(keys[0], values[0]);
            for(int i = 1; i < size; i++)
            {
                Object key = entryArray[i].getKey();
                Object value = entryArray[i].getValue();
                CollectPreconditions.checkEntryNotNull(key, value);
                keys[i] = key;
                values[i] = value;
                checkNoConflict(comparator.compare(prevKey, key) != 0, "key", entryArray[i - 1], entryArray[i]);
                prevKey = key;
            }

        }
        return new ImmutableSortedMap(new RegularImmutableSortedSet(ImmutableList.asImmutableList(keys), comparator), ImmutableList.asImmutableList(values));
    }

    public static Builder naturalOrder()
    {
        return new Builder(Ordering.natural());
    }

    public static Builder orderedBy(Comparator comparator)
    {
        return new Builder(comparator);
    }

    public static Builder reverseOrder()
    {
        return new Builder(Ordering.natural().reverse());
    }

    ImmutableSortedMap(RegularImmutableSortedSet keySet, ImmutableList valueList)
    {
        this(keySet, valueList, null);
    }

    ImmutableSortedMap(RegularImmutableSortedSet keySet, ImmutableList valueList, ImmutableSortedMap descendingMap)
    {
        this.keySet = keySet;
        this.valueList = valueList;
        this.descendingMap = descendingMap;
    }

    public int size()
    {
        return valueList.size();
    }

    public Object get(Object key)
    {
        int index = keySet.indexOf(key);
        return index != -1 ? valueList.get(index) : null;
    }

    boolean isPartialView()
    {
        return keySet.isPartialView() || valueList.isPartialView();
    }

    public ImmutableSet entrySet()
    {
        return super.entrySet();
    }

    ImmutableSet createEntrySet()
    {
        class _cls1EntrySet extends ImmutableMapEntrySet
        {

            public UnmodifiableIterator iterator()
            {
                return asList().iterator();
            }

            ImmutableList createAsList()
            {
                return new ImmutableList() {

                    public java.util.Map.Entry get(int index)
                    {
                        return new java.util.AbstractMap.SimpleImmutableEntry(keySet.asList().get(index), valueList.get(index));
                    }

                    boolean isPartialView()
                    {
                        return true;
                    }

                    public int size()
                    {
                        return ImmutableSortedMap.this.size();
                    }

                    public volatile Object get(int i)
                    {
                        return get(i);
                    }

                    final _cls1EntrySet this$1;

                    
                    {
                        this.this$1 = _cls1EntrySet.this;
                        super();
                    }
                }
;
            }

            ImmutableMap map()
            {
                return ImmutableSortedMap.this;
            }

            public volatile Iterator iterator()
            {
                return iterator();
            }

            final ImmutableSortedMap this$0;

            _cls1EntrySet()
            {
                this.this$0 = ImmutableSortedMap.this;
                super();
            }
        }

        return ((ImmutableSet) (isEmpty() ? ImmutableSet.of() : new _cls1EntrySet()));
    }

    public ImmutableSortedSet keySet()
    {
        return keySet;
    }

    ImmutableSet createKeySet()
    {
        throw new AssertionError("should never be called");
    }

    public ImmutableCollection values()
    {
        return valueList;
    }

    ImmutableCollection createValues()
    {
        throw new AssertionError("should never be called");
    }

    public Comparator comparator()
    {
        return keySet().comparator();
    }

    public Object firstKey()
    {
        return keySet().first();
    }

    public Object lastKey()
    {
        return keySet().last();
    }

    private ImmutableSortedMap getSubMap(int fromIndex, int toIndex)
    {
        if(fromIndex == 0 && toIndex == size())
            return this;
        if(fromIndex == toIndex)
            return emptyMap(comparator());
        else
            return new ImmutableSortedMap(keySet.getSubSet(fromIndex, toIndex), valueList.subList(fromIndex, toIndex));
    }

    public ImmutableSortedMap headMap(Object toKey)
    {
        return headMap(toKey, false);
    }

    public ImmutableSortedMap headMap(Object toKey, boolean inclusive)
    {
        return getSubMap(0, keySet.headIndex(Preconditions.checkNotNull(toKey), inclusive));
    }

    public ImmutableSortedMap subMap(Object fromKey, Object toKey)
    {
        return subMap(fromKey, true, toKey, false);
    }

    public ImmutableSortedMap subMap(Object fromKey, boolean fromInclusive, Object toKey, boolean toInclusive)
    {
        Preconditions.checkNotNull(fromKey);
        Preconditions.checkNotNull(toKey);
        Preconditions.checkArgument(comparator().compare(fromKey, toKey) <= 0, "expected fromKey <= toKey but %s > %s", fromKey, toKey);
        return headMap(toKey, toInclusive).tailMap(fromKey, fromInclusive);
    }

    public ImmutableSortedMap tailMap(Object fromKey)
    {
        return tailMap(fromKey, true);
    }

    public ImmutableSortedMap tailMap(Object fromKey, boolean inclusive)
    {
        return getSubMap(keySet.tailIndex(Preconditions.checkNotNull(fromKey), inclusive), size());
    }

    public java.util.Map.Entry lowerEntry(Object key)
    {
        return headMap(key, false).lastEntry();
    }

    public Object lowerKey(Object key)
    {
        return Maps.keyOrNull(lowerEntry(key));
    }

    public java.util.Map.Entry floorEntry(Object key)
    {
        return headMap(key, true).lastEntry();
    }

    public Object floorKey(Object key)
    {
        return Maps.keyOrNull(floorEntry(key));
    }

    public java.util.Map.Entry ceilingEntry(Object key)
    {
        return tailMap(key, true).firstEntry();
    }

    public Object ceilingKey(Object key)
    {
        return Maps.keyOrNull(ceilingEntry(key));
    }

    public java.util.Map.Entry higherEntry(Object key)
    {
        return tailMap(key, false).firstEntry();
    }

    public Object higherKey(Object key)
    {
        return Maps.keyOrNull(higherEntry(key));
    }

    public java.util.Map.Entry firstEntry()
    {
        return isEmpty() ? null : (java.util.Map.Entry)entrySet().asList().get(0);
    }

    public java.util.Map.Entry lastEntry()
    {
        return isEmpty() ? null : (java.util.Map.Entry)entrySet().asList().get(size() - 1);
    }

    /**
     * @deprecated Method pollFirstEntry is deprecated
     */

    public final java.util.Map.Entry pollFirstEntry()
    {
        throw new UnsupportedOperationException();
    }

    /**
     * @deprecated Method pollLastEntry is deprecated
     */

    public final java.util.Map.Entry pollLastEntry()
    {
        throw new UnsupportedOperationException();
    }

    public ImmutableSortedMap descendingMap()
    {
        ImmutableSortedMap result = descendingMap;
        if(result == null)
        {
            if(isEmpty())
                return result = emptyMap(Ordering.from(comparator()).reverse());
            else
                return result = new ImmutableSortedMap((RegularImmutableSortedSet)keySet.descendingSet(), valueList.reverse(), this);
        } else
        {
            return result;
        }
    }

    public ImmutableSortedSet navigableKeySet()
    {
        return keySet;
    }

    public ImmutableSortedSet descendingKeySet()
    {
        return keySet.descendingSet();
    }

    Object writeReplace()
    {
        return new SerializedForm(this);
    }

    public volatile ImmutableSet keySet()
    {
        return keySet();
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

    public volatile SortedMap tailMap(Object obj)
    {
        return tailMap(obj);
    }

    public volatile SortedMap headMap(Object obj)
    {
        return headMap(obj);
    }

    public volatile SortedMap subMap(Object obj, Object obj1)
    {
        return subMap(obj, obj1);
    }

    public volatile NavigableMap tailMap(Object obj, boolean flag)
    {
        return tailMap(obj, flag);
    }

    public volatile NavigableMap headMap(Object obj, boolean flag)
    {
        return headMap(obj, flag);
    }

    public volatile NavigableMap subMap(Object obj, boolean flag, Object obj1, boolean flag1)
    {
        return subMap(obj, flag, obj1, flag1);
    }

    public volatile NavigableSet descendingKeySet()
    {
        return descendingKeySet();
    }

    public volatile NavigableSet navigableKeySet()
    {
        return navigableKeySet();
    }

    public volatile NavigableMap descendingMap()
    {
        return descendingMap();
    }

    private static final Comparator NATURAL_ORDER = Ordering.natural();
    private static final ImmutableSortedMap NATURAL_EMPTY_MAP = new ImmutableSortedMap(ImmutableSortedSet.emptySet(Ordering.natural()), ImmutableList.of());
    private final transient RegularImmutableSortedSet keySet;
    private final transient ImmutableList valueList;
    private transient ImmutableSortedMap descendingMap;
    private static final long serialVersionUID = 0L;




}
