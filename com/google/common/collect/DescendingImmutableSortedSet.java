// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DescendingImmutableSortedSet.java

package com.google.common.collect;

import java.util.Iterator;
import java.util.NavigableSet;

// Referenced classes of package com.google.common.collect:
//            ImmutableSortedSet, Ordering, UnmodifiableIterator

final class DescendingImmutableSortedSet extends ImmutableSortedSet
{

    DescendingImmutableSortedSet(ImmutableSortedSet forward)
    {
        super(Ordering.from(forward.comparator()).reverse());
        this.forward = forward;
    }

    public boolean contains(Object object)
    {
        return forward.contains(object);
    }

    public int size()
    {
        return forward.size();
    }

    public UnmodifiableIterator iterator()
    {
        return forward.descendingIterator();
    }

    ImmutableSortedSet headSetImpl(Object toElement, boolean inclusive)
    {
        return forward.tailSet(toElement, inclusive).descendingSet();
    }

    ImmutableSortedSet subSetImpl(Object fromElement, boolean fromInclusive, Object toElement, boolean toInclusive)
    {
        return forward.subSet(toElement, toInclusive, fromElement, fromInclusive).descendingSet();
    }

    ImmutableSortedSet tailSetImpl(Object fromElement, boolean inclusive)
    {
        return forward.headSet(fromElement, inclusive).descendingSet();
    }

    public ImmutableSortedSet descendingSet()
    {
        return forward;
    }

    public UnmodifiableIterator descendingIterator()
    {
        return forward.iterator();
    }

    ImmutableSortedSet createDescendingSet()
    {
        throw new AssertionError("should never be called");
    }

    public Object lower(Object element)
    {
        return forward.higher(element);
    }

    public Object floor(Object element)
    {
        return forward.ceiling(element);
    }

    public Object ceiling(Object element)
    {
        return forward.floor(element);
    }

    public Object higher(Object element)
    {
        return forward.lower(element);
    }

    int indexOf(Object target)
    {
        int index = forward.indexOf(target);
        if(index == -1)
            return index;
        else
            return size() - 1 - index;
    }

    boolean isPartialView()
    {
        return forward.isPartialView();
    }

    public volatile Iterator descendingIterator()
    {
        return descendingIterator();
    }

    public volatile NavigableSet descendingSet()
    {
        return descendingSet();
    }

    public volatile Iterator iterator()
    {
        return iterator();
    }

    private final ImmutableSortedSet forward;
}
