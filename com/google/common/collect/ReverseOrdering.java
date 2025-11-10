// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ReverseOrdering.java

package com.google.common.collect;

import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.util.Iterator;

// Referenced classes of package com.google.common.collect:
//            Ordering

final class ReverseOrdering extends Ordering
    implements Serializable
{

    ReverseOrdering(Ordering forwardOrder)
    {
        this.forwardOrder = (Ordering)Preconditions.checkNotNull(forwardOrder);
    }

    public int compare(Object a, Object b)
    {
        return forwardOrder.compare(b, a);
    }

    public Ordering reverse()
    {
        return forwardOrder;
    }

    public Object min(Object a, Object b)
    {
        return forwardOrder.max(a, b);
    }

    public transient Object min(Object a, Object b, Object c, Object rest[])
    {
        return forwardOrder.max(a, b, c, rest);
    }

    public Object min(Iterator iterator)
    {
        return forwardOrder.max(iterator);
    }

    public Object min(Iterable iterable)
    {
        return forwardOrder.max(iterable);
    }

    public Object max(Object a, Object b)
    {
        return forwardOrder.min(a, b);
    }

    public transient Object max(Object a, Object b, Object c, Object rest[])
    {
        return forwardOrder.min(a, b, c, rest);
    }

    public Object max(Iterator iterator)
    {
        return forwardOrder.min(iterator);
    }

    public Object max(Iterable iterable)
    {
        return forwardOrder.min(iterable);
    }

    public int hashCode()
    {
        return -forwardOrder.hashCode();
    }

    public boolean equals(Object object)
    {
        if(object == this)
            return true;
        if(object instanceof ReverseOrdering)
        {
            ReverseOrdering that = (ReverseOrdering)object;
            return forwardOrder.equals(that.forwardOrder);
        } else
        {
            return false;
        }
    }

    public String toString()
    {
        return (new StringBuilder()).append(forwardOrder).append(".reverse()").toString();
    }

    final Ordering forwardOrder;
    private static final long serialVersionUID = 0L;
}
