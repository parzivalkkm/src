// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Comparators.java

package com.google.common.collect;

import com.google.common.base.Preconditions;
import java.util.Comparator;
import java.util.Iterator;

// Referenced classes of package com.google.common.collect:
//            LexicographicalOrdering

public final class Comparators
{

    private Comparators()
    {
    }

    public static Comparator lexicographical(Comparator comparator)
    {
        return new LexicographicalOrdering((Comparator)Preconditions.checkNotNull(comparator));
    }

    public static boolean isInOrder(Iterable iterable, Comparator comparator)
    {
        Preconditions.checkNotNull(comparator);
        Iterator it = iterable.iterator();
        if(it.hasNext())
        {
            Object next;
            for(Object prev = it.next(); it.hasNext(); prev = next)
            {
                next = it.next();
                if(comparator.compare(prev, next) > 0)
                    return false;
            }

        }
        return true;
    }

    public static boolean isInStrictOrder(Iterable iterable, Comparator comparator)
    {
        Preconditions.checkNotNull(comparator);
        Iterator it = iterable.iterator();
        if(it.hasNext())
        {
            Object next;
            for(Object prev = it.next(); it.hasNext(); prev = next)
            {
                next = it.next();
                if(comparator.compare(prev, next) >= 0)
                    return false;
            }

        }
        return true;
    }
}
