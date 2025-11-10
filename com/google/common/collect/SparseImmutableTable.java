// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SparseImmutableTable.java

package com.google.common.collect;

import java.util.*;

// Referenced classes of package com.google.common.collect:
//            RegularImmutableTable, ImmutableMap, ImmutableList, ImmutableSet, 
//            Maps, Table, ImmutableCollection, ImmutableTable

final class SparseImmutableTable extends RegularImmutableTable
{

    SparseImmutableTable(ImmutableList cellList, ImmutableSet rowSpace, ImmutableSet columnSpace)
    {
        Map rowIndex = Maps.indexMap(rowSpace);
        Map rows = Maps.newLinkedHashMap();
        Object row;
        for(UnmodifiableIterator unmodifiableiterator = rowSpace.iterator(); unmodifiableiterator.hasNext(); rows.put(row, new LinkedHashMap()))
            row = unmodifiableiterator.next();

        Map columns = Maps.newLinkedHashMap();
        Object col;
        for(UnmodifiableIterator unmodifiableiterator1 = columnSpace.iterator(); unmodifiableiterator1.hasNext(); columns.put(col, new LinkedHashMap()))
            col = unmodifiableiterator1.next();

        int cellRowIndices[] = new int[cellList.size()];
        int cellColumnInRowIndices[] = new int[cellList.size()];
        for(int i = 0; i < cellList.size(); i++)
        {
            Table.Cell cell = (Table.Cell)cellList.get(i);
            Object rowKey = cell.getRowKey();
            Object columnKey = cell.getColumnKey();
            Object value = cell.getValue();
            cellRowIndices[i] = ((Integer)rowIndex.get(rowKey)).intValue();
            Map thisRow = (Map)rows.get(rowKey);
            cellColumnInRowIndices[i] = thisRow.size();
            Object oldValue = thisRow.put(columnKey, value);
            checkNoDuplicate(rowKey, columnKey, oldValue, value);
            ((Map)columns.get(columnKey)).put(rowKey, value);
        }

        this.cellRowIndices = cellRowIndices;
        this.cellColumnInRowIndices = cellColumnInRowIndices;
        ImmutableMap.Builder rowBuilder = new ImmutableMap.Builder(rows.size());
        java.util.Map.Entry row;
        for(Iterator iterator = rows.entrySet().iterator(); iterator.hasNext(); rowBuilder.put(row.getKey(), ImmutableMap.copyOf((Map)row.getValue())))
            row = (java.util.Map.Entry)iterator.next();

        rowMap = rowBuilder.build();
        ImmutableMap.Builder columnBuilder = new ImmutableMap.Builder(columns.size());
        java.util.Map.Entry col;
        for(Iterator iterator1 = columns.entrySet().iterator(); iterator1.hasNext(); columnBuilder.put(col.getKey(), ImmutableMap.copyOf((Map)col.getValue())))
            col = (java.util.Map.Entry)iterator1.next();

        columnMap = columnBuilder.build();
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

    public int size()
    {
        return cellRowIndices.length;
    }

    Table.Cell getCell(int index)
    {
        int rowIndex = cellRowIndices[index];
        java.util.Map.Entry rowEntry = (java.util.Map.Entry)rowMap.entrySet().asList().get(rowIndex);
        ImmutableMap row = (ImmutableMap)rowEntry.getValue();
        int columnIndex = cellColumnInRowIndices[index];
        java.util.Map.Entry colEntry = (java.util.Map.Entry)row.entrySet().asList().get(columnIndex);
        return cellOf(rowEntry.getKey(), colEntry.getKey(), colEntry.getValue());
    }

    Object getValue(int index)
    {
        int rowIndex = cellRowIndices[index];
        ImmutableMap row = (ImmutableMap)rowMap.values().asList().get(rowIndex);
        int columnIndex = cellColumnInRowIndices[index];
        return row.values().asList().get(columnIndex);
    }

    ImmutableTable.SerializedForm createSerializedForm()
    {
        Map columnKeyToIndex = Maps.indexMap(columnKeySet());
        int cellColumnIndices[] = new int[cellSet().size()];
        int i = 0;
        for(UnmodifiableIterator unmodifiableiterator = cellSet().iterator(); unmodifiableiterator.hasNext();)
        {
            Table.Cell cell = (Table.Cell)unmodifiableiterator.next();
            cellColumnIndices[i++] = ((Integer)columnKeyToIndex.get(cell.getColumnKey())).intValue();
        }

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

    static final ImmutableTable EMPTY = new SparseImmutableTable(ImmutableList.of(), ImmutableSet.of(), ImmutableSet.of());
    private final ImmutableMap rowMap;
    private final ImmutableMap columnMap;
    private final int cellRowIndices[];
    private final int cellColumnInRowIndices[];

}
