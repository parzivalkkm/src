// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NumberCellRenderer.java

package org.jfree.ui;

import java.awt.Component;
import java.text.NumberFormat;
import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;

public class NumberCellRenderer extends DefaultTableCellRenderer
{

    public NumberCellRenderer()
    {
        setHorizontalAlignment(4);
    }

    public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column)
    {
        setFont(null);
        NumberFormat nf = NumberFormat.getNumberInstance();
        if(value != null)
            setText(nf.format(value));
        else
            setText("");
        if(isSelected)
            setBackground(table.getSelectionBackground());
        else
            setBackground(null);
        return this;
    }
}
