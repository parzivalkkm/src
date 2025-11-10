// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SortedMultisets.java

package com.google.common.collect;

import java.util.*;

// Referenced classes of package com.google.common.collect:
//            Multiset, BoundType, SortedMultiset, Multisets

final class SortedMultisets
{
    static class NavigableElementSet extends ElementSet
        implements NavigableSet
    {

        public Object lower(Object e)
        {
            return SortedMultisets.getElementOrNull(multiset().headMultiset(e, BoundType.OPEN).lastEntry());
        }

        public Object floor(Object e)
        {
            return SortedMultisets.getElementOrNull(multiset().headMultiset(e, BoundType.CLOSED).lastEntry());
        }

        public Object ceiling(Object e)
        {
            return SortedMultisets.getElementOrNull(multiset().tailMultiset(e, BoundType.CLOSED).firstEntry());
        }

        public Object higher(Object e)
        {
            return SortedMultisets.getElementOrNull(multiset().tailMultiset(e, BoundType.OPEN).firstEntry());
        }

        public NavigableSet descendingSet()
        {
            return new NavigableElementSet(multiset().descendingMultiset());
        }

        public Iterator descendingIterator()
        {
            return descendingSet().iterator();
        }

        public Object pollFirst()
        {
            return SortedMultisets.getElementOrNull(multiset().pollFirstEntry());
        }

        public Object pollLast()
        {
            return SortedMultisets.getElementOrNull(multiset().pollLastEntry());
        }

        public NavigableSet subSet(Object fromElement, boolean fromInclusive, Object toElement, boolean toInclusive)
        {
            return new NavigableElementSet(multiset().subMultiset(fromElement, BoundType.forBoolean(fromInclusive), toElement, BoundType.forBoolean(toInclusive)));
        }

        public NavigableSet headSet(Object toElement, boolean inclusive)
        {
            return new NavigableElementSet(multiset().headMultiset(toElement, BoundType.forBoolean(inclusive)));
        }

        public NavigableSet tailSet(Object fromElement, boolean inclusive)
        {
            return new NavigableElementSet(multiset().tailMultiset(fromElement, BoundType.forBoolean(inclusive)));
        }

        NavigableElementSet(SortedMultiset multiset)
        {
            super(multiset);
        }
    }

    static class ElementSet extends Multisets.ElementSet
        implements SortedSet
    {

        final SortedMultiset multiset()
        {
            return multiset;
        }

        public Iterator iterator()
        {
            return Multisets.elementIterator(multiset().entrySet().iterator());
        }

        public Comparator comparator()
        {
            return multiset().comparator();
        }

        public SortedSet subSet(Object fromElement, Object toElement)
        {
            return multiset().subMultiset(fromElement, BoundType.CLOSED, toElement, BoundType.OPEN).elementSet();
        }

        public SortedSet headSet(Object toElement)
        {
            return multiset().headMultiset(toElement, BoundType.OPEN).elementSet();
        }

        public SortedSet tailSet(Object fromElement)
        {
            return multiset().tailMultiset(fromElement, BoundType.CLOSED).elementSet();
        }

        public Object first()
        {
            return SortedMultisets.getElementOrThrow(multiset().firstEntry());
        }

        public Object last()
        {
            return SortedMultisets.getElementOrThrow(multiset().lastEntry());
        }

        volatile Multiset multiset()
        {
            return multiset();
        }

        private final SortedMultiset multiset;

        ElementSet(SortedMultiset multiset)
        {
            this.multiset = multiset;
        }
    }


    private SortedMultisets()
    {
    }

    private static Object getElementOrThrow(Multiset.Entry entry)
    {
        if(entry == null)
            throw new NoSuchElementException();
        else
            return entry.getElement();
    }

    private static Object getElementOrNull(Multiset.Entry entry)
    {
        return entry != null ? entry.getElement() : null;
    }


}
