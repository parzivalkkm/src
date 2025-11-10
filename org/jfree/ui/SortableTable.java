// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SortableTable.java

package org.jfree.ui;

import javax.swing.JTable;
import javax.swing.table.*;

// Referenced classes of package org.jfree.ui:
//            SortButtonRenderer, SortableTableHeaderListener, SortableTableModel

public class SortableTable extends JTable
{

    public SortableTable(SortableTableModel model)
    {
        super(model);
        SortButtonRenderer renderer = new SortButtonRenderer();
        TableColumnModel cm = getColumnModel();
        for(int i = 0; i < cm.getColumnCount(); i++)
            cm.getColumn(i).setHeaderRenderer(renderer);

        JTableHeader header = getTableHeader();
        headerListener = new SortableTableHeaderListener(model, renderer);
        header.addMouseListener(headerListener);
        header.addMouseMotionListener(headerListener);
        model.sortByColumn(0, true);
    }

    public void setSortableModel(SortableTableModel model)
    {
        super.setModel(model);
        headerListener.setTableModel(model);
        SortButtonRenderer renderer = new SortButtonRenderer();
        TableColumnModel cm = getColumnModel();
        for(int i = 0; i < cm.getColumnCount(); i++)
            cm.getColumn(i).setHeaderRenderer(renderer);

        model.sortByColumn(0, true);
    }

    private SortableTableHeaderListener headerListener;
}
