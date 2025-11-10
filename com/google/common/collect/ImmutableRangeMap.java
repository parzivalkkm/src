// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutableRangeMap.java

package com.google.common.collect;

import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.util.*;

// Referenced classes of package com.google.common.collect:
//            Range, RegularImmutableSortedSet, ImmutableSortedMap, RangeMap, 
//            ImmutableList, Cut, SortedLists, Maps, 
//            ImmutableMap, Ordering, ImmutableSet, Lists

public class ImmutableRangeMap
    implements RangeMap, Serializable
{
    private static class SerializedForm
        implements Serializable
    {

        Object readResolve()
        {
            if(mapOfRanges.isEmpty())
                return ImmutableRangeMap.of();
            else
                return createRangeMap();
        }

        Object createRangeMap()
        {
            Builder builder = new Builder();
            java.util.Map.Entry entry;
            for(UnmodifiableIterator unmodifiableiterator = mapOfRanges.entrySet().iterator(); unmodifiableiterator.hasNext(); builder.put((Range)entry.getKey(), entry.getValue()))
                entry = (java.util.Map.Entry)unmodifiableiterator.next();

            return builder.build();
        }

        private final ImmutableMap mapOfRanges;
        private static final long serialVersionUID = 0L;

        SerializedForm(ImmutableMap mapOfRanges)
        {
            this.mapOfRanges = mapOfRanges;
        }
    }

    public static final class Builder
    {

        public Builder put(Range range, Object value)
        {
            Preconditions.checkNotNull(range);
            Preconditions.checkNotNull(value);
            Preconditions.checkArgument(!range.isEmpty(), "Range must not be empty, but was %s", range);
            entries.add(Maps.immutableEntry(range, value));
            return this;
        }

        public Builder putAll(RangeMap rangeMap)
        {
            java.util.Map.Entry entry;
            for(Iterator iterator = rangeMap.asMapOfRanges().entrySet().iterator(); iterator.hasNext(); put((Range)entry.getKey(), entry.getValue()))
                entry = (java.util.Map.Entry)iterator.next();

            return this;
        }

        public ImmutableRangeMap build()
        {
            Collections.sort(entries, Range.rangeLexOrdering().onKeys());
            ImmutableList.Builder rangesBuilder = new ImmutableList.Builder(entries.size());
            ImmutableList.Builder valuesBuilder = new ImmutableList.Builder(entries.size());
            for(int i = 0; i < entries.size(); i++)
            {
                Range range = (Range)((java.util.Map.Entry)entries.get(i)).getKey();
                if(i > 0)
                {
                    Range prevRange = (Range)((java.util.Map.Entry)entries.get(i - 1)).getKey();
                    if(range.isConnected(prevRange) && !range.intersection(prevRange).isEmpty())
                        throw new IllegalArgumentException((new StringBuilder()).append("Overlapping ranges: range ").append(prevRange).append(" overlaps with entry ").append(range).toString());
                }
                rangesBuilder.add(range);
                valuesBuilder.add(((java.util.Map.Entry)entries.get(i)).getValue());
            }

            return new ImmutableRangeMap(rangesBuilder.build(), valuesBuilder.build());
        }

        private final List entries = Lists.newArrayList();

        public Builder()
        {
        }
    }


    public static ImmutableRangeMap of()
    {
        return EMPTY;
    }

    public static ImmutableRangeMap of(Range range, Object value)
    {
        return new ImmutableRangeMap(ImmutableList.of(range), ImmutableList.of(value));
    }

    public static ImmutableRangeMap copyOf(RangeMap rangeMap)
    {
        if(rangeMap instanceof ImmutableRangeMap)
            return (ImmutableRangeMap)rangeMap;
        Map map = rangeMap.asMapOfRanges();
        ImmutableList.Builder rangesBuilder = new ImmutableList.Builder(map.size());
        ImmutableList.Builder valuesBuilder = new ImmutableList.Builder(map.size());
        java.util.Map.Entry entry;
        for(Iterator iterator = map.entrySet().iterator(); iterator.hasNext(); valuesBuilder.add(entry.getValue()))
        {
            entry = (java.util.Map.Entry)iterator.next();
            rangesBuilder.add(entry.getKey());
        }

        return new ImmutableRangeMap(rangesBuilder.build(), valuesBuilder.build());
    }

    public static Builder builder()
    {
        return new Builder();
    }

    ImmutableRangeMap(ImmutableList ranges, ImmutableList values)
    {
        this.ranges = ranges;
        this.values = values;
    }

    public Object get(Comparable key)
    {
        int index = SortedLists.binarySearch(ranges, Range.lowerBoundFn(), Cut.belowValue(key), SortedLists.KeyPresentBehavior.ANY_PRESENT, SortedLists.KeyAbsentBehavior.NEXT_LOWER);
        if(index == -1)
        {
            return null;
        } else
        {
            Range range = (Range)ranges.get(index);
            return range.contains(key) ? values.get(index) : null;
        }
    }

    public java.util.Map.Entry getEntry(Comparable key)
    {
        int index = SortedLists.binarySearch(ranges, Range.lowerBoundFn(), Cut.belowValue(key), SortedLists.KeyPresentBehavior.ANY_PRESENT, SortedLists.KeyAbsentBehavior.NEXT_LOWER);
        if(index == -1)
        {
            return null;
        } else
        {
            Range range = (Range)ranges.get(index);
            return range.contains(key) ? Maps.immutableEntry(range, values.get(index)) : null;
        }
    }

    public Range span()
    {
        if(ranges.isEmpty())
        {
            throw new NoSuchElementException();
        } else
        {
            Range firstRange = (Range)ranges.get(0);
            Range lastRange = (Range)ranges.get(ranges.size() - 1);
            return Range.create(firstRange.lowerBound, lastRange.upperBound);
        }
    }

    /**
     * @deprecated Method put is deprecated
     */

    public void put(Range range, Object value)
    {
        throw new UnsupportedOperationException();
    }

    /**
     * @deprecated Method putCoalescing is deprecated
     */

    public void putCoalescing(Range range, Object value)
    {
        throw new UnsupportedOperationException();
    }

    /**
     * @deprecated Method putAll is deprecated
     */

    public void putAll(RangeMap rangeMap)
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

    /**
     * @deprecated Method remove is deprecated
     */

    public void remove(Range range)
    {
        throw new UnsupportedOperationException();
    }

    public ImmutableMap asMapOfRanges()
    {
        if(ranges.isEmpty())
        {
            return ImmutableMap.of();
        } else
        {
            RegularImmutableSortedSet rangeSet = new RegularImmutableSortedSet(ranges, Range.rangeLexOrdering());
            return new ImmutableSortedMap(rangeSet, values);
        }
    }

    public ImmutableMap asDescendingMapOfRanges()
    {
        if(ranges.isEmpty())
        {
            return ImmutableMap.of();
        } else
        {
            RegularImmutableSortedSet rangeSet = new RegularImmutableSortedSet(ranges.reverse(), Range.rangeLexOrdering().reverse());
            return new ImmutableSortedMap(rangeSet, values.reverse());
        }
    }

    public ImmutableRangeMap subRangeMap(final Range range)
    {
        if(((Range)Preconditions.checkNotNull(range)).isEmpty())
            return of();
        if(ranges.isEmpty() || range.encloses(span()))
            return this;
        int lowerIndex = SortedLists.binarySearch(ranges, Range.upperBoundFn(), range.lowerBound, SortedLists.KeyPresentBehavior.FIRST_AFTER, SortedLists.KeyAbsentBehavior.NEXT_HIGHER);
        int upperIndex = SortedLists.binarySearch(ranges, Range.lowerBoundFn(), range.upperBound, SortedLists.KeyPresentBehavior.ANY_PRESENT, SortedLists.KeyAbsentBehavior.NEXT_HIGHER);
        if(lowerIndex >= upperIndex)
        {
            return of();
        } else
        {
            final int off = lowerIndex;
            final int len = upperIndex - lowerIndex;
            final ImmutableList subRanges = new ImmutableList() {

                public int size()
                {
                    return len;
                }

                public Range get(int index)
                {
                    Preconditions.checkElementIndex(index, len);
                    if(index == 0 || index == len - 1)
                        return ((Range)ranges.get(index + off)).intersection(range);
                    else
                        return (Range)ranges.get(index + off);
                }

                boolean isPartialView()
                {
                    return true;
                }

                public volatile Object get(int i)
                {
                    return get(i);
                }

                final int val$len;
                final int val$off;
                final Range val$range;
                final ImmutableRangeMap this$0;

            
            {
                this.this$0 = ImmutableRangeMap.this;
                len = i;
                off = j;
                range = range1;
                super();
            }
            }
;
            ImmutableRangeMap outer = this;
            return new ImmutableRangeMap(range, outer) {

                public ImmutableRangeMap subRangeMap(Range subRange)
                {
                    if(range.isConnected(subRange))
                        return outer.subRangeMap(subRange.intersection(range));
                    else
                        return ImmutableRangeMap.of();
                }

                public volatile RangeMap subRangeMap(Range range1)
                {
                    return subRangeMap(range1);
                }

                public volatile Map asDescendingMapOfRanges()
                {
                    return asDescendingMapOfRanges();
                }

                public volatile Map asMapOfRanges()
                {
                    return asMapOfRanges();
                }

                final Range val$range;
                final ImmutableRangeMap val$outer;
                final ImmutableRangeMap this$0;

            
            {
                this.this$0 = ImmutableRangeMap.this;
                range = range1;
                outer = immutablerangemap;
                super(ranges, values);
            }
            }
;
        }
    }

    public int hashCode()
    {
        return asMapOfRanges().hashCode();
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

    public String toString()
    {
        return asMapOfRanges().toString();
    }

    Object writeReplace()
    {
        return new SerializedForm(asMapOfRanges());
    }

    public volatile RangeMap subRangeMap(Range range)
    {
        return subRangeMap(range);
    }

    public volatile Map asDescendingMapOfRanges()
    {
        return asDescendingMapOfRanges();
    }

    public volatile Map asMapOfRanges()
    {
        return asMapOfRanges();
    }

    private static final ImmutableRangeMap EMPTY = new ImmutableRangeMap(ImmutableList.of(), ImmutableList.of());
    private final transient ImmutableList ranges;
    private final transient ImmutableList values;
    private static final long serialVersionUID = 0L;


}
