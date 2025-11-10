// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractNavigableMap.java

package com.google.common.collect;

import java.util.*;

// Referenced classes of package com.google.common.collect:
//            Iterators, Maps

abstract class AbstractNavigableMap extends Maps.IteratorBasedAbstractMap
    implements NavigableMap
{
    private final class DescendingMap extends Maps.DescendingMap
    {

        NavigableMap forward()
        {
            return AbstractNavigableMap.this;
        }

        Iterator entryIterator()
        {
            return descendingEntryIterator();
        }

        final AbstractNavigableMap this$0;

        private DescendingMap()
        {
            this$0 = AbstractNavigableMap.this;
            super();
        }

    }


    AbstractNavigableMap()
    {
    }

    public abstract Object get(Object obj);

    public java.util.Map.Entry firstEntry()
    {
        return (java.util.Map.Entry)Iterators.getNext(entryIterator(), null);
    }

    public java.util.Map.Entry lastEntry()
    {
        return (java.util.Map.Entry)Iterators.getNext(descendingEntryIterator(), null);
    }

    public java.util.Map.Entry pollFirstEntry()
    {
        return (java.util.Map.Entry)Iterators.pollNext(entryIterator());
    }

    public java.util.Map.Entry pollLastEntry()
    {
        return (java.util.Map.Entry)Iterators.pollNext(descendingEntryIterator());
    }

    public Object firstKey()
    {
        java.util.Map.Entry entry = firstEntry();
        if(entry == null)
            throw new NoSuchElementException();
        else
            return entry.getKey();
    }

    public Object lastKey()
    {
        java.util.Map.Entry entry = lastEntry();
        if(entry == null)
            throw new NoSuchElementException();
        else
            return entry.getKey();
    }

    public java.util.Map.Entry lowerEntry(Object key)
    {
        return headMap(key, false).lastEntry();
    }

    public java.util.Map.Entry floorEntry(Object key)
    {
        return headMap(key, true).lastEntry();
    }

    public java.util.Map.Entry ceilingEntry(Object key)
    {
        return tailMap(key, true).firstEntry();
    }

    public java.util.Map.Entry higherEntry(Object key)
    {
        return tailMap(key, false).firstEntry();
    }

    public Object lowerKey(Object key)
    {
        return Maps.keyOrNull(lowerEntry(key));
    }

    public Object floorKey(Object key)
    {
        return Maps.keyOrNull(floorEntry(key));
    }

    public Object ceilingKey(Object key)
    {
        return Maps.keyOrNull(ceilingEntry(key));
    }

    public Object higherKey(Object key)
    {
        return Maps.keyOrNull(higherEntry(key));
    }

    abstract Iterator descendingEntryIterator();

    public SortedMap subMap(Object fromKey, Object toKey)
    {
        return subMap(fromKey, true, toKey, false);
    }

    public SortedMap headMap(Object toKey)
    {
        return headMap(toKey, false);
    }

    public SortedMap tailMap(Object fromKey)
    {
        return tailMap(fromKey, true);
    }

    public NavigableSet navigableKeySet()
    {
        return new Maps.NavigableKeySet(this);
    }

    public Set keySet()
    {
        return navigableKeySet();
    }

    public NavigableSet descendingKeySet()
    {
        return descendingMap().navigableKeySet();
    }

    public NavigableMap descendingMap()
    {
        return new DescendingMap();
    }
}
