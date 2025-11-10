// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractSortedMultiset.java

package com.google.common.collect;

import com.google.common.base.Preconditions;
import java.util.*;

// Referenced classes of package com.google.common.collect:
//            AbstractMultiset, SortedMultiset, Ordering, SortedMultisets, 
//            Multiset, Multisets, BoundType, DescendingMultiset

abstract class AbstractSortedMultiset extends AbstractMultiset
    implements SortedMultiset
{

    AbstractSortedMultiset()
    {
        this(((Comparator) (Ordering.natural())));
    }

    AbstractSortedMultiset(Comparator comparator)
    {
        this.comparator = (Comparator)Preconditions.checkNotNull(comparator);
    }

    public NavigableSet elementSet()
    {
        return (NavigableSet)super.elementSet();
    }

    NavigableSet createElementSet()
    {
        return new SortedMultisets.NavigableElementSet(this);
    }

    public Comparator comparator()
    {
        return comparator;
    }

    public Multiset.Entry firstEntry()
    {
        Iterator entryIterator = entryIterator();
        return entryIterator.hasNext() ? (Multiset.Entry)entryIterator.next() : null;
    }

    public Multiset.Entry lastEntry()
    {
        Iterator entryIterator = descendingEntryIterator();
        return entryIterator.hasNext() ? (Multiset.Entry)entryIterator.next() : null;
    }

    public Multiset.Entry pollFirstEntry()
    {
        Iterator entryIterator = entryIterator();
        if(entryIterator.hasNext())
        {
            Multiset.Entry result = (Multiset.Entry)entryIterator.next();
            result = Multisets.immutableEntry(result.getElement(), result.getCount());
            entryIterator.remove();
            return result;
        } else
        {
            return null;
        }
    }

    public Multiset.Entry pollLastEntry()
    {
        Iterator entryIterator = descendingEntryIterator();
        if(entryIterator.hasNext())
        {
            Multiset.Entry result = (Multiset.Entry)entryIterator.next();
            result = Multisets.immutableEntry(result.getElement(), result.getCount());
            entryIterator.remove();
            return result;
        } else
        {
            return null;
        }
    }

    public SortedMultiset subMultiset(Object fromElement, BoundType fromBoundType, Object toElement, BoundType toBoundType)
    {
        Preconditions.checkNotNull(fromBoundType);
        Preconditions.checkNotNull(toBoundType);
        return tailMultiset(fromElement, fromBoundType).headMultiset(toElement, toBoundType);
    }

    abstract Iterator descendingEntryIterator();

    Iterator descendingIterator()
    {
        return Multisets.iteratorImpl(descendingMultiset());
    }

    public SortedMultiset descendingMultiset()
    {
        SortedMultiset result = descendingMultiset;
        return result != null ? result : (descendingMultiset = createDescendingMultiset());
    }

    SortedMultiset createDescendingMultiset()
    {
        class _cls1DescendingMultisetImpl extends DescendingMultiset
        {

            SortedMultiset forwardMultiset()
            {
                return AbstractSortedMultiset.this;
            }

            Iterator entryIterator()
            {
                return descendingEntryIterator();
            }

            public Iterator iterator()
            {
                return descendingIterator();
            }

            final AbstractSortedMultiset this$0;

            _cls1DescendingMultisetImpl()
            {
                this.this$0 = AbstractSortedMultiset.this;
                super();
            }
        }

        return new _cls1DescendingMultisetImpl();
    }

    volatile Set createElementSet()
    {
        return createElementSet();
    }

    public volatile Set elementSet()
    {
        return elementSet();
    }

    public volatile SortedSet elementSet()
    {
        return elementSet();
    }

    final Comparator comparator;
    private transient SortedMultiset descendingMultiset;
}
