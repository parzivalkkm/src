// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SystemProperties.java

package org.jfree.ui.about;

import javax.swing.table.TableColumn;
import javax.swing.table.TableColumnModel;
import org.jfree.ui.SortableTable;

// Referenced classes of package org.jfree.ui.about:
//            SystemPropertiesTableModel

public class SystemProperties
{

    private SystemProperties()
    {
    }

    public static SortableTable createSystemPropertiesTable()
    {
        SystemPropertiesTableModel properties = new SystemPropertiesTableModel();
        SortableTable table = new SortableTable(properties);
        TableColumnModel model = table.getColumnModel();
        TableColumn column = model.getColumn(0);
        column.setPreferredWidth(200);
        column = model.getColumn(1);
        column.setPreferredWidth(350);
        table.setAutoResizeMode(2);
        return table;
    }
}
