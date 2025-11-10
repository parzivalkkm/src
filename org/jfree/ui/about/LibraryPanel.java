// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LibraryPanel.java

package org.jfree.ui.about;

import java.awt.BorderLayout;
import java.util.ArrayList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;

// Referenced classes of package org.jfree.ui.about:
//            LibraryTableModel, ProjectInfo

public class LibraryPanel extends JPanel
{

    public LibraryPanel(java.util.List libraries)
    {
        setLayout(new BorderLayout());
        model = new LibraryTableModel(libraries);
        table = new JTable(model);
        add(new JScrollPane(table));
    }

    public LibraryPanel(ProjectInfo projectInfo)
    {
        this(getLibraries(projectInfo));
    }

    private static java.util.List getLibraries(ProjectInfo info)
    {
        if(info == null)
        {
            return new ArrayList();
        } else
        {
            ArrayList libs = new ArrayList();
            collectLibraries(info, libs);
            return libs;
        }
    }

    private static void collectLibraries(ProjectInfo info, java.util.List list)
    {
        org.jfree.base.Library libs[] = info.getLibraries();
        for(int i = 0; i < libs.length; i++)
        {
            org.jfree.base.Library lib = libs[i];
            if(list.contains(lib))
                continue;
            list.add(lib);
            if(lib instanceof ProjectInfo)
                collectLibraries((ProjectInfo)lib, list);
        }

        libs = info.getOptionalLibraries();
        for(int i = 0; i < libs.length; i++)
        {
            org.jfree.base.Library lib = libs[i];
            if(list.contains(lib))
                continue;
            list.add(lib);
            if(lib instanceof ProjectInfo)
                collectLibraries((ProjectInfo)lib, list);
        }

    }

    public LibraryTableModel getModel()
    {
        return model;
    }

    protected JTable getTable()
    {
        return table;
    }

    private JTable table;
    private LibraryTableModel model;
}
