// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DescendingImmutableSortedMultiset.java

package com.google.common.collect;

import java.util.*;

// Referenced classes of package com.google.common.collect:
//            ImmutableSortedMultiset, ImmutableSortedSet, ImmutableSet, ImmutableList, 
//            Multiset, BoundType, SortedMultiset

final class DescendingImmutableSortedMultiset extends ImmutableSortedMultiset
{

    DescendingImmutableSortedMultiset(ImmutableSortedMultiset forward)
    {
        this.forward = forward;
    }

    public int count(Object element)
    {
        return forward.count(element);
    }

    public Multiset.Entry firstEntry()
    {
        return forward.lastEntry();
    }

    public Multiset.Entry lastEntry()
    {
        return forward.firstEntry();
    }

    public int size()
    {
        return forward.size();
    }

    public ImmutableSortedSet elementSet()
    {
        return forward.elementSet().descendingSet();
    }

    Multiset.Entry getEntry(int index)
    {
        return (Multiset.Entry)forward.entrySet().asList().reverse().get(index);
    }

    public ImmutableSortedMultiset descendingMultiset()
    {
        return forward;
    }

    public ImmutableSortedMultiset headMultiset(Object upperBound, BoundType boundType)
    {
        return forward.tailMultiset(upperBound, boundType).descendingMultiset();
    }

    public ImmutableSortedMultiset tailMultiset(Object lowerBound, BoundType boundType)
    {
        return forward.headMultiset(lowerBound, boundType).descendingMultiset();
    }

    boolean isPartialView()
    {
        return forward.isPartialView();
    }

    public volatile SortedMultiset tailMultiset(Object obj, BoundType boundtype)
    {
        return tailMultiset(obj, boundtype);
    }

    public volatile SortedMultiset headMultiset(Object obj, BoundType boundtype)
    {
        return headMultiset(obj, boundtype);
    }

    public volatile SortedMultiset descendingMultiset()
    {
        return descendingMultiset();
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

    private final transient ImmutableSortedMultiset forward;
}
