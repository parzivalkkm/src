// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RegularImmutableSortedMultiset.java

package com.google.common.collect;

import com.google.common.base.Preconditions;
import com.google.common.primitives.Ints;
import java.util.*;

// Referenced classes of package com.google.common.collect:
//            ImmutableSortedMultiset, BoundType, RegularImmutableSortedSet, ImmutableSortedSet, 
//            ImmutableList, Multisets, Ordering, Multiset, 
//            SortedMultiset, ImmutableSet

final class RegularImmutableSortedMultiset extends ImmutableSortedMultiset
{

    RegularImmutableSortedMultiset(Comparator comparator)
    {
        elementSet = ImmutableSortedSet.emptySet(comparator);
        cumulativeCounts = ZERO_CUMULATIVE_COUNTS;
        offset = 0;
        length = 0;
    }

    RegularImmutableSortedMultiset(RegularImmutableSortedSet elementSet, long cumulativeCounts[], int offset, int length)
    {
        this.elementSet = elementSet;
        this.cumulativeCounts = cumulativeCounts;
        this.offset = offset;
        this.length = length;
    }

    private int getCount(int index)
    {
        return (int)(cumulativeCounts[offset + index + 1] - cumulativeCounts[offset + index]);
    }

    Multiset.Entry getEntry(int index)
    {
        return Multisets.immutableEntry(elementSet.asList().get(index), getCount(index));
    }

    public Multiset.Entry firstEntry()
    {
        return isEmpty() ? null : getEntry(0);
    }

    public Multiset.Entry lastEntry()
    {
        return isEmpty() ? null : getEntry(length - 1);
    }

    public int count(Object element)
    {
        int index = elementSet.indexOf(element);
        return index < 0 ? 0 : getCount(index);
    }

    public int size()
    {
        long size = cumulativeCounts[offset + length] - cumulativeCounts[offset];
        return Ints.saturatedCast(size);
    }

    public ImmutableSortedSet elementSet()
    {
        return elementSet;
    }

    public ImmutableSortedMultiset headMultiset(Object upperBound, BoundType boundType)
    {
        return getSubMultiset(0, elementSet.headIndex(upperBound, Preconditions.checkNotNull(boundType) == BoundType.CLOSED));
    }

    public ImmutableSortedMultiset tailMultiset(Object lowerBound, BoundType boundType)
    {
        return getSubMultiset(elementSet.tailIndex(lowerBound, Preconditions.checkNotNull(boundType) == BoundType.CLOSED), length);
    }

    ImmutableSortedMultiset getSubMultiset(int from, int to)
    {
        Preconditions.checkPositionIndexes(from, to, length);
        if(from == to)
            return emptyMultiset(comparator());
        if(from == 0 && to == length)
        {
            return this;
        } else
        {
            RegularImmutableSortedSet subElementSet = elementSet.getSubSet(from, to);
            return new RegularImmutableSortedMultiset(subElementSet, cumulativeCounts, offset + from, to - from);
        }
    }

    boolean isPartialView()
    {
        return offset > 0 || length < cumulativeCounts.length - 1;
    }

    public volatile SortedMultiset tailMultiset(Object obj, BoundType boundtype)
    {
        return tailMultiset(obj, boundtype);
    }

    public volatile SortedMultiset headMultiset(Object obj, BoundType boundtype)
    {
        return headMultiset(obj, boundtype);
    }

    public volatile NavigableSet elementSet()
    {
        return elementSet();
    }

    public volatile SortedSet elementSet()
    {
        return elementSet();
    }

    public volatile Set elementSet()
    {
        return elementSet();
    }

    public volatile ImmutableSet elementSet()
    {
        return elementSet();
    }

    private static final long ZERO_CUMULATIVE_COUNTS[] = {
        0L
    };
    static final ImmutableSortedMultiset NATURAL_EMPTY_MULTISET = new RegularImmutableSortedMultiset(Ordering.natural());
    final transient RegularImmutableSortedSet elementSet;
    private final transient long cumulativeCounts[];
    private final transient int offset;
    private final transient int length;

}
