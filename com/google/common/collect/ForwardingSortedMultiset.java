// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ForwardingSortedMultiset.java

package com.google.common.collect;

import java.util.*;

// Referenced classes of package com.google.common.collect:
//            ForwardingMultiset, SortedMultiset, Multiset, Multisets, 
//            BoundType, DescendingMultiset, SortedMultisets

public abstract class ForwardingSortedMultiset extends ForwardingMultiset
    implements SortedMultiset
{
    protected abstract class StandardDescendingMultiset extends DescendingMultiset
    {

        SortedMultiset forwardMultiset()
        {
            return ForwardingSortedMultiset.this;
        }

        final ForwardingSortedMultiset this$0;

        public StandardDescendingMultiset()
        {
            this.this$0 = ForwardingSortedMultiset.this;
            super();
        }
    }

    protected class StandardElementSet extends SortedMultisets.NavigableElementSet
    {

        final ForwardingSortedMultiset this$0;

        public StandardElementSet()
        {
            this.this$0 = ForwardingSortedMultiset.this;
            super(ForwardingSortedMultiset.this);
        }
    }


    protected ForwardingSortedMultiset()
    {
    }

    protected abstract SortedMultiset _mthdelegate();

    public NavigableSet elementSet()
    {
        return _mthdelegate().elementSet();
    }

    public Comparator comparator()
    {
        return _mthdelegate().comparator();
    }

    public SortedMultiset descendingMultiset()
    {
        return _mthdelegate().descendingMultiset();
    }

    public Multiset.Entry firstEntry()
    {
        return _mthdelegate().firstEntry();
    }

    protected Multiset.Entry standardFirstEntry()
    {
        Iterator entryIterator = entrySet().iterator();
        if(!entryIterator.hasNext())
        {
            return null;
        } else
        {
            Multiset.Entry entry = (Multiset.Entry)entryIterator.next();
            return Multisets.immutableEntry(entry.getElement(), entry.getCount());
        }
    }

    public Multiset.Entry lastEntry()
    {
        return _mthdelegate().lastEntry();
    }

    protected Multiset.Entry standardLastEntry()
    {
        Iterator entryIterator = descendingMultiset().entrySet().iterator();
        if(!entryIterator.hasNext())
        {
            return null;
        } else
        {
            Multiset.Entry entry = (Multiset.Entry)entryIterator.next();
            return Multisets.immutableEntry(entry.getElement(), entry.getCount());
        }
    }

    public Multiset.Entry pollFirstEntry()
    {
        return _mthdelegate().pollFirstEntry();
    }

    protected Multiset.Entry standardPollFirstEntry()
    {
        Iterator entryIterator = entrySet().iterator();
        if(!entryIterator.hasNext())
        {
            return null;
        } else
        {
            Multiset.Entry entry = (Multiset.Entry)entryIterator.next();
            entry = Multisets.immutableEntry(entry.getElement(), entry.getCount());
            entryIterator.remove();
            return entry;
        }
    }

    public Multiset.Entry pollLastEntry()
    {
        return _mthdelegate().pollLastEntry();
    }

    protected Multiset.Entry standardPollLastEntry()
    {
        Iterator entryIterator = descendingMultiset().entrySet().iterator();
        if(!entryIterator.hasNext())
        {
            return null;
        } else
        {
            Multiset.Entry entry = (Multiset.Entry)entryIterator.next();
            entry = Multisets.immutableEntry(entry.getElement(), entry.getCount());
            entryIterator.remove();
            return entry;
        }
    }

    public SortedMultiset headMultiset(Object upperBound, BoundType boundType)
    {
        return _mthdelegate().headMultiset(upperBound, boundType);
    }

    public SortedMultiset subMultiset(Object lowerBound, BoundType lowerBoundType, Object upperBound, BoundType upperBoundType)
    {
        return _mthdelegate().subMultiset(lowerBound, lowerBoundType, upperBound, upperBoundType);
    }

    protected SortedMultiset standardSubMultiset(Object lowerBound, BoundType lowerBoundType, Object upperBound, BoundType upperBoundType)
    {
        return tailMultiset(lowerBound, lowerBoundType).headMultiset(upperBound, upperBoundType);
    }

    public SortedMultiset tailMultiset(Object lowerBound, BoundType boundType)
    {
        return _mthdelegate().tailMultiset(lowerBound, boundType);
    }

    public volatile Set elementSet()
    {
        return elementSet();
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
}
