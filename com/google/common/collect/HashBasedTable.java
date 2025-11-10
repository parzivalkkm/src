// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   HashBasedTable.java

package com.google.common.collect;

import com.google.common.base.Supplier;
import java.io.Serializable;
import java.util.*;

// Referenced classes of package com.google.common.collect:
//            StandardTable, CollectPreconditions, Maps, Table

public class HashBasedTable extends StandardTable
{
    private static class Factory
        implements Supplier, Serializable
    {

        public Map get()
        {
            return Maps.newLinkedHashMapWithExpectedSize(expectedSize);
        }

        public volatile Object get()
        {
            return get();
        }

        final int expectedSize;
        private static final long serialVersionUID = 0L;

        Factory(int expectedSize)
        {
            this.expectedSize = expectedSize;
        }
    }


    public static HashBasedTable create()
    {
        return new HashBasedTable(new LinkedHashMap(), new Factory(0));
    }

    public static HashBasedTable create(int expectedRows, int expectedCellsPerRow)
    {
        CollectPreconditions.checkNonnegative(expectedCellsPerRow, "expectedCellsPerRow");
        Map backingMap = Maps.newLinkedHashMapWithExpectedSize(expectedRows);
        return new HashBasedTable(backingMap, new Factory(expectedCellsPerRow));
    }

    public static HashBasedTable create(Table table)
    {
        HashBasedTable result = create();
        result.putAll(table);
        return result;
    }

    HashBasedTable(Map backingMap, Factory factory)
    {
        super(backingMap, factory);
    }

    public boolean contains(Object rowKey, Object columnKey)
    {
        return super.contains(rowKey, columnKey);
    }

    public boolean containsColumn(Object columnKey)
    {
        return super.containsColumn(columnKey);
    }

    public boolean containsRow(Object rowKey)
    {
        return super.containsRow(rowKey);
    }

    public boolean containsValue(Object value)
    {
        return super.containsValue(value);
    }

    public Object get(Object rowKey, Object columnKey)
    {
        return super.get(rowKey, columnKey);
    }

    public boolean equals(Object obj)
    {
        return super.equals(obj);
    }

    public Object remove(Object rowKey, Object columnKey)
    {
        return super.remove(rowKey, columnKey);
    }

    public volatile Map columnMap()
    {
        return super.columnMap();
    }

    public volatile Map rowMap()
    {
        return super.rowMap();
    }

    public volatile Collection values()
    {
        return super.values();
    }

    public volatile Set columnKeySet()
    {
        return super.columnKeySet();
    }

    public volatile Set rowKeySet()
    {
        return super.rowKeySet();
    }

    public volatile Map column(Object obj)
    {
        return super.column(obj);
    }

    public volatile Map row(Object obj)
    {
        return super.row(obj);
    }

    public volatile Set cellSet()
    {
        return super.cellSet();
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

    public volatile String toString()
    {
        return super.toString();
    }

    public volatile int hashCode()
    {
        return super.hashCode();
    }

    public volatile void putAll(Table table)
    {
        super.putAll(table);
    }

    private static final long serialVersionUID = 0L;
}
