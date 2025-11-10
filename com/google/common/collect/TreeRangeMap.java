// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TreeRangeMap.java

package com.google.common.collect;

import com.google.common.base.*;
import java.util.*;

// Referenced classes of package com.google.common.collect:
//            Range, RangeMap, Maps, Cut, 
//            AbstractMapEntry, Lists, Iterators, AbstractIterator

public final class TreeRangeMap
    implements RangeMap
{
    private class SubRangeMap
        implements RangeMap
    {
        class SubRangeMapAsMap extends AbstractMap
        {

            public boolean containsKey(Object key)
            {
                return get(key) != null;
            }

            public Object get(Object key)
            {
                Range r;
                if(!(key instanceof Range))
                    break MISSING_BLOCK_LABEL_173;
                r = (Range)key;
                if(!subRange.encloses(r) || r.isEmpty())
                    return null;
                try
                {
                    RangeMapEntry candidate = null;
                    if(r.lowerBound.compareTo(subRange.lowerBound) == 0)
                    {
                        java.util.Map.Entry entry = entriesByLowerBound.floorEntry(r.lowerBound);
                        if(entry != null)
                            candidate = (RangeMapEntry)entry.getValue();
                    } else
                    {
                        candidate = (RangeMapEntry)entriesByLowerBound.get(r.lowerBound);
                    }
                    if(candidate != null && candidate.getKey().isConnected(subRange) && candidate.getKey().intersection(subRange).equals(r))
                        return candidate.getValue();
                }
                catch(ClassCastException e)
                {
                    return null;
                }
                return null;
            }

            public Object remove(Object key)
            {
                Object value = get(key);
                if(value != null)
                {
                    Range range = (Range)key;
                    TreeRangeMap.this.remove(range);
                    return value;
                } else
                {
                    return null;
                }
            }

            public void clear()
            {
                SubRangeMap.this.clear();
            }

            private boolean removeEntryIf(Predicate predicate)
            {
                List toRemove = Lists.newArrayList();
                Iterator iterator = entrySet().iterator();
                do
                {
                    if(!iterator.hasNext())
                        break;
                    java.util.Map.Entry entry = (java.util.Map.Entry)iterator.next();
                    if(predicate.apply(entry))
                        toRemove.add(entry.getKey());
                } while(true);
                Range range;
                for(Iterator iterator1 = toRemove.iterator(); iterator1.hasNext(); TreeRangeMap.this.remove(range))
                    range = (Range)iterator1.next();

                return !toRemove.isEmpty();
            }

            public Set keySet()
            {
                return new Maps.KeySet(this) {

                    public boolean remove(Object o)
                    {
                        return SubRangeMapAsMap.this.remove(o) != null;
                    }

                    public boolean retainAll(Collection c)
                    {
                        return removeEntryIf(Predicates.compose(Predicates.not(Predicates.in(c)), Maps.keyFunction()));
                    }

                    final SubRangeMapAsMap this$2;

                    
                    {
                        this.this$2 = SubRangeMapAsMap.this;
                        super(map);
                    }
                }
;
            }

            public Set entrySet()
            {
                return new Maps.EntrySet() {

                    Map map()
                    {
                        return SubRangeMapAsMap.this;
                    }

                    public Iterator iterator()
                    {
                        return entryIterator();
                    }

                    public boolean retainAll(Collection c)
                    {
                        return removeEntryIf(Predicates.not(Predicates.in(c)));
                    }

                    public int size()
                    {
                        return Iterators.size(iterator());
                    }

                    public boolean isEmpty()
                    {
                        return !iterator().hasNext();
                    }

                    final SubRangeMapAsMap this$2;

                    
                    {
                        this.this$2 = SubRangeMapAsMap.this;
                        super();
                    }
                }
;
            }

            Iterator entryIterator()
            {
                if(subRange.isEmpty())
                {
                    return Iterators.emptyIterator();
                } else
                {
                    Cut cutToStart = (Cut)MoreObjects.firstNonNull(entriesByLowerBound.floorKey(subRange.lowerBound), subRange.lowerBound);
                    final Iterator backingItr = entriesByLowerBound.tailMap(cutToStart, true).values().iterator();
                    return new AbstractIterator() {

                        protected java.util.Map.Entry computeNext()
                        {
                            while(backingItr.hasNext()) 
                            {
                                RangeMapEntry entry = (RangeMapEntry)backingItr.next();
                                if(entry.getLowerBound().compareTo(subRange.upperBound) >= 0)
                                    return (java.util.Map.Entry)endOfData();
                                if(entry.getUpperBound().compareTo(subRange.lowerBound) > 0)
                                    return Maps.immutableEntry(entry.getKey().intersection(subRange), entry.getValue());
                            }
                            return (java.util.Map.Entry)endOfData();
                        }

                        protected volatile Object computeNext()
                        {
                            return computeNext();
                        }

                        final Iterator val$backingItr;
                        final SubRangeMapAsMap this$2;

                    
                    {
                        this.this$2 = SubRangeMapAsMap.this;
                        backingItr = iterator;
                        super();
                    }
                    }
;
                }
            }

            public Collection values()
            {
                return new Maps.Values(this) {

                    public boolean removeAll(Collection c)
                    {
                        return removeEntryIf(Predicates.compose(Predicates.in(c), Maps.valueFunction()));
                    }

                    public boolean retainAll(Collection c)
                    {
                        return removeEntryIf(Predicates.compose(Predicates.not(Predicates.in(c)), Maps.valueFunction()));
                    }

                    final SubRangeMapAsMap this$2;

                    
                    {
                        this.this$2 = SubRangeMapAsMap.this;
                        super(map);
                    }
                }
;
            }

            final SubRangeMap this$1;


            SubRangeMapAsMap()
            {
                this.this$1 = SubRangeMap.this;
                super();
            }
        }


        public Object get(Comparable key)
        {
            return subRange.contains(key) ? TreeRangeMap.this.get(key) : null;
        }

        public java.util.Map.Entry getEntry(Comparable key)
        {
            if(subRange.contains(key))
            {
                java.util.Map.Entry entry = TreeRangeMap.this.getEntry(key);
                if(entry != null)
                    return Maps.immutableEntry(((Range)entry.getKey()).intersection(subRange), entry.getValue());
            }
            return null;
        }

        public Range span()
        {
            java.util.Map.Entry lowerEntry = entriesByLowerBound.floorEntry(subRange.lowerBound);
            Cut lowerBound;
            if(lowerEntry != null && ((RangeMapEntry)lowerEntry.getValue()).getUpperBound().compareTo(subRange.lowerBound) > 0)
            {
                lowerBound = subRange.lowerBound;
            } else
            {
                lowerBound = (Cut)entriesByLowerBound.ceilingKey(subRange.lowerBound);
                if(lowerBound == null || lowerBound.compareTo(subRange.upperBound) >= 0)
                    throw new NoSuchElementException();
            }
            java.util.Map.Entry upperEntry = entriesByLowerBound.lowerEntry(subRange.upperBound);
            if(upperEntry == null)
                throw new NoSuchElementException();
            Cut upperBound;
            if(((RangeMapEntry)upperEntry.getValue()).getUpperBound().compareTo(subRange.upperBound) >= 0)
                upperBound = subRange.upperBound;
            else
                upperBound = ((RangeMapEntry)upperEntry.getValue()).getUpperBound();
            return Range.create(lowerBound, upperBound);
        }

        public void put(Range range, Object value)
        {
            Preconditions.checkArgument(subRange.encloses(range), "Cannot put range %s into a subRangeMap(%s)", range, subRange);
            TreeRangeMap.this.put(range, value);
        }

        public void putCoalescing(Range range, Object value)
        {
            if(entriesByLowerBound.isEmpty() || range.isEmpty() || !subRange.encloses(range))
            {
                put(range, value);
                return;
            } else
            {
                Range coalescedRange = TreeRangeMap.this.coalescedRange(range, Preconditions.checkNotNull(value));
                put(coalescedRange.intersection(subRange), value);
                return;
            }
        }

        public void putAll(RangeMap rangeMap)
        {
            if(rangeMap.asMapOfRanges().isEmpty())
            {
                return;
            } else
            {
                Range span = rangeMap.span();
                Preconditions.checkArgument(subRange.encloses(span), "Cannot putAll rangeMap with span %s into a subRangeMap(%s)", span, subRange);
                TreeRangeMap.this.putAll(rangeMap);
                return;
            }
        }

        public void clear()
        {
            TreeRangeMap.this.remove(subRange);
        }

        public void remove(Range range)
        {
            if(range.isConnected(subRange))
                TreeRangeMap.this.remove(range.intersection(subRange));
        }

        public RangeMap subRangeMap(Range range)
        {
            if(!range.isConnected(subRange))
                return emptySubRangeMap();
            else
                return TreeRangeMap.this.subRangeMap(range.intersection(subRange));
        }

        public Map asMapOfRanges()
        {
            return new SubRangeMapAsMap();
        }

        public Map asDescendingMapOfRanges()
        {
            return new SubRangeMapAsMap() {

                Iterator entryIterator()
                {
                    if(subRange.isEmpty())
                    {
                        return Iterators.emptyIterator();
                    } else
                    {
                        final Iterator backingItr = entriesByLowerBound.headMap(subRange.upperBound, false).descendingMap().values().iterator();
                        return new AbstractIterator() {

                            protected java.util.Map.Entry computeNext()
                            {
                                if(backingItr.hasNext())
                                {
                                    RangeMapEntry entry = (RangeMapEntry)backingItr.next();
                                    if(entry.getUpperBound().compareTo(subRange.lowerBound) <= 0)
                                        return (java.util.Map.Entry)endOfData();
                                    else
                                        return Maps.immutableEntry(entry.getKey().intersection(subRange), entry.getValue());
                                } else
                                {
                                    return (java.util.Map.Entry)endOfData();
                                }
                            }

                            protected volatile Object computeNext()
                            {
                                return computeNext();
                            }

                            final Iterator val$backingItr;
                            final _cls1 this$2;

                        
                        {
                            this.this$2 = _cls1.this;
                            backingItr = iterator;
                            super();
                        }
                        }
;
                    }
                }

                final SubRangeMap this$1;

                
                {
                    this.this$1 = SubRangeMap.this;
                    super();
                }
            }
;
        }

        public boolean equals(Object o)
        {
            if(o instanceof RangeMap)
            {
                RangeMap rangeMap = (RangeMap)o;
                return asMapOfRanges().equals(rangeMap.asMapOfRanges());
            } else
            {
                return false;
            }
        }

        public int hashCode()
        {
            return asMapOfRanges().hashCode();
        }

        public String toString()
        {
            return asMapOfRanges().toString();
        }

        private final Range subRange;
        final TreeRangeMap this$0;


        SubRangeMap(Range subRange)
        {
            this$0 = TreeRangeMap.this;
            super();
            this.subRange = subRange;
        }
    }

    private final class AsMapOfRanges extends Maps.IteratorBasedAbstractMap
    {

        public boolean containsKey(Object key)
        {
            return get(key) != null;
        }

        public Object get(Object key)
        {
            if(key instanceof Range)
            {
                Range range = (Range)key;
                RangeMapEntry rangeMapEntry = (RangeMapEntry)entriesByLowerBound.get(range.lowerBound);
                if(rangeMapEntry != null && rangeMapEntry.getKey().equals(range))
                    return rangeMapEntry.getValue();
            }
            return null;
        }

        public int size()
        {
            return entriesByLowerBound.size();
        }

        Iterator entryIterator()
        {
            return entryIterable.iterator();
        }

        final Iterable entryIterable;
        final TreeRangeMap this$0;

        AsMapOfRanges(Iterable entryIterable)
        {
            this$0 = TreeRangeMap.this;
            super();
            this.entryIterable = entryIterable;
        }
    }

    private static final class RangeMapEntry extends AbstractMapEntry
    {

        public Range getKey()
        {
            return range;
        }

        public Object getValue()
        {
            return value;
        }

        public boolean contains(Comparable value)
        {
            return range.contains(value);
        }

        Cut getLowerBound()
        {
            return range.lowerBound;
        }

        Cut getUpperBound()
        {
            return range.upperBound;
        }

        public volatile Object getKey()
        {
            return getKey();
        }

        private final Range range;
        private final Object value;

        RangeMapEntry(Cut lowerBound, Cut upperBound, Object value)
        {
            this(Range.create(lowerBound, upperBound), value);
        }

        RangeMapEntry(Range range, Object value)
        {
            this.range = range;
            this.value = value;
        }
    }


    public static TreeRangeMap create()
    {
        return new TreeRangeMap();
    }

    private TreeRangeMap()
    {
    }

    public Object get(Comparable key)
    {
        java.util.Map.Entry entry = getEntry(key);
        return entry != null ? entry.getValue() : null;
    }

    public java.util.Map.Entry getEntry(Comparable key)
    {
        java.util.Map.Entry mapEntry = entriesByLowerBound.floorEntry(Cut.belowValue(key));
        if(mapEntry != null && ((RangeMapEntry)mapEntry.getValue()).contains(key))
            return (java.util.Map.Entry)mapEntry.getValue();
        else
            return null;
    }

    public void put(Range range, Object value)
    {
        if(!range.isEmpty())
        {
            Preconditions.checkNotNull(value);
            remove(range);
            entriesByLowerBound.put(range.lowerBound, new RangeMapEntry(range, value));
        }
    }

    public void putCoalescing(Range range, Object value)
    {
        if(entriesByLowerBound.isEmpty())
        {
            put(range, value);
            return;
        } else
        {
            Range coalescedRange = coalescedRange(range, Preconditions.checkNotNull(value));
            put(coalescedRange, value);
            return;
        }
    }

    private Range coalescedRange(Range range, Object value)
    {
        Range coalescedRange = range;
        java.util.Map.Entry lowerEntry = entriesByLowerBound.lowerEntry(range.lowerBound);
        coalescedRange = coalesce(coalescedRange, value, lowerEntry);
        java.util.Map.Entry higherEntry = entriesByLowerBound.floorEntry(range.upperBound);
        coalescedRange = coalesce(coalescedRange, value, higherEntry);
        return coalescedRange;
    }

    private static Range coalesce(Range range, Object value, java.util.Map.Entry entry)
    {
        if(entry != null && ((RangeMapEntry)entry.getValue()).getKey().isConnected(range) && ((RangeMapEntry)entry.getValue()).getValue().equals(value))
            return range.span(((RangeMapEntry)entry.getValue()).getKey());
        else
            return range;
    }

    public void putAll(RangeMap rangeMap)
    {
        java.util.Map.Entry entry;
        for(Iterator iterator = rangeMap.asMapOfRanges().entrySet().iterator(); iterator.hasNext(); put((Range)entry.getKey(), entry.getValue()))
            entry = (java.util.Map.Entry)iterator.next();

    }

    public void clear()
    {
        entriesByLowerBound.clear();
    }

    public Range span()
    {
        java.util.Map.Entry firstEntry = entriesByLowerBound.firstEntry();
        java.util.Map.Entry lastEntry = entriesByLowerBound.lastEntry();
        if(firstEntry == null)
            throw new NoSuchElementException();
        else
            return Range.create(((RangeMapEntry)firstEntry.getValue()).getKey().lowerBound, ((RangeMapEntry)lastEntry.getValue()).getKey().upperBound);
    }

    private void putRangeMapEntry(Cut lowerBound, Cut upperBound, Object value)
    {
        entriesByLowerBound.put(lowerBound, new RangeMapEntry(lowerBound, upperBound, value));
    }

    public void remove(Range rangeToRemove)
    {
        if(rangeToRemove.isEmpty())
            return;
        java.util.Map.Entry mapEntryBelowToTruncate = entriesByLowerBound.lowerEntry(rangeToRemove.lowerBound);
        if(mapEntryBelowToTruncate != null)
        {
            RangeMapEntry rangeMapEntry = (RangeMapEntry)mapEntryBelowToTruncate.getValue();
            if(rangeMapEntry.getUpperBound().compareTo(rangeToRemove.lowerBound) > 0)
            {
                if(rangeMapEntry.getUpperBound().compareTo(rangeToRemove.upperBound) > 0)
                    putRangeMapEntry(rangeToRemove.upperBound, rangeMapEntry.getUpperBound(), ((RangeMapEntry)mapEntryBelowToTruncate.getValue()).getValue());
                putRangeMapEntry(rangeMapEntry.getLowerBound(), rangeToRemove.lowerBound, ((RangeMapEntry)mapEntryBelowToTruncate.getValue()).getValue());
            }
        }
        java.util.Map.Entry mapEntryAboveToTruncate = entriesByLowerBound.lowerEntry(rangeToRemove.upperBound);
        if(mapEntryAboveToTruncate != null)
        {
            RangeMapEntry rangeMapEntry = (RangeMapEntry)mapEntryAboveToTruncate.getValue();
            if(rangeMapEntry.getUpperBound().compareTo(rangeToRemove.upperBound) > 0)
                putRangeMapEntry(rangeToRemove.upperBound, rangeMapEntry.getUpperBound(), ((RangeMapEntry)mapEntryAboveToTruncate.getValue()).getValue());
        }
        entriesByLowerBound.subMap(rangeToRemove.lowerBound, rangeToRemove.upperBound).clear();
    }

    public Map asMapOfRanges()
    {
        return new AsMapOfRanges(entriesByLowerBound.values());
    }

    public Map asDescendingMapOfRanges()
    {
        return new AsMapOfRanges(entriesByLowerBound.descendingMap().values());
    }

    public RangeMap subRangeMap(Range subRange)
    {
        if(subRange.equals(Range.all()))
            return this;
        else
            return new SubRangeMap(subRange);
    }

    private RangeMap emptySubRangeMap()
    {
        return EMPTY_SUB_RANGE_MAP;
    }

    public boolean equals(Object o)
    {
        if(o instanceof RangeMap)
        {
            RangeMap rangeMap = (RangeMap)o;
            return asMapOfRanges().equals(rangeMap.asMapOfRanges());
        } else
        {
            return false;
        }
    }

    public int hashCode()
    {
        return asMapOfRanges().hashCode();
    }

    public String toString()
    {
        return entriesByLowerBound.values().toString();
    }

    private final NavigableMap entriesByLowerBound = Maps.newTreeMap();
    private static final RangeMap EMPTY_SUB_RANGE_MAP = new RangeMap() {

        public Object get(Comparable key)
        {
            return null;
        }

        public java.util.Map.Entry getEntry(Comparable key)
        {
            return null;
        }

        public Range span()
        {
            throw new NoSuchElementException();
        }

        public void put(Range range, Object value)
        {
            Preconditions.checkNotNull(range);
            throw new IllegalArgumentException((new StringBuilder()).append("Cannot insert range ").append(range).append(" into an empty subRangeMap").toString());
        }

        public void putCoalescing(Range range, Object value)
        {
            Preconditions.checkNotNull(range);
            throw new IllegalArgumentException((new StringBuilder()).append("Cannot insert range ").append(range).append(" into an empty subRangeMap").toString());
        }

        public void putAll(RangeMap rangeMap)
        {
            if(!rangeMap.asMapOfRanges().isEmpty())
                throw new IllegalArgumentException("Cannot putAll(nonEmptyRangeMap) into an empty subRangeMap");
            else
                return;
        }

        public void clear()
        {
        }

        public void remove(Range range)
        {
            Preconditions.checkNotNull(range);
        }

        public Map asMapOfRanges()
        {
            return Collections.emptyMap();
        }

        public Map asDescendingMapOfRanges()
        {
            return Collections.emptyMap();
        }

        public RangeMap subRangeMap(Range range)
        {
            Preconditions.checkNotNull(range);
            return this;
        }

    }
;




}
