// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ContributorsPanel.java

package org.jfree.ui.about;

import java.awt.BorderLayout;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.TableModel;

// Referenced classes of package org.jfree.ui.about:
//            ContributorsTableModel

public class ContributorsPanel extends JPanel
{

    public ContributorsPanel(java.util.List contributors)
    {
        setLayout(new BorderLayout());
        model = new ContributorsTableModel(contributors);
        table = new JTable(model);
        add(new JScrollPane(table));
    }

    private JTable table;
    private TableModel model;
}
