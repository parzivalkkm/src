// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NullsLastOrdering.java

package com.google.common.collect;

import java.io.Serializable;

// Referenced classes of package com.google.common.collect:
//            Ordering

final class NullsLastOrdering extends Ordering
    implements Serializable
{

    NullsLastOrdering(Ordering ordering)
    {
        this.ordering = ordering;
    }

    public int compare(Object left, Object right)
    {
        if(left == right)
            return 0;
        if(left == null)
            return 1;
        if(right == null)
            return -1;
        else
            return ordering.compare(left, right);
    }

    public Ordering reverse()
    {
        return ordering.reverse().nullsFirst();
    }

    public Ordering nullsFirst()
    {
        return ordering.nullsFirst();
    }

    public Ordering nullsLast()
    {
        return this;
    }

    public boolean equals(Object object)
    {
        if(object == this)
            return true;
        if(object instanceof NullsLastOrdering)
        {
            NullsLastOrdering that = (NullsLastOrdering)object;
            return ordering.equals(that.ordering);
        } else
        {
            return false;
        }
    }

    public int hashCode()
    {
        return ordering.hashCode() ^ 0xc9177248;
    }

    public String toString()
    {
        return (new StringBuilder()).append(ordering).append(".nullsLast()").toString();
    }

    final Ordering ordering;
    private static final long serialVersionUID = 0L;
}
