// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Maps.java

package com.google.common.collect;

import com.google.common.base.*;
import com.google.common.primitives.Ints;
import java.io.Serializable;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

// Referenced classes of package com.google.common.collect:
//            ImmutableEnumMap, ImmutableEntry, BiMap, Range, 
//            ImmutableMap, CollectPreconditions, Ordering, Synchronized, 
//            Iterators, Collections2, BoundType, MapDifference, 
//            SortedMapDifference, UnmodifiableIterator, ForwardingMap, Sets, 
//            ForwardingSortedMap, Lists, TransformedIterator, ForwardingSet, 
//            ForwardingMapEntry, AbstractNavigableMap, Iterables, ForwardingCollection, 
//            AbstractMapEntry, ForwardingNavigableSet, ForwardingSortedSet

public final class Maps
{
    static abstract class DescendingMap extends ForwardingMap
        implements NavigableMap
    {

        abstract NavigableMap forward();

        protected final Map _mthdelegate()
        {
            return forward();
        }

        public Comparator comparator()
        {
            Comparator result = comparator;
            if(result == null)
            {
                Comparator forwardCmp = forward().comparator();
                if(forwardCmp == null)
                    forwardCmp = Ordering.natural();
                result = comparator = reverse(forwardCmp);
            }
            return result;
        }

        private static Ordering reverse(Comparator forward)
        {
            return Ordering.from(forward).reverse();
        }

        public Object firstKey()
        {
            return forward().lastKey();
        }

        public Object lastKey()
        {
            return forward().firstKey();
        }

        public java.util.Map.Entry lowerEntry(Object key)
        {
            return forward().higherEntry(key);
        }

        public Object lowerKey(Object key)
        {
            return forward().higherKey(key);
        }

        public java.util.Map.Entry floorEntry(Object key)
        {
            return forward().ceilingEntry(key);
        }

        public Object floorKey(Object key)
        {
            return forward().ceilingKey(key);
        }

        public java.util.Map.Entry ceilingEntry(Object key)
        {
            return forward().floorEntry(key);
        }

        public Object ceilingKey(Object key)
        {
            return forward().floorKey(key);
        }

        public java.util.Map.Entry higherEntry(Object key)
        {
            return forward().lowerEntry(key);
        }

        public Object higherKey(Object key)
        {
            return forward().lowerKey(key);
        }

        public java.util.Map.Entry firstEntry()
        {
            return forward().lastEntry();
        }

        public java.util.Map.Entry lastEntry()
        {
            return forward().firstEntry();
        }

        public java.util.Map.Entry pollFirstEntry()
        {
            return forward().pollLastEntry();
        }

        public java.util.Map.Entry pollLastEntry()
        {
            return forward().pollFirstEntry();
        }

        public NavigableMap descendingMap()
        {
            return forward();
        }

        public Set entrySet()
        {
            Set result = entrySet;
            return result != null ? result : (entrySet = createEntrySet());
        }

        abstract Iterator entryIterator();

        Set createEntrySet()
        {
            class _cls1EntrySetImpl extends EntrySet
            {

                Map map()
                {
                    return DescendingMap.this;
                }

                public Iterator iterator()
                {
                    return entryIterator();
                }

                final DescendingMap this$0;

                _cls1EntrySetImpl()
                {
                    this.this$0 = DescendingMap.this;
                    super();
                }
            }

            return new _cls1EntrySetImpl();
        }

        public Set keySet()
        {
            return navigableKeySet();
        }

        public NavigableSet navigableKeySet()
        {
            NavigableSet result = navigableKeySet;
            return result != null ? result : (navigableKeySet = new NavigableKeySet(this));
        }

        public NavigableSet descendingKeySet()
        {
            return forward().navigableKeySet();
        }

        public NavigableMap subMap(Object fromKey, boolean fromInclusive, Object toKey, boolean toInclusive)
        {
            return forward().subMap(toKey, toInclusive, fromKey, fromInclusive).descendingMap();
        }

        public SortedMap subMap(Object fromKey, Object toKey)
        {
            return subMap(fromKey, true, toKey, false);
        }

        public NavigableMap headMap(Object toKey, boolean inclusive)
        {
            return forward().tailMap(toKey, inclusive).descendingMap();
        }

        public SortedMap headMap(Object toKey)
        {
            return headMap(toKey, false);
        }

        public NavigableMap tailMap(Object fromKey, boolean inclusive)
        {
            return forward().headMap(fromKey, inclusive).descendingMap();
        }

        public SortedMap tailMap(Object fromKey)
        {
            return tailMap(fromKey, true);
        }

        public Collection values()
        {
            return new Values(this);
        }

        public String toString()
        {
            return standardToString();
        }

        protected volatile Object _mthdelegate()
        {
            return _mthdelegate();
        }

        private transient Comparator comparator;
        private transient Set entrySet;
        private transient NavigableSet navigableKeySet;

        DescendingMap()
        {
        }
    }

    static abstract class EntrySet extends Sets.ImprovedAbstractSet
    {

        abstract Map map();

        public int size()
        {
            return map().size();
        }

        public void clear()
        {
            map().clear();
        }

        public boolean contains(Object o)
        {
            if(o instanceof java.util.Map.Entry)
            {
                java.util.Map.Entry entry = (java.util.Map.Entry)o;
                Object key = entry.getKey();
                Object value = Maps.safeGet(map(), key);
                return Objects.equal(value, entry.getValue()) && (value != null || map().containsKey(key));
            } else
            {
                return false;
            }
        }

        public boolean isEmpty()
        {
            return map().isEmpty();
        }

        public boolean remove(Object o)
        {
            if(contains(o))
            {
                java.util.Map.Entry entry = (java.util.Map.Entry)o;
                return map().keySet().remove(entry.getKey());
            } else
            {
                return false;
            }
        }

        public boolean removeAll(Collection c)
        {
            try
            {
                return super.removeAll((Collection)Preconditions.checkNotNull(c));
            }
            catch(UnsupportedOperationException e)
            {
                return Sets.removeAllImpl(this, c.iterator());
            }
        }

        public boolean retainAll(Collection c)
        {
            Set keys;
            Iterator iterator;
            try
            {
                return super.retainAll((Collection)Preconditions.checkNotNull(c));
            }
            catch(UnsupportedOperationException e)
            {
                keys = Sets.newHashSetWithExpectedSize(c.size());
                iterator = c.iterator();
            }
            do
            {
                if(!iterator.hasNext())
                    break;
                Object o = iterator.next();
                if(contains(o))
                {
                    java.util.Map.Entry entry = (java.util.Map.Entry)o;
                    keys.add(entry.getKey());
                }
            } while(true);
            return map().keySet().retainAll(keys);
        }

        EntrySet()
        {
        }
    }

    static class Values extends AbstractCollection
    {

        final Map map()
        {
            return map;
        }

        public Iterator iterator()
        {
            return Maps.valueIterator(map().entrySet().iterator());
        }

        public boolean remove(Object o)
        {
            Iterator iterator1;
            try
            {
                return super.remove(o);
            }
            catch(UnsupportedOperationException e)
            {
                iterator1 = map().entrySet().iterator();
            }
            while(iterator1.hasNext()) 
            {
                java.util.Map.Entry entry = (java.util.Map.Entry)iterator1.next();
                if(Objects.equal(o, entry.getValue()))
                {
                    map().remove(entry.getKey());
                    return true;
                }
            }
            return false;
        }

        public boolean removeAll(Collection c)
        {
            Set toRemove;
            Iterator iterator1;
            try
            {
                return super.removeAll((Collection)Preconditions.checkNotNull(c));
            }
            catch(UnsupportedOperationException e)
            {
                toRemove = Sets.newHashSet();
                iterator1 = map().entrySet().iterator();
            }
            do
            {
                if(!iterator1.hasNext())
                    break;
                java.util.Map.Entry entry = (java.util.Map.Entry)iterator1.next();
                if(c.contains(entry.getValue()))
                    toRemove.add(entry.getKey());
            } while(true);
            return map().keySet().removeAll(toRemove);
        }

        public boolean retainAll(Collection c)
        {
            Set toRetain;
            Iterator iterator1;
            try
            {
                return super.retainAll((Collection)Preconditions.checkNotNull(c));
            }
            catch(UnsupportedOperationException e)
            {
                toRetain = Sets.newHashSet();
                iterator1 = map().entrySet().iterator();
            }
            do
            {
                if(!iterator1.hasNext())
                    break;
                java.util.Map.Entry entry = (java.util.Map.Entry)iterator1.next();
                if(c.contains(entry.getValue()))
                    toRetain.add(entry.getKey());
            } while(true);
            return map().keySet().retainAll(toRetain);
        }

        public int size()
        {
            return map().size();
        }

        public boolean isEmpty()
        {
            return map().isEmpty();
        }

        public boolean contains(Object o)
        {
            return map().containsValue(o);
        }

        public void clear()
        {
            map().clear();
        }

        final Map map;

        Values(Map map)
        {
            this.map = (Map)Preconditions.checkNotNull(map);
        }
    }

    static class NavigableKeySet extends SortedKeySet
        implements NavigableSet
    {

        NavigableMap map()
        {
            return (NavigableMap)map;
        }

        public Object lower(Object e)
        {
            return map().lowerKey(e);
        }

        public Object floor(Object e)
        {
            return map().floorKey(e);
        }

        public Object ceiling(Object e)
        {
            return map().ceilingKey(e);
        }

        public Object higher(Object e)
        {
            return map().higherKey(e);
        }

        public Object pollFirst()
        {
            return Maps.keyOrNull(map().pollFirstEntry());
        }

        public Object pollLast()
        {
            return Maps.keyOrNull(map().pollLastEntry());
        }

        public NavigableSet descendingSet()
        {
            return map().descendingKeySet();
        }

        public Iterator descendingIterator()
        {
            return descendingSet().iterator();
        }

        public NavigableSet subSet(Object fromElement, boolean fromInclusive, Object toElement, boolean toInclusive)
        {
            return map().subMap(fromElement, fromInclusive, toElement, toInclusive).navigableKeySet();
        }

        public SortedSet subSet(Object fromElement, Object toElement)
        {
            return subSet(fromElement, true, toElement, false);
        }

        public NavigableSet headSet(Object toElement, boolean inclusive)
        {
            return map().headMap(toElement, inclusive).navigableKeySet();
        }

        public SortedSet headSet(Object toElement)
        {
            return headSet(toElement, false);
        }

        public NavigableSet tailSet(Object fromElement, boolean inclusive)
        {
            return map().tailMap(fromElement, inclusive).navigableKeySet();
        }

        public SortedSet tailSet(Object fromElement)
        {
            return tailSet(fromElement, true);
        }

        volatile SortedMap map()
        {
            return map();
        }

        volatile Map map()
        {
            return map();
        }

        NavigableKeySet(NavigableMap map)
        {
            super(map);
        }
    }

    static class SortedKeySet extends KeySet
        implements SortedSet
    {

        SortedMap map()
        {
            return (SortedMap)super.map();
        }

        public Comparator comparator()
        {
            return map().comparator();
        }

        public SortedSet subSet(Object fromElement, Object toElement)
        {
            return new SortedKeySet(map().subMap(fromElement, toElement));
        }

        public SortedSet headSet(Object toElement)
        {
            return new SortedKeySet(map().headMap(toElement));
        }

        public SortedSet tailSet(Object fromElement)
        {
            return new SortedKeySet(map().tailMap(fromElement));
        }

        public Object first()
        {
            return map().firstKey();
        }

        public Object last()
        {
            return map().lastKey();
        }

        volatile Map map()
        {
            return map();
        }

        SortedKeySet(SortedMap map)
        {
            super(map);
        }
    }

    static class KeySet extends Sets.ImprovedAbstractSet
    {

        Map map()
        {
            return map;
        }

        public Iterator iterator()
        {
            return Maps.keyIterator(map().entrySet().iterator());
        }

        public int size()
        {
            return map().size();
        }

        public boolean isEmpty()
        {
            return map().isEmpty();
        }

        public boolean contains(Object o)
        {
            return map().containsKey(o);
        }

        public boolean remove(Object o)
        {
            if(contains(o))
            {
                map().remove(o);
                return true;
            } else
            {
                return false;
            }
        }

        public void clear()
        {
            map().clear();
        }

        final Map map;

        KeySet(Map map)
        {
            this.map = (Map)Preconditions.checkNotNull(map);
        }
    }

    static abstract class IteratorBasedAbstractMap extends AbstractMap
    {

        public abstract int size();

        abstract Iterator entryIterator();

        public Set entrySet()
        {
            return new EntrySet() {

                Map map()
                {
                    return IteratorBasedAbstractMap.this;
                }

                public Iterator iterator()
                {
                    return entryIterator();
                }

                final IteratorBasedAbstractMap this$0;

                
                {
                    this.this$0 = IteratorBasedAbstractMap.this;
                    super();
                }
            }
;
        }

        public void clear()
        {
            Iterators.clear(entryIterator());
        }

        IteratorBasedAbstractMap()
        {
        }
    }

    static abstract class ViewCachingAbstractMap extends AbstractMap
    {

        abstract Set createEntrySet();

        public Set entrySet()
        {
            Set result = entrySet;
            return result != null ? result : (entrySet = createEntrySet());
        }

        public Set keySet()
        {
            Set result = keySet;
            return result != null ? result : (keySet = createKeySet());
        }

        Set createKeySet()
        {
            return new KeySet(this);
        }

        public Collection values()
        {
            Collection result = values;
            return result != null ? result : (values = createValues());
        }

        Collection createValues()
        {
            return new Values(this);
        }

        private transient Set entrySet;
        private transient Set keySet;
        private transient Collection values;

        ViewCachingAbstractMap()
        {
        }
    }

    static class UnmodifiableNavigableMap extends ForwardingSortedMap
        implements NavigableMap, Serializable
    {

        protected SortedMap _mthdelegate()
        {
            return Collections.unmodifiableSortedMap(_flddelegate);
        }

        public java.util.Map.Entry lowerEntry(Object key)
        {
            return Maps.unmodifiableOrNull(_flddelegate.lowerEntry(key));
        }

        public Object lowerKey(Object key)
        {
            return _flddelegate.lowerKey(key);
        }

        public java.util.Map.Entry floorEntry(Object key)
        {
            return Maps.unmodifiableOrNull(_flddelegate.floorEntry(key));
        }

        public Object floorKey(Object key)
        {
            return _flddelegate.floorKey(key);
        }

        public java.util.Map.Entry ceilingEntry(Object key)
        {
            return Maps.unmodifiableOrNull(_flddelegate.ceilingEntry(key));
        }

        public Object ceilingKey(Object key)
        {
            return _flddelegate.ceilingKey(key);
        }

        public java.util.Map.Entry higherEntry(Object key)
        {
            return Maps.unmodifiableOrNull(_flddelegate.higherEntry(key));
        }

        public Object higherKey(Object key)
        {
            return _flddelegate.higherKey(key);
        }

        public java.util.Map.Entry firstEntry()
        {
            return Maps.unmodifiableOrNull(_flddelegate.firstEntry());
        }

        public java.util.Map.Entry lastEntry()
        {
            return Maps.unmodifiableOrNull(_flddelegate.lastEntry());
        }

        public final java.util.Map.Entry pollFirstEntry()
        {
            throw new UnsupportedOperationException();
        }

        public final java.util.Map.Entry pollLastEntry()
        {
            throw new UnsupportedOperationException();
        }

        public NavigableMap descendingMap()
        {
            UnmodifiableNavigableMap result = descendingMap;
            return result != null ? result : (descendingMap = new UnmodifiableNavigableMap(_flddelegate.descendingMap(), this));
        }

        public Set keySet()
        {
            return navigableKeySet();
        }

        public NavigableSet navigableKeySet()
        {
            return Sets.unmodifiableNavigableSet(_flddelegate.navigableKeySet());
        }

        public NavigableSet descendingKeySet()
        {
            return Sets.unmodifiableNavigableSet(_flddelegate.descendingKeySet());
        }

        public SortedMap subMap(Object fromKey, Object toKey)
        {
            return subMap(fromKey, true, toKey, false);
        }

        public NavigableMap subMap(Object fromKey, boolean fromInclusive, Object toKey, boolean toInclusive)
        {
            return Maps.unmodifiableNavigableMap(_flddelegate.subMap(fromKey, fromInclusive, toKey, toInclusive));
        }

        public SortedMap headMap(Object toKey)
        {
            return headMap(toKey, false);
        }

        public NavigableMap headMap(Object toKey, boolean inclusive)
        {
            return Maps.unmodifiableNavigableMap(_flddelegate.headMap(toKey, inclusive));
        }

        public SortedMap tailMap(Object fromKey)
        {
            return tailMap(fromKey, true);
        }

        public NavigableMap tailMap(Object fromKey, boolean inclusive)
        {
            return Maps.unmodifiableNavigableMap(_flddelegate.tailMap(fromKey, inclusive));
        }

        protected volatile Map _mthdelegate()
        {
            return _mthdelegate();
        }

        protected volatile Object _mthdelegate()
        {
            return _mthdelegate();
        }

        private final NavigableMap _flddelegate;
        private transient UnmodifiableNavigableMap descendingMap;

        UnmodifiableNavigableMap(NavigableMap delegate)
        {
            _flddelegate = delegate;
        }

        UnmodifiableNavigableMap(NavigableMap delegate, UnmodifiableNavigableMap descendingMap)
        {
            _flddelegate = delegate;
            this.descendingMap = descendingMap;
        }
    }

    static final class FilteredEntryBiMap extends FilteredEntryMap
        implements BiMap
    {

        private static Predicate inversePredicate(Predicate forwardPredicate)
        {
            return new Predicate(forwardPredicate) {

                public boolean apply(java.util.Map.Entry input)
                {
                    return forwardPredicate.apply(Maps.immutableEntry(input.getValue(), input.getKey()));
                }

                public volatile boolean apply(Object obj)
                {
                    return apply((java.util.Map.Entry)obj);
                }

                final Predicate val$forwardPredicate;

                
                {
                    forwardPredicate = predicate;
                    super();
                }
            }
;
        }

        BiMap unfiltered()
        {
            return (BiMap)unfiltered;
        }

        public Object forcePut(Object key, Object value)
        {
            Preconditions.checkArgument(apply(key, value));
            return unfiltered().forcePut(key, value);
        }

        public BiMap inverse()
        {
            return inverse;
        }

        public Set values()
        {
            return inverse.keySet();
        }

        public volatile Collection values()
        {
            return values();
        }

        private final BiMap inverse;

        FilteredEntryBiMap(BiMap delegate, Predicate predicate)
        {
            super(delegate, predicate);
            inverse = new FilteredEntryBiMap(delegate.inverse(), inversePredicate(predicate), this);
        }

        private FilteredEntryBiMap(BiMap delegate, Predicate predicate, BiMap inverse)
        {
            super(delegate, predicate);
            this.inverse = inverse;
        }
    }

    private static class FilteredEntryNavigableMap extends AbstractNavigableMap
    {

        public Comparator comparator()
        {
            return unfiltered.comparator();
        }

        public NavigableSet navigableKeySet()
        {
            return new NavigableKeySet(this) {

                public boolean removeAll(Collection collection)
                {
                    return FilteredEntryMap.removeAllKeys(unfiltered, entryPredicate, collection);
                }

                public boolean retainAll(Collection collection)
                {
                    return FilteredEntryMap.retainAllKeys(unfiltered, entryPredicate, collection);
                }

                final FilteredEntryNavigableMap this$0;

                
                {
                    this.this$0 = FilteredEntryNavigableMap.this;
                    super(map);
                }
            }
;
        }

        public Collection values()
        {
            return new FilteredMapValues(this, unfiltered, entryPredicate);
        }

        Iterator entryIterator()
        {
            return Iterators.filter(unfiltered.entrySet().iterator(), entryPredicate);
        }

        Iterator descendingEntryIterator()
        {
            return Iterators.filter(unfiltered.descendingMap().entrySet().iterator(), entryPredicate);
        }

        public int size()
        {
            return filteredDelegate.size();
        }

        public boolean isEmpty()
        {
            return !Iterables.any(unfiltered.entrySet(), entryPredicate);
        }

        public Object get(Object key)
        {
            return filteredDelegate.get(key);
        }

        public boolean containsKey(Object key)
        {
            return filteredDelegate.containsKey(key);
        }

        public Object put(Object key, Object value)
        {
            return filteredDelegate.put(key, value);
        }

        public Object remove(Object key)
        {
            return filteredDelegate.remove(key);
        }

        public void putAll(Map m)
        {
            filteredDelegate.putAll(m);
        }

        public void clear()
        {
            filteredDelegate.clear();
        }

        public Set entrySet()
        {
            return filteredDelegate.entrySet();
        }

        public java.util.Map.Entry pollFirstEntry()
        {
            return (java.util.Map.Entry)Iterables.removeFirstMatching(unfiltered.entrySet(), entryPredicate);
        }

        public java.util.Map.Entry pollLastEntry()
        {
            return (java.util.Map.Entry)Iterables.removeFirstMatching(unfiltered.descendingMap().entrySet(), entryPredicate);
        }

        public NavigableMap descendingMap()
        {
            return Maps.filterEntries(unfiltered.descendingMap(), entryPredicate);
        }

        public NavigableMap subMap(Object fromKey, boolean fromInclusive, Object toKey, boolean toInclusive)
        {
            return Maps.filterEntries(unfiltered.subMap(fromKey, fromInclusive, toKey, toInclusive), entryPredicate);
        }

        public NavigableMap headMap(Object toKey, boolean inclusive)
        {
            return Maps.filterEntries(unfiltered.headMap(toKey, inclusive), entryPredicate);
        }

        public NavigableMap tailMap(Object fromKey, boolean inclusive)
        {
            return Maps.filterEntries(unfiltered.tailMap(fromKey, inclusive), entryPredicate);
        }

        private final NavigableMap unfiltered;
        private final Predicate entryPredicate;
        private final Map filteredDelegate;



        FilteredEntryNavigableMap(NavigableMap unfiltered, Predicate entryPredicate)
        {
            this.unfiltered = (NavigableMap)Preconditions.checkNotNull(unfiltered);
            this.entryPredicate = entryPredicate;
            filteredDelegate = new FilteredEntryMap(unfiltered, entryPredicate);
        }
    }

    private static class FilteredEntrySortedMap extends FilteredEntryMap
        implements SortedMap
    {
        class SortedKeySet extends FilteredEntryMap.KeySet
            implements SortedSet
        {

            public Comparator comparator()
            {
                return sortedMap().comparator();
            }

            public SortedSet subSet(Object fromElement, Object toElement)
            {
                return (SortedSet)subMap(fromElement, toElement).keySet();
            }

            public SortedSet headSet(Object toElement)
            {
                return (SortedSet)headMap(toElement).keySet();
            }

            public SortedSet tailSet(Object fromElement)
            {
                return (SortedSet)tailMap(fromElement).keySet();
            }

            public Object first()
            {
                return firstKey();
            }

            public Object last()
            {
                return lastKey();
            }

            final FilteredEntrySortedMap this$0;

            SortedKeySet()
            {
                this.this$0 = FilteredEntrySortedMap.this;
                super();
            }
        }


        SortedMap sortedMap()
        {
            return (SortedMap)unfiltered;
        }

        public SortedSet keySet()
        {
            return (SortedSet)super.keySet();
        }

        SortedSet createKeySet()
        {
            return new SortedKeySet();
        }

        public Comparator comparator()
        {
            return sortedMap().comparator();
        }

        public Object firstKey()
        {
            return keySet().iterator().next();
        }

        public Object lastKey()
        {
            SortedMap headMap = sortedMap();
            do
            {
                Object key = headMap.lastKey();
                if(apply(key, unfiltered.get(key)))
                    return key;
                headMap = sortedMap().headMap(key);
            } while(true);
        }

        public SortedMap headMap(Object toKey)
        {
            return new FilteredEntrySortedMap(sortedMap().headMap(toKey), predicate);
        }

        public SortedMap subMap(Object fromKey, Object toKey)
        {
            return new FilteredEntrySortedMap(sortedMap().subMap(fromKey, toKey), predicate);
        }

        public SortedMap tailMap(Object fromKey)
        {
            return new FilteredEntrySortedMap(sortedMap().tailMap(fromKey), predicate);
        }

        volatile Set createKeySet()
        {
            return createKeySet();
        }

        public volatile Set keySet()
        {
            return keySet();
        }

        FilteredEntrySortedMap(SortedMap unfiltered, Predicate entryPredicate)
        {
            super(unfiltered, entryPredicate);
        }
    }

    static class FilteredEntryMap extends AbstractFilteredMap
    {
        class KeySet extends KeySet
        {

            public boolean remove(Object o)
            {
                if(containsKey(o))
                {
                    unfiltered.remove(o);
                    return true;
                } else
                {
                    return false;
                }
            }

            public boolean removeAll(Collection collection)
            {
                return FilteredEntryMap.removeAllKeys(unfiltered, predicate, collection);
            }

            public boolean retainAll(Collection collection)
            {
                return FilteredEntryMap.retainAllKeys(unfiltered, predicate, collection);
            }

            public Object[] toArray()
            {
                return Lists.newArrayList(iterator()).toArray();
            }

            public Object[] toArray(Object array[])
            {
                return Lists.newArrayList(iterator()).toArray(array);
            }

            final FilteredEntryMap this$0;

            KeySet()
            {
                this.this$0 = FilteredEntryMap.this;
                super(FilteredEntryMap.this);
            }
        }

        private class EntrySet extends ForwardingSet
        {

            protected Set _mthdelegate()
            {
                return filteredEntrySet;
            }

            public Iterator iterator()
            {
                return new TransformedIterator(filteredEntrySet.iterator()) {

                    java.util.Map.Entry transform(final java.util.Map.Entry entry)
                    {
                        return new ForwardingMapEntry() {

                            protected java.util.Map.Entry _mthdelegate()
                            {
                                return entry;
                            }

                            public Object setValue(Object newValue)
                            {
                                Preconditions.checkArgument(apply(getKey(), newValue));
                                return super.setValue(newValue);
                            }

                            protected volatile Object _mthdelegate()
                            {
                                return _mthdelegate();
                            }

                            final java.util.Map.Entry val$entry;
                            final _cls1 this$2;

                            
                            {
                                this.this$2 = _cls1.this;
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

                    final EntrySet this$1;

                    
                    {
                        this.this$1 = EntrySet.this;
                        super(backingIterator);
                    }
                }
;
            }

            protected volatile Collection _mthdelegate()
            {
                return _mthdelegate();
            }

            protected volatile Object _mthdelegate()
            {
                return _mthdelegate();
            }

            final FilteredEntryMap this$0;

            private EntrySet()
            {
                this$0 = FilteredEntryMap.this;
                super();
            }

        }


        protected Set createEntrySet()
        {
            return new EntrySet();
        }

        Set createKeySet()
        {
            return new KeySet();
        }

        static boolean removeAllKeys(Map map, Predicate entryPredicate, Collection keyCollection)
        {
            Iterator entryItr = map.entrySet().iterator();
            boolean result = false;
            do
            {
                if(!entryItr.hasNext())
                    break;
                java.util.Map.Entry entry = (java.util.Map.Entry)entryItr.next();
                if(entryPredicate.apply(entry) && keyCollection.contains(entry.getKey()))
                {
                    entryItr.remove();
                    result = true;
                }
            } while(true);
            return result;
        }

        static boolean retainAllKeys(Map map, Predicate entryPredicate, Collection keyCollection)
        {
            Iterator entryItr = map.entrySet().iterator();
            boolean result = false;
            do
            {
                if(!entryItr.hasNext())
                    break;
                java.util.Map.Entry entry = (java.util.Map.Entry)entryItr.next();
                if(entryPredicate.apply(entry) && !keyCollection.contains(entry.getKey()))
                {
                    entryItr.remove();
                    result = true;
                }
            } while(true);
            return result;
        }

        final Set filteredEntrySet;

        FilteredEntryMap(Map unfiltered, Predicate entryPredicate)
        {
            super(unfiltered, entryPredicate);
            filteredEntrySet = Sets.filter(unfiltered.entrySet(), predicate);
        }
    }

    private static class FilteredKeyMap extends AbstractFilteredMap
    {

        protected Set createEntrySet()
        {
            return Sets.filter(unfiltered.entrySet(), predicate);
        }

        Set createKeySet()
        {
            return Sets.filter(unfiltered.keySet(), keyPredicate);
        }

        public boolean containsKey(Object key)
        {
            return unfiltered.containsKey(key) && keyPredicate.apply(key);
        }

        final Predicate keyPredicate;

        FilteredKeyMap(Map unfiltered, Predicate keyPredicate, Predicate entryPredicate)
        {
            super(unfiltered, entryPredicate);
            this.keyPredicate = keyPredicate;
        }
    }

    private static final class FilteredMapValues extends Values
    {

        public boolean remove(Object o)
        {
            for(Iterator entryItr = unfiltered.entrySet().iterator(); entryItr.hasNext();)
            {
                java.util.Map.Entry entry = (java.util.Map.Entry)entryItr.next();
                if(predicate.apply(entry) && Objects.equal(entry.getValue(), o))
                {
                    entryItr.remove();
                    return true;
                }
            }

            return false;
        }

        public boolean removeAll(Collection collection)
        {
            Iterator entryItr = unfiltered.entrySet().iterator();
            boolean result = false;
            do
            {
                if(!entryItr.hasNext())
                    break;
                java.util.Map.Entry entry = (java.util.Map.Entry)entryItr.next();
                if(predicate.apply(entry) && collection.contains(entry.getValue()))
                {
                    entryItr.remove();
                    result = true;
                }
            } while(true);
            return result;
        }

        public boolean retainAll(Collection collection)
        {
            Iterator entryItr = unfiltered.entrySet().iterator();
            boolean result = false;
            do
            {
                if(!entryItr.hasNext())
                    break;
                java.util.Map.Entry entry = (java.util.Map.Entry)entryItr.next();
                if(predicate.apply(entry) && !collection.contains(entry.getValue()))
                {
                    entryItr.remove();
                    result = true;
                }
            } while(true);
            return result;
        }

        public Object[] toArray()
        {
            return Lists.newArrayList(iterator()).toArray();
        }

        public Object[] toArray(Object array[])
        {
            return Lists.newArrayList(iterator()).toArray(array);
        }

        final Map unfiltered;
        final Predicate predicate;

        FilteredMapValues(Map filteredMap, Map unfiltered, Predicate predicate)
        {
            super(filteredMap);
            this.unfiltered = unfiltered;
            this.predicate = predicate;
        }
    }

    private static abstract class AbstractFilteredMap extends ViewCachingAbstractMap
    {

        boolean apply(Object key, Object value)
        {
            Object k = key;
            return predicate.apply(Maps.immutableEntry(k, value));
        }

        public Object put(Object key, Object value)
        {
            Preconditions.checkArgument(apply(key, value));
            return unfiltered.put(key, value);
        }

        public void putAll(Map map)
        {
            java.util.Map.Entry entry;
            for(Iterator iterator = map.entrySet().iterator(); iterator.hasNext(); Preconditions.checkArgument(apply(entry.getKey(), entry.getValue())))
                entry = (java.util.Map.Entry)iterator.next();

            unfiltered.putAll(map);
        }

        public boolean containsKey(Object key)
        {
            return unfiltered.containsKey(key) && apply(key, unfiltered.get(key));
        }

        public Object get(Object key)
        {
            Object value = unfiltered.get(key);
            return value == null || !apply(key, value) ? null : value;
        }

        public boolean isEmpty()
        {
            return entrySet().isEmpty();
        }

        public Object remove(Object key)
        {
            return containsKey(key) ? unfiltered.remove(key) : null;
        }

        Collection createValues()
        {
            return new FilteredMapValues(this, unfiltered, predicate);
        }

        final Map unfiltered;
        final Predicate predicate;

        AbstractFilteredMap(Map unfiltered, Predicate predicate)
        {
            this.unfiltered = unfiltered;
            this.predicate = predicate;
        }
    }

    private static class TransformedEntriesNavigableMap extends TransformedEntriesSortedMap
        implements NavigableMap
    {

        public java.util.Map.Entry ceilingEntry(Object key)
        {
            return transformEntry(fromMap().ceilingEntry(key));
        }

        public Object ceilingKey(Object key)
        {
            return fromMap().ceilingKey(key);
        }

        public NavigableSet descendingKeySet()
        {
            return fromMap().descendingKeySet();
        }

        public NavigableMap descendingMap()
        {
            return Maps.transformEntries(fromMap().descendingMap(), transformer);
        }

        public java.util.Map.Entry firstEntry()
        {
            return transformEntry(fromMap().firstEntry());
        }

        public java.util.Map.Entry floorEntry(Object key)
        {
            return transformEntry(fromMap().floorEntry(key));
        }

        public Object floorKey(Object key)
        {
            return fromMap().floorKey(key);
        }

        public NavigableMap headMap(Object toKey)
        {
            return headMap(toKey, false);
        }

        public NavigableMap headMap(Object toKey, boolean inclusive)
        {
            return Maps.transformEntries(fromMap().headMap(toKey, inclusive), transformer);
        }

        public java.util.Map.Entry higherEntry(Object key)
        {
            return transformEntry(fromMap().higherEntry(key));
        }

        public Object higherKey(Object key)
        {
            return fromMap().higherKey(key);
        }

        public java.util.Map.Entry lastEntry()
        {
            return transformEntry(fromMap().lastEntry());
        }

        public java.util.Map.Entry lowerEntry(Object key)
        {
            return transformEntry(fromMap().lowerEntry(key));
        }

        public Object lowerKey(Object key)
        {
            return fromMap().lowerKey(key);
        }

        public NavigableSet navigableKeySet()
        {
            return fromMap().navigableKeySet();
        }

        public java.util.Map.Entry pollFirstEntry()
        {
            return transformEntry(fromMap().pollFirstEntry());
        }

        public java.util.Map.Entry pollLastEntry()
        {
            return transformEntry(fromMap().pollLastEntry());
        }

        public NavigableMap subMap(Object fromKey, boolean fromInclusive, Object toKey, boolean toInclusive)
        {
            return Maps.transformEntries(fromMap().subMap(fromKey, fromInclusive, toKey, toInclusive), transformer);
        }

        public NavigableMap subMap(Object fromKey, Object toKey)
        {
            return subMap(fromKey, true, toKey, false);
        }

        public NavigableMap tailMap(Object fromKey)
        {
            return tailMap(fromKey, true);
        }

        public NavigableMap tailMap(Object fromKey, boolean inclusive)
        {
            return Maps.transformEntries(fromMap().tailMap(fromKey, inclusive), transformer);
        }

        private java.util.Map.Entry transformEntry(java.util.Map.Entry entry)
        {
            return entry != null ? Maps.transformEntry(transformer, entry) : null;
        }

        protected NavigableMap fromMap()
        {
            return (NavigableMap)super.fromMap();
        }

        public volatile SortedMap tailMap(Object obj)
        {
            return tailMap(obj);
        }

        public volatile SortedMap subMap(Object obj, Object obj1)
        {
            return subMap(obj, obj1);
        }

        public volatile SortedMap headMap(Object obj)
        {
            return headMap(obj);
        }

        protected volatile SortedMap fromMap()
        {
            return fromMap();
        }

        TransformedEntriesNavigableMap(NavigableMap fromMap, EntryTransformer transformer)
        {
            super(fromMap, transformer);
        }
    }

    static class TransformedEntriesSortedMap extends TransformedEntriesMap
        implements SortedMap
    {

        protected SortedMap fromMap()
        {
            return (SortedMap)fromMap;
        }

        public Comparator comparator()
        {
            return fromMap().comparator();
        }

        public Object firstKey()
        {
            return fromMap().firstKey();
        }

        public SortedMap headMap(Object toKey)
        {
            return Maps.transformEntries(fromMap().headMap(toKey), transformer);
        }

        public Object lastKey()
        {
            return fromMap().lastKey();
        }

        public SortedMap subMap(Object fromKey, Object toKey)
        {
            return Maps.transformEntries(fromMap().subMap(fromKey, toKey), transformer);
        }

        public SortedMap tailMap(Object fromKey)
        {
            return Maps.transformEntries(fromMap().tailMap(fromKey), transformer);
        }

        TransformedEntriesSortedMap(SortedMap fromMap, EntryTransformer transformer)
        {
            super(fromMap, transformer);
        }
    }

    static class TransformedEntriesMap extends IteratorBasedAbstractMap
    {

        public int size()
        {
            return fromMap.size();
        }

        public boolean containsKey(Object key)
        {
            return fromMap.containsKey(key);
        }

        public Object get(Object key)
        {
            Object value = fromMap.get(key);
            return value == null && !fromMap.containsKey(key) ? null : transformer.transformEntry(key, value);
        }

        public Object remove(Object key)
        {
            return fromMap.containsKey(key) ? transformer.transformEntry(key, fromMap.remove(key)) : null;
        }

        public void clear()
        {
            fromMap.clear();
        }

        public Set keySet()
        {
            return fromMap.keySet();
        }

        Iterator entryIterator()
        {
            return Iterators.transform(fromMap.entrySet().iterator(), Maps.asEntryToEntryFunction(transformer));
        }

        public Collection values()
        {
            return new Values(this);
        }

        final Map fromMap;
        final EntryTransformer transformer;

        TransformedEntriesMap(Map fromMap, EntryTransformer transformer)
        {
            this.fromMap = (Map)Preconditions.checkNotNull(fromMap);
            this.transformer = (EntryTransformer)Preconditions.checkNotNull(transformer);
        }
    }

    public static interface EntryTransformer
    {

        public abstract Object transformEntry(Object obj, Object obj1);
    }

    private static class UnmodifiableBiMap extends ForwardingMap
        implements BiMap, Serializable
    {

        protected Map _mthdelegate()
        {
            return unmodifiableMap;
        }

        public Object forcePut(Object key, Object value)
        {
            throw new UnsupportedOperationException();
        }

        public BiMap inverse()
        {
            BiMap result = inverse;
            return result != null ? result : (inverse = new UnmodifiableBiMap(_flddelegate.inverse(), this));
        }

        public Set values()
        {
            Set result = values;
            return result != null ? result : (values = Collections.unmodifiableSet(_flddelegate.values()));
        }

        public volatile Collection values()
        {
            return values();
        }

        protected volatile Object _mthdelegate()
        {
            return _mthdelegate();
        }

        final Map unmodifiableMap;
        final BiMap _flddelegate;
        BiMap inverse;
        transient Set values;
        private static final long serialVersionUID = 0L;

        UnmodifiableBiMap(BiMap delegate, BiMap inverse)
        {
            unmodifiableMap = Collections.unmodifiableMap(delegate);
            _flddelegate = delegate;
            this.inverse = inverse;
        }
    }

    private static final class BiMapConverter extends Converter
        implements Serializable
    {

        protected Object doForward(Object a)
        {
            return convert(bimap, a);
        }

        protected Object doBackward(Object b)
        {
            return convert(bimap.inverse(), b);
        }

        private static Object convert(BiMap bimap, Object input)
        {
            Object output = bimap.get(input);
            Preconditions.checkArgument(output != null, "No non-null mapping present for input: %s", input);
            return output;
        }

        public boolean equals(Object object)
        {
            if(object instanceof BiMapConverter)
            {
                BiMapConverter that = (BiMapConverter)object;
                return bimap.equals(that.bimap);
            } else
            {
                return false;
            }
        }

        public int hashCode()
        {
            return bimap.hashCode();
        }

        public String toString()
        {
            return (new StringBuilder()).append("Maps.asConverter(").append(bimap).append(")").toString();
        }

        private final BiMap bimap;
        private static final long serialVersionUID = 0L;

        BiMapConverter(BiMap bimap)
        {
            this.bimap = (BiMap)Preconditions.checkNotNull(bimap);
        }
    }

    static class UnmodifiableEntrySet extends UnmodifiableEntries
        implements Set
    {

        public boolean equals(Object object)
        {
            return Sets.equalsImpl(this, object);
        }

        public int hashCode()
        {
            return Sets.hashCodeImpl(this);
        }

        UnmodifiableEntrySet(Set entries)
        {
            super(entries);
        }
    }

    static class UnmodifiableEntries extends ForwardingCollection
    {

        protected Collection _mthdelegate()
        {
            return entries;
        }

        public Iterator iterator()
        {
            return Maps.unmodifiableEntryIterator(entries.iterator());
        }

        public Object[] toArray()
        {
            return standardToArray();
        }

        public Object[] toArray(Object array[])
        {
            return standardToArray(array);
        }

        protected volatile Object _mthdelegate()
        {
            return _mthdelegate();
        }

        private final Collection entries;

        UnmodifiableEntries(Collection entries)
        {
            this.entries = entries;
        }
    }

    private static final class NavigableAsMapView extends AbstractNavigableMap
    {

        public NavigableMap subMap(Object fromKey, boolean fromInclusive, Object toKey, boolean toInclusive)
        {
            return Maps.asMap(set.subSet(fromKey, fromInclusive, toKey, toInclusive), function);
        }

        public NavigableMap headMap(Object toKey, boolean inclusive)
        {
            return Maps.asMap(set.headSet(toKey, inclusive), function);
        }

        public NavigableMap tailMap(Object fromKey, boolean inclusive)
        {
            return Maps.asMap(set.tailSet(fromKey, inclusive), function);
        }

        public Comparator comparator()
        {
            return set.comparator();
        }

        public Object get(Object key)
        {
            if(Collections2.safeContains(set, key))
            {
                Object k = key;
                return function.apply(k);
            } else
            {
                return null;
            }
        }

        public void clear()
        {
            set.clear();
        }

        Iterator entryIterator()
        {
            return Maps.asMapEntryIterator(set, function);
        }

        Iterator descendingEntryIterator()
        {
            return descendingMap().entrySet().iterator();
        }

        public NavigableSet navigableKeySet()
        {
            return Maps.removeOnlyNavigableSet(set);
        }

        public int size()
        {
            return set.size();
        }

        public NavigableMap descendingMap()
        {
            return Maps.asMap(set.descendingSet(), function);
        }

        private final NavigableSet set;
        private final Function function;

        NavigableAsMapView(NavigableSet ks, Function vFunction)
        {
            set = (NavigableSet)Preconditions.checkNotNull(ks);
            function = (Function)Preconditions.checkNotNull(vFunction);
        }
    }

    private static class SortedAsMapView extends AsMapView
        implements SortedMap
    {

        SortedSet backingSet()
        {
            return (SortedSet)super.backingSet();
        }

        public Comparator comparator()
        {
            return backingSet().comparator();
        }

        public Set keySet()
        {
            return Maps.removeOnlySortedSet(backingSet());
        }

        public SortedMap subMap(Object fromKey, Object toKey)
        {
            return Maps.asMap(backingSet().subSet(fromKey, toKey), function);
        }

        public SortedMap headMap(Object toKey)
        {
            return Maps.asMap(backingSet().headSet(toKey), function);
        }

        public SortedMap tailMap(Object fromKey)
        {
            return Maps.asMap(backingSet().tailSet(fromKey), function);
        }

        public Object firstKey()
        {
            return backingSet().first();
        }

        public Object lastKey()
        {
            return backingSet().last();
        }

        volatile Set backingSet()
        {
            return backingSet();
        }

        SortedAsMapView(SortedSet set, Function function)
        {
            super(set, function);
        }
    }

    private static class AsMapView extends ViewCachingAbstractMap
    {

        Set backingSet()
        {
            return set;
        }

        public Set createKeySet()
        {
            return Maps.removeOnlySet(backingSet());
        }

        Collection createValues()
        {
            return Collections2.transform(set, function);
        }

        public int size()
        {
            return backingSet().size();
        }

        public boolean containsKey(Object key)
        {
            return backingSet().contains(key);
        }

        public Object get(Object key)
        {
            if(Collections2.safeContains(backingSet(), key))
            {
                Object k = key;
                return function.apply(k);
            } else
            {
                return null;
            }
        }

        public Object remove(Object key)
        {
            if(backingSet().remove(key))
            {
                Object k = key;
                return function.apply(k);
            } else
            {
                return null;
            }
        }

        public void clear()
        {
            backingSet().clear();
        }

        protected Set createEntrySet()
        {
            class _cls1EntrySetImpl extends EntrySet
            {

                Map map()
                {
                    return AsMapView.this;
                }

                public Iterator iterator()
                {
                    return Maps.asMapEntryIterator(backingSet(), function);
                }

                final AsMapView this$0;

                _cls1EntrySetImpl()
                {
                    this.this$0 = AsMapView.this;
                    super();
                }
            }

            return new _cls1EntrySetImpl();
        }

        private final Set set;
        final Function function;

        AsMapView(Set set, Function function)
        {
            this.set = (Set)Preconditions.checkNotNull(set);
            this.function = (Function)Preconditions.checkNotNull(function);
        }
    }

    static class SortedMapDifferenceImpl extends MapDifferenceImpl
        implements SortedMapDifference
    {

        public SortedMap entriesDiffering()
        {
            return (SortedMap)super.entriesDiffering();
        }

        public SortedMap entriesInCommon()
        {
            return (SortedMap)super.entriesInCommon();
        }

        public SortedMap entriesOnlyOnLeft()
        {
            return (SortedMap)super.entriesOnlyOnLeft();
        }

        public SortedMap entriesOnlyOnRight()
        {
            return (SortedMap)super.entriesOnlyOnRight();
        }

        public volatile Map entriesDiffering()
        {
            return entriesDiffering();
        }

        public volatile Map entriesInCommon()
        {
            return entriesInCommon();
        }

        public volatile Map entriesOnlyOnRight()
        {
            return entriesOnlyOnRight();
        }

        public volatile Map entriesOnlyOnLeft()
        {
            return entriesOnlyOnLeft();
        }

        SortedMapDifferenceImpl(SortedMap onlyOnLeft, SortedMap onlyOnRight, SortedMap onBoth, SortedMap differences)
        {
            super(onlyOnLeft, onlyOnRight, onBoth, differences);
        }
    }

    static class ValueDifferenceImpl
        implements MapDifference.ValueDifference
    {

        static MapDifference.ValueDifference create(Object left, Object right)
        {
            return new ValueDifferenceImpl(left, right);
        }

        public Object leftValue()
        {
            return left;
        }

        public Object rightValue()
        {
            return right;
        }

        public boolean equals(Object object)
        {
            if(object instanceof MapDifference.ValueDifference)
            {
                MapDifference.ValueDifference that = (MapDifference.ValueDifference)object;
                return Objects.equal(left, that.leftValue()) && Objects.equal(right, that.rightValue());
            } else
            {
                return false;
            }
        }

        public int hashCode()
        {
            return Objects.hashCode(new Object[] {
                left, right
            });
        }

        public String toString()
        {
            return (new StringBuilder()).append("(").append(left).append(", ").append(right).append(")").toString();
        }

        private final Object left;
        private final Object right;

        private ValueDifferenceImpl(Object left, Object right)
        {
            this.left = left;
            this.right = right;
        }
    }

    static class MapDifferenceImpl
        implements MapDifference
    {

        public boolean areEqual()
        {
            return onlyOnLeft.isEmpty() && onlyOnRight.isEmpty() && differences.isEmpty();
        }

        public Map entriesOnlyOnLeft()
        {
            return onlyOnLeft;
        }

        public Map entriesOnlyOnRight()
        {
            return onlyOnRight;
        }

        public Map entriesInCommon()
        {
            return onBoth;
        }

        public Map entriesDiffering()
        {
            return differences;
        }

        public boolean equals(Object object)
        {
            if(object == this)
                return true;
            if(object instanceof MapDifference)
            {
                MapDifference other = (MapDifference)object;
                return entriesOnlyOnLeft().equals(other.entriesOnlyOnLeft()) && entriesOnlyOnRight().equals(other.entriesOnlyOnRight()) && entriesInCommon().equals(other.entriesInCommon()) && entriesDiffering().equals(other.entriesDiffering());
            } else
            {
                return false;
            }
        }

        public int hashCode()
        {
            return Objects.hashCode(new Object[] {
                entriesOnlyOnLeft(), entriesOnlyOnRight(), entriesInCommon(), entriesDiffering()
            });
        }

        public String toString()
        {
            if(areEqual())
                return "equal";
            StringBuilder result = new StringBuilder("not equal");
            if(!onlyOnLeft.isEmpty())
                result.append(": only on left=").append(onlyOnLeft);
            if(!onlyOnRight.isEmpty())
                result.append(": only on right=").append(onlyOnRight);
            if(!differences.isEmpty())
                result.append(": value differences=").append(differences);
            return result.toString();
        }

        final Map onlyOnLeft;
        final Map onlyOnRight;
        final Map onBoth;
        final Map differences;

        MapDifferenceImpl(Map onlyOnLeft, Map onlyOnRight, Map onBoth, Map differences)
        {
            this.onlyOnLeft = Maps.unmodifiableMap(onlyOnLeft);
            this.onlyOnRight = Maps.unmodifiableMap(onlyOnRight);
            this.onBoth = Maps.unmodifiableMap(onBoth);
            this.differences = Maps.unmodifiableMap(differences);
        }
    }

    private static abstract class EntryFunction extends Enum
        implements Function
    {

        public static EntryFunction[] values()
        {
            return (EntryFunction[])$VALUES.clone();
        }

        public static EntryFunction valueOf(String name)
        {
            return (EntryFunction)Enum.valueOf(com/google/common/collect/Maps$EntryFunction, name);
        }

        public static final EntryFunction KEY;
        public static final EntryFunction VALUE;
        private static final EntryFunction $VALUES[];

        static 
        {
            KEY = new EntryFunction("KEY", 0) {

                public Object apply(java.util.Map.Entry entry)
                {
                    return entry.getKey();
                }

                public volatile Object apply(Object obj)
                {
                    return apply((java.util.Map.Entry)obj);
                }

            }
;
            VALUE = new EntryFunction("VALUE", 1) {

                public Object apply(java.util.Map.Entry entry)
                {
                    return entry.getValue();
                }

                public volatile Object apply(Object obj)
                {
                    return apply((java.util.Map.Entry)obj);
                }

            }
;
            $VALUES = (new EntryFunction[] {
                KEY, VALUE
            });
        }

        private EntryFunction(String s, int i)
        {
            super(s, i);
        }

    }


    private Maps()
    {
    }

    static Function keyFunction()
    {
        return EntryFunction.KEY;
    }

    static Function valueFunction()
    {
        return EntryFunction.VALUE;
    }

    static Iterator keyIterator(Iterator entryIterator)
    {
        return new TransformedIterator(entryIterator) {

            Object transform(java.util.Map.Entry entry)
            {
                return entry.getKey();
            }

            volatile Object transform(Object obj)
            {
                return transform((java.util.Map.Entry)obj);
            }

        }
;
    }

    static Iterator valueIterator(Iterator entryIterator)
    {
        return new TransformedIterator(entryIterator) {

            Object transform(java.util.Map.Entry entry)
            {
                return entry.getValue();
            }

            volatile Object transform(Object obj)
            {
                return transform((java.util.Map.Entry)obj);
            }

        }
;
    }

    public static ImmutableMap immutableEnumMap(Map map)
    {
        if(map instanceof ImmutableEnumMap)
        {
            ImmutableEnumMap result = (ImmutableEnumMap)map;
            return result;
        }
        Iterator entryItr = map.entrySet().iterator();
        if(!entryItr.hasNext())
            return ImmutableMap.of();
        java.util.Map.Entry entry1 = (java.util.Map.Entry)entryItr.next();
        Enum key1 = (Enum)entry1.getKey();
        Object value1 = entry1.getValue();
        CollectPreconditions.checkEntryNotNull(key1, value1);
        Class clazz = key1.getDeclaringClass();
        EnumMap enumMap = new EnumMap(clazz);
        enumMap.put(key1, value1);
        Enum key;
        Object value;
        for(; entryItr.hasNext(); enumMap.put(key, value))
        {
            java.util.Map.Entry entry = (java.util.Map.Entry)entryItr.next();
            key = (Enum)entry.getKey();
            value = entry.getValue();
            CollectPreconditions.checkEntryNotNull(key, value);
        }

        return ImmutableEnumMap.asImmutable(enumMap);
    }

    public static HashMap newHashMap()
    {
        return new HashMap();
    }

    public static HashMap newHashMap(Map map)
    {
        return new HashMap(map);
    }

    public static HashMap newHashMapWithExpectedSize(int expectedSize)
    {
        return new HashMap(capacity(expectedSize));
    }

    static int capacity(int expectedSize)
    {
        if(expectedSize < 3)
        {
            CollectPreconditions.checkNonnegative(expectedSize, "expectedSize");
            return expectedSize + 1;
        }
        if(expectedSize < 0x40000000)
            return (int)((float)expectedSize / 0.75F + 1.0F);
        else
            return 0x7fffffff;
    }

    public static LinkedHashMap newLinkedHashMap()
    {
        return new LinkedHashMap();
    }

    public static LinkedHashMap newLinkedHashMap(Map map)
    {
        return new LinkedHashMap(map);
    }

    public static LinkedHashMap newLinkedHashMapWithExpectedSize(int expectedSize)
    {
        return new LinkedHashMap(capacity(expectedSize));
    }

    public static ConcurrentMap newConcurrentMap()
    {
        return new ConcurrentHashMap();
    }

    public static TreeMap newTreeMap()
    {
        return new TreeMap();
    }

    public static TreeMap newTreeMap(SortedMap map)
    {
        return new TreeMap(map);
    }

    public static TreeMap newTreeMap(Comparator comparator)
    {
        return new TreeMap(comparator);
    }

    public static EnumMap newEnumMap(Class type)
    {
        return new EnumMap((Class)Preconditions.checkNotNull(type));
    }

    public static EnumMap newEnumMap(Map map)
    {
        return new EnumMap(map);
    }

    public static IdentityHashMap newIdentityHashMap()
    {
        return new IdentityHashMap();
    }

    public static MapDifference difference(Map left, Map right)
    {
        if(left instanceof SortedMap)
        {
            SortedMap sortedLeft = (SortedMap)left;
            return difference(sortedLeft, right);
        } else
        {
            return difference(left, right, Equivalence.equals());
        }
    }

    public static MapDifference difference(Map left, Map right, Equivalence valueEquivalence)
    {
        Preconditions.checkNotNull(valueEquivalence);
        Map onlyOnLeft = newLinkedHashMap();
        Map onlyOnRight = new LinkedHashMap(right);
        Map onBoth = newLinkedHashMap();
        Map differences = newLinkedHashMap();
        doDifference(left, right, valueEquivalence, onlyOnLeft, onlyOnRight, onBoth, differences);
        return new MapDifferenceImpl(onlyOnLeft, onlyOnRight, onBoth, differences);
    }

    public static SortedMapDifference difference(SortedMap left, Map right)
    {
        Preconditions.checkNotNull(left);
        Preconditions.checkNotNull(right);
        Comparator comparator = orNaturalOrder(left.comparator());
        SortedMap onlyOnLeft = newTreeMap(comparator);
        SortedMap onlyOnRight = newTreeMap(comparator);
        onlyOnRight.putAll(right);
        SortedMap onBoth = newTreeMap(comparator);
        SortedMap differences = newTreeMap(comparator);
        doDifference(left, right, Equivalence.equals(), onlyOnLeft, onlyOnRight, onBoth, differences);
        return new SortedMapDifferenceImpl(onlyOnLeft, onlyOnRight, onBoth, differences);
    }

    private static void doDifference(Map left, Map right, Equivalence valueEquivalence, Map onlyOnLeft, Map onlyOnRight, Map onBoth, Map differences)
    {
        for(Iterator iterator = left.entrySet().iterator(); iterator.hasNext();)
        {
            java.util.Map.Entry entry = (java.util.Map.Entry)iterator.next();
            Object leftKey = entry.getKey();
            Object leftValue = entry.getValue();
            if(right.containsKey(leftKey))
            {
                Object rightValue = onlyOnRight.remove(leftKey);
                if(valueEquivalence.equivalent(leftValue, rightValue))
                    onBoth.put(leftKey, leftValue);
                else
                    differences.put(leftKey, ValueDifferenceImpl.create(leftValue, rightValue));
            } else
            {
                onlyOnLeft.put(leftKey, leftValue);
            }
        }

    }

    private static Map unmodifiableMap(Map map)
    {
        if(map instanceof SortedMap)
            return Collections.unmodifiableSortedMap((SortedMap)map);
        else
            return Collections.unmodifiableMap(map);
    }

    static Comparator orNaturalOrder(Comparator comparator)
    {
        if(comparator != null)
            return comparator;
        else
            return Ordering.natural();
    }

    public static Map asMap(Set set, Function function)
    {
        return new AsMapView(set, function);
    }

    public static SortedMap asMap(SortedSet set, Function function)
    {
        return new SortedAsMapView(set, function);
    }

    public static NavigableMap asMap(NavigableSet set, Function function)
    {
        return new NavigableAsMapView(set, function);
    }

    static Iterator asMapEntryIterator(Set set, Function function)
    {
        return new TransformedIterator(set.iterator(), function) {

            java.util.Map.Entry transform(Object key)
            {
                return Maps.immutableEntry(key, function.apply(key));
            }

            volatile Object transform(Object obj)
            {
                return transform(obj);
            }

            final Function val$function;

            
            {
                function = function1;
                super(backingIterator);
            }
        }
;
    }

    private static Set removeOnlySet(Set set)
    {
        return new ForwardingSet(set) {

            protected Set _mthdelegate()
            {
                return set;
            }

            public boolean add(Object element)
            {
                throw new UnsupportedOperationException();
            }

            public boolean addAll(Collection es)
            {
                throw new UnsupportedOperationException();
            }

            protected volatile Collection _mthdelegate()
            {
                return _mthdelegate();
            }

            protected volatile Object _mthdelegate()
            {
                return _mthdelegate();
            }

            final Set val$set;

            
            {
                set = set1;
                super();
            }
        }
;
    }

    private static SortedSet removeOnlySortedSet(SortedSet set)
    {
        return new ForwardingSortedSet(set) {

            protected SortedSet _mthdelegate()
            {
                return set;
            }

            public boolean add(Object element)
            {
                throw new UnsupportedOperationException();
            }

            public boolean addAll(Collection es)
            {
                throw new UnsupportedOperationException();
            }

            public SortedSet headSet(Object toElement)
            {
                return Maps.removeOnlySortedSet(headSet(toElement));
            }

            public SortedSet subSet(Object fromElement, Object toElement)
            {
                return Maps.removeOnlySortedSet(subSet(fromElement, toElement));
            }

            public SortedSet tailSet(Object fromElement)
            {
                return Maps.removeOnlySortedSet(tailSet(fromElement));
            }

            protected volatile Set _mthdelegate()
            {
                return _mthdelegate();
            }

            protected volatile Collection _mthdelegate()
            {
                return _mthdelegate();
            }

            protected volatile Object _mthdelegate()
            {
                return _mthdelegate();
            }

            final SortedSet val$set;

            
            {
                set = sortedset;
                super();
            }
        }
;
    }

    private static NavigableSet removeOnlyNavigableSet(NavigableSet set)
    {
        return new ForwardingNavigableSet(set) {

            protected NavigableSet _mthdelegate()
            {
                return set;
            }

            public boolean add(Object element)
            {
                throw new UnsupportedOperationException();
            }

            public boolean addAll(Collection es)
            {
                throw new UnsupportedOperationException();
            }

            public SortedSet headSet(Object toElement)
            {
                return Maps.removeOnlySortedSet(headSet(toElement));
            }

            public NavigableSet headSet(Object toElement, boolean inclusive)
            {
                return Maps.removeOnlyNavigableSet(headSet(toElement, inclusive));
            }

            public SortedSet subSet(Object fromElement, Object toElement)
            {
                return Maps.removeOnlySortedSet(subSet(fromElement, toElement));
            }

            public NavigableSet subSet(Object fromElement, boolean fromInclusive, Object toElement, boolean toInclusive)
            {
                return Maps.removeOnlyNavigableSet(subSet(fromElement, fromInclusive, toElement, toInclusive));
            }

            public SortedSet tailSet(Object fromElement)
            {
                return Maps.removeOnlySortedSet(tailSet(fromElement));
            }

            public NavigableSet tailSet(Object fromElement, boolean inclusive)
            {
                return Maps.removeOnlyNavigableSet(tailSet(fromElement, inclusive));
            }

            public NavigableSet descendingSet()
            {
                return Maps.removeOnlyNavigableSet(descendingSet());
            }

            protected volatile SortedSet _mthdelegate()
            {
                return _mthdelegate();
            }

            protected volatile Set _mthdelegate()
            {
                return _mthdelegate();
            }

            protected volatile Collection _mthdelegate()
            {
                return _mthdelegate();
            }

            protected volatile Object _mthdelegate()
            {
                return _mthdelegate();
            }

            final NavigableSet val$set;

            
            {
                set = navigableset;
                super();
            }
        }
;
    }

    public static ImmutableMap toMap(Iterable keys, Function valueFunction)
    {
        return toMap(keys.iterator(), valueFunction);
    }

    public static ImmutableMap toMap(Iterator keys, Function valueFunction)
    {
        Preconditions.checkNotNull(valueFunction);
        Map builder = newLinkedHashMap();
        Object key;
        for(; keys.hasNext(); builder.put(key, valueFunction.apply(key)))
            key = keys.next();

        return ImmutableMap.copyOf(builder);
    }

    public static ImmutableMap uniqueIndex(Iterable values, Function keyFunction)
    {
        return uniqueIndex(values.iterator(), keyFunction);
    }

    public static ImmutableMap uniqueIndex(Iterator values, Function keyFunction)
    {
        Preconditions.checkNotNull(keyFunction);
        ImmutableMap.Builder builder = ImmutableMap.builder();
        Object value;
        for(; values.hasNext(); builder.put(keyFunction.apply(value), value))
            value = values.next();

        try
        {
            return builder.build();
        }
        catch(IllegalArgumentException duplicateKeys)
        {
            throw new IllegalArgumentException((new StringBuilder()).append(duplicateKeys.getMessage()).append(". To index multiple values under a key, use Multimaps.index.").toString());
        }
    }

    public static ImmutableMap fromProperties(Properties properties)
    {
        ImmutableMap.Builder builder = ImmutableMap.builder();
        String key;
        for(Enumeration e = properties.propertyNames(); e.hasMoreElements(); builder.put(key, properties.getProperty(key)))
            key = (String)e.nextElement();

        return builder.build();
    }

    public static java.util.Map.Entry immutableEntry(Object key, Object value)
    {
        return new ImmutableEntry(key, value);
    }

    static Set unmodifiableEntrySet(Set entrySet)
    {
        return new UnmodifiableEntrySet(Collections.unmodifiableSet(entrySet));
    }

    static java.util.Map.Entry unmodifiableEntry(java.util.Map.Entry entry)
    {
        Preconditions.checkNotNull(entry);
        return new AbstractMapEntry(entry) {

            public Object getKey()
            {
                return entry.getKey();
            }

            public Object getValue()
            {
                return entry.getValue();
            }

            final java.util.Map.Entry val$entry;

            
            {
                entry = entry1;
                super();
            }
        }
;
    }

    static UnmodifiableIterator unmodifiableEntryIterator(Iterator entryIterator)
    {
        return new UnmodifiableIterator(entryIterator) {

            public boolean hasNext()
            {
                return entryIterator.hasNext();
            }

            public java.util.Map.Entry next()
            {
                return Maps.unmodifiableEntry((java.util.Map.Entry)entryIterator.next());
            }

            public volatile Object next()
            {
                return next();
            }

            final Iterator val$entryIterator;

            
            {
                entryIterator = iterator;
                super();
            }
        }
;
    }

    public static Converter asConverter(BiMap bimap)
    {
        return new BiMapConverter(bimap);
    }

    public static BiMap synchronizedBiMap(BiMap bimap)
    {
        return Synchronized.biMap(bimap, null);
    }

    public static BiMap unmodifiableBiMap(BiMap bimap)
    {
        return new UnmodifiableBiMap(bimap, null);
    }

    public static Map transformValues(Map fromMap, Function function)
    {
        return transformEntries(fromMap, asEntryTransformer(function));
    }

    public static SortedMap transformValues(SortedMap fromMap, Function function)
    {
        return transformEntries(fromMap, asEntryTransformer(function));
    }

    public static NavigableMap transformValues(NavigableMap fromMap, Function function)
    {
        return transformEntries(fromMap, asEntryTransformer(function));
    }

    public static Map transformEntries(Map fromMap, EntryTransformer transformer)
    {
        return new TransformedEntriesMap(fromMap, transformer);
    }

    public static SortedMap transformEntries(SortedMap fromMap, EntryTransformer transformer)
    {
        return new TransformedEntriesSortedMap(fromMap, transformer);
    }

    public static NavigableMap transformEntries(NavigableMap fromMap, EntryTransformer transformer)
    {
        return new TransformedEntriesNavigableMap(fromMap, transformer);
    }

    static EntryTransformer asEntryTransformer(Function function)
    {
        Preconditions.checkNotNull(function);
        return new EntryTransformer(function) {

            public Object transformEntry(Object key, Object value)
            {
                return function.apply(value);
            }

            final Function val$function;

            
            {
                function = function1;
                super();
            }
        }
;
    }

    static Function asValueToValueFunction(EntryTransformer transformer, Object key)
    {
        Preconditions.checkNotNull(transformer);
        return new Function(transformer, key) {

            public Object apply(Object v1)
            {
                return transformer.transformEntry(key, v1);
            }

            final EntryTransformer val$transformer;
            final Object val$key;

            
            {
                transformer = entrytransformer;
                key = obj;
                super();
            }
        }
;
    }

    static Function asEntryToValueFunction(EntryTransformer transformer)
    {
        Preconditions.checkNotNull(transformer);
        return new Function(transformer) {

            public Object apply(java.util.Map.Entry entry)
            {
                return transformer.transformEntry(entry.getKey(), entry.getValue());
            }

            public volatile Object apply(Object obj)
            {
                return apply((java.util.Map.Entry)obj);
            }

            final EntryTransformer val$transformer;

            
            {
                transformer = entrytransformer;
                super();
            }
        }
;
    }

    static java.util.Map.Entry transformEntry(EntryTransformer transformer, java.util.Map.Entry entry)
    {
        Preconditions.checkNotNull(transformer);
        Preconditions.checkNotNull(entry);
        return new AbstractMapEntry(entry, transformer) {

            public Object getKey()
            {
                return entry.getKey();
            }

            public Object getValue()
            {
                return transformer.transformEntry(entry.getKey(), entry.getValue());
            }

            final java.util.Map.Entry val$entry;
            final EntryTransformer val$transformer;

            
            {
                entry = entry1;
                transformer = entrytransformer;
                super();
            }
        }
;
    }

    static Function asEntryToEntryFunction(EntryTransformer transformer)
    {
        Preconditions.checkNotNull(transformer);
        return new Function(transformer) {

            public java.util.Map.Entry apply(java.util.Map.Entry entry)
            {
                return Maps.transformEntry(transformer, entry);
            }

            public volatile Object apply(Object obj)
            {
                return apply((java.util.Map.Entry)obj);
            }

            final EntryTransformer val$transformer;

            
            {
                transformer = entrytransformer;
                super();
            }
        }
;
    }

    static Predicate keyPredicateOnEntries(Predicate keyPredicate)
    {
        return Predicates.compose(keyPredicate, keyFunction());
    }

    static Predicate valuePredicateOnEntries(Predicate valuePredicate)
    {
        return Predicates.compose(valuePredicate, valueFunction());
    }

    public static Map filterKeys(Map unfiltered, Predicate keyPredicate)
    {
        Preconditions.checkNotNull(keyPredicate);
        Predicate entryPredicate = keyPredicateOnEntries(keyPredicate);
        return ((Map) ((unfiltered instanceof AbstractFilteredMap) ? filterFiltered((AbstractFilteredMap)unfiltered, entryPredicate) : new FilteredKeyMap((Map)Preconditions.checkNotNull(unfiltered), keyPredicate, entryPredicate)));
    }

    public static SortedMap filterKeys(SortedMap unfiltered, Predicate keyPredicate)
    {
        return filterEntries(unfiltered, keyPredicateOnEntries(keyPredicate));
    }

    public static NavigableMap filterKeys(NavigableMap unfiltered, Predicate keyPredicate)
    {
        return filterEntries(unfiltered, keyPredicateOnEntries(keyPredicate));
    }

    public static BiMap filterKeys(BiMap unfiltered, Predicate keyPredicate)
    {
        Preconditions.checkNotNull(keyPredicate);
        return filterEntries(unfiltered, keyPredicateOnEntries(keyPredicate));
    }

    public static Map filterValues(Map unfiltered, Predicate valuePredicate)
    {
        return filterEntries(unfiltered, valuePredicateOnEntries(valuePredicate));
    }

    public static SortedMap filterValues(SortedMap unfiltered, Predicate valuePredicate)
    {
        return filterEntries(unfiltered, valuePredicateOnEntries(valuePredicate));
    }

    public static NavigableMap filterValues(NavigableMap unfiltered, Predicate valuePredicate)
    {
        return filterEntries(unfiltered, valuePredicateOnEntries(valuePredicate));
    }

    public static BiMap filterValues(BiMap unfiltered, Predicate valuePredicate)
    {
        return filterEntries(unfiltered, valuePredicateOnEntries(valuePredicate));
    }

    public static Map filterEntries(Map unfiltered, Predicate entryPredicate)
    {
        Preconditions.checkNotNull(entryPredicate);
        return ((Map) ((unfiltered instanceof AbstractFilteredMap) ? filterFiltered((AbstractFilteredMap)unfiltered, entryPredicate) : new FilteredEntryMap((Map)Preconditions.checkNotNull(unfiltered), entryPredicate)));
    }

    public static SortedMap filterEntries(SortedMap unfiltered, Predicate entryPredicate)
    {
        Preconditions.checkNotNull(entryPredicate);
        return ((SortedMap) ((unfiltered instanceof FilteredEntrySortedMap) ? filterFiltered((FilteredEntrySortedMap)unfiltered, entryPredicate) : new FilteredEntrySortedMap((SortedMap)Preconditions.checkNotNull(unfiltered), entryPredicate)));
    }

    public static NavigableMap filterEntries(NavigableMap unfiltered, Predicate entryPredicate)
    {
        Preconditions.checkNotNull(entryPredicate);
        return ((NavigableMap) ((unfiltered instanceof FilteredEntryNavigableMap) ? filterFiltered((FilteredEntryNavigableMap)unfiltered, entryPredicate) : new FilteredEntryNavigableMap((NavigableMap)Preconditions.checkNotNull(unfiltered), entryPredicate)));
    }

    public static BiMap filterEntries(BiMap unfiltered, Predicate entryPredicate)
    {
        Preconditions.checkNotNull(unfiltered);
        Preconditions.checkNotNull(entryPredicate);
        return ((BiMap) ((unfiltered instanceof FilteredEntryBiMap) ? filterFiltered((FilteredEntryBiMap)unfiltered, entryPredicate) : new FilteredEntryBiMap(unfiltered, entryPredicate)));
    }

    private static Map filterFiltered(AbstractFilteredMap map, Predicate entryPredicate)
    {
        return new FilteredEntryMap(map.unfiltered, Predicates.and(map.predicate, entryPredicate));
    }

    private static SortedMap filterFiltered(FilteredEntrySortedMap map, Predicate entryPredicate)
    {
        Predicate predicate = Predicates.and(map.predicate, entryPredicate);
        return new FilteredEntrySortedMap(map.sortedMap(), predicate);
    }

    private static NavigableMap filterFiltered(FilteredEntryNavigableMap map, Predicate entryPredicate)
    {
        Predicate predicate = Predicates.and(map.entryPredicate, entryPredicate);
        return new FilteredEntryNavigableMap(map.unfiltered, predicate);
    }

    private static BiMap filterFiltered(FilteredEntryBiMap map, Predicate entryPredicate)
    {
        Predicate predicate = Predicates.and(map.predicate, entryPredicate);
        return new FilteredEntryBiMap(map.unfiltered(), predicate);
    }

    public static NavigableMap unmodifiableNavigableMap(NavigableMap map)
    {
        Preconditions.checkNotNull(map);
        if(map instanceof UnmodifiableNavigableMap)
        {
            NavigableMap result = map;
            return result;
        } else
        {
            return new UnmodifiableNavigableMap(map);
        }
    }

    private static java.util.Map.Entry unmodifiableOrNull(java.util.Map.Entry entry)
    {
        return entry != null ? unmodifiableEntry(entry) : null;
    }

    public static NavigableMap synchronizedNavigableMap(NavigableMap navigableMap)
    {
        return Synchronized.navigableMap(navigableMap);
    }

    static Object safeGet(Map map, Object key)
    {
        Preconditions.checkNotNull(map);
        try
        {
            return map.get(key);
        }
        catch(RuntimeException e)
        {
            return null;
        }
    }

    static boolean safeContainsKey(Map map, Object key)
    {
        Preconditions.checkNotNull(map);
        try
        {
            return map.containsKey(key);
        }
        catch(RuntimeException e)
        {
            return false;
        }
    }

    static Object safeRemove(Map map, Object key)
    {
        Preconditions.checkNotNull(map);
        try
        {
            return map.remove(key);
        }
        catch(RuntimeException e)
        {
            return null;
        }
    }

    static boolean containsKeyImpl(Map map, Object key)
    {
        return Iterators.contains(keyIterator(map.entrySet().iterator()), key);
    }

    static boolean containsValueImpl(Map map, Object value)
    {
        return Iterators.contains(valueIterator(map.entrySet().iterator()), value);
    }

    static boolean containsEntryImpl(Collection c, Object o)
    {
        if(!(o instanceof java.util.Map.Entry))
            return false;
        else
            return c.contains(unmodifiableEntry((java.util.Map.Entry)o));
    }

    static boolean removeEntryImpl(Collection c, Object o)
    {
        if(!(o instanceof java.util.Map.Entry))
            return false;
        else
            return c.remove(unmodifiableEntry((java.util.Map.Entry)o));
    }

    static boolean equalsImpl(Map map, Object object)
    {
        if(map == object)
            return true;
        if(object instanceof Map)
        {
            Map o = (Map)object;
            return map.entrySet().equals(o.entrySet());
        } else
        {
            return false;
        }
    }

    static String toStringImpl(Map map)
    {
        StringBuilder sb = Collections2.newStringBuilderForCollection(map.size()).append('{');
        boolean first = true;
        java.util.Map.Entry entry;
        for(Iterator iterator = map.entrySet().iterator(); iterator.hasNext(); sb.append(entry.getKey()).append('=').append(entry.getValue()))
        {
            entry = (java.util.Map.Entry)iterator.next();
            if(!first)
                sb.append(", ");
            first = false;
        }

        return sb.append('}').toString();
    }

    static void putAllImpl(Map self, Map map)
    {
        java.util.Map.Entry entry;
        for(Iterator iterator = map.entrySet().iterator(); iterator.hasNext(); self.put(entry.getKey(), entry.getValue()))
            entry = (java.util.Map.Entry)iterator.next();

    }

    static Object keyOrNull(java.util.Map.Entry entry)
    {
        return entry != null ? entry.getKey() : null;
    }

    static Object valueOrNull(java.util.Map.Entry entry)
    {
        return entry != null ? entry.getValue() : null;
    }

    static ImmutableMap indexMap(Collection list)
    {
        ImmutableMap.Builder builder = new ImmutableMap.Builder(list.size());
        int i = 0;
        Object e;
        for(Iterator iterator = list.iterator(); iterator.hasNext(); builder.put(e, Integer.valueOf(i++)))
            e = iterator.next();

        return builder.build();
    }

    public static NavigableMap subMap(NavigableMap map, Range range)
    {
        if(map.comparator() != null && map.comparator() != Ordering.natural() && range.hasLowerBound() && range.hasUpperBound())
            Preconditions.checkArgument(map.comparator().compare(range.lowerEndpoint(), range.upperEndpoint()) <= 0, "map is using a custom comparator which is inconsistent with the natural ordering.");
        if(range.hasLowerBound() && range.hasUpperBound())
            return map.subMap(range.lowerEndpoint(), range.lowerBoundType() == BoundType.CLOSED, range.upperEndpoint(), range.upperBoundType() == BoundType.CLOSED);
        if(range.hasLowerBound())
            return map.tailMap(range.lowerEndpoint(), range.lowerBoundType() == BoundType.CLOSED);
        if(range.hasUpperBound())
            return map.headMap(range.upperEndpoint(), range.upperBoundType() == BoundType.CLOSED);
        else
            return (NavigableMap)Preconditions.checkNotNull(map);
    }





}
