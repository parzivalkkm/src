// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutableTable.java

package com.google.common.collect;

import com.google.common.base.MoreObjects;
import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.util.*;

// Referenced classes of package com.google.common.collect:
//            AbstractTable, SingletonImmutableTable, ImmutableSet, ImmutableCollection, 
//            ImmutableMap, SparseImmutableTable, Table, Tables, 
//            UnmodifiableIterator, ImmutableList, RegularImmutableTable, Lists, 
//            Iterables

public abstract class ImmutableTable extends AbstractTable
    implements Serializable
{
    static final class SerializedForm
        implements Serializable
    {

        static SerializedForm create(ImmutableTable table, int cellRowIndices[], int cellColumnIndices[])
        {
            return new SerializedForm(table.rowKeySet().toArray(), table.columnKeySet().toArray(), table.values().toArray(), cellRowIndices, cellColumnIndices);
        }

        Object readResolve()
        {
            if(cellValues.length == 0)
                return ImmutableTable.of();
            if(cellValues.length == 1)
                return ImmutableTable.of(rowKeys[0], columnKeys[0], cellValues[0]);
            ImmutableList.Builder cellListBuilder = new ImmutableList.Builder(cellValues.length);
            for(int i = 0; i < cellValues.length; i++)
                cellListBuilder.add(ImmutableTable.cellOf(rowKeys[cellRowIndices[i]], columnKeys[cellColumnIndices[i]], cellValues[i]));

            return RegularImmutableTable.forOrderedComponents(cellListBuilder.build(), ImmutableSet.copyOf(rowKeys), ImmutableSet.copyOf(columnKeys));
        }

        private final Object rowKeys[];
        private final Object columnKeys[];
        private final Object cellValues[];
        private final int cellRowIndices[];
        private final int cellColumnIndices[];
        private static final long serialVersionUID = 0L;

        private SerializedForm(Object rowKeys[], Object columnKeys[], Object cellValues[], int cellRowIndices[], int cellColumnIndices[])
        {
            this.rowKeys = rowKeys;
            this.columnKeys = columnKeys;
            this.cellValues = cellValues;
            this.cellRowIndices = cellRowIndices;
            this.cellColumnIndices = cellColumnIndices;
        }
    }

    public static final class Builder
    {

        public Builder orderRowsBy(Comparator rowComparator)
        {
            this.rowComparator = (Comparator)Preconditions.checkNotNull(rowComparator, "rowComparator");
            return this;
        }

        public Builder orderColumnsBy(Comparator columnComparator)
        {
            this.columnComparator = (Comparator)Preconditions.checkNotNull(columnComparator, "columnComparator");
            return this;
        }

        public Builder put(Object rowKey, Object columnKey, Object value)
        {
            cells.add(ImmutableTable.cellOf(rowKey, columnKey, value));
            return this;
        }

        public Builder put(Table.Cell cell)
        {
            if(cell instanceof Tables.ImmutableCell)
            {
                Preconditions.checkNotNull(cell.getRowKey(), "row");
                Preconditions.checkNotNull(cell.getColumnKey(), "column");
                Preconditions.checkNotNull(cell.getValue(), "value");
                Table.Cell immutableCell = cell;
                cells.add(immutableCell);
            } else
            {
                put(cell.getRowKey(), cell.getColumnKey(), cell.getValue());
            }
            return this;
        }

        public Builder putAll(Table table)
        {
            Table.Cell cell;
            for(Iterator iterator = table.cellSet().iterator(); iterator.hasNext(); put(cell))
                cell = (Table.Cell)iterator.next();

            return this;
        }

        public ImmutableTable build()
        {
            int size = cells.size();
            switch(size)
            {
            case 0: // '\0'
                return ImmutableTable.of();

            case 1: // '\001'
                return new SingletonImmutableTable((Table.Cell)Iterables.getOnlyElement(cells));
            }
            return RegularImmutableTable.forCells(cells, rowComparator, columnComparator);
        }

        private final List cells = Lists.newArrayList();
        private Comparator rowComparator;
        private Comparator columnComparator;

        public Builder()
        {
        }
    }


    public static ImmutableTable of()
    {
        return SparseImmutableTable.EMPTY;
    }

    public static ImmutableTable of(Object rowKey, Object columnKey, Object value)
    {
        return new SingletonImmutableTable(rowKey, columnKey, value);
    }

    public static ImmutableTable copyOf(Table table)
    {
        if(table instanceof ImmutableTable)
        {
            ImmutableTable parameterizedTable = (ImmutableTable)table;
            return parameterizedTable;
        } else
        {
            return copyOf(((Iterable) (table.cellSet())));
        }
    }

    private static ImmutableTable copyOf(Iterable cells)
    {
        Builder builder = builder();
        Table.Cell cell;
        for(Iterator iterator = cells.iterator(); iterator.hasNext(); builder.put(cell))
            cell = (Table.Cell)iterator.next();

        return builder.build();
    }

    public static Builder builder()
    {
        return new Builder();
    }

    static Table.Cell cellOf(Object rowKey, Object columnKey, Object value)
    {
        return Tables.immutableCell(Preconditions.checkNotNull(rowKey, "rowKey"), Preconditions.checkNotNull(columnKey, "columnKey"), Preconditions.checkNotNull(value, "value"));
    }

    ImmutableTable()
    {
    }

    public ImmutableSet cellSet()
    {
        return (ImmutableSet)super.cellSet();
    }

    abstract ImmutableSet createCellSet();

    final UnmodifiableIterator cellIterator()
    {
        throw new AssertionError("should never be called");
    }

    public ImmutableCollection values()
    {
        return (ImmutableCollection)super.values();
    }

    abstract ImmutableCollection createValues();

    final Iterator valuesIterator()
    {
        throw new AssertionError("should never be called");
    }

    public ImmutableMap column(Object columnKey)
    {
        Preconditions.checkNotNull(columnKey, "columnKey");
        return (ImmutableMap)MoreObjects.firstNonNull((ImmutableMap)columnMap().get(columnKey), ImmutableMap.of());
    }

    public ImmutableSet columnKeySet()
    {
        return columnMap().keySet();
    }

    public abstract ImmutableMap columnMap();

    public ImmutableMap row(Object rowKey)
    {
        Preconditions.checkNotNull(rowKey, "rowKey");
        return (ImmutableMap)MoreObjects.firstNonNull((ImmutableMap)rowMap().get(rowKey), ImmutableMap.of());
    }

    public ImmutableSet rowKeySet()
    {
        return rowMap().keySet();
    }

    public abstract ImmutableMap rowMap();

    public boolean contains(Object rowKey, Object columnKey)
    {
        return get(rowKey, columnKey) != null;
    }

    public boolean containsValue(Object value)
    {
        return values().contains(value);
    }

    /**
     * @deprecated Method clear is deprecated
     */

    public final void clear()
    {
        throw new UnsupportedOperationException();
    }

    /**
     * @deprecated Method put is deprecated
     */

    public final Object put(Object rowKey, Object columnKey, Object value)
    {
        throw new UnsupportedOperationException();
    }

    /**
     * @deprecated Method putAll is deprecated
     */

    public final void putAll(Table table)
    {
        throw new UnsupportedOperationException();
    }

    /**
     * @deprecated Method remove is deprecated
     */

    public final Object remove(Object rowKey, Object columnKey)
    {
        throw new UnsupportedOperationException();
    }

    abstract SerializedForm createSerializedForm();

    final Object writeReplace()
    {
        return createSerializedForm();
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

    volatile Collection createValues()
    {
        return createValues();
    }

    public volatile Collection values()
    {
        return values();
    }

    volatile Iterator cellIterator()
    {
        return cellIterator();
    }

    volatile Set createCellSet()
    {
        return createCellSet();
    }

    public volatile Set cellSet()
    {
        return cellSet();
    }

    public volatile boolean isEmpty()
    {
        return super.isEmpty();
    }

    public volatile Object get(Object obj, Object obj1)
    {
        return super.get(obj, obj1);
    }

    public volatile Set columnKeySet()
    {
        return columnKeySet();
    }

    public volatile Set rowKeySet()
    {
        return rowKeySet();
    }

    public volatile boolean containsColumn(Object obj)
    {
        return super.containsColumn(obj);
    }

    public volatile boolean containsRow(Object obj)
    {
        return super.containsRow(obj);
    }

    public volatile Map columnMap()
    {
        return columnMap();
    }

    public volatile Map rowMap()
    {
        return rowMap();
    }

    public volatile Map column(Object obj)
    {
        return column(obj);
    }

    public volatile Map row(Object obj)
    {
        return row(obj);
    }
}
