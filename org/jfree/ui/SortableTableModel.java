// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SortableTableModel.java

package org.jfree.ui;

import javax.swing.table.AbstractTableModel;

public abstract class SortableTableModel extends AbstractTableModel
{

    public SortableTableModel()
    {
        sortingColumn = -1;
        ascending = true;
    }

    public int getSortingColumn()
    {
        return sortingColumn;
    }

    public boolean isAscending()
    {
        return ascending;
    }

    public void setAscending(boolean flag)
    {
        ascending = flag;
    }

    public void sortByColumn(int column, boolean ascending)
    {
        if(isSortable(column))
            sortingColumn = column;
    }

    public boolean isSortable(int column)
    {
        return false;
    }

    private int sortingColumn;
    private boolean ascending;
}
