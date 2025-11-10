// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SingletonImmutableTable.java

package com.google.common.collect;

import com.google.common.base.Preconditions;
import java.util.*;

// Referenced classes of package com.google.common.collect:
//            ImmutableTable, ImmutableMap, ImmutableSet, Table, 
//            ImmutableCollection

class SingletonImmutableTable extends ImmutableTable
{

    SingletonImmutableTable(Object rowKey, Object columnKey, Object value)
    {
        singleRowKey = Preconditions.checkNotNull(rowKey);
        singleColumnKey = Preconditions.checkNotNull(columnKey);
        singleValue = Preconditions.checkNotNull(value);
    }

    SingletonImmutableTable(Table.Cell cell)
    {
        this(cell.getRowKey(), cell.getColumnKey(), cell.getValue());
    }

    public ImmutableMap column(Object columnKey)
    {
        Preconditions.checkNotNull(columnKey);
        return containsColumn(columnKey) ? ImmutableMap.of(singleRowKey, singleValue) : ImmutableMap.of();
    }

    public ImmutableMap columnMap()
    {
        return ImmutableMap.of(singleColumnKey, ImmutableMap.of(singleRowKey, singleValue));
    }

    public ImmutableMap rowMap()
    {
        return ImmutableMap.of(singleRowKey, ImmutableMap.of(singleColumnKey, singleValue));
    }

    public int size()
    {
        return 1;
    }

    ImmutableSet createCellSet()
    {
        return ImmutableSet.of(cellOf(singleRowKey, singleColumnKey, singleValue));
    }

    ImmutableCollection createValues()
    {
        return ImmutableSet.of(singleValue);
    }

    ImmutableTable.SerializedForm createSerializedForm()
    {
        return ImmutableTable.SerializedForm.create(this, new int[] {
            0
        }, new int[] {
            0
        });
    }

    volatile Collection createValues()
    {
        return createValues();
    }

    volatile Set createCellSet()
    {
        return createCellSet();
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

    final Object singleRowKey;
    final Object singleColumnKey;
    final Object singleValue;
}
