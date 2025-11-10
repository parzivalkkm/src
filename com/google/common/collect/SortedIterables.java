// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SortedIterables.java

package com.google.common.collect;

import com.google.common.base.Preconditions;
import java.util.Comparator;
import java.util.SortedSet;

// Referenced classes of package com.google.common.collect:
//            SortedIterable, Ordering

final class SortedIterables
{

    private SortedIterables()
    {
    }

    public static boolean hasSameComparator(Comparator comparator, Iterable elements)
    {
        Preconditions.checkNotNull(comparator);
        Preconditions.checkNotNull(elements);
        Comparator comparator2;
        if(elements instanceof SortedSet)
            comparator2 = comparator((SortedSet)elements);
        else
        if(elements instanceof SortedIterable)
            comparator2 = ((SortedIterable)elements).comparator();
        else
            return false;
        return comparator.equals(comparator2);
    }

    public static Comparator comparator(SortedSet sortedSet)
    {
        Comparator result = sortedSet.comparator();
        if(result == null)
            result = Ordering.natural();
        return result;
    }
}
