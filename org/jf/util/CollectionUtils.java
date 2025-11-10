// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CollectionUtils.java

package org.jf.util;

import com.google.common.base.Predicate;
import com.google.common.collect.ImmutableSortedSet;
import com.google.common.collect.Ordering;
import com.google.common.primitives.Ints;
import java.util.*;

public class CollectionUtils
{

    public CollectionUtils()
    {
    }

    public static int listHashCode(Iterable iterable)
    {
        int hashCode = 1;
        for(Iterator iterator = iterable.iterator(); iterator.hasNext();)
        {
            Object item = iterator.next();
            hashCode = hashCode * 31 + item.hashCode();
        }

        return hashCode;
    }

    public static int lastIndexOf(Iterable iterable, Predicate predicate)
    {
        int index = 0;
        int lastMatchingIndex = -1;
        for(Iterator iterator = iterable.iterator(); iterator.hasNext();)
        {
            Object item = iterator.next();
            if(predicate.apply(item))
                lastMatchingIndex = index;
            index++;
        }

        return lastMatchingIndex;
    }

    public static int compareAsList(Collection list1, Collection list2)
    {
        int res = Ints.compare(list1.size(), list2.size());
        if(res != 0)
            return res;
        Iterator elements2 = list2.iterator();
        for(Iterator iterator = list1.iterator(); iterator.hasNext();)
        {
            Comparable element1 = (Comparable)iterator.next();
            res = element1.compareTo(elements2.next());
            if(res != 0)
                return res;
        }

        return 0;
    }

    public static int compareAsIterable(Comparator comparator, Iterable it1, Iterable it2)
    {
        Iterator elements2 = it2.iterator();
        for(Iterator iterator = it1.iterator(); iterator.hasNext();)
        {
            Object element1 = iterator.next();
            Object element2;
            try
            {
                element2 = elements2.next();
            }
            catch(NoSuchElementException ex)
            {
                return 1;
            }
            int res = comparator.compare(element1, element2);
            if(res != 0)
                return res;
        }

        return !elements2.hasNext() ? 0 : -1;
    }

    public static int compareAsIterable(Iterable it1, Iterable it2)
    {
        Iterator elements2 = it2.iterator();
        for(Iterator iterator = it1.iterator(); iterator.hasNext();)
        {
            Comparable element1 = (Comparable)iterator.next();
            Comparable element2;
            try
            {
                element2 = (Comparable)elements2.next();
            }
            catch(NoSuchElementException ex)
            {
                return 1;
            }
            int res = element1.compareTo(element2);
            if(res != 0)
                return res;
        }

        return !elements2.hasNext() ? 0 : -1;
    }

    public static int compareAsList(Comparator elementComparator, Collection list1, Collection list2)
    {
        int res = Ints.compare(list1.size(), list2.size());
        if(res != 0)
            return res;
        Iterator elements2 = list2.iterator();
        for(Iterator iterator = list1.iterator(); iterator.hasNext();)
        {
            Object element1 = iterator.next();
            res = elementComparator.compare(element1, elements2.next());
            if(res != 0)
                return res;
        }

        return 0;
    }

    public static Comparator listComparator(final Comparator elementComparator)
    {
        return new Comparator() {

            public int compare(Collection list1, Collection list2)
            {
                return CollectionUtils.compareAsList(elementComparator, list1, list2);
            }

            public volatile int compare(Object obj, Object obj1)
            {
                return compare((Collection)obj, (Collection)obj1);
            }

            final Comparator val$elementComparator;

            
            {
                elementComparator = comparator;
                super();
            }
        }
;
    }

    public static boolean isNaturalSortedSet(Iterable it)
    {
        if(it instanceof SortedSet)
        {
            SortedSet sortedSet = (SortedSet)it;
            Comparator comparator = sortedSet.comparator();
            return comparator == null || comparator.equals(Ordering.natural());
        } else
        {
            return false;
        }
    }

    public static boolean isSortedSet(Comparator elementComparator, Iterable it)
    {
        if(it instanceof SortedSet)
        {
            SortedSet sortedSet = (SortedSet)it;
            Comparator comparator = sortedSet.comparator();
            if(comparator == null)
                return elementComparator.equals(Ordering.natural());
            else
                return elementComparator.equals(comparator);
        } else
        {
            return false;
        }
    }

    private static SortedSet toNaturalSortedSet(Collection collection)
    {
        if(isNaturalSortedSet(collection))
            return (SortedSet)collection;
        else
            return ImmutableSortedSet.copyOf(collection);
    }

    private static SortedSet toSortedSet(Comparator elementComparator, Collection collection)
    {
        if(collection instanceof SortedSet)
        {
            SortedSet sortedSet = (SortedSet)collection;
            Comparator comparator = sortedSet.comparator();
            if(comparator != null && comparator.equals(elementComparator))
                return sortedSet;
        }
        return ImmutableSortedSet.copyOf(elementComparator, collection);
    }

    public static Comparator setComparator(final Comparator elementComparator)
    {
        return new Comparator() {

            public int compare(Collection list1, Collection list2)
            {
                return CollectionUtils.compareAsSet(elementComparator, list1, list2);
            }

            public volatile int compare(Object obj, Object obj1)
            {
                return compare((Collection)obj, (Collection)obj1);
            }

            final Comparator val$elementComparator;

            
            {
                elementComparator = comparator;
                super();
            }
        }
;
    }

    public static int compareAsSet(Collection set1, Collection set2)
    {
        int res = Ints.compare(set1.size(), set2.size());
        if(res != 0)
            return res;
        SortedSet sortedSet1 = toNaturalSortedSet(set1);
        SortedSet sortedSet2 = toNaturalSortedSet(set2);
        Iterator elements2 = set2.iterator();
        for(Iterator iterator = set1.iterator(); iterator.hasNext();)
        {
            Comparable element1 = (Comparable)iterator.next();
            res = element1.compareTo((Comparable)elements2.next());
            if(res != 0)
                return res;
        }

        return 0;
    }

    public static int compareAsSet(Comparator elementComparator, Collection list1, Collection list2)
    {
        int res = Ints.compare(list1.size(), list2.size());
        if(res != 0)
            return res;
        SortedSet set1 = toSortedSet(elementComparator, list1);
        SortedSet set2 = toSortedSet(elementComparator, list2);
        Iterator elements2 = set2.iterator();
        for(Iterator iterator = set1.iterator(); iterator.hasNext();)
        {
            Object element1 = iterator.next();
            res = elementComparator.compare(element1, elements2.next());
            if(res != 0)
                return res;
        }

        return 0;
    }
}
