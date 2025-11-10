// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ReverseNaturalOrdering.java

package com.google.common.collect;

import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.util.Iterator;

// Referenced classes of package com.google.common.collect:
//            Ordering, NaturalOrdering

final class ReverseNaturalOrdering extends Ordering
    implements Serializable
{

    public int compare(Comparable left, Comparable right)
    {
        Preconditions.checkNotNull(left);
        if(left == right)
            return 0;
        else
            return right.compareTo(left);
    }

    public Ordering reverse()
    {
        return Ordering.natural();
    }

    public Comparable min(Comparable a, Comparable b)
    {
        return (Comparable)NaturalOrdering.INSTANCE.max(a, b);
    }

    public transient Comparable min(Comparable a, Comparable b, Comparable c, Comparable rest[])
    {
        return (Comparable)NaturalOrdering.INSTANCE.max(a, b, c, rest);
    }

    public Comparable min(Iterator iterator)
    {
        return (Comparable)NaturalOrdering.INSTANCE.max(iterator);
    }

    public Comparable min(Iterable iterable)
    {
        return (Comparable)NaturalOrdering.INSTANCE.max(iterable);
    }

    public Comparable max(Comparable a, Comparable b)
    {
        return (Comparable)NaturalOrdering.INSTANCE.min(a, b);
    }

    public transient Comparable max(Comparable a, Comparable b, Comparable c, Comparable rest[])
    {
        return (Comparable)NaturalOrdering.INSTANCE.min(a, b, c, rest);
    }

    public Comparable max(Iterator iterator)
    {
        return (Comparable)NaturalOrdering.INSTANCE.min(iterator);
    }

    public Comparable max(Iterable iterable)
    {
        return (Comparable)NaturalOrdering.INSTANCE.min(iterable);
    }

    private Object readResolve()
    {
        return INSTANCE;
    }

    public String toString()
    {
        return "Ordering.natural().reverse()";
    }

    private ReverseNaturalOrdering()
    {
    }

    public volatile Object max(Object obj, Object obj1, Object obj2, Object aobj[])
    {
        return max((Comparable)obj, (Comparable)obj1, (Comparable)obj2, (Comparable[])aobj);
    }

    public volatile Object max(Object obj, Object obj1)
    {
        return max((Comparable)obj, (Comparable)obj1);
    }

    public volatile Object max(Iterable iterable)
    {
        return max(iterable);
    }

    public volatile Object max(Iterator iterator)
    {
        return max(iterator);
    }

    public volatile Object min(Object obj, Object obj1, Object obj2, Object aobj[])
    {
        return min((Comparable)obj, (Comparable)obj1, (Comparable)obj2, (Comparable[])aobj);
    }

    public volatile Object min(Object obj, Object obj1)
    {
        return min((Comparable)obj, (Comparable)obj1);
    }

    public volatile Object min(Iterable iterable)
    {
        return min(iterable);
    }

    public volatile Object min(Iterator iterator)
    {
        return min(iterator);
    }

    public volatile int compare(Object obj, Object obj1)
    {
        return compare((Comparable)obj, (Comparable)obj1);
    }

    static final ReverseNaturalOrdering INSTANCE = new ReverseNaturalOrdering();
    private static final long serialVersionUID = 0L;

}
