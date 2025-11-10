// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SortableTableHeaderListener.java

package org.jfree.ui;

import java.awt.event.*;
import javax.swing.JTable;
import javax.swing.table.JTableHeader;
import javax.swing.table.TableCellEditor;

// Referenced classes of package org.jfree.ui:
//            SortableTableModel, SortButtonRenderer

public class SortableTableHeaderListener
    implements MouseListener, MouseMotionListener
{

    public SortableTableHeaderListener(SortableTableModel model, SortButtonRenderer renderer)
    {
        this.model = model;
        this.renderer = renderer;
    }

    public void setTableModel(SortableTableModel model)
    {
        this.model = model;
    }

    public void mousePressed(MouseEvent e)
    {
        JTableHeader header = (JTableHeader)e.getComponent();
        if(header.getResizingColumn() == null && header.getDraggedDistance() < 1)
        {
            int columnIndex = header.columnAtPoint(e.getPoint());
            int modelColumnIndex = header.getTable().convertColumnIndexToModel(columnIndex);
            if(model.isSortable(modelColumnIndex))
            {
                sortColumnIndex = header.getTable().convertColumnIndexToModel(columnIndex);
                renderer.setPressedColumn(sortColumnIndex);
                header.repaint();
                if(header.getTable().isEditing())
                    header.getTable().getCellEditor().stopCellEditing();
            } else
            {
                sortColumnIndex = -1;
            }
        }
    }

    public void mouseDragged(MouseEvent e)
    {
        JTableHeader header = (JTableHeader)e.getComponent();
        if(header.getDraggedDistance() > 0 || header.getResizingColumn() != null)
        {
            renderer.setPressedColumn(-1);
            sortColumnIndex = -1;
        }
    }

    public void mouseEntered(MouseEvent mouseevent)
    {
    }

    public void mouseClicked(MouseEvent mouseevent)
    {
    }

    public void mouseMoved(MouseEvent mouseevent)
    {
    }

    public void mouseExited(MouseEvent mouseevent)
    {
    }

    public void mouseReleased(MouseEvent e)
    {
        JTableHeader header = (JTableHeader)e.getComponent();
        if(header.getResizingColumn() == null && sortColumnIndex != -1)
        {
            SortableTableModel model = (SortableTableModel)header.getTable().getModel();
            boolean ascending = !model.isAscending();
            model.setAscending(ascending);
            model.sortByColumn(sortColumnIndex, ascending);
            renderer.setPressedColumn(-1);
            header.repaint();
        }
    }

    private SortableTableModel model;
    private SortButtonRenderer renderer;
    private int sortColumnIndex;
}
