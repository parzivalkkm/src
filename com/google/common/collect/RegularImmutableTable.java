// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RegularImmutableTable.java

package com.google.common.collect;

import com.google.common.base.Preconditions;
import java.util.*;

// Referenced classes of package com.google.common.collect:
//            ImmutableTable, DenseImmutableTable, SparseImmutableTable, ImmutableSet, 
//            ImmutableList, Table, ImmutableCollection, IndexedImmutableSet

abstract class RegularImmutableTable extends ImmutableTable
{
    private final class Values extends ImmutableList
    {

        public int size()
        {
            return RegularImmutableTable.this.size();
        }

        public Object get(int index)
        {
            return getValue(index);
        }

        boolean isPartialView()
        {
            return true;
        }

        final RegularImmutableTable this$0;

        private Values()
        {
            this$0 = RegularImmutableTable.this;
            super();
        }

    }

    private final class CellSet extends IndexedImmutableSet
    {

        public int size()
        {
            return RegularImmutableTable.this.size();
        }

        Table.Cell get(int index)
        {
            return getCell(index);
        }

        public boolean contains(Object object)
        {
            if(object instanceof Table.Cell)
            {
                Table.Cell cell = (Table.Cell)object;
                Object value = RegularImmutableTable.this.get(cell.getRowKey(), cell.getColumnKey());
                return value != null && value.equals(cell.getValue());
            } else
            {
                return false;
            }
        }

        boolean isPartialView()
        {
            return false;
        }

        volatile Object get(int i)
        {
            return get(i);
        }

        final RegularImmutableTable this$0;

        private CellSet()
        {
            this$0 = RegularImmutableTable.this;
            super();
        }

    }


    RegularImmutableTable()
    {
    }

    abstract Table.Cell getCell(int i);

    final ImmutableSet createCellSet()
    {
        return ((ImmutableSet) (isEmpty() ? ImmutableSet.of() : new CellSet()));
    }

    abstract Object getValue(int i);

    final ImmutableCollection createValues()
    {
        return ((ImmutableCollection) (isEmpty() ? ImmutableList.of() : new Values()));
    }

    static RegularImmutableTable forCells(List cells, Comparator rowComparator, Comparator columnComparator)
    {
        Preconditions.checkNotNull(cells);
        if(rowComparator != null || columnComparator != null)
        {
            Comparator comparator = new Comparator(rowComparator, columnComparator) {

                public int compare(Table.Cell cell1, Table.Cell cell2)
                {
                    int rowCompare = rowComparator != null ? rowComparator.compare(cell1.getRowKey(), cell2.getRowKey()) : 0;
                    if(rowCompare != 0)
                        return rowCompare;
                    else
                        return columnComparator != null ? columnComparator.compare(cell1.getColumnKey(), cell2.getColumnKey()) : 0;
                }

                public volatile int compare(Object obj, Object obj1)
                {
                    return compare((Table.Cell)obj, (Table.Cell)obj1);
                }

                final Comparator val$rowComparator;
                final Comparator val$columnComparator;

            
            {
                rowComparator = comparator;
                columnComparator = comparator1;
                super();
            }
            }
;
            Collections.sort(cells, comparator);
        }
        return forCellsInternal(cells, rowComparator, columnComparator);
    }

    static RegularImmutableTable forCells(Iterable cells)
    {
        return forCellsInternal(cells, null, null);
    }

    private static RegularImmutableTable forCellsInternal(Iterable cells, Comparator rowComparator, Comparator columnComparator)
    {
        Set rowSpaceBuilder = new LinkedHashSet();
        Set columnSpaceBuilder = new LinkedHashSet();
        ImmutableList cellList = ImmutableList.copyOf(cells);
        Table.Cell cell;
        for(Iterator iterator = cells.iterator(); iterator.hasNext(); columnSpaceBuilder.add(cell.getColumnKey()))
        {
            cell = (Table.Cell)iterator.next();
            rowSpaceBuilder.add(cell.getRowKey());
        }

        ImmutableSet rowSpace = rowComparator != null ? ImmutableSet.copyOf(ImmutableList.sortedCopyOf(rowComparator, rowSpaceBuilder)) : ImmutableSet.copyOf(rowSpaceBuilder);
        ImmutableSet columnSpace = columnComparator != null ? ImmutableSet.copyOf(ImmutableList.sortedCopyOf(columnComparator, columnSpaceBuilder)) : ImmutableSet.copyOf(columnSpaceBuilder);
        return forOrderedComponents(cellList, rowSpace, columnSpace);
    }

    static RegularImmutableTable forOrderedComponents(ImmutableList cellList, ImmutableSet rowSpace, ImmutableSet columnSpace)
    {
        return ((RegularImmutableTable) ((long)cellList.size() <= ((long)rowSpace.size() * (long)columnSpace.size()) / 2L ? new SparseImmutableTable(cellList, rowSpace, columnSpace) : new DenseImmutableTable(cellList, rowSpace, columnSpace)));
    }

    final void checkNoDuplicate(Object rowKey, Object columnKey, Object existingValue, Object newValue)
    {
        Preconditions.checkArgument(existingValue == null, "Duplicate key: (row=%s, column=%s), values: [%s, %s].", rowKey, columnKey, newValue, existingValue);
    }

    volatile Collection createValues()
    {
        return createValues();
    }

    volatile Set createCellSet()
    {
        return createCellSet();
    }
}
