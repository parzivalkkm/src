// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ComparatorOrdering.java

package com.google.common.collect;

import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.util.Comparator;

// Referenced classes of package com.google.common.collect:
//            Ordering

final class ComparatorOrdering extends Ordering
    implements Serializable
{

    ComparatorOrdering(Comparator comparator)
    {
        this.comparator = (Comparator)Preconditions.checkNotNull(comparator);
    }

    public int compare(Object a, Object b)
    {
        return comparator.compare(a, b);
    }

    public boolean equals(Object object)
    {
        if(object == this)
            return true;
        if(object instanceof ComparatorOrdering)
        {
            ComparatorOrdering that = (ComparatorOrdering)object;
            return comparator.equals(that.comparator);
        } else
        {
            return false;
        }
    }

    public int hashCode()
    {
        return comparator.hashCode();
    }

    public String toString()
    {
        return comparator.toString();
    }

    final Comparator comparator;
    private static final long serialVersionUID = 0L;
}
