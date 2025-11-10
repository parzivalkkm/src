// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EmptyContiguousSet.java

package com.google.common.collect;

import java.io.Serializable;
import java.util.*;

// Referenced classes of package com.google.common.collect:
//            ContiguousSet, Iterators, ImmutableList, Ordering, 
//            ImmutableSortedSet, DiscreteDomain, Range, BoundType, 
//            UnmodifiableIterator

final class EmptyContiguousSet extends ContiguousSet
{
    private static final class SerializedForm
        implements Serializable
    {

        private Object readResolve()
        {
            return new EmptyContiguousSet(domain);
        }

        private final DiscreteDomain domain;
        private static final long serialVersionUID = 0L;

        private SerializedForm(DiscreteDomain domain)
        {
            this.domain = domain;
        }

    }


    EmptyContiguousSet(DiscreteDomain domain)
    {
        super(domain);
    }

    public Comparable first()
    {
        throw new NoSuchElementException();
    }

    public Comparable last()
    {
        throw new NoSuchElementException();
    }

    public int size()
    {
        return 0;
    }

    public ContiguousSet intersection(ContiguousSet other)
    {
        return this;
    }

    public Range range()
    {
        throw new NoSuchElementException();
    }

    public Range range(BoundType lowerBoundType, BoundType upperBoundType)
    {
        throw new NoSuchElementException();
    }

    ContiguousSet headSetImpl(Comparable toElement, boolean inclusive)
    {
        return this;
    }

    ContiguousSet subSetImpl(Comparable fromElement, boolean fromInclusive, Comparable toElement, boolean flag)
    {
        return this;
    }

    ContiguousSet tailSetImpl(Comparable fromElement, boolean fromInclusive)
    {
        return this;
    }

    public boolean contains(Object object)
    {
        return false;
    }

    int indexOf(Object target)
    {
        return -1;
    }

    public UnmodifiableIterator iterator()
    {
        return Iterators.emptyIterator();
    }

    public UnmodifiableIterator descendingIterator()
    {
        return Iterators.emptyIterator();
    }

    boolean isPartialView()
    {
        return false;
    }

    public boolean isEmpty()
    {
        return true;
    }

    public ImmutableList asList()
    {
        return ImmutableList.of();
    }

    public String toString()
    {
        return "[]";
    }

    public boolean equals(Object object)
    {
        if(object instanceof Set)
        {
            Set that = (Set)object;
            return that.isEmpty();
        } else
        {
            return false;
        }
    }

    boolean isHashCodeFast()
    {
        return true;
    }

    public int hashCode()
    {
        return 0;
    }

    Object writeReplace()
    {
        return new SerializedForm(domain);
    }

    ImmutableSortedSet createDescendingSet()
    {
        return ImmutableSortedSet.emptySet(Ordering.natural().reverse());
    }

    public volatile Object last()
    {
        return last();
    }

    public volatile Object first()
    {
        return first();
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

    public volatile Iterator descendingIterator()
    {
        return descendingIterator();
    }

    public volatile Iterator iterator()
    {
        return iterator();
    }
}
