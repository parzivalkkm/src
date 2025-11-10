// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ForwardingSortedMap.java

package com.google.common.collect;

import com.google.common.base.Preconditions;
import java.util.*;

// Referenced classes of package com.google.common.collect:
//            ForwardingMap, Maps

public abstract class ForwardingSortedMap extends ForwardingMap
    implements SortedMap
{
    protected class StandardKeySet extends Maps.SortedKeySet
    {

        final ForwardingSortedMap this$0;

        public StandardKeySet()
        {
            this.this$0 = ForwardingSortedMap.this;
            super(ForwardingSortedMap.this);
        }
    }


    protected ForwardingSortedMap()
    {
    }

    protected abstract SortedMap _mthdelegate();

    public Comparator comparator()
    {
        return _mthdelegate().comparator();
    }

    public Object firstKey()
    {
        return _mthdelegate().firstKey();
    }

    public SortedMap headMap(Object toKey)
    {
        return _mthdelegate().headMap(toKey);
    }

    public Object lastKey()
    {
        return _mthdelegate().lastKey();
    }

    public SortedMap subMap(Object fromKey, Object toKey)
    {
        return _mthdelegate().subMap(fromKey, toKey);
    }

    public SortedMap tailMap(Object fromKey)
    {
        return _mthdelegate().tailMap(fromKey);
    }

    private int unsafeCompare(Object k1, Object k2)
    {
        Comparator comparator = comparator();
        if(comparator == null)
            return ((Comparable)k1).compareTo(k2);
        else
            return comparator.compare(k1, k2);
    }

    protected boolean standardContainsKey(Object key)
    {
        try
        {
            SortedMap self = this;
            Object ceilingKey = self.tailMap(key).firstKey();
            return unsafeCompare(ceilingKey, key) == 0;
        }
        catch(RuntimeException e)
        {
            return false;
        }
    }

    protected SortedMap standardSubMap(Object fromKey, Object toKey)
    {
        Preconditions.checkArgument(unsafeCompare(fromKey, toKey) <= 0, "fromKey must be <= toKey");
        return tailMap(fromKey).headMap(toKey);
    }

    protected volatile Map _mthdelegate()
    {
        return _mthdelegate();
    }

    protected volatile Object _mthdelegate()
    {
        return _mthdelegate();
    }
}
