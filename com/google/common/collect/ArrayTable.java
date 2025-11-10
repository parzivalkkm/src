// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ArrayTable.java

package com.google.common.collect;

import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.util.*;

// Referenced classes of package com.google.common.collect:
//            AbstractTable, ImmutableList, Maps, Table, 
//            ImmutableMap, ImmutableSet, AbstractIndexedListIterator, AbstractMapEntry, 
//            Tables

public final class ArrayTable extends AbstractTable
    implements Serializable
{
    private class RowMap extends ArrayMap
    {

        String getKeyRole()
        {
            return "Row";
        }

        Map getValue(int index)
        {
            return new Row(index);
        }

        Map setValue(int index, Map newValue)
        {
            throw new UnsupportedOperationException();
        }

        public Map put(Object key, Map value)
        {
            throw new UnsupportedOperationException();
        }

        public volatile Object put(Object obj, Object obj1)
        {
            return put(obj, (Map)obj1);
        }

        volatile Object setValue(int i, Object obj)
        {
            return setValue(i, (Map)obj);
        }

        volatile Object getValue(int i)
        {
            return getValue(i);
        }

        final ArrayTable this$0;

        private RowMap()
        {
            this$0 = ArrayTable.this;
            super(rowKeyToIndex);
        }

    }

    private class Row extends ArrayMap
    {

        String getKeyRole()
        {
            return "Column";
        }

        Object getValue(int index)
        {
            return at(rowIndex, index);
        }

        Object setValue(int index, Object newValue)
        {
            return set(rowIndex, index, newValue);
        }

        final int rowIndex;
        final ArrayTable this$0;

        Row(int rowIndex)
        {
            this$0 = ArrayTable.this;
            super(columnKeyToIndex);
            this.rowIndex = rowIndex;
        }
    }

    private class ColumnMap extends ArrayMap
    {

        String getKeyRole()
        {
            return "Column";
        }

        Map getValue(int index)
        {
            return new Column(index);
        }

        Map setValue(int index, Map newValue)
        {
            throw new UnsupportedOperationException();
        }

        public Map put(Object key, Map value)
        {
            throw new UnsupportedOperationException();
        }

        public volatile Object put(Object obj, Object obj1)
        {
            return put(obj, (Map)obj1);
        }

        volatile Object setValue(int i, Object obj)
        {
            return setValue(i, (Map)obj);
        }

        volatile Object getValue(int i)
        {
            return getValue(i);
        }

        final ArrayTable this$0;

        private ColumnMap()
        {
            this$0 = ArrayTable.this;
            super(columnKeyToIndex);
        }

    }

    private class Column extends ArrayMap
    {

        String getKeyRole()
        {
            return "Row";
        }

        Object getValue(int index)
        {
            return at(index, columnIndex);
        }

        Object setValue(int index, Object newValue)
        {
            return set(index, columnIndex, newValue);
        }

        final int columnIndex;
        final ArrayTable this$0;

        Column(int columnIndex)
        {
            this$0 = ArrayTable.this;
            super(rowKeyToIndex);
            this.columnIndex = columnIndex;
        }
    }

    private static abstract class ArrayMap extends Maps.IteratorBasedAbstractMap
    {

        public Set keySet()
        {
            return keyIndex.keySet();
        }

        Object getKey(int index)
        {
            return keyIndex.keySet().asList().get(index);
        }

        abstract String getKeyRole();

        abstract Object getValue(int i);

        abstract Object setValue(int i, Object obj);

        public int size()
        {
            return keyIndex.size();
        }

        public boolean isEmpty()
        {
            return keyIndex.isEmpty();
        }

        java.util.Map.Entry getEntry(final int index)
        {
            Preconditions.checkElementIndex(index, size());
            return new AbstractMapEntry() {

                public Object getKey()
                {
                    return ArrayMap.this.getKey(index);
                }

                public Object getValue()
                {
                    return ArrayMap.this.getValue(index);
                }

                public Object setValue(Object value)
                {
                    return ArrayMap.this.setValue(index, value);
                }

                final int val$index;
                final ArrayMap this$0;

                
                {
                    this.this$0 = ArrayMap.this;
                    index = i;
                    super();
                }
            }
;
        }

        Iterator entryIterator()
        {
            return new AbstractIndexedListIterator(size()) {

                protected java.util.Map.Entry get(int index)
                {
                    return getEntry(index);
                }

                protected volatile Object get(int i)
                {
                    return get(i);
                }

                final ArrayMap this$0;

                
                {
                    this.this$0 = ArrayMap.this;
                    super(size);
                }
            }
;
        }

        public boolean containsKey(Object key)
        {
            return keyIndex.containsKey(key);
        }

        public Object get(Object key)
        {
            Integer index = (Integer)keyIndex.get(key);
            if(index == null)
                return null;
            else
                return getValue(index.intValue());
        }

        public Object put(Object key, Object value)
        {
            Integer index = (Integer)keyIndex.get(key);
            if(index == null)
                throw new IllegalArgumentException((new StringBuilder()).append(getKeyRole()).append(" ").append(key).append(" not in ").append(keyIndex.keySet()).toString());
            else
                return setValue(index.intValue(), value);
        }

        public Object remove(Object key)
        {
            throw new UnsupportedOperationException();
        }

        public void clear()
        {
            throw new UnsupportedOperationException();
        }

        private final ImmutableMap keyIndex;

        private ArrayMap(ImmutableMap keyIndex)
        {
            this.keyIndex = keyIndex;
        }

    }


    public static ArrayTable create(Iterable rowKeys, Iterable columnKeys)
    {
        return new ArrayTable(rowKeys, columnKeys);
    }

    public static ArrayTable create(Table table)
    {
        return (table instanceof ArrayTable) ? new ArrayTable((ArrayTable)table) : new ArrayTable(table);
    }

    private ArrayTable(Iterable rowKeys, Iterable columnKeys)
    {
        rowList = ImmutableList.copyOf(rowKeys);
        columnList = ImmutableList.copyOf(columnKeys);
        Preconditions.checkArgument(rowList.isEmpty() == columnList.isEmpty());
        rowKeyToIndex = Maps.indexMap(rowList);
        columnKeyToIndex = Maps.indexMap(columnList);
        Object tmpArray[][] = (Object[][])new Object[rowList.size()][columnList.size()];
        array = tmpArray;
        eraseAll();
    }

    private ArrayTable(Table table)
    {
        this(((Iterable) (table.rowKeySet())), ((Iterable) (table.columnKeySet())));
        putAll(table);
    }

    private ArrayTable(ArrayTable table)
    {
        rowList = table.rowList;
        columnList = table.columnList;
        rowKeyToIndex = table.rowKeyToIndex;
        columnKeyToIndex = table.columnKeyToIndex;
        Object copy[][] = (Object[][])new Object[rowList.size()][columnList.size()];
        array = copy;
        for(int i = 0; i < rowList.size(); i++)
            System.arraycopy(((Object) (table.array[i])), 0, ((Object) (copy[i])), 0, table.array[i].length);

    }

    public ImmutableList rowKeyList()
    {
        return rowList;
    }

    public ImmutableList columnKeyList()
    {
        return columnList;
    }

    public Object at(int rowIndex, int columnIndex)
    {
        Preconditions.checkElementIndex(rowIndex, rowList.size());
        Preconditions.checkElementIndex(columnIndex, columnList.size());
        return array[rowIndex][columnIndex];
    }

    public Object set(int rowIndex, int columnIndex, Object value)
    {
        Preconditions.checkElementIndex(rowIndex, rowList.size());
        Preconditions.checkElementIndex(columnIndex, columnList.size());
        Object oldValue = array[rowIndex][columnIndex];
        array[rowIndex][columnIndex] = value;
        return oldValue;
    }

    public Object[][] toArray(Class valueClass)
    {
        Object copy[][] = (Object[][])(Object[][])Array.newInstance(valueClass, new int[] {
            rowList.size(), columnList.size()
        });
        for(int i = 0; i < rowList.size(); i++)
            System.arraycopy(((Object) (array[i])), 0, ((Object) (copy[i])), 0, array[i].length);

        return copy;
    }

    /**
     * @deprecated Method clear is deprecated
     */

    public void clear()
    {
        throw new UnsupportedOperationException();
    }

    public void eraseAll()
    {
        Object aobj[][] = array;
        int i = aobj.length;
        for(int j = 0; j < i; j++)
        {
            Object row[] = aobj[j];
            Arrays.fill(row, null);
        }

    }

    public boolean contains(Object rowKey, Object columnKey)
    {
        return containsRow(rowKey) && containsColumn(columnKey);
    }

    public boolean containsColumn(Object columnKey)
    {
        return columnKeyToIndex.containsKey(columnKey);
    }

    public boolean containsRow(Object rowKey)
    {
        return rowKeyToIndex.containsKey(rowKey);
    }

    public boolean containsValue(Object value)
    {
        Object aobj[][] = array;
        int i = aobj.length;
        for(int j = 0; j < i; j++)
        {
            Object row[] = aobj[j];
            Object aobj1[] = row;
            int k = aobj1.length;
            for(int l = 0; l < k; l++)
            {
                Object element = aobj1[l];
                if(Objects.equal(value, element))
                    return true;
            }

        }

        return false;
    }

    public Object get(Object rowKey, Object columnKey)
    {
        Integer rowIndex = (Integer)rowKeyToIndex.get(rowKey);
        Integer columnIndex = (Integer)columnKeyToIndex.get(columnKey);
        return rowIndex != null && columnIndex != null ? at(rowIndex.intValue(), columnIndex.intValue()) : null;
    }

    public boolean isEmpty()
    {
        return rowList.isEmpty() || columnList.isEmpty();
    }

    public Object put(Object rowKey, Object columnKey, Object value)
    {
        Preconditions.checkNotNull(rowKey);
        Preconditions.checkNotNull(columnKey);
        Integer rowIndex = (Integer)rowKeyToIndex.get(rowKey);
        Preconditions.checkArgument(rowIndex != null, "Row %s not in %s", rowKey, rowList);
        Integer columnIndex = (Integer)columnKeyToIndex.get(columnKey);
        Preconditions.checkArgument(columnIndex != null, "Column %s not in %s", columnKey, columnList);
        return set(rowIndex.intValue(), columnIndex.intValue(), value);
    }

    public void putAll(Table table)
    {
        super.putAll(table);
    }

    /**
     * @deprecated Method remove is deprecated
     */

    public Object remove(Object rowKey, Object columnKey)
    {
        throw new UnsupportedOperationException();
    }

    public Object erase(Object rowKey, Object columnKey)
    {
        Integer rowIndex = (Integer)rowKeyToIndex.get(rowKey);
        Integer columnIndex = (Integer)columnKeyToIndex.get(columnKey);
        if(rowIndex == null || columnIndex == null)
            return null;
        else
            return set(rowIndex.intValue(), columnIndex.intValue(), null);
    }

    public int size()
    {
        return rowList.size() * columnList.size();
    }

    public Set cellSet()
    {
        return super.cellSet();
    }

    Iterator cellIterator()
    {
        return new AbstractIndexedListIterator(size()) {

            protected Table.Cell get(int index)
            {
                return getCell(index);
            }

            protected volatile Object get(int i)
            {
                return get(i);
            }

            final ArrayTable this$0;

            
            {
                this.this$0 = ArrayTable.this;
                super(size);
            }
        }
;
    }

    private Table.Cell getCell(final int index)
    {
        return new Tables.AbstractCell() {

            public Object getRowKey()
            {
                return rowList.get(rowIndex);
            }

            public Object getColumnKey()
            {
                return columnList.get(columnIndex);
            }

            public Object getValue()
            {
                return at(rowIndex, columnIndex);
            }

            final int rowIndex;
            final int columnIndex;
            final int val$index;
            final ArrayTable this$0;

            
            {
                this.this$0 = ArrayTable.this;
                index = i;
                super();
                rowIndex = index / columnList.size();
                columnIndex = index % columnList.size();
            }
        }
;
    }

    private Object getValue(int index)
    {
        int rowIndex = index / columnList.size();
        int columnIndex = index % columnList.size();
        return at(rowIndex, columnIndex);
    }

    public Map column(Object columnKey)
    {
        Preconditions.checkNotNull(columnKey);
        Integer columnIndex = (Integer)columnKeyToIndex.get(columnKey);
        return ((Map) (columnIndex != null ? new Column(columnIndex.intValue()) : ImmutableMap.of()));
    }

    public ImmutableSet columnKeySet()
    {
        return columnKeyToIndex.keySet();
    }

    public Map columnMap()
    {
        ColumnMap map = columnMap;
        return map != null ? map : (columnMap = new ColumnMap());
    }

    public Map row(Object rowKey)
    {
        Preconditions.checkNotNull(rowKey);
        Integer rowIndex = (Integer)rowKeyToIndex.get(rowKey);
        return ((Map) (rowIndex != null ? new Row(rowIndex.intValue()) : ImmutableMap.of()));
    }

    public ImmutableSet rowKeySet()
    {
        return rowKeyToIndex.keySet();
    }

    public Map rowMap()
    {
        RowMap map = rowMap;
        return map != null ? map : (rowMap = new RowMap());
    }

    public Collection values()
    {
        return super.values();
    }

    Iterator valuesIterator()
    {
        return new AbstractIndexedListIterator(size()) {

            protected Object get(int index)
            {
                return getValue(index);
            }

            final ArrayTable this$0;

            
            {
                this.this$0 = ArrayTable.this;
                super(size);
            }
        }
;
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

    public volatile Set columnKeySet()
    {
        return columnKeySet();
    }

    public volatile Set rowKeySet()
    {
        return rowKeySet();
    }

    private final ImmutableList rowList;
    private final ImmutableList columnList;
    private final ImmutableMap rowKeyToIndex;
    private final ImmutableMap columnKeyToIndex;
    private final Object array[][];
    private transient ColumnMap columnMap;
    private transient RowMap rowMap;
    private static final long serialVersionUID = 0L;






}
