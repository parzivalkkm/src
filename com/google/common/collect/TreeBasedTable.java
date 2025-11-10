// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TreeBasedTable.java

package com.google.common.collect;

import com.google.common.base.*;
import java.io.Serializable;
import java.util.*;

// Referenced classes of package com.google.common.collect:
//            StandardRowSortedTable, Ordering, Iterables, Iterators, 
//            Table, Maps, StandardTable, AbstractIterator

public class TreeBasedTable extends StandardRowSortedTable
{
    private class TreeRow extends StandardTable.Row
        implements SortedMap
    {

        public SortedSet keySet()
        {
            return new Maps.SortedKeySet(this);
        }

        public Comparator comparator()
        {
            return columnComparator();
        }

        int compare(Object a, Object b)
        {
            Comparator cmp = comparator();
            return cmp.compare(a, b);
        }

        boolean rangeContains(Object o)
        {
            return o != null && (lowerBound == null || compare(lowerBound, o) <= 0) && (upperBound == null || compare(upperBound, o) > 0);
        }

        public SortedMap subMap(Object fromKey, Object toKey)
        {
            Preconditions.checkArgument(rangeContains(Preconditions.checkNotNull(fromKey)) && rangeContains(Preconditions.checkNotNull(toKey)));
            return new TreeRow(rowKey, fromKey, toKey);
        }

        public SortedMap headMap(Object toKey)
        {
            Preconditions.checkArgument(rangeContains(Preconditions.checkNotNull(toKey)));
            return new TreeRow(rowKey, lowerBound, toKey);
        }

        public SortedMap tailMap(Object fromKey)
        {
            Preconditions.checkArgument(rangeContains(Preconditions.checkNotNull(fromKey)));
            return new TreeRow(rowKey, fromKey, upperBound);
        }

        public Object firstKey()
        {
            SortedMap backing = backingRowMap();
            if(backing == null)
                throw new NoSuchElementException();
            else
                return backingRowMap().firstKey();
        }

        public Object lastKey()
        {
            SortedMap backing = backingRowMap();
            if(backing == null)
                throw new NoSuchElementException();
            else
                return backingRowMap().lastKey();
        }

        SortedMap wholeRow()
        {
            if(wholeRow == null || wholeRow.isEmpty() && backingMap.containsKey(rowKey))
                wholeRow = (SortedMap)backingMap.get(rowKey);
            return wholeRow;
        }

        SortedMap backingRowMap()
        {
            return (SortedMap)super.backingRowMap();
        }

        SortedMap computeBackingRowMap()
        {
            SortedMap map = wholeRow();
            if(map != null)
            {
                if(lowerBound != null)
                    map = map.tailMap(lowerBound);
                if(upperBound != null)
                    map = map.headMap(upperBound);
                return map;
            } else
            {
                return null;
            }
        }

        void maintainEmptyInvariant()
        {
            if(wholeRow() != null && wholeRow.isEmpty())
            {
                backingMap.remove(rowKey);
                wholeRow = null;
                backingRowMap = null;
            }
        }

        public boolean containsKey(Object key)
        {
            return rangeContains(key) && super.containsKey(key);
        }

        public Object put(Object key, Object value)
        {
            Preconditions.checkArgument(rangeContains(Preconditions.checkNotNull(key)));
            return super.put(key, value);
        }

        volatile Map computeBackingRowMap()
        {
            return computeBackingRowMap();
        }

        volatile Map backingRowMap()
        {
            return backingRowMap();
        }

        public volatile Set keySet()
        {
            return keySet();
        }

        final Object lowerBound;
        final Object upperBound;
        transient SortedMap wholeRow;
        final TreeBasedTable this$0;

        TreeRow(Object rowKey)
        {
            this(rowKey, null, null);
        }

        TreeRow(Object rowKey, Object lowerBound, Object upperBound)
        {
            this$0 = TreeBasedTable.this;
            super(TreeBasedTable.this, rowKey);
            this.lowerBound = lowerBound;
            this.upperBound = upperBound;
            Preconditions.checkArgument(lowerBound == null || upperBound == null || compare(lowerBound, upperBound) <= 0);
        }
    }

    private static class Factory
        implements Supplier, Serializable
    {

        public TreeMap get()
        {
            return new TreeMap(comparator);
        }

        public volatile Object get()
        {
            return get();
        }

        final Comparator comparator;
        private static final long serialVersionUID = 0L;

        Factory(Comparator comparator)
        {
            this.comparator = comparator;
        }
    }


    public static TreeBasedTable create()
    {
        return new TreeBasedTable(Ordering.natural(), Ordering.natural());
    }

    public static TreeBasedTable create(Comparator rowComparator, Comparator columnComparator)
    {
        Preconditions.checkNotNull(rowComparator);
        Preconditions.checkNotNull(columnComparator);
        return new TreeBasedTable(rowComparator, columnComparator);
    }

    public static TreeBasedTable create(TreeBasedTable table)
    {
        TreeBasedTable result = new TreeBasedTable(table.rowComparator(), table.columnComparator());
        result.putAll(table);
        return result;
    }

    TreeBasedTable(Comparator rowComparator, Comparator columnComparator)
    {
        super(new TreeMap(rowComparator), new Factory(columnComparator));
        this.columnComparator = columnComparator;
    }

    /**
     * @deprecated Method rowComparator is deprecated
     */

    public Comparator rowComparator()
    {
        return rowKeySet().comparator();
    }

    /**
     * @deprecated Method columnComparator is deprecated
     */

    public Comparator columnComparator()
    {
        return columnComparator;
    }

    public SortedMap row(Object rowKey)
    {
        return new TreeRow(rowKey);
    }

    public SortedSet rowKeySet()
    {
        return super.rowKeySet();
    }

    public SortedMap rowMap()
    {
        return super.rowMap();
    }

    Iterator createColumnKeyIterator()
    {
        final Comparator comparator = columnComparator();
        final Iterator merged = Iterators.mergeSorted(Iterables.transform(backingMap.values(), new Function() {

            public Iterator apply(Map input)
            {
                return input.keySet().iterator();
            }

            public volatile Object apply(Object obj)
            {
                return apply((Map)obj);
            }

            final TreeBasedTable this$0;

            
            {
                this.this$0 = TreeBasedTable.this;
                super();
            }
        }
), comparator);
        return new AbstractIterator() {

            protected Object computeNext()
            {
                while(merged.hasNext()) 
                {
                    Object next = merged.next();
                    boolean duplicate = lastValue != null && comparator.compare(next, lastValue) == 0;
                    if(!duplicate)
                    {
                        lastValue = next;
                        return lastValue;
                    }
                }
                lastValue = null;
                return endOfData();
            }

            Object lastValue;
            final Iterator val$merged;
            final Comparator val$comparator;
            final TreeBasedTable this$0;

            
            {
                this.this$0 = TreeBasedTable.this;
                merged = iterator;
                comparator = comparator1;
                super();
            }
        }
;
    }

    public volatile Map rowMap()
    {
        return rowMap();
    }

    public volatile Set rowKeySet()
    {
        return rowKeySet();
    }

    public volatile Map row(Object obj)
    {
        return row(obj);
    }

    public volatile Map columnMap()
    {
        return super.columnMap();
    }

    public volatile Collection values()
    {
        return super.values();
    }

    public volatile Set columnKeySet()
    {
        return super.columnKeySet();
    }

    public volatile Map column(Object obj)
    {
        return super.column(obj);
    }

    public volatile Set cellSet()
    {
        return super.cellSet();
    }

    public volatile Object remove(Object obj, Object obj1)
    {
        return super.remove(obj, obj1);
    }

    public volatile Object put(Object obj, Object obj1, Object obj2)
    {
        return super.put(obj, obj1, obj2);
    }

    public volatile void clear()
    {
        super.clear();
    }

    public volatile int size()
    {
        return super.size();
    }

    public volatile boolean isEmpty()
    {
        return super.isEmpty();
    }

    public volatile Object get(Object obj, Object obj1)
    {
        return super.get(obj, obj1);
    }

    public volatile boolean containsValue(Object obj)
    {
        return super.containsValue(obj);
    }

    public volatile boolean containsRow(Object obj)
    {
        return super.containsRow(obj);
    }

    public volatile boolean containsColumn(Object obj)
    {
        return super.containsColumn(obj);
    }

    public volatile boolean contains(Object obj, Object obj1)
    {
        return super.contains(obj, obj1);
    }

    public volatile String toString()
    {
        return super.toString();
    }

    public volatile int hashCode()
    {
        return super.hashCode();
    }

    public volatile boolean equals(Object obj)
    {
        return super.equals(obj);
    }

    public volatile void putAll(Table table)
    {
        super.putAll(table);
    }

    private final Comparator columnComparator;
    private static final long serialVersionUID = 0L;
}
