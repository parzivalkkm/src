// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ForwardingNavigableSet.java

package com.google.common.collect;

import java.util.*;

// Referenced classes of package com.google.common.collect:
//            ForwardingSortedSet, Iterators, Sets

public abstract class ForwardingNavigableSet extends ForwardingSortedSet
    implements NavigableSet
{
    protected class StandardDescendingSet extends Sets.DescendingSet
    {

        final ForwardingNavigableSet this$0;

        public StandardDescendingSet()
        {
            this.this$0 = ForwardingNavigableSet.this;
            super(ForwardingNavigableSet.this);
        }
    }


    protected ForwardingNavigableSet()
    {
    }

    protected abstract NavigableSet _mthdelegate();

    public Object lower(Object e)
    {
        return _mthdelegate().lower(e);
    }

    protected Object standardLower(Object e)
    {
        return Iterators.getNext(headSet(e, false).descendingIterator(), null);
    }

    public Object floor(Object e)
    {
        return _mthdelegate().floor(e);
    }

    protected Object standardFloor(Object e)
    {
        return Iterators.getNext(headSet(e, true).descendingIterator(), null);
    }

    public Object ceiling(Object e)
    {
        return _mthdelegate().ceiling(e);
    }

    protected Object standardCeiling(Object e)
    {
        return Iterators.getNext(tailSet(e, true).iterator(), null);
    }

    public Object higher(Object e)
    {
        return _mthdelegate().higher(e);
    }

    protected Object standardHigher(Object e)
    {
        return Iterators.getNext(tailSet(e, false).iterator(), null);
    }

    public Object pollFirst()
    {
        return _mthdelegate().pollFirst();
    }

    protected Object standardPollFirst()
    {
        return Iterators.pollNext(iterator());
    }

    public Object pollLast()
    {
        return _mthdelegate().pollLast();
    }

    protected Object standardPollLast()
    {
        return Iterators.pollNext(descendingIterator());
    }

    protected Object standardFirst()
    {
        return iterator().next();
    }

    protected Object standardLast()
    {
        return descendingIterator().next();
    }

    public NavigableSet descendingSet()
    {
        return _mthdelegate().descendingSet();
    }

    public Iterator descendingIterator()
    {
        return _mthdelegate().descendingIterator();
    }

    public NavigableSet subSet(Object fromElement, boolean fromInclusive, Object toElement, boolean toInclusive)
    {
        return _mthdelegate().subSet(fromElement, fromInclusive, toElement, toInclusive);
    }

    protected NavigableSet standardSubSet(Object fromElement, boolean fromInclusive, Object toElement, boolean toInclusive)
    {
        return tailSet(fromElement, fromInclusive).headSet(toElement, toInclusive);
    }

    protected SortedSet standardSubSet(Object fromElement, Object toElement)
    {
        return subSet(fromElement, true, toElement, false);
    }

    public NavigableSet headSet(Object toElement, boolean inclusive)
    {
        return _mthdelegate().headSet(toElement, inclusive);
    }

    protected SortedSet standardHeadSet(Object toElement)
    {
        return headSet(toElement, false);
    }

    public NavigableSet tailSet(Object fromElement, boolean inclusive)
    {
        return _mthdelegate().tailSet(fromElement, inclusive);
    }

    protected SortedSet standardTailSet(Object fromElement)
    {
        return tailSet(fromElement, true);
    }

    protected volatile SortedSet _mthdelegate()
    {
        return _mthdelegate();
    }

    protected volatile Set _mthdelegate()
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
}
