// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XYDatasetTableModel.java

package org.jfree.data.xy;

import javax.swing.table.AbstractTableModel;
import javax.swing.table.TableModel;
import org.jfree.data.general.DatasetChangeEvent;
import org.jfree.data.general.DatasetChangeListener;

// Referenced classes of package org.jfree.data.xy:
//            TableXYDataset

public class XYDatasetTableModel extends AbstractTableModel
    implements TableModel, DatasetChangeListener
{

    public XYDatasetTableModel()
    {
        model = null;
    }

    public XYDatasetTableModel(TableXYDataset dataset)
    {
        this();
        model = dataset;
        model.addChangeListener(this);
    }

    public void setModel(TableXYDataset dataset)
    {
        model = dataset;
        model.addChangeListener(this);
        fireTableDataChanged();
    }

    public int getRowCount()
    {
        if(model == null)
            return 0;
        else
            return model.getItemCount();
    }

    public int getColumnCount()
    {
        if(model == null)
            return 0;
        else
            return model.getSeriesCount() + 1;
    }

    public String getColumnName(int column)
    {
        if(model == null)
            return super.getColumnName(column);
        if(column < 1)
            return "X Value";
        else
            return model.getSeriesKey(column - 1).toString();
    }

    public Object getValueAt(int row, int column)
    {
        if(model == null)
            return null;
        if(column < 1)
            return model.getX(0, row);
        else
            return model.getY(column - 1, row);
    }

    public void datasetChanged(DatasetChangeEvent event)
    {
        fireTableDataChanged();
    }

    public boolean isCellEditable(int row, int column)
    {
        return false;
    }

    public void setValueAt(Object value, int row, int column)
    {
        if(!isCellEditable(row, column));
    }

    TableXYDataset model;
}
