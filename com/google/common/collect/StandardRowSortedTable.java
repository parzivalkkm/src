// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StandardRowSortedTable.java

package com.google.common.collect;

import com.google.common.base.Preconditions;
import com.google.common.base.Supplier;
import java.util.*;

// Referenced classes of package com.google.common.collect:
//            StandardTable, RowSortedTable, Maps

class StandardRowSortedTable extends StandardTable
    implements RowSortedTable
{
    private class RowSortedMap extends StandardTable.RowMap
        implements SortedMap
    {

        public SortedSet keySet()
        {
            return (SortedSet)super.keySet();
        }

        SortedSet createKeySet()
        {
            return new Maps.SortedKeySet(this);
        }

        public Comparator comparator()
        {
            return sortedBackingMap().comparator();
        }

        public Object firstKey()
        {
            return sortedBackingMap().firstKey();
        }

        public Object lastKey()
        {
            return sortedBackingMap().lastKey();
        }

        public SortedMap headMap(Object toKey)
        {
            Preconditions.checkNotNull(toKey);
            return (new StandardRowSortedTable(sortedBackingMap().headMap(toKey), factory)).rowMap();
        }

        public SortedMap subMap(Object fromKey, Object toKey)
        {
            Preconditions.checkNotNull(fromKey);
            Preconditions.checkNotNull(toKey);
            return (new StandardRowSortedTable(sortedBackingMap().subMap(fromKey, toKey), factory)).rowMap();
        }

        public SortedMap tailMap(Object fromKey)
        {
            Preconditions.checkNotNull(fromKey);
            return (new StandardRowSortedTable(sortedBackingMap().tailMap(fromKey), factory)).rowMap();
        }

        volatile Set createKeySet()
        {
            return createKeySet();
        }

        public volatile Set keySet()
        {
            return keySet();
        }

        final StandardRowSortedTable this$0;

        private RowSortedMap()
        {
            this$0 = StandardRowSortedTable.this;
            super(StandardRowSortedTable.this);
        }

    }


    StandardRowSortedTable(SortedMap backingMap, Supplier factory)
    {
        super(backingMap, factory);
    }

    private SortedMap sortedBackingMap()
    {
        return (SortedMap)backingMap;
    }

    public SortedSet rowKeySet()
    {
        return (SortedSet)rowMap().keySet();
    }

    public SortedMap rowMap()
    {
        return (SortedMap)super.rowMap();
    }

    SortedMap createRowMap()
    {
        return new RowSortedMap();
    }

    volatile Map createRowMap()
    {
        return createRowMap();
    }

    public volatile Map rowMap()
    {
        return rowMap();
    }

    public volatile Set rowKeySet()
    {
        return rowKeySet();
    }

    private static final long serialVersionUID = 0L;

}
