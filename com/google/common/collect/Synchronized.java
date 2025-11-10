// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Synchronized.java

package com.google.common.collect;

import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import java.io.*;
import java.util.*;

// Referenced classes of package com.google.common.collect:
//            ImmutableMultiset, BaseImmutableMultimap, ImmutableBiMap, Multiset, 
//            Multimap, ListMultimap, SetMultimap, SortedSetMultimap, 
//            BiMap, Table, Maps, TransformedIterator, 
//            ObjectArrays, Collections2, Sets, Iterators, 
//            ForwardingMapEntry

final class Synchronized
{
    private static final class SynchronizedTable extends SynchronizedObject
        implements Table
    {

        Table _mthdelegate()
        {
            return (Table)super._mthdelegate();
        }

        public boolean contains(Object rowKey, Object columnKey)
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return _mthdelegate().contains(rowKey, columnKey);
            Exception exception;
            exception;
            throw exception;
        }

        public boolean containsRow(Object rowKey)
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return _mthdelegate().containsRow(rowKey);
            Exception exception;
            exception;
            throw exception;
        }

        public boolean containsColumn(Object columnKey)
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return _mthdelegate().containsColumn(columnKey);
            Exception exception;
            exception;
            throw exception;
        }

        public boolean containsValue(Object value)
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return _mthdelegate().containsValue(value);
            Exception exception;
            exception;
            throw exception;
        }

        public Object get(Object rowKey, Object columnKey)
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return _mthdelegate().get(rowKey, columnKey);
            Exception exception;
            exception;
            throw exception;
        }

        public boolean isEmpty()
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return _mthdelegate().isEmpty();
            Exception exception;
            exception;
            throw exception;
        }

        public int size()
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return _mthdelegate().size();
            Exception exception;
            exception;
            throw exception;
        }

        public void clear()
        {
            synchronized(mutex)
            {
                _mthdelegate().clear();
            }
        }

        public Object put(Object rowKey, Object columnKey, Object value)
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return _mthdelegate().put(rowKey, columnKey, value);
            Exception exception;
            exception;
            throw exception;
        }

        public void putAll(Table table)
        {
            synchronized(mutex)
            {
                _mthdelegate().putAll(table);
            }
        }

        public Object remove(Object rowKey, Object columnKey)
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return _mthdelegate().remove(rowKey, columnKey);
            Exception exception;
            exception;
            throw exception;
        }

        public Map row(Object rowKey)
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return Synchronized.map(_mthdelegate().row(rowKey), mutex);
            Exception exception;
            exception;
            throw exception;
        }

        public Map column(Object columnKey)
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return Synchronized.map(_mthdelegate().column(columnKey), mutex);
            Exception exception;
            exception;
            throw exception;
        }

        public Set cellSet()
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return Synchronized.set(_mthdelegate().cellSet(), mutex);
            Exception exception;
            exception;
            throw exception;
        }

        public Set rowKeySet()
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return Synchronized.set(_mthdelegate().rowKeySet(), mutex);
            Exception exception;
            exception;
            throw exception;
        }

        public Set columnKeySet()
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return Synchronized.set(_mthdelegate().columnKeySet(), mutex);
            Exception exception;
            exception;
            throw exception;
        }

        public Collection values()
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return Synchronized.collection(_mthdelegate().values(), mutex);
            Exception exception;
            exception;
            throw exception;
        }

        public Map rowMap()
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return Synchronized.map(Maps.transformValues(_mthdelegate().rowMap(), new Function() {

                public Map apply(Map t)
                {
                    return Synchronized.map(t, mutex);
                }

                public volatile Object apply(Object obj1)
                {
                    return apply((Map)obj1);
                }

                final SynchronizedTable this$0;

                
                {
                    this.this$0 = SynchronizedTable.this;
                    super();
                }
            }
), mutex);
            Exception exception;
            exception;
            throw exception;
        }

        public Map columnMap()
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return Synchronized.map(Maps.transformValues(_mthdelegate().columnMap(), new Function() {

                public Map apply(Map t)
                {
                    return Synchronized.map(t, mutex);
                }

                public volatile Object apply(Object obj1)
                {
                    return apply((Map)obj1);
                }

                final SynchronizedTable this$0;

                
                {
                    this.this$0 = SynchronizedTable.this;
                    super();
                }
            }
), mutex);
            Exception exception;
            exception;
            throw exception;
        }

        public int hashCode()
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return _mthdelegate().hashCode();
            Exception exception;
            exception;
            throw exception;
        }

        public boolean equals(Object obj)
        {
            if(this == obj)
                return true;
            Object obj1 = mutex;
            JVM INSTR monitorenter ;
            return _mthdelegate().equals(obj);
            Exception exception;
            exception;
            throw exception;
        }

        volatile Object _mthdelegate()
        {
            return _mthdelegate();
        }

        SynchronizedTable(Table delegate, Object mutex)
        {
            super(delegate, mutex);
        }
    }

    private static final class SynchronizedDeque extends SynchronizedQueue
        implements Deque
    {

        Deque _mthdelegate()
        {
            return (Deque)super._mthdelegate();
        }

        public void addFirst(Object e)
        {
            synchronized(mutex)
            {
                _mthdelegate().addFirst(e);
            }
        }

        public void addLast(Object e)
        {
            synchronized(mutex)
            {
                _mthdelegate().addLast(e);
            }
        }

        public boolean offerFirst(Object e)
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return _mthdelegate().offerFirst(e);
            Exception exception;
            exception;
            throw exception;
        }

        public boolean offerLast(Object e)
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return _mthdelegate().offerLast(e);
            Exception exception;
            exception;
            throw exception;
        }

        public Object removeFirst()
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return _mthdelegate().removeFirst();
            Exception exception;
            exception;
            throw exception;
        }

        public Object removeLast()
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return _mthdelegate().removeLast();
            Exception exception;
            exception;
            throw exception;
        }

        public Object pollFirst()
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return _mthdelegate().pollFirst();
            Exception exception;
            exception;
            throw exception;
        }

        public Object pollLast()
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return _mthdelegate().pollLast();
            Exception exception;
            exception;
            throw exception;
        }

        public Object getFirst()
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return _mthdelegate().getFirst();
            Exception exception;
            exception;
            throw exception;
        }

        public Object getLast()
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return _mthdelegate().getLast();
            Exception exception;
            exception;
            throw exception;
        }

        public Object peekFirst()
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return _mthdelegate().peekFirst();
            Exception exception;
            exception;
            throw exception;
        }

        public Object peekLast()
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return _mthdelegate().peekLast();
            Exception exception;
            exception;
            throw exception;
        }

        public boolean removeFirstOccurrence(Object o)
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return _mthdelegate().removeFirstOccurrence(o);
            Exception exception;
            exception;
            throw exception;
        }

        public boolean removeLastOccurrence(Object o)
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return _mthdelegate().removeLastOccurrence(o);
            Exception exception;
            exception;
            throw exception;
        }

        public void push(Object e)
        {
            synchronized(mutex)
            {
                _mthdelegate().push(e);
            }
        }

        public Object pop()
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return _mthdelegate().pop();
            Exception exception;
            exception;
            throw exception;
        }

        public Iterator descendingIterator()
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return _mthdelegate().descendingIterator();
            Exception exception;
            exception;
            throw exception;
        }

        volatile Queue _mthdelegate()
        {
            return _mthdelegate();
        }

        volatile Collection _mthdelegate()
        {
            return _mthdelegate();
        }

        volatile Object _mthdelegate()
        {
            return _mthdelegate();
        }

        private static final long serialVersionUID = 0L;

        SynchronizedDeque(Deque delegate, Object mutex)
        {
            super(delegate, mutex);
        }
    }

    private static class SynchronizedQueue extends SynchronizedCollection
        implements Queue
    {

        Queue _mthdelegate()
        {
            return (Queue)super._mthdelegate();
        }

        public Object element()
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return _mthdelegate().element();
            Exception exception;
            exception;
            throw exception;
        }

        public boolean offer(Object e)
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return _mthdelegate().offer(e);
            Exception exception;
            exception;
            throw exception;
        }

        public Object peek()
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return _mthdelegate().peek();
            Exception exception;
            exception;
            throw exception;
        }

        public Object poll()
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return _mthdelegate().poll();
            Exception exception;
            exception;
            throw exception;
        }

        public Object remove()
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return _mthdelegate().remove();
            Exception exception;
            exception;
            throw exception;
        }

        volatile Collection _mthdelegate()
        {
            return _mthdelegate();
        }

        volatile Object _mthdelegate()
        {
            return _mthdelegate();
        }

        private static final long serialVersionUID = 0L;

        SynchronizedQueue(Queue delegate, Object mutex)
        {
            super(delegate, mutex);
        }
    }

    private static class SynchronizedEntry extends SynchronizedObject
        implements java.util.Map.Entry
    {

        java.util.Map.Entry _mthdelegate()
        {
            return (java.util.Map.Entry)super._mthdelegate();
        }

        public boolean equals(Object obj)
        {
            Object obj1 = mutex;
            JVM INSTR monitorenter ;
            return _mthdelegate().equals(obj);
            Exception exception;
            exception;
            throw exception;
        }

        public int hashCode()
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return _mthdelegate().hashCode();
            Exception exception;
            exception;
            throw exception;
        }

        public Object getKey()
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return _mthdelegate().getKey();
            Exception exception;
            exception;
            throw exception;
        }

        public Object getValue()
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return _mthdelegate().getValue();
            Exception exception;
            exception;
            throw exception;
        }

        public Object setValue(Object value)
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return _mthdelegate().setValue(value);
            Exception exception;
            exception;
            throw exception;
        }

        volatile Object _mthdelegate()
        {
            return _mthdelegate();
        }

        private static final long serialVersionUID = 0L;

        SynchronizedEntry(java.util.Map.Entry delegate, Object mutex)
        {
            super(delegate, mutex);
        }
    }

    static class SynchronizedNavigableMap extends SynchronizedSortedMap
        implements NavigableMap
    {

        NavigableMap _mthdelegate()
        {
            return (NavigableMap)super._mthdelegate();
        }

        public java.util.Map.Entry ceilingEntry(Object key)
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return Synchronized.nullableSynchronizedEntry(_mthdelegate().ceilingEntry(key), mutex);
            Exception exception;
            exception;
            throw exception;
        }

        public Object ceilingKey(Object key)
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return _mthdelegate().ceilingKey(key);
            Exception exception;
            exception;
            throw exception;
        }

        public NavigableSet descendingKeySet()
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            if(descendingKeySet == null)
                return descendingKeySet = Synchronized.navigableSet(_mthdelegate().descendingKeySet(), mutex);
            descendingKeySet;
            obj;
            JVM INSTR monitorexit ;
            return;
            Exception exception;
            exception;
            throw exception;
        }

        public NavigableMap descendingMap()
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            if(descendingMap == null)
                return descendingMap = Synchronized.navigableMap(_mthdelegate().descendingMap(), mutex);
            descendingMap;
            obj;
            JVM INSTR monitorexit ;
            return;
            Exception exception;
            exception;
            throw exception;
        }

        public java.util.Map.Entry firstEntry()
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return Synchronized.nullableSynchronizedEntry(_mthdelegate().firstEntry(), mutex);
            Exception exception;
            exception;
            throw exception;
        }

        public java.util.Map.Entry floorEntry(Object key)
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return Synchronized.nullableSynchronizedEntry(_mthdelegate().floorEntry(key), mutex);
            Exception exception;
            exception;
            throw exception;
        }

        public Object floorKey(Object key)
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return _mthdelegate().floorKey(key);
            Exception exception;
            exception;
            throw exception;
        }

        public NavigableMap headMap(Object toKey, boolean inclusive)
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return Synchronized.navigableMap(_mthdelegate().headMap(toKey, inclusive), mutex);
            Exception exception;
            exception;
            throw exception;
        }

        public SortedMap headMap(Object toKey)
        {
            return headMap(toKey, false);
        }

        public java.util.Map.Entry higherEntry(Object key)
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return Synchronized.nullableSynchronizedEntry(_mthdelegate().higherEntry(key), mutex);
            Exception exception;
            exception;
            throw exception;
        }

        public Object higherKey(Object key)
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return _mthdelegate().higherKey(key);
            Exception exception;
            exception;
            throw exception;
        }

        public java.util.Map.Entry lastEntry()
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return Synchronized.nullableSynchronizedEntry(_mthdelegate().lastEntry(), mutex);
            Exception exception;
            exception;
            throw exception;
        }

        public java.util.Map.Entry lowerEntry(Object key)
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return Synchronized.nullableSynchronizedEntry(_mthdelegate().lowerEntry(key), mutex);
            Exception exception;
            exception;
            throw exception;
        }

        public Object lowerKey(Object key)
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return _mthdelegate().lowerKey(key);
            Exception exception;
            exception;
            throw exception;
        }

        public Set keySet()
        {
            return navigableKeySet();
        }

        public NavigableSet navigableKeySet()
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            if(navigableKeySet == null)
                return navigableKeySet = Synchronized.navigableSet(_mthdelegate().navigableKeySet(), mutex);
            navigableKeySet;
            obj;
            JVM INSTR monitorexit ;
            return;
            Exception exception;
            exception;
            throw exception;
        }

        public java.util.Map.Entry pollFirstEntry()
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return Synchronized.nullableSynchronizedEntry(_mthdelegate().pollFirstEntry(), mutex);
            Exception exception;
            exception;
            throw exception;
        }

        public java.util.Map.Entry pollLastEntry()
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return Synchronized.nullableSynchronizedEntry(_mthdelegate().pollLastEntry(), mutex);
            Exception exception;
            exception;
            throw exception;
        }

        public NavigableMap subMap(Object fromKey, boolean fromInclusive, Object toKey, boolean toInclusive)
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return Synchronized.navigableMap(_mthdelegate().subMap(fromKey, fromInclusive, toKey, toInclusive), mutex);
            Exception exception;
            exception;
            throw exception;
        }

        public SortedMap subMap(Object fromKey, Object toKey)
        {
            return subMap(fromKey, true, toKey, false);
        }

        public NavigableMap tailMap(Object fromKey, boolean inclusive)
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return Synchronized.navigableMap(_mthdelegate().tailMap(fromKey, inclusive), mutex);
            Exception exception;
            exception;
            throw exception;
        }

        public SortedMap tailMap(Object fromKey)
        {
            return tailMap(fromKey, true);
        }

        volatile SortedMap _mthdelegate()
        {
            return _mthdelegate();
        }

        volatile Map _mthdelegate()
        {
            return _mthdelegate();
        }

        volatile Object _mthdelegate()
        {
            return _mthdelegate();
        }

        transient NavigableSet descendingKeySet;
        transient NavigableMap descendingMap;
        transient NavigableSet navigableKeySet;
        private static final long serialVersionUID = 0L;

        SynchronizedNavigableMap(NavigableMap delegate, Object mutex)
        {
            super(delegate, mutex);
        }
    }

    static class SynchronizedNavigableSet extends SynchronizedSortedSet
        implements NavigableSet
    {

        NavigableSet _mthdelegate()
        {
            return (NavigableSet)super._mthdelegate();
        }

        public Object ceiling(Object e)
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return _mthdelegate().ceiling(e);
            Exception exception;
            exception;
            throw exception;
        }

        public Iterator descendingIterator()
        {
            return _mthdelegate().descendingIterator();
        }

        public NavigableSet descendingSet()
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            if(descendingSet == null)
            {
                NavigableSet dS = Synchronized.navigableSet(_mthdelegate().descendingSet(), mutex);
                descendingSet = dS;
                return dS;
            }
            descendingSet;
            obj;
            JVM INSTR monitorexit ;
            return;
            Exception exception;
            exception;
            throw exception;
        }

        public Object floor(Object e)
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return _mthdelegate().floor(e);
            Exception exception;
            exception;
            throw exception;
        }

        public NavigableSet headSet(Object toElement, boolean inclusive)
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return Synchronized.navigableSet(_mthdelegate().headSet(toElement, inclusive), mutex);
            Exception exception;
            exception;
            throw exception;
        }

        public SortedSet headSet(Object toElement)
        {
            return headSet(toElement, false);
        }

        public Object higher(Object e)
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return _mthdelegate().higher(e);
            Exception exception;
            exception;
            throw exception;
        }

        public Object lower(Object e)
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return _mthdelegate().lower(e);
            Exception exception;
            exception;
            throw exception;
        }

        public Object pollFirst()
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return _mthdelegate().pollFirst();
            Exception exception;
            exception;
            throw exception;
        }

        public Object pollLast()
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return _mthdelegate().pollLast();
            Exception exception;
            exception;
            throw exception;
        }

        public NavigableSet subSet(Object fromElement, boolean fromInclusive, Object toElement, boolean toInclusive)
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return Synchronized.navigableSet(_mthdelegate().subSet(fromElement, fromInclusive, toElement, toInclusive), mutex);
            Exception exception;
            exception;
            throw exception;
        }

        public SortedSet subSet(Object fromElement, Object toElement)
        {
            return subSet(fromElement, true, toElement, false);
        }

        public NavigableSet tailSet(Object fromElement, boolean inclusive)
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return Synchronized.navigableSet(_mthdelegate().tailSet(fromElement, inclusive), mutex);
            Exception exception;
            exception;
            throw exception;
        }

        public SortedSet tailSet(Object fromElement)
        {
            return tailSet(fromElement, true);
        }

        volatile SortedSet _mthdelegate()
        {
            return _mthdelegate();
        }

        volatile Set _mthdelegate()
        {
            return _mthdelegate();
        }

        volatile Collection _mthdelegate()
        {
            return _mthdelegate();
        }

        volatile Object _mthdelegate()
        {
            return _mthdelegate();
        }

        transient NavigableSet descendingSet;
        private static final long serialVersionUID = 0L;

        SynchronizedNavigableSet(NavigableSet delegate, Object mutex)
        {
            super(delegate, mutex);
        }
    }

    private static class SynchronizedAsMapValues extends SynchronizedCollection
    {

        public Iterator iterator()
        {
            return new TransformedIterator(super.iterator()) {

                Collection transform(Collection from)
                {
                    return Synchronized.typePreservingCollection(from, mutex);
                }

                volatile Object transform(Object obj)
                {
                    return transform((Collection)obj);
                }

                final SynchronizedAsMapValues this$0;

                
                {
                    this.this$0 = SynchronizedAsMapValues.this;
                    super(backingIterator);
                }
            }
;
        }

        private static final long serialVersionUID = 0L;

        SynchronizedAsMapValues(Collection delegate, Object mutex)
        {
            super(delegate, mutex);
        }
    }

    private static class SynchronizedAsMap extends SynchronizedMap
    {

        public Collection get(Object key)
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            Collection collection = (Collection)super.get(key);
            return collection != null ? Synchronized.typePreservingCollection(collection, mutex) : null;
            Exception exception;
            exception;
            throw exception;
        }

        public Set entrySet()
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            if(asMapEntrySet == null)
                asMapEntrySet = new SynchronizedAsMapEntries(_mthdelegate().entrySet(), mutex);
            return asMapEntrySet;
            Exception exception;
            exception;
            throw exception;
        }

        public Collection values()
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            if(asMapValues == null)
                asMapValues = new SynchronizedAsMapValues(_mthdelegate().values(), mutex);
            return asMapValues;
            Exception exception;
            exception;
            throw exception;
        }

        public boolean containsValue(Object o)
        {
            return values().contains(o);
        }

        public volatile Object get(Object obj)
        {
            return get(obj);
        }

        transient Set asMapEntrySet;
        transient Collection asMapValues;
        private static final long serialVersionUID = 0L;

        SynchronizedAsMap(Map delegate, Object mutex)
        {
            super(delegate, mutex);
        }
    }

    static class SynchronizedBiMap extends SynchronizedMap
        implements BiMap, Serializable
    {

        BiMap _mthdelegate()
        {
            return (BiMap)super._mthdelegate();
        }

        public Set values()
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            if(valueSet == null)
                valueSet = Synchronized.set(_mthdelegate().values(), mutex);
            return valueSet;
            Exception exception;
            exception;
            throw exception;
        }

        public Object forcePut(Object key, Object value)
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return _mthdelegate().forcePut(key, value);
            Exception exception;
            exception;
            throw exception;
        }

        public BiMap inverse()
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            if(inverse == null)
                inverse = new SynchronizedBiMap(_mthdelegate().inverse(), mutex, this);
            return inverse;
            Exception exception;
            exception;
            throw exception;
        }

        public volatile Collection values()
        {
            return values();
        }

        volatile Map _mthdelegate()
        {
            return _mthdelegate();
        }

        volatile Object _mthdelegate()
        {
            return _mthdelegate();
        }

        private transient Set valueSet;
        private transient BiMap inverse;
        private static final long serialVersionUID = 0L;

        private SynchronizedBiMap(BiMap delegate, Object mutex, BiMap inverse)
        {
            super(delegate, mutex);
            this.inverse = inverse;
        }

    }

    static class SynchronizedSortedMap extends SynchronizedMap
        implements SortedMap
    {

        SortedMap _mthdelegate()
        {
            return (SortedMap)super._mthdelegate();
        }

        public Comparator comparator()
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return _mthdelegate().comparator();
            Exception exception;
            exception;
            throw exception;
        }

        public Object firstKey()
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return _mthdelegate().firstKey();
            Exception exception;
            exception;
            throw exception;
        }

        public SortedMap headMap(Object toKey)
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return Synchronized.sortedMap(_mthdelegate().headMap(toKey), mutex);
            Exception exception;
            exception;
            throw exception;
        }

        public Object lastKey()
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return _mthdelegate().lastKey();
            Exception exception;
            exception;
            throw exception;
        }

        public SortedMap subMap(Object fromKey, Object toKey)
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return Synchronized.sortedMap(_mthdelegate().subMap(fromKey, toKey), mutex);
            Exception exception;
            exception;
            throw exception;
        }

        public SortedMap tailMap(Object fromKey)
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return Synchronized.sortedMap(_mthdelegate().tailMap(fromKey), mutex);
            Exception exception;
            exception;
            throw exception;
        }

        volatile Map _mthdelegate()
        {
            return _mthdelegate();
        }

        volatile Object _mthdelegate()
        {
            return _mthdelegate();
        }

        private static final long serialVersionUID = 0L;

        SynchronizedSortedMap(SortedMap delegate, Object mutex)
        {
            super(delegate, mutex);
        }
    }

    private static class SynchronizedMap extends SynchronizedObject
        implements Map
    {

        Map _mthdelegate()
        {
            return (Map)super._mthdelegate();
        }

        public void clear()
        {
            synchronized(mutex)
            {
                _mthdelegate().clear();
            }
        }

        public boolean containsKey(Object key)
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return _mthdelegate().containsKey(key);
            Exception exception;
            exception;
            throw exception;
        }

        public boolean containsValue(Object value)
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return _mthdelegate().containsValue(value);
            Exception exception;
            exception;
            throw exception;
        }

        public Set entrySet()
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            if(entrySet == null)
                entrySet = Synchronized.set(_mthdelegate().entrySet(), mutex);
            return entrySet;
            Exception exception;
            exception;
            throw exception;
        }

        public Object get(Object key)
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return _mthdelegate().get(key);
            Exception exception;
            exception;
            throw exception;
        }

        public boolean isEmpty()
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return _mthdelegate().isEmpty();
            Exception exception;
            exception;
            throw exception;
        }

        public Set keySet()
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            if(keySet == null)
                keySet = Synchronized.set(_mthdelegate().keySet(), mutex);
            return keySet;
            Exception exception;
            exception;
            throw exception;
        }

        public Object put(Object key, Object value)
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return _mthdelegate().put(key, value);
            Exception exception;
            exception;
            throw exception;
        }

        public void putAll(Map map)
        {
            synchronized(mutex)
            {
                _mthdelegate().putAll(map);
            }
        }

        public Object remove(Object key)
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return _mthdelegate().remove(key);
            Exception exception;
            exception;
            throw exception;
        }

        public int size()
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return _mthdelegate().size();
            Exception exception;
            exception;
            throw exception;
        }

        public Collection values()
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            if(values == null)
                values = Synchronized.collection(_mthdelegate().values(), mutex);
            return values;
            Exception exception;
            exception;
            throw exception;
        }

        public boolean equals(Object o)
        {
            if(o == this)
                return true;
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return _mthdelegate().equals(o);
            Exception exception;
            exception;
            throw exception;
        }

        public int hashCode()
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return _mthdelegate().hashCode();
            Exception exception;
            exception;
            throw exception;
        }

        volatile Object _mthdelegate()
        {
            return _mthdelegate();
        }

        transient Set keySet;
        transient Collection values;
        transient Set entrySet;
        private static final long serialVersionUID = 0L;

        SynchronizedMap(Map delegate, Object mutex)
        {
            super(delegate, mutex);
        }
    }

    private static class SynchronizedAsMapEntries extends SynchronizedSet
    {

        public Iterator iterator()
        {
            return new TransformedIterator(super.iterator()) {

                java.util.Map.Entry transform(final java.util.Map.Entry entry)
                {
                    return new ForwardingMapEntry() {

                        protected java.util.Map.Entry _mthdelegate()
                        {
                            return entry;
                        }

                        public Collection getValue()
                        {
                            return Synchronized.typePreservingCollection((Collection)entry.getValue(), mutex);
                        }

                        public volatile Object getValue()
                        {
                            return getValue();
                        }

                        protected volatile Object _mthdelegate()
                        {
                            return _mthdelegate();
                        }

                        final java.util.Map.Entry val$entry;
                        final _cls1 this$1;

                        
                        {
                            this.this$1 = _cls1.this;
                            entry = entry1;
                            super();
                        }
                    }
;
                }

                volatile Object transform(Object obj)
                {
                    return transform((java.util.Map.Entry)obj);
                }

                final SynchronizedAsMapEntries this$0;

                
                {
                    this.this$0 = SynchronizedAsMapEntries.this;
                    super(backingIterator);
                }
            }
;
        }

        public Object[] toArray()
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return ObjectArrays.toArrayImpl(_mthdelegate());
            Exception exception;
            exception;
            throw exception;
        }

        public Object[] toArray(Object array[])
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return ObjectArrays.toArrayImpl(_mthdelegate(), array);
            Exception exception;
            exception;
            throw exception;
        }

        public boolean contains(Object o)
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return Maps.containsEntryImpl(_mthdelegate(), o);
            Exception exception;
            exception;
            throw exception;
        }

        public boolean containsAll(Collection c)
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return Collections2.containsAllImpl(_mthdelegate(), c);
            Exception exception;
            exception;
            throw exception;
        }

        public boolean equals(Object o)
        {
            if(o == this)
                return true;
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return Sets.equalsImpl(_mthdelegate(), o);
            Exception exception;
            exception;
            throw exception;
        }

        public boolean remove(Object o)
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return Maps.removeEntryImpl(_mthdelegate(), o);
            Exception exception;
            exception;
            throw exception;
        }

        public boolean removeAll(Collection c)
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return Iterators.removeAll(_mthdelegate().iterator(), c);
            Exception exception;
            exception;
            throw exception;
        }

        public boolean retainAll(Collection c)
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return Iterators.retainAll(_mthdelegate().iterator(), c);
            Exception exception;
            exception;
            throw exception;
        }

        private static final long serialVersionUID = 0L;

        SynchronizedAsMapEntries(Set delegate, Object mutex)
        {
            super(delegate, mutex);
        }
    }

    private static class SynchronizedSortedSetMultimap extends SynchronizedSetMultimap
        implements SortedSetMultimap
    {

        SortedSetMultimap _mthdelegate()
        {
            return (SortedSetMultimap)super._mthdelegate();
        }

        public SortedSet get(Object key)
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return Synchronized.sortedSet(_mthdelegate().get(key), mutex);
            Exception exception;
            exception;
            throw exception;
        }

        public SortedSet removeAll(Object key)
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return _mthdelegate().removeAll(key);
            Exception exception;
            exception;
            throw exception;
        }

        public SortedSet replaceValues(Object key, Iterable values)
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return _mthdelegate().replaceValues(key, values);
            Exception exception;
            exception;
            throw exception;
        }

        public Comparator valueComparator()
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return _mthdelegate().valueComparator();
            Exception exception;
            exception;
            throw exception;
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

        volatile SetMultimap _mthdelegate()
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

        volatile Multimap _mthdelegate()
        {
            return _mthdelegate();
        }

        volatile Object _mthdelegate()
        {
            return _mthdelegate();
        }

        private static final long serialVersionUID = 0L;

        SynchronizedSortedSetMultimap(SortedSetMultimap delegate, Object mutex)
        {
            super(delegate, mutex);
        }
    }

    private static class SynchronizedSetMultimap extends SynchronizedMultimap
        implements SetMultimap
    {

        SetMultimap _mthdelegate()
        {
            return (SetMultimap)super._mthdelegate();
        }

        public Set get(Object key)
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return Synchronized.set(_mthdelegate().get(key), mutex);
            Exception exception;
            exception;
            throw exception;
        }

        public Set removeAll(Object key)
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return _mthdelegate().removeAll(key);
            Exception exception;
            exception;
            throw exception;
        }

        public Set replaceValues(Object key, Iterable values)
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return _mthdelegate().replaceValues(key, values);
            Exception exception;
            exception;
            throw exception;
        }

        public Set entries()
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            if(entrySet == null)
                entrySet = Synchronized.set(_mthdelegate().entries(), mutex);
            return entrySet;
            Exception exception;
            exception;
            throw exception;
        }

        public volatile Collection entries()
        {
            return entries();
        }

        public volatile Collection removeAll(Object obj)
        {
            return removeAll(obj);
        }

        public volatile Collection replaceValues(Object obj, Iterable iterable)
        {
            return replaceValues(obj, iterable);
        }

        public volatile Collection get(Object obj)
        {
            return get(obj);
        }

        volatile Multimap _mthdelegate()
        {
            return _mthdelegate();
        }

        volatile Object _mthdelegate()
        {
            return _mthdelegate();
        }

        transient Set entrySet;
        private static final long serialVersionUID = 0L;

        SynchronizedSetMultimap(SetMultimap delegate, Object mutex)
        {
            super(delegate, mutex);
        }
    }

    private static class SynchronizedListMultimap extends SynchronizedMultimap
        implements ListMultimap
    {

        ListMultimap _mthdelegate()
        {
            return (ListMultimap)super._mthdelegate();
        }

        public List get(Object key)
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return Synchronized.list(_mthdelegate().get(key), mutex);
            Exception exception;
            exception;
            throw exception;
        }

        public List removeAll(Object key)
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return _mthdelegate().removeAll(key);
            Exception exception;
            exception;
            throw exception;
        }

        public List replaceValues(Object key, Iterable values)
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return _mthdelegate().replaceValues(key, values);
            Exception exception;
            exception;
            throw exception;
        }

        public volatile Collection removeAll(Object obj)
        {
            return removeAll(obj);
        }

        public volatile Collection replaceValues(Object obj, Iterable iterable)
        {
            return replaceValues(obj, iterable);
        }

        public volatile Collection get(Object obj)
        {
            return get(obj);
        }

        volatile Multimap _mthdelegate()
        {
            return _mthdelegate();
        }

        volatile Object _mthdelegate()
        {
            return _mthdelegate();
        }

        private static final long serialVersionUID = 0L;

        SynchronizedListMultimap(ListMultimap delegate, Object mutex)
        {
            super(delegate, mutex);
        }
    }

    private static class SynchronizedMultimap extends SynchronizedObject
        implements Multimap
    {

        Multimap _mthdelegate()
        {
            return (Multimap)super._mthdelegate();
        }

        public int size()
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return _mthdelegate().size();
            Exception exception;
            exception;
            throw exception;
        }

        public boolean isEmpty()
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return _mthdelegate().isEmpty();
            Exception exception;
            exception;
            throw exception;
        }

        public boolean containsKey(Object key)
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return _mthdelegate().containsKey(key);
            Exception exception;
            exception;
            throw exception;
        }

        public boolean containsValue(Object value)
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return _mthdelegate().containsValue(value);
            Exception exception;
            exception;
            throw exception;
        }

        public boolean containsEntry(Object key, Object value)
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return _mthdelegate().containsEntry(key, value);
            Exception exception;
            exception;
            throw exception;
        }

        public Collection get(Object key)
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return Synchronized.typePreservingCollection(_mthdelegate().get(key), mutex);
            Exception exception;
            exception;
            throw exception;
        }

        public boolean put(Object key, Object value)
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return _mthdelegate().put(key, value);
            Exception exception;
            exception;
            throw exception;
        }

        public boolean putAll(Object key, Iterable values)
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return _mthdelegate().putAll(key, values);
            Exception exception;
            exception;
            throw exception;
        }

        public boolean putAll(Multimap multimap)
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return _mthdelegate().putAll(multimap);
            Exception exception;
            exception;
            throw exception;
        }

        public Collection replaceValues(Object key, Iterable values)
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return _mthdelegate().replaceValues(key, values);
            Exception exception;
            exception;
            throw exception;
        }

        public boolean remove(Object key, Object value)
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return _mthdelegate().remove(key, value);
            Exception exception;
            exception;
            throw exception;
        }

        public Collection removeAll(Object key)
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return _mthdelegate().removeAll(key);
            Exception exception;
            exception;
            throw exception;
        }

        public void clear()
        {
            synchronized(mutex)
            {
                _mthdelegate().clear();
            }
        }

        public Set keySet()
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            if(keySet == null)
                keySet = Synchronized.typePreservingSet(_mthdelegate().keySet(), mutex);
            return keySet;
            Exception exception;
            exception;
            throw exception;
        }

        public Collection values()
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            if(valuesCollection == null)
                valuesCollection = Synchronized.collection(_mthdelegate().values(), mutex);
            return valuesCollection;
            Exception exception;
            exception;
            throw exception;
        }

        public Collection entries()
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            if(entries == null)
                entries = Synchronized.typePreservingCollection(_mthdelegate().entries(), mutex);
            return entries;
            Exception exception;
            exception;
            throw exception;
        }

        public Map asMap()
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            if(asMap == null)
                asMap = new SynchronizedAsMap(_mthdelegate().asMap(), mutex);
            return asMap;
            Exception exception;
            exception;
            throw exception;
        }

        public Multiset keys()
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            if(keys == null)
                keys = Synchronized.multiset(_mthdelegate().keys(), mutex);
            return keys;
            Exception exception;
            exception;
            throw exception;
        }

        public boolean equals(Object o)
        {
            if(o == this)
                return true;
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return _mthdelegate().equals(o);
            Exception exception;
            exception;
            throw exception;
        }

        public int hashCode()
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return _mthdelegate().hashCode();
            Exception exception;
            exception;
            throw exception;
        }

        volatile Object _mthdelegate()
        {
            return _mthdelegate();
        }

        transient Set keySet;
        transient Collection valuesCollection;
        transient Collection entries;
        transient Map asMap;
        transient Multiset keys;
        private static final long serialVersionUID = 0L;

        SynchronizedMultimap(Multimap delegate, Object mutex)
        {
            super(delegate, mutex);
        }
    }

    private static class SynchronizedMultiset extends SynchronizedCollection
        implements Multiset
    {

        Multiset _mthdelegate()
        {
            return (Multiset)super._mthdelegate();
        }

        public int count(Object o)
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return _mthdelegate().count(o);
            Exception exception;
            exception;
            throw exception;
        }

        public int add(Object e, int n)
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return _mthdelegate().add(e, n);
            Exception exception;
            exception;
            throw exception;
        }

        public int remove(Object o, int n)
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return _mthdelegate().remove(o, n);
            Exception exception;
            exception;
            throw exception;
        }

        public int setCount(Object element, int count)
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return _mthdelegate().setCount(element, count);
            Exception exception;
            exception;
            throw exception;
        }

        public boolean setCount(Object element, int oldCount, int newCount)
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return _mthdelegate().setCount(element, oldCount, newCount);
            Exception exception;
            exception;
            throw exception;
        }

        public Set elementSet()
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            if(elementSet == null)
                elementSet = Synchronized.typePreservingSet(_mthdelegate().elementSet(), mutex);
            return elementSet;
            Exception exception;
            exception;
            throw exception;
        }

        public Set entrySet()
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            if(entrySet == null)
                entrySet = Synchronized.typePreservingSet(_mthdelegate().entrySet(), mutex);
            return entrySet;
            Exception exception;
            exception;
            throw exception;
        }

        public boolean equals(Object o)
        {
            if(o == this)
                return true;
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return _mthdelegate().equals(o);
            Exception exception;
            exception;
            throw exception;
        }

        public int hashCode()
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return _mthdelegate().hashCode();
            Exception exception;
            exception;
            throw exception;
        }

        volatile Collection _mthdelegate()
        {
            return _mthdelegate();
        }

        volatile Object _mthdelegate()
        {
            return _mthdelegate();
        }

        transient Set elementSet;
        transient Set entrySet;
        private static final long serialVersionUID = 0L;

        SynchronizedMultiset(Multiset delegate, Object mutex)
        {
            super(delegate, mutex);
        }
    }

    private static class SynchronizedRandomAccessList extends SynchronizedList
        implements RandomAccess
    {

        private static final long serialVersionUID = 0L;

        SynchronizedRandomAccessList(List list, Object mutex)
        {
            super(list, mutex);
        }
    }

    private static class SynchronizedList extends SynchronizedCollection
        implements List
    {

        List _mthdelegate()
        {
            return (List)super._mthdelegate();
        }

        public void add(int index, Object element)
        {
            synchronized(mutex)
            {
                _mthdelegate().add(index, element);
            }
        }

        public boolean addAll(int index, Collection c)
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return _mthdelegate().addAll(index, c);
            Exception exception;
            exception;
            throw exception;
        }

        public Object get(int index)
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return _mthdelegate().get(index);
            Exception exception;
            exception;
            throw exception;
        }

        public int indexOf(Object o)
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return _mthdelegate().indexOf(o);
            Exception exception;
            exception;
            throw exception;
        }

        public int lastIndexOf(Object o)
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return _mthdelegate().lastIndexOf(o);
            Exception exception;
            exception;
            throw exception;
        }

        public ListIterator listIterator()
        {
            return _mthdelegate().listIterator();
        }

        public ListIterator listIterator(int index)
        {
            return _mthdelegate().listIterator(index);
        }

        public Object remove(int index)
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return _mthdelegate().remove(index);
            Exception exception;
            exception;
            throw exception;
        }

        public Object set(int index, Object element)
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return _mthdelegate().set(index, element);
            Exception exception;
            exception;
            throw exception;
        }

        public List subList(int fromIndex, int toIndex)
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return Synchronized.list(_mthdelegate().subList(fromIndex, toIndex), mutex);
            Exception exception;
            exception;
            throw exception;
        }

        public boolean equals(Object o)
        {
            if(o == this)
                return true;
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return _mthdelegate().equals(o);
            Exception exception;
            exception;
            throw exception;
        }

        public int hashCode()
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return _mthdelegate().hashCode();
            Exception exception;
            exception;
            throw exception;
        }

        volatile Collection _mthdelegate()
        {
            return _mthdelegate();
        }

        volatile Object _mthdelegate()
        {
            return _mthdelegate();
        }

        private static final long serialVersionUID = 0L;

        SynchronizedList(List delegate, Object mutex)
        {
            super(delegate, mutex);
        }
    }

    static class SynchronizedSortedSet extends SynchronizedSet
        implements SortedSet
    {

        SortedSet _mthdelegate()
        {
            return (SortedSet)super._mthdelegate();
        }

        public Comparator comparator()
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return _mthdelegate().comparator();
            Exception exception;
            exception;
            throw exception;
        }

        public SortedSet subSet(Object fromElement, Object toElement)
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return Synchronized.sortedSet(_mthdelegate().subSet(fromElement, toElement), mutex);
            Exception exception;
            exception;
            throw exception;
        }

        public SortedSet headSet(Object toElement)
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return Synchronized.sortedSet(_mthdelegate().headSet(toElement), mutex);
            Exception exception;
            exception;
            throw exception;
        }

        public SortedSet tailSet(Object fromElement)
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return Synchronized.sortedSet(_mthdelegate().tailSet(fromElement), mutex);
            Exception exception;
            exception;
            throw exception;
        }

        public Object first()
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return _mthdelegate().first();
            Exception exception;
            exception;
            throw exception;
        }

        public Object last()
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return _mthdelegate().last();
            Exception exception;
            exception;
            throw exception;
        }

        volatile Set _mthdelegate()
        {
            return _mthdelegate();
        }

        volatile Collection _mthdelegate()
        {
            return _mthdelegate();
        }

        volatile Object _mthdelegate()
        {
            return _mthdelegate();
        }

        private static final long serialVersionUID = 0L;

        SynchronizedSortedSet(SortedSet delegate, Object mutex)
        {
            super(delegate, mutex);
        }
    }

    static class SynchronizedSet extends SynchronizedCollection
        implements Set
    {

        Set _mthdelegate()
        {
            return (Set)super._mthdelegate();
        }

        public boolean equals(Object o)
        {
            if(o == this)
                return true;
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return _mthdelegate().equals(o);
            Exception exception;
            exception;
            throw exception;
        }

        public int hashCode()
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return _mthdelegate().hashCode();
            Exception exception;
            exception;
            throw exception;
        }

        volatile Collection _mthdelegate()
        {
            return _mthdelegate();
        }

        volatile Object _mthdelegate()
        {
            return _mthdelegate();
        }

        private static final long serialVersionUID = 0L;

        SynchronizedSet(Set delegate, Object mutex)
        {
            super(delegate, mutex);
        }
    }

    static class SynchronizedCollection extends SynchronizedObject
        implements Collection
    {

        Collection _mthdelegate()
        {
            return (Collection)super._mthdelegate();
        }

        public boolean add(Object e)
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return _mthdelegate().add(e);
            Exception exception;
            exception;
            throw exception;
        }

        public boolean addAll(Collection c)
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return _mthdelegate().addAll(c);
            Exception exception;
            exception;
            throw exception;
        }

        public void clear()
        {
            synchronized(mutex)
            {
                _mthdelegate().clear();
            }
        }

        public boolean contains(Object o)
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return _mthdelegate().contains(o);
            Exception exception;
            exception;
            throw exception;
        }

        public boolean containsAll(Collection c)
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return _mthdelegate().containsAll(c);
            Exception exception;
            exception;
            throw exception;
        }

        public boolean isEmpty()
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return _mthdelegate().isEmpty();
            Exception exception;
            exception;
            throw exception;
        }

        public Iterator iterator()
        {
            return _mthdelegate().iterator();
        }

        public boolean remove(Object o)
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return _mthdelegate().remove(o);
            Exception exception;
            exception;
            throw exception;
        }

        public boolean removeAll(Collection c)
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return _mthdelegate().removeAll(c);
            Exception exception;
            exception;
            throw exception;
        }

        public boolean retainAll(Collection c)
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return _mthdelegate().retainAll(c);
            Exception exception;
            exception;
            throw exception;
        }

        public int size()
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return _mthdelegate().size();
            Exception exception;
            exception;
            throw exception;
        }

        public Object[] toArray()
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return _mthdelegate().toArray();
            Exception exception;
            exception;
            throw exception;
        }

        public Object[] toArray(Object a[])
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return _mthdelegate().toArray(a);
            Exception exception;
            exception;
            throw exception;
        }

        volatile Object _mthdelegate()
        {
            return _mthdelegate();
        }

        private static final long serialVersionUID = 0L;

        private SynchronizedCollection(Collection delegate, Object mutex)
        {
            super(delegate, mutex);
        }

    }

    static class SynchronizedObject
        implements Serializable
    {

        Object _mthdelegate()
        {
            return _flddelegate;
        }

        public String toString()
        {
            Object obj = mutex;
            JVM INSTR monitorenter ;
            return _flddelegate.toString();
            Exception exception;
            exception;
            throw exception;
        }

        private void writeObject(ObjectOutputStream stream)
            throws IOException
        {
            synchronized(mutex)
            {
                stream.defaultWriteObject();
            }
        }

        final Object _flddelegate;
        final Object mutex;
        private static final long serialVersionUID = 0L;

        SynchronizedObject(Object delegate, Object mutex)
        {
            _flddelegate = Preconditions.checkNotNull(delegate);
            this.mutex = mutex != null ? mutex : ((Object) (this));
        }
    }


    private Synchronized()
    {
    }

    private static Collection collection(Collection collection, Object mutex)
    {
        return new SynchronizedCollection(collection, mutex);
    }

    static Set set(Set set, Object mutex)
    {
        return new SynchronizedSet(set, mutex);
    }

    private static SortedSet sortedSet(SortedSet set, Object mutex)
    {
        return new SynchronizedSortedSet(set, mutex);
    }

    private static List list(List list, Object mutex)
    {
        return ((List) ((list instanceof RandomAccess) ? new SynchronizedRandomAccessList(list, mutex) : new SynchronizedList(list, mutex)));
    }

    static Multiset multiset(Multiset multiset, Object mutex)
    {
        if((multiset instanceof SynchronizedMultiset) || (multiset instanceof ImmutableMultiset))
            return multiset;
        else
            return new SynchronizedMultiset(multiset, mutex);
    }

    static Multimap multimap(Multimap multimap, Object mutex)
    {
        if((multimap instanceof SynchronizedMultimap) || (multimap instanceof BaseImmutableMultimap))
            return multimap;
        else
            return new SynchronizedMultimap(multimap, mutex);
    }

    static ListMultimap listMultimap(ListMultimap multimap, Object mutex)
    {
        if((multimap instanceof SynchronizedListMultimap) || (multimap instanceof BaseImmutableMultimap))
            return multimap;
        else
            return new SynchronizedListMultimap(multimap, mutex);
    }

    static SetMultimap setMultimap(SetMultimap multimap, Object mutex)
    {
        if((multimap instanceof SynchronizedSetMultimap) || (multimap instanceof BaseImmutableMultimap))
            return multimap;
        else
            return new SynchronizedSetMultimap(multimap, mutex);
    }

    static SortedSetMultimap sortedSetMultimap(SortedSetMultimap multimap, Object mutex)
    {
        if(multimap instanceof SynchronizedSortedSetMultimap)
            return multimap;
        else
            return new SynchronizedSortedSetMultimap(multimap, mutex);
    }

    private static Collection typePreservingCollection(Collection collection, Object mutex)
    {
        if(collection instanceof SortedSet)
            return sortedSet((SortedSet)collection, mutex);
        if(collection instanceof Set)
            return set((Set)collection, mutex);
        if(collection instanceof List)
            return list((List)collection, mutex);
        else
            return collection(collection, mutex);
    }

    private static Set typePreservingSet(Set set, Object mutex)
    {
        if(set instanceof SortedSet)
            return sortedSet((SortedSet)set, mutex);
        else
            return set(set, mutex);
    }

    static Map map(Map map, Object mutex)
    {
        return new SynchronizedMap(map, mutex);
    }

    static SortedMap sortedMap(SortedMap sortedMap, Object mutex)
    {
        return new SynchronizedSortedMap(sortedMap, mutex);
    }

    static BiMap biMap(BiMap bimap, Object mutex)
    {
        if((bimap instanceof SynchronizedBiMap) || (bimap instanceof ImmutableBiMap))
            return bimap;
        else
            return new SynchronizedBiMap(bimap, mutex, null);
    }

    static NavigableSet navigableSet(NavigableSet navigableSet, Object mutex)
    {
        return new SynchronizedNavigableSet(navigableSet, mutex);
    }

    static NavigableSet navigableSet(NavigableSet navigableSet)
    {
        return navigableSet(navigableSet, null);
    }

    static NavigableMap navigableMap(NavigableMap navigableMap)
    {
        return navigableMap(navigableMap, null);
    }

    static NavigableMap navigableMap(NavigableMap navigableMap, Object mutex)
    {
        return new SynchronizedNavigableMap(navigableMap, mutex);
    }

    private static java.util.Map.Entry nullableSynchronizedEntry(java.util.Map.Entry entry, Object mutex)
    {
        if(entry == null)
            return null;
        else
            return new SynchronizedEntry(entry, mutex);
    }

    static Queue queue(Queue queue, Object mutex)
    {
        return ((Queue) ((queue instanceof SynchronizedQueue) ? queue : new SynchronizedQueue(queue, mutex)));
    }

    static Deque deque(Deque deque, Object mutex)
    {
        return new SynchronizedDeque(deque, mutex);
    }

    static Table table(Table table, Object mutex)
    {
        return new SynchronizedTable(table, mutex);
    }






}
