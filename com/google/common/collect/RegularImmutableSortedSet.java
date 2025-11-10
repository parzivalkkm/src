// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RegularImmutableSortedSet.java

package com.google.common.collect;

import com.google.common.base.Preconditions;
import java.util.*;

// Referenced classes of package com.google.common.collect:
//            ImmutableSortedSet, Multiset, ImmutableList, SortedIterables, 
//            Ordering, UnmodifiableIterator

final class RegularImmutableSortedSet extends ImmutableSortedSet
{

    RegularImmutableSortedSet(ImmutableList elements, Comparator comparator)
    {
        super(comparator);
        this.elements = elements;
    }

    Object[] internalArray()
    {
        return elements.internalArray();
    }

    int internalArrayStart()
    {
        return elements.internalArrayStart();
    }

    int internalArrayEnd()
    {
        return elements.internalArrayEnd();
    }

    public UnmodifiableIterator iterator()
    {
        return elements.iterator();
    }

    public UnmodifiableIterator descendingIterator()
    {
        return elements.reverse().iterator();
    }

    public int size()
    {
        return elements.size();
    }

    public boolean contains(Object o)
    {
        try
        {
            return o != null && unsafeBinarySearch(o) >= 0;
        }
        catch(ClassCastException e)
        {
            return false;
        }
    }

    public boolean containsAll(Collection targets)
    {
        Iterator thisIterator;
        Iterator thatIterator;
        Object target;
        Object current;
        if(targets instanceof Multiset)
            targets = ((Multiset)targets).elementSet();
        if(!SortedIterables.hasSameComparator(comparator(), targets) || targets.size() <= 1)
            return super.containsAll(targets);
        thisIterator = iterator();
        thatIterator = targets.iterator();
        if(!thisIterator.hasNext())
            return false;
        target = thatIterator.next();
        current = thisIterator.next();
_L1:
        int cmp;
        try
        {
            cmp = unsafeCompare(current, target);
            if(cmp >= 0)
                break MISSING_BLOCK_LABEL_120;
            if(!thisIterator.hasNext())
                return false;
        }
        catch(RuntimeException e)
        {
            return false;
        }
        current = thisIterator.next();
          goto _L1
        if(cmp != 0)
            continue; /* Loop/switch isn't completed */
        if(!thatIterator.hasNext())
            return true;
        target = thatIterator.next();
          goto _L1
        if(cmp <= 0) goto _L1; else goto _L2
_L2:
        return false;
    }

    private int unsafeBinarySearch(Object key)
        throws ClassCastException
    {
        return Collections.binarySearch(elements, key, unsafeComparator());
    }

    boolean isPartialView()
    {
        return elements.isPartialView();
    }

    int copyIntoArray(Object dst[], int offset)
    {
        return elements.copyIntoArray(dst, offset);
    }

    public boolean equals(Object object)
    {
        Set that;
        if(object == this)
            return true;
        if(!(object instanceof Set))
            return false;
        that = (Set)object;
        if(size() != that.size())
            return false;
        if(isEmpty())
            return true;
        if(!SortedIterables.hasSameComparator(comparator, that))
            break MISSING_BLOCK_LABEL_127;
        Iterator otherIterator = that.iterator();
        try
        {
            for(Iterator iterator = iterator(); iterator.hasNext();)
            {
                Object element = iterator.next();
                Object otherElement = otherIterator.next();
                if(otherElement == null || unsafeCompare(element, otherElement) != 0)
                    return false;
            }

        }
        catch(ClassCastException e)
        {
            return false;
        }
        catch(NoSuchElementException e)
        {
            return false;
        }
        return true;
        return containsAll(that);
    }

    public Object first()
    {
        if(isEmpty())
            throw new NoSuchElementException();
        else
            return elements.get(0);
    }

    public Object last()
    {
        if(isEmpty())
            throw new NoSuchElementException();
        else
            return elements.get(size() - 1);
    }

    public Object lower(Object element)
    {
        int index = headIndex(element, false) - 1;
        return index != -1 ? elements.get(index) : null;
    }

    public Object floor(Object element)
    {
        int index = headIndex(element, true) - 1;
        return index != -1 ? elements.get(index) : null;
    }

    public Object ceiling(Object element)
    {
        int index = tailIndex(element, true);
        return index != size() ? elements.get(index) : null;
    }

    public Object higher(Object element)
    {
        int index = tailIndex(element, false);
        return index != size() ? elements.get(index) : null;
    }

    ImmutableSortedSet headSetImpl(Object toElement, boolean inclusive)
    {
        return getSubSet(0, headIndex(toElement, inclusive));
    }

    int headIndex(Object toElement, boolean inclusive)
    {
        int index = Collections.binarySearch(elements, Preconditions.checkNotNull(toElement), comparator());
        if(index >= 0)
            return inclusive ? index + 1 : index;
        else
            return ~index;
    }

    ImmutableSortedSet subSetImpl(Object fromElement, boolean fromInclusive, Object toElement, boolean toInclusive)
    {
        return tailSetImpl(fromElement, fromInclusive).headSetImpl(toElement, toInclusive);
    }

    ImmutableSortedSet tailSetImpl(Object fromElement, boolean inclusive)
    {
        return getSubSet(tailIndex(fromElement, inclusive), size());
    }

    int tailIndex(Object fromElement, boolean inclusive)
    {
        int index = Collections.binarySearch(elements, Preconditions.checkNotNull(fromElement), comparator());
        if(index >= 0)
            return inclusive ? index : index + 1;
        else
            return ~index;
    }

    Comparator unsafeComparator()
    {
        return comparator;
    }

    RegularImmutableSortedSet getSubSet(int newFromIndex, int newToIndex)
    {
        if(newFromIndex == 0 && newToIndex == size())
            return this;
        if(newFromIndex < newToIndex)
            return new RegularImmutableSortedSet(elements.subList(newFromIndex, newToIndex), comparator);
        else
            return emptySet(comparator);
    }

    int indexOf(Object target)
    {
        if(target == null)
            return -1;
        int position;
        try
        {
            position = Collections.binarySearch(elements, target, unsafeComparator());
        }
        catch(ClassCastException e)
        {
            return -1;
        }
        return position < 0 ? -1 : position;
    }

    public ImmutableList asList()
    {
        return elements;
    }

    ImmutableSortedSet createDescendingSet()
    {
        Comparator reversedOrder = Collections.reverseOrder(comparator);
        return isEmpty() ? emptySet(reversedOrder) : new RegularImmutableSortedSet(elements.reverse(), reversedOrder);
    }

    public volatile Iterator descendingIterator()
    {
        return descendingIterator();
    }

    public volatile Iterator iterator()
    {
        return iterator();
    }

    static final RegularImmutableSortedSet NATURAL_EMPTY_SET = new RegularImmutableSortedSet(ImmutableList.of(), Ordering.natural());
    final transient ImmutableList elements;

}
