// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NullsFirstOrdering.java

package com.google.common.collect;

import java.io.Serializable;

// Referenced classes of package com.google.common.collect:
//            Ordering

final class NullsFirstOrdering extends Ordering
    implements Serializable
{

    NullsFirstOrdering(Ordering ordering)
    {
        this.ordering = ordering;
    }

    public int compare(Object left, Object right)
    {
        if(left == right)
            return 0;
        if(left == null)
            return -1;
        if(right == null)
            return 1;
        else
            return ordering.compare(left, right);
    }

    public Ordering reverse()
    {
        return ordering.reverse().nullsLast();
    }

    public Ordering nullsFirst()
    {
        return this;
    }

    public Ordering nullsLast()
    {
        return ordering.nullsLast();
    }

    public boolean equals(Object object)
    {
        if(object == this)
            return true;
        if(object instanceof NullsFirstOrdering)
        {
            NullsFirstOrdering that = (NullsFirstOrdering)object;
            return ordering.equals(that.ordering);
        } else
        {
            return false;
        }
    }

    public int hashCode()
    {
        return ordering.hashCode() ^ 0x39153a74;
    }

    public String toString()
    {
        return (new StringBuilder()).append(ordering).append(".nullsFirst()").toString();
    }

    final Ordering ordering;
    private static final long serialVersionUID = 0L;
}
