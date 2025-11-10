// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ContiguousSet.java

package com.google.common.collect;

import com.google.common.base.Preconditions;
import java.util.*;

// Referenced classes of package com.google.common.collect:
//            ImmutableSortedSet, EmptyContiguousSet, RegularContiguousSet, DescendingImmutableSortedSet, 
//            Range, DiscreteDomain, Cut, Ordering, 
//            BoundType

public abstract class ContiguousSet extends ImmutableSortedSet
{

    public static ContiguousSet create(Range range, DiscreteDomain domain)
    {
        Preconditions.checkNotNull(range);
        Preconditions.checkNotNull(domain);
        Range effectiveRange = range;
        try
        {
            if(!range.hasLowerBound())
                effectiveRange = effectiveRange.intersection(Range.atLeast(domain.minValue()));
            if(!range.hasUpperBound())
                effectiveRange = effectiveRange.intersection(Range.atMost(domain.maxValue()));
        }
        catch(NoSuchElementException e)
        {
            throw new IllegalArgumentException(e);
        }
        boolean empty = effectiveRange.isEmpty() || Range.compareOrThrow(range.lowerBound.leastValueAbove(domain), range.upperBound.greatestValueBelow(domain)) > 0;
        return ((ContiguousSet) (empty ? new EmptyContiguousSet(domain) : new RegularContiguousSet(effectiveRange, domain)));
    }

    public static ContiguousSet closed(int lower, int upper)
    {
        return create(Range.closed(Integer.valueOf(lower), Integer.valueOf(upper)), DiscreteDomain.integers());
    }

    public static ContiguousSet closed(long lower, long upper)
    {
        return create(Range.closed(Long.valueOf(lower), Long.valueOf(upper)), DiscreteDomain.longs());
    }

    public static ContiguousSet closedOpen(int lower, int upper)
    {
        return create(Range.closedOpen(Integer.valueOf(lower), Integer.valueOf(upper)), DiscreteDomain.integers());
    }

    public static ContiguousSet closedOpen(long lower, long upper)
    {
        return create(Range.closedOpen(Long.valueOf(lower), Long.valueOf(upper)), DiscreteDomain.longs());
    }

    ContiguousSet(DiscreteDomain domain)
    {
        super(Ordering.natural());
        this.domain = domain;
    }

    public ContiguousSet headSet(Comparable toElement)
    {
        return headSetImpl((Comparable)Preconditions.checkNotNull(toElement), false);
    }

    public ContiguousSet headSet(Comparable toElement, boolean inclusive)
    {
        return headSetImpl((Comparable)Preconditions.checkNotNull(toElement), inclusive);
    }

    public ContiguousSet subSet(Comparable fromElement, Comparable toElement)
    {
        Preconditions.checkNotNull(fromElement);
        Preconditions.checkNotNull(toElement);
        Preconditions.checkArgument(comparator().compare(fromElement, toElement) <= 0);
        return subSetImpl(fromElement, true, toElement, false);
    }

    public ContiguousSet subSet(Comparable fromElement, boolean fromInclusive, Comparable toElement, boolean toInclusive)
    {
        Preconditions.checkNotNull(fromElement);
        Preconditions.checkNotNull(toElement);
        Preconditions.checkArgument(comparator().compare(fromElement, toElement) <= 0);
        return subSetImpl(fromElement, fromInclusive, toElement, toInclusive);
    }

    public ContiguousSet tailSet(Comparable fromElement)
    {
        return tailSetImpl((Comparable)Preconditions.checkNotNull(fromElement), true);
    }

    public ContiguousSet tailSet(Comparable fromElement, boolean inclusive)
    {
        return tailSetImpl((Comparable)Preconditions.checkNotNull(fromElement), inclusive);
    }

    abstract ContiguousSet headSetImpl(Comparable comparable, boolean flag);

    abstract ContiguousSet subSetImpl(Comparable comparable, boolean flag, Comparable comparable1, boolean flag1);

    abstract ContiguousSet tailSetImpl(Comparable comparable, boolean flag);

    public abstract ContiguousSet intersection(ContiguousSet contiguousset);

    public abstract Range range();

    public abstract Range range(BoundType boundtype, BoundType boundtype1);

    ImmutableSortedSet createDescendingSet()
    {
        return new DescendingImmutableSortedSet(this);
    }

    public String toString()
    {
        return range().toString();
    }

    /**
     * @deprecated Method builder is deprecated
     */

    public static ImmutableSortedSet.Builder builder()
    {
        throw new UnsupportedOperationException();
    }

    volatile ImmutableSortedSet tailSetImpl(Object obj, boolean flag)
    {
        return tailSetImpl((Comparable)obj, flag);
    }

    volatile ImmutableSortedSet subSetImpl(Object obj, boolean flag, Object obj1, boolean flag1)
    {
        return subSetImpl((Comparable)obj, flag, (Comparable)obj1, flag1);
    }

    volatile ImmutableSortedSet headSetImpl(Object obj, boolean flag)
    {
        return headSetImpl((Comparable)obj, flag);
    }

    public volatile ImmutableSortedSet tailSet(Object obj, boolean flag)
    {
        return tailSet((Comparable)obj, flag);
    }

    public volatile ImmutableSortedSet tailSet(Object obj)
    {
        return tailSet((Comparable)obj);
    }

    public volatile ImmutableSortedSet subSet(Object obj, boolean flag, Object obj1, boolean flag1)
    {
        return subSet((Comparable)obj, flag, (Comparable)obj1, flag1);
    }

    public volatile ImmutableSortedSet subSet(Object obj, Object obj1)
    {
        return subSet((Comparable)obj, (Comparable)obj1);
    }

    public volatile ImmutableSortedSet headSet(Object obj, boolean flag)
    {
        return headSet((Comparable)obj, flag);
    }

    public volatile ImmutableSortedSet headSet(Object obj)
    {
        return headSet((Comparable)obj);
    }

    public volatile SortedSet tailSet(Object obj)
    {
        return tailSet((Comparable)obj);
    }

    public volatile SortedSet headSet(Object obj)
    {
        return headSet((Comparable)obj);
    }

    public volatile SortedSet subSet(Object obj, Object obj1)
    {
        return subSet((Comparable)obj, (Comparable)obj1);
    }

    public volatile NavigableSet tailSet(Object obj, boolean flag)
    {
        return tailSet((Comparable)obj, flag);
    }

    public volatile NavigableSet headSet(Object obj, boolean flag)
    {
        return headSet((Comparable)obj, flag);
    }

    public volatile NavigableSet subSet(Object obj, boolean flag, Object obj1, boolean flag1)
    {
        return subSet((Comparable)obj, flag, (Comparable)obj1, flag1);
    }

    final DiscreteDomain domain;
}
