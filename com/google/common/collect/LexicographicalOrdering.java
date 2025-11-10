// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LexicographicalOrdering.java

package com.google.common.collect;

import java.io.Serializable;
import java.util.Comparator;
import java.util.Iterator;

// Referenced classes of package com.google.common.collect:
//            Ordering

final class LexicographicalOrdering extends Ordering
    implements Serializable
{

    LexicographicalOrdering(Comparator elementOrder)
    {
        this.elementOrder = elementOrder;
    }

    public int compare(Iterable leftIterable, Iterable rightIterable)
    {
        Iterator left = leftIterable.iterator();
        Iterator right = rightIterable.iterator();
        while(left.hasNext()) 
        {
            if(!right.hasNext())
                return 1;
            int result = elementOrder.compare(left.next(), right.next());
            if(result != 0)
                return result;
        }
        return !right.hasNext() ? 0 : -1;
    }

    public boolean equals(Object object)
    {
        if(object == this)
            return true;
        if(object instanceof LexicographicalOrdering)
        {
            LexicographicalOrdering that = (LexicographicalOrdering)object;
            return elementOrder.equals(that.elementOrder);
        } else
        {
            return false;
        }
    }

    public int hashCode()
    {
        return elementOrder.hashCode() ^ 0x7bb78cf5;
    }

    public String toString()
    {
        return (new StringBuilder()).append(elementOrder).append(".lexicographical()").toString();
    }

    public volatile int compare(Object obj, Object obj1)
    {
        return compare((Iterable)obj, (Iterable)obj1);
    }

    final Comparator elementOrder;
    private static final long serialVersionUID = 0L;
}
