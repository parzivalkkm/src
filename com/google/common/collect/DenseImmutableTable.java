// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DenseImmutableTable.java

package com.google.common.collect;

import java.util.Map;

// Referenced classes of package com.google.common.collect:
//            RegularImmutableTable, ImmutableList, ImmutableSet, Maps, 
//            ImmutableMap, Table, ImmutableTable, UnmodifiableIterator, 
//            AbstractIterator

final class DenseImmutableTable extends RegularImmutableTable
{
    private final class ColumnMap extends ImmutableArrayMap
    {

        ImmutableMap keyToIndex()
        {
            return columnKeyToIndex;
        }

        ImmutableMap getValue(int keyIndex)
        {
            return new Column(keyIndex);
        }

        boolean isPartialView()
        {
            return false;
        }

        volatile Object getValue(int i)
        {
            return getValue(i);
        }

        final DenseImmutableTable this$0;

        private ColumnMap()
        {
            this$0 = DenseImmutableTable.this;
            super(columnCounts.length);
        }

    }

    private final class RowMap extends ImmutableArrayMap
    {

        ImmutableMap keyToIndex()
        {
            return rowKeyToIndex;
        }

        ImmutableMap getValue(int keyIndex)
        {
            return new Row(keyIndex);
        }

        boolean isPartialView()
        {
            return false;
        }

        volatile Object getValue(int i)
        {
            return getValue(i);
        }

        final DenseImmutableTable this$0;

        private RowMap()
        {
            this$0 = DenseImmutableTable.this;
            super(rowCounts.length);
        }

    }

    private final class Column extends ImmutableArrayMap
    {

        ImmutableMap keyToIndex()
        {
            return rowKeyToIndex;
        }

        Object getValue(int keyIndex)
        {
            return values[keyIndex][columnIndex];
        }

        boolean isPartialView()
        {
            return true;
        }

        private final int columnIndex;
        final DenseImmutableTable this$0;

        Column(int columnIndex)
        {
            this$0 = DenseImmutableTable.this;
            super(columnCounts[columnIndex]);
            this.columnIndex = columnIndex;
        }
    }

    private final class Row extends ImmutableArrayMap
    {

        ImmutableMap keyToIndex()
        {
            return columnKeyToIndex;
        }

        Object getValue(int keyIndex)
        {
            return values[rowIndex][keyIndex];
        }

        boolean isPartialView()
        {
            return true;
        }

        private final int rowIndex;
        final DenseImmutableTable this$0;

        Row(int rowIndex)
        {
            this$0 = DenseImmutableTable.this;
            super(rowCounts[rowIndex]);
            this.rowIndex = rowIndex;
        }
    }

    private static abstract class ImmutableArrayMap extends ImmutableMap.IteratorBasedImmutableMap
    {

        abstract ImmutableMap keyToIndex();

        private boolean isFull()
        {
            return size == keyToIndex().size();
        }

        Object getKey(int index)
        {
            return keyToIndex().keySet().asList().get(index);
        }

        abstract Object getValue(int i);

        ImmutableSet createKeySet()
        {
            return isFull() ? keyToIndex().keySet() : super.createKeySet();
        }

        public int size()
        {
            return size;
        }

        public Object get(Object key)
        {
            Integer keyIndex = (Integer)keyToIndex().get(key);
            return keyIndex != null ? getValue(keyIndex.intValue()) : null;
        }

        UnmodifiableIterator entryIterator()
        {
            return new AbstractIterator() {

                protected java.util.Map.Entry computeNext()
                {
                    for(index++; index < maxIndex; index++)
                    {
                        Object value = getValue(index);
                        if(value != null)
                            return Maps.immutableEntry(getKey(index), value);
                    }

                    return (java.util.Map.Entry)endOfData();
                }

                protected volatile Object computeNext()
                {
                    return computeNext();
                }

                private int index;
                private final int maxIndex;
                final ImmutableArrayMap this$0;

                
                {
                    this.this$0 = ImmutableArrayMap.this;
                    super();
                    index = -1;
                    maxIndex = keyToIndex().size();
                }
            }
;
        }

        private final int size;

        ImmutableArrayMap(int size)
        {
            this.size = size;
        }
    }


    DenseImmutableTable(ImmutableList cellList, ImmutableSet rowSpace, ImmutableSet columnSpace)
    {
        Object array[][] = (Object[][])new Object[rowSpace.size()][columnSpace.size()];
        values = array;
        rowKeyToIndex = Maps.indexMap(rowSpace);
        columnKeyToIndex = Maps.indexMap(columnSpace);
        rowCounts = new int[rowKeyToIndex.size()];
        columnCounts = new int[columnKeyToIndex.size()];
        int cellRowIndices[] = new int[cellList.size()];
        int cellColumnIndices[] = new int[cellList.size()];
        for(int i = 0; i < cellList.size(); i++)
        {
            Table.Cell cell = (Table.Cell)cellList.get(i);
            Object rowKey = cell.getRowKey();
            Object columnKey = cell.getColumnKey();
            int rowIndex = ((Integer)rowKeyToIndex.get(rowKey)).intValue();
            int columnIndex = ((Integer)columnKeyToIndex.get(columnKey)).intValue();
            Object existingValue = values[rowIndex][columnIndex];
            checkNoDuplicate(rowKey, columnKey, existingValue, cell.getValue());
            values[rowIndex][columnIndex] = cell.getValue();
            rowCounts[rowIndex]++;
            columnCounts[columnIndex]++;
            cellRowIndices[i] = rowIndex;
            cellColumnIndices[i] = columnIndex;
        }

        this.cellRowIndices = cellRowIndices;
        this.cellColumnIndices = cellColumnIndices;
    }

    public ImmutableMap columnMap()
    {
        ImmutableMap columnMap = this.columnMap;
        return ImmutableMap.copyOf(columnMap);
    }

    public ImmutableMap rowMap()
    {
        ImmutableMap rowMap = this.rowMap;
        return ImmutableMap.copyOf(rowMap);
    }

    public Object get(Object rowKey, Object columnKey)
    {
        Integer rowIndex = (Integer)rowKeyToIndex.get(rowKey);
        Integer columnIndex = (Integer)columnKeyToIndex.get(columnKey);
        return rowIndex != null && columnIndex != null ? values[rowIndex.intValue()][columnIndex.intValue()] : null;
    }

    public int size()
    {
        return cellRowIndices.length;
    }

    Table.Cell getCell(int index)
    {
        int rowIndex = cellRowIndices[index];
        int columnIndex = cellColumnIndices[index];
        Object rowKey = rowKeySet().asList().get(rowIndex);
        Object columnKey = columnKeySet().asList().get(columnIndex);
        Object value = values[rowIndex][columnIndex];
        return cellOf(rowKey, columnKey, value);
    }

    Object getValue(int index)
    {
        return values[cellRowIndices[index]][cellColumnIndices[index]];
    }

    ImmutableTable.SerializedForm createSerializedForm()
    {
        return ImmutableTable.SerializedForm.create(this, cellRowIndices, cellColumnIndices);
    }

    public volatile Map columnMap()
    {
        return columnMap();
    }

    public volatile Map rowMap()
    {
        return rowMap();
    }

    private final ImmutableMap rowKeyToIndex;
    private final ImmutableMap columnKeyToIndex;
    private final ImmutableMap rowMap = new RowMap();
    private final ImmutableMap columnMap = new ColumnMap();
    private final int rowCounts[];
    private final int columnCounts[];
    private final Object values[][];
    private final int cellRowIndices[];
    private final int cellColumnIndices[];





}
