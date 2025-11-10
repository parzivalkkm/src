// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ForwardingSortedSet.java

package com.google.common.collect;

import java.util.*;

// Referenced classes of package com.google.common.collect:
//            ForwardingSet

public abstract class ForwardingSortedSet extends ForwardingSet
    implements SortedSet
{

    protected ForwardingSortedSet()
    {
    }

    protected abstract SortedSet _mthdelegate();

    public Comparator comparator()
    {
        return _mthdelegate().comparator();
    }

    public Object first()
    {
        return _mthdelegate().first();
    }

    public SortedSet headSet(Object toElement)
    {
        return _mthdelegate().headSet(toElement);
    }

    public Object last()
    {
        return _mthdelegate().last();
    }

    public SortedSet subSet(Object fromElement, Object toElement)
    {
        return _mthdelegate().subSet(fromElement, toElement);
    }

    public SortedSet tailSet(Object fromElement)
    {
        return _mthdelegate().tailSet(fromElement);
    }

    private int unsafeCompare(Object o1, Object o2)
    {
        Comparator comparator = comparator();
        return comparator != null ? comparator.compare(o1, o2) : ((Comparable)o1).compareTo(o2);
    }

    protected boolean standardContains(Object object)
    {
        try
        {
            SortedSet self = this;
            Object ceiling = self.tailSet(object).first();
            return unsafeCompare(ceiling, object) == 0;
        }
        catch(RuntimeException e)
        {
            return false;
        }
    }

    protected boolean standardRemove(Object object)
    {
        try
        {
            SortedSet self = this;
            Iterator iterator = self.tailSet(object).iterator();
            if(iterator.hasNext())
            {
                Object ceiling = iterator.next();
                if(unsafeCompare(ceiling, object) == 0)
                {
                    iterator.remove();
                    return true;
                }
            }
        }
        catch(RuntimeException e)
        {
            return false;
        }
        return false;
    }

    protected SortedSet standardSubSet(Object fromElement, Object toElement)
    {
        return tailSet(fromElement).headSet(toElement);
    }

    protected volatile Set _mthdelegate()
    {
        return _mthdelegate();
    }

    protected volatile Collection _mthdelegate()
    {
        return _mthdelegate();
    }

    protected volatile Object _mthdelegate()
    {
        return _mthdelegate();
    }
}
