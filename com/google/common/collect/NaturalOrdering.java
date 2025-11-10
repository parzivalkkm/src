// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NaturalOrdering.java

package com.google.common.collect;

import com.google.common.base.Preconditions;
import java.io.Serializable;

// Referenced classes of package com.google.common.collect:
//            Ordering, ReverseNaturalOrdering

final class NaturalOrdering extends Ordering
    implements Serializable
{

    public int compare(Comparable left, Comparable right)
    {
        Preconditions.checkNotNull(left);
        Preconditions.checkNotNull(right);
        return left.compareTo(right);
    }

    public Ordering nullsFirst()
    {
        Ordering result = nullsFirst;
        if(result == null)
            result = nullsFirst = super.nullsFirst();
        return result;
    }

    public Ordering nullsLast()
    {
        Ordering result = nullsLast;
        if(result == null)
            result = nullsLast = super.nullsLast();
        return result;
    }

    public Ordering reverse()
    {
        return ReverseNaturalOrdering.INSTANCE;
    }

    private Object readResolve()
    {
        return INSTANCE;
    }

    public String toString()
    {
        return "Ordering.natural()";
    }

    private NaturalOrdering()
    {
    }

    public volatile int compare(Object obj, Object obj1)
    {
        return compare((Comparable)obj, (Comparable)obj1);
    }

    static final NaturalOrdering INSTANCE = new NaturalOrdering();
    private transient Ordering nullsFirst;
    private transient Ordering nullsLast;
    private static final long serialVersionUID = 0L;

}
