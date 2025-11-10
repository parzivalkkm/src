// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SystemPropertiesPanel.java

package org.jfree.ui.about;

import java.awt.BorderLayout;
import java.awt.Toolkit;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.StringSelection;
import java.awt.event.*;
import java.util.ResourceBundle;
import javax.accessibility.AccessibleContext;
import javax.swing.*;
import org.jfree.util.ResourceBundleWrapper;

// Referenced classes of package org.jfree.ui.about:
//            SystemProperties

public class SystemPropertiesPanel extends JPanel
{
    private class PopupListener extends MouseAdapter
    {

        public void mousePressed(MouseEvent e)
        {
            maybeShowPopup(e);
        }

        public void mouseReleased(MouseEvent e)
        {
            maybeShowPopup(e);
        }

        private void maybeShowPopup(MouseEvent e)
        {
            if(e.isPopupTrigger())
                getCopyPopupMenu().show(getTable(), e.getX(), e.getY());
        }

        public PopupListener()
        {
        }
    }


    public SystemPropertiesPanel()
    {
        String baseName = "org.jfree.ui.about.resources.AboutResources";
        ResourceBundle resources = ResourceBundleWrapper.getBundle("org.jfree.ui.about.resources.AboutResources");
        setLayout(new BorderLayout());
        table = SystemProperties.createSystemPropertiesTable();
        add(new JScrollPane(table));
        copyPopupMenu = new JPopupMenu();
        String label = resources.getString("system-properties-panel.popup-menu.copy");
        KeyStroke accelerator = (KeyStroke)resources.getObject("system-properties-panel.popup-menu.copy.accelerator");
        copyMenuItem = new JMenuItem(label);
        copyMenuItem.setAccelerator(accelerator);
        copyMenuItem.getAccessibleContext().setAccessibleDescription(label);
        copyMenuItem.addActionListener(new ActionListener() {

            public void actionPerformed(ActionEvent e)
            {
                copySystemPropertiesToClipboard();
            }

        }
);
        copyPopupMenu.add(copyMenuItem);
        copyPopupListener = new PopupListener();
        table.addMouseListener(copyPopupListener);
    }

    public void copySystemPropertiesToClipboard()
    {
        StringBuffer buffer = new StringBuffer();
        ListSelectionModel selection = table.getSelectionModel();
        int firstRow = selection.getMinSelectionIndex();
        int lastRow = selection.getMaxSelectionIndex();
        if(firstRow != -1 && lastRow != -1)
        {
            for(int r = firstRow; r <= lastRow; r++)
            {
                for(int c = 0; c < table.getColumnCount(); c++)
                {
                    buffer.append(table.getValueAt(r, c));
                    if(c != 2)
                        buffer.append("\t");
                }

                buffer.append("\n");
            }

        }
        StringSelection ss = new StringSelection(buffer.toString());
        Clipboard cb = Toolkit.getDefaultToolkit().getSystemClipboard();
        cb.setContents(ss, ss);
    }

    protected final JPopupMenu getCopyPopupMenu()
    {
        return copyPopupMenu;
    }

    protected final JTable getTable()
    {
        return table;
    }

    private JTable table;
    private JPopupMenu copyPopupMenu;
    private JMenuItem copyMenuItem;
    private PopupListener copyPopupListener;
}
