// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UnmodifiableSortedMultiset.java

package com.google.common.collect;

import java.util.*;

// Referenced classes of package com.google.common.collect:
//            SortedMultiset, Sets, Multisets, Multiset, 
//            BoundType

final class UnmodifiableSortedMultiset extends Multisets.UnmodifiableMultiset
    implements SortedMultiset
{

    UnmodifiableSortedMultiset(SortedMultiset delegate)
    {
        super(delegate);
    }

    protected SortedMultiset _mthdelegate()
    {
        return (SortedMultiset)super._mthdelegate();
    }

    public Comparator comparator()
    {
        return _mthdelegate().comparator();
    }

    NavigableSet createElementSet()
    {
        return Sets.unmodifiableNavigableSet(_mthdelegate().elementSet());
    }

    public NavigableSet elementSet()
    {
        return (NavigableSet)super.elementSet();
    }

    public SortedMultiset descendingMultiset()
    {
        UnmodifiableSortedMultiset result = descendingMultiset;
        if(result == null)
        {
            result = new UnmodifiableSortedMultiset(_mthdelegate().descendingMultiset());
            result.descendingMultiset = this;
            return descendingMultiset = result;
        } else
        {
            return result;
        }
    }

    public Multiset.Entry firstEntry()
    {
        return _mthdelegate().firstEntry();
    }

    public Multiset.Entry lastEntry()
    {
        return _mthdelegate().lastEntry();
    }

    public Multiset.Entry pollFirstEntry()
    {
        throw new UnsupportedOperationException();
    }

    public Multiset.Entry pollLastEntry()
    {
        throw new UnsupportedOperationException();
    }

    public SortedMultiset headMultiset(Object upperBound, BoundType boundType)
    {
        return Multisets.unmodifiableSortedMultiset(_mthdelegate().headMultiset(upperBound, boundType));
    }

    public SortedMultiset subMultiset(Object lowerBound, BoundType lowerBoundType, Object upperBound, BoundType upperBoundType)
    {
        return Multisets.unmodifiableSortedMultiset(_mthdelegate().subMultiset(lowerBound, lowerBoundType, upperBound, upperBoundType));
    }

    public SortedMultiset tailMultiset(Object lowerBound, BoundType boundType)
    {
        return Multisets.unmodifiableSortedMultiset(_mthdelegate().tailMultiset(lowerBound, boundType));
    }

    public volatile Set elementSet()
    {
        return elementSet();
    }

    volatile Set createElementSet()
    {
        return createElementSet();
    }

    protected volatile Multiset _mthdelegate()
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

    public volatile SortedSet elementSet()
    {
        return elementSet();
    }

    private transient UnmodifiableSortedMultiset descendingMultiset;
    private static final long serialVersionUID = 0L;
}
