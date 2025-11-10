// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DateCellRenderer.java

package org.jfree.ui;

import java.awt.Component;
import java.text.DateFormat;
import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;

public class DateCellRenderer extends DefaultTableCellRenderer
{

    public DateCellRenderer()
    {
        this(DateFormat.getDateTimeInstance());
    }

    public DateCellRenderer(DateFormat formatter)
    {
        this.formatter = formatter;
        setHorizontalAlignment(0);
    }

    public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column)
    {
        setFont(null);
        if(value != null)
            setText(formatter.format(value));
        else
            setText("");
        if(isSelected)
            setBackground(table.getSelectionBackground());
        else
            setBackground(null);
        return this;
    }

    private DateFormat formatter;
}
