// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Tables.java

package com.google.common.collect;

import com.google.common.base.*;
import java.io.Serializable;
import java.util.*;

// Referenced classes of package com.google.common.collect:
//            StandardTable, Table, Synchronized, RowSortedTable, 
//            Maps, ForwardingTable, AbstractTable, Iterators, 
//            Collections2

public final class Tables
{
    static final class UnmodifiableRowSortedMap extends UnmodifiableTable
        implements RowSortedTable
    {

        protected RowSortedTable _mthdelegate()
        {
            return (RowSortedTable)super._mthdelegate();
        }

        public SortedMap rowMap()
        {
            Function wrapper = Tables.unmodifiableWrapper();
            return Collections.unmodifiableSortedMap(Maps.transformValues(_mthdelegate().rowMap(), wrapper));
        }

        public SortedSet rowKeySet()
        {
            return Collections.unmodifiableSortedSet(_mthdelegate().rowKeySet());
        }

        public volatile Map rowMap()
        {
            return rowMap();
        }

        public volatile Set rowKeySet()
        {
            return rowKeySet();
        }

        protected volatile Table _mthdelegate()
        {
            return _mthdelegate();
        }

        protected volatile Object _mthdelegate()
        {
            return _mthdelegate();
        }

        private static final long serialVersionUID = 0L;

        public UnmodifiableRowSortedMap(RowSortedTable delegate)
        {
            super(delegate);
        }
    }

    private static class UnmodifiableTable extends ForwardingTable
        implements Serializable
    {

        protected Table _mthdelegate()
        {
            return _flddelegate;
        }

        public Set cellSet()
        {
            return Collections.unmodifiableSet(super.cellSet());
        }

        public void clear()
        {
            throw new UnsupportedOperationException();
        }

        public Map column(Object columnKey)
        {
            return Collections.unmodifiableMap(super.column(columnKey));
        }

        public Set columnKeySet()
        {
            return Collections.unmodifiableSet(super.columnKeySet());
        }

        public Map columnMap()
        {
            Function wrapper = Tables.unmodifiableWrapper();
            return Collections.unmodifiableMap(Maps.transformValues(super.columnMap(), wrapper));
        }

        public Object put(Object rowKey, Object columnKey, Object value)
        {
            throw new UnsupportedOperationException();
        }

        public void putAll(Table table)
        {
            throw new UnsupportedOperationException();
        }

        public Object remove(Object rowKey, Object columnKey)
        {
            throw new UnsupportedOperationException();
        }

        public Map row(Object rowKey)
        {
            return Collections.unmodifiableMap(super.row(rowKey));
        }

        public Set rowKeySet()
        {
            return Collections.unmodifiableSet(super.rowKeySet());
        }

        public Map rowMap()
        {
            Function wrapper = Tables.unmodifiableWrapper();
            return Collections.unmodifiableMap(Maps.transformValues(super.rowMap(), wrapper));
        }

        public Collection values()
        {
            return Collections.unmodifiableCollection(super.values());
        }

        protected volatile Object _mthdelegate()
        {
            return _mthdelegate();
        }

        final Table _flddelegate;
        private static final long serialVersionUID = 0L;

        UnmodifiableTable(Table delegate)
        {
            _flddelegate = (Table)Preconditions.checkNotNull(delegate);
        }
    }

    private static class TransformedTable extends AbstractTable
    {

        public boolean contains(Object rowKey, Object columnKey)
        {
            return fromTable.contains(rowKey, columnKey);
        }

        public Object get(Object rowKey, Object columnKey)
        {
            return contains(rowKey, columnKey) ? function.apply(fromTable.get(rowKey, columnKey)) : null;
        }

        public int size()
        {
            return fromTable.size();
        }

        public void clear()
        {
            fromTable.clear();
        }

        public Object put(Object rowKey, Object columnKey, Object value)
        {
            throw new UnsupportedOperationException();
        }

        public void putAll(Table table)
        {
            throw new UnsupportedOperationException();
        }

        public Object remove(Object rowKey, Object columnKey)
        {
            return contains(rowKey, columnKey) ? function.apply(fromTable.remove(rowKey, columnKey)) : null;
        }

        public Map row(Object rowKey)
        {
            return Maps.transformValues(fromTable.row(rowKey), function);
        }

        public Map column(Object columnKey)
        {
            return Maps.transformValues(fromTable.column(columnKey), function);
        }

        Function cellFunction()
        {
            return new Function() {

                public Table.Cell apply(Table.Cell cell)
                {
                    return Tables.immutableCell(cell.getRowKey(), cell.getColumnKey(), function.apply(cell.getValue()));
                }

                public volatile Object apply(Object obj)
                {
                    return apply((Table.Cell)obj);
                }

                final TransformedTable this$0;

                
                {
                    this.this$0 = TransformedTable.this;
                    super();
                }
            }
;
        }

        Iterator cellIterator()
        {
            return Iterators.transform(fromTable.cellSet().iterator(), cellFunction());
        }

        public Set rowKeySet()
        {
            return fromTable.rowKeySet();
        }

        public Set columnKeySet()
        {
            return fromTable.columnKeySet();
        }

        Collection createValues()
        {
            return Collections2.transform(fromTable.values(), function);
        }

        public Map rowMap()
        {
            Function rowFunction = new Function() {

                public Map apply(Map row)
                {
                    return Maps.transformValues(row, function);
                }

                public volatile Object apply(Object obj)
                {
                    return apply((Map)obj);
                }

                final TransformedTable this$0;

                
                {
                    this.this$0 = TransformedTable.this;
                    super();
                }
            }
;
            return Maps.transformValues(fromTable.rowMap(), rowFunction);
        }

        public Map columnMap()
        {
            Function columnFunction = new Function() {

                public Map apply(Map column)
                {
                    return Maps.transformValues(column, function);
                }

                public volatile Object apply(Object obj)
                {
                    return apply((Map)obj);
                }

                final TransformedTable this$0;

                
                {
                    this.this$0 = TransformedTable.this;
                    super();
                }
            }
;
            return Maps.transformValues(fromTable.columnMap(), columnFunction);
        }

        final Table fromTable;
        final Function function;

        TransformedTable(Table fromTable, Function function)
        {
            this.fromTable = (Table)Preconditions.checkNotNull(fromTable);
            this.function = (Function)Preconditions.checkNotNull(function);
        }
    }

    private static class TransposeTable extends AbstractTable
    {

        public void clear()
        {
            original.clear();
        }

        public Map column(Object columnKey)
        {
            return original.row(columnKey);
        }

        public Set columnKeySet()
        {
            return original.rowKeySet();
        }

        public Map columnMap()
        {
            return original.rowMap();
        }

        public boolean contains(Object rowKey, Object columnKey)
        {
            return original.contains(columnKey, rowKey);
        }

        public boolean containsColumn(Object columnKey)
        {
            return original.containsRow(columnKey);
        }

        public boolean containsRow(Object rowKey)
        {
            return original.containsColumn(rowKey);
        }

        public boolean containsValue(Object value)
        {
            return original.containsValue(value);
        }

        public Object get(Object rowKey, Object columnKey)
        {
            return original.get(columnKey, rowKey);
        }

        public Object put(Object rowKey, Object columnKey, Object value)
        {
            return original.put(columnKey, rowKey, value);
        }

        public void putAll(Table table)
        {
            original.putAll(Tables.transpose(table));
        }

        public Object remove(Object rowKey, Object columnKey)
        {
            return original.remove(columnKey, rowKey);
        }

        public Map row(Object rowKey)
        {
            return original.column(rowKey);
        }

        public Set rowKeySet()
        {
            return original.columnKeySet();
        }

        public Map rowMap()
        {
            return original.columnMap();
        }

        public int size()
        {
            return original.size();
        }

        public Collection values()
        {
            return original.values();
        }

        Iterator cellIterator()
        {
            return Iterators.transform(original.cellSet().iterator(), TRANSPOSE_CELL);
        }

        final Table original;
        private static final Function TRANSPOSE_CELL = new Function() {

            public Table.Cell apply(Table.Cell cell)
            {
                return Tables.immutableCell(cell.getColumnKey(), cell.getRowKey(), cell.getValue());
            }

            public volatile Object apply(Object obj)
            {
                return apply((Table.Cell)obj);
            }

        }
;


        TransposeTable(Table original)
        {
            this.original = (Table)Preconditions.checkNotNull(original);
        }
    }

    static abstract class AbstractCell
        implements Table.Cell
    {

        public boolean equals(Object obj)
        {
            if(obj == this)
                return true;
            if(obj instanceof Table.Cell)
            {
                Table.Cell other = (Table.Cell)obj;
                return Objects.equal(getRowKey(), other.getRowKey()) && Objects.equal(getColumnKey(), other.getColumnKey()) && Objects.equal(getValue(), other.getValue());
            } else
            {
                return false;
            }
        }

        public int hashCode()
        {
            return Objects.hashCode(new Object[] {
                getRowKey(), getColumnKey(), getValue()
            });
        }

        public String toString()
        {
            return (new StringBuilder()).append("(").append(getRowKey()).append(",").append(getColumnKey()).append(")=").append(getValue()).toString();
        }

        AbstractCell()
        {
        }
    }

    static final class ImmutableCell extends AbstractCell
        implements Serializable
    {

        public Object getRowKey()
        {
            return rowKey;
        }

        public Object getColumnKey()
        {
            return columnKey;
        }

        public Object getValue()
        {
            return value;
        }

        private final Object rowKey;
        private final Object columnKey;
        private final Object value;
        private static final long serialVersionUID = 0L;

        ImmutableCell(Object rowKey, Object columnKey, Object value)
        {
            this.rowKey = rowKey;
            this.columnKey = columnKey;
            this.value = value;
        }
    }


    private Tables()
    {
    }

    public static Table.Cell immutableCell(Object rowKey, Object columnKey, Object value)
    {
        return new ImmutableCell(rowKey, columnKey, value);
    }

    public static Table transpose(Table table)
    {
        return ((Table) ((table instanceof TransposeTable) ? ((TransposeTable)table).original : new TransposeTable(table)));
    }

    public static Table newCustomTable(Map backingMap, Supplier factory)
    {
        Preconditions.checkArgument(backingMap.isEmpty());
        Preconditions.checkNotNull(factory);
        return new StandardTable(backingMap, factory);
    }

    public static Table transformValues(Table fromTable, Function function)
    {
        return new TransformedTable(fromTable, function);
    }

    public static Table unmodifiableTable(Table table)
    {
        return new UnmodifiableTable(table);
    }

    public static RowSortedTable unmodifiableRowSortedTable(RowSortedTable table)
    {
        return new UnmodifiableRowSortedMap(table);
    }

    private static Function unmodifiableWrapper()
    {
        return UNMODIFIABLE_WRAPPER;
    }

    public static Table synchronizedTable(Table table)
    {
        return Synchronized.table(table, null);
    }

    static boolean equalsImpl(Table table, Object obj)
    {
        if(obj == table)
            return true;
        if(obj instanceof Table)
        {
            Table that = (Table)obj;
            return table.cellSet().equals(that.cellSet());
        } else
        {
            return false;
        }
    }

    private static final Function UNMODIFIABLE_WRAPPER = new Function() {

        public Map apply(Map input)
        {
            return Collections.unmodifiableMap(input);
        }

        public volatile Object apply(Object obj)
        {
            return apply((Map)obj);
        }

    }
;


}
