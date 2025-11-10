// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DescendingMultiset.java

package com.google.common.collect;

import java.util.*;

// Referenced classes of package com.google.common.collect:
//            ForwardingMultiset, SortedMultiset, Ordering, SortedMultisets, 
//            Multisets, Multiset, BoundType

abstract class DescendingMultiset extends ForwardingMultiset
    implements SortedMultiset
{

    DescendingMultiset()
    {
    }

    abstract SortedMultiset forwardMultiset();

    public Comparator comparator()
    {
        Comparator result = comparator;
        if(result == null)
            return comparator = Ordering.from(forwardMultiset().comparator()).reverse();
        else
            return result;
    }

    public NavigableSet elementSet()
    {
        NavigableSet result = elementSet;
        if(result == null)
            return elementSet = new SortedMultisets.NavigableElementSet(this);
        else
            return result;
    }

    public Multiset.Entry pollFirstEntry()
    {
        return forwardMultiset().pollLastEntry();
    }

    public Multiset.Entry pollLastEntry()
    {
        return forwardMultiset().pollFirstEntry();
    }

    public SortedMultiset headMultiset(Object toElement, BoundType boundType)
    {
        return forwardMultiset().tailMultiset(toElement, boundType).descendingMultiset();
    }

    public SortedMultiset subMultiset(Object fromElement, BoundType fromBoundType, Object toElement, BoundType toBoundType)
    {
        return forwardMultiset().subMultiset(toElement, toBoundType, fromElement, fromBoundType).descendingMultiset();
    }

    public SortedMultiset tailMultiset(Object fromElement, BoundType boundType)
    {
        return forwardMultiset().headMultiset(fromElement, boundType).descendingMultiset();
    }

    protected Multiset _mthdelegate()
    {
        return forwardMultiset();
    }

    public SortedMultiset descendingMultiset()
    {
        return forwardMultiset();
    }

    public Multiset.Entry firstEntry()
    {
        return forwardMultiset().lastEntry();
    }

    public Multiset.Entry lastEntry()
    {
        return forwardMultiset().firstEntry();
    }

    abstract Iterator entryIterator();

    public Set entrySet()
    {
        Set result = entrySet;
        return result != null ? result : (entrySet = createEntrySet());
    }

    Set createEntrySet()
    {
        class _cls1EntrySetImpl extends Multisets.EntrySet
        {

            Multiset multiset()
            {
                return DescendingMultiset.this;
            }

            public Iterator iterator()
            {
                return entryIterator();
            }

            public int size()
            {
                return forwardMultiset().entrySet().size();
            }

            final DescendingMultiset this$0;

            _cls1EntrySetImpl()
            {
                this.this$0 = DescendingMultiset.this;
                super();
            }
        }

        return new _cls1EntrySetImpl();
    }

    public Iterator iterator()
    {
        return Multisets.iteratorImpl(this);
    }

    public Object[] toArray()
    {
        return standardToArray();
    }

    public Object[] toArray(Object array[])
    {
        return standardToArray(array);
    }

    public String toString()
    {
        return entrySet().toString();
    }

    public volatile Set elementSet()
    {
        return elementSet();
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

    private transient Comparator comparator;
    private transient NavigableSet elementSet;
    private transient Set entrySet;
}
