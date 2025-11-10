// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TabbedDialog.java

package org.jfree.ui.tabbedui;

import java.awt.*;
import java.awt.event.*;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import javax.swing.*;

// Referenced classes of package org.jfree.ui.tabbedui:
//            AbstractTabbedUI

public class TabbedDialog extends JDialog
{
    private class MenuBarChangeListener
        implements PropertyChangeListener
    {

        public void propertyChange(PropertyChangeEvent evt)
        {
            if(evt.getPropertyName().equals("jMenuBar"))
                setJMenuBar(getTabbedUI().getJMenuBar());
        }

        public MenuBarChangeListener()
        {
        }
    }


    public TabbedDialog()
    {
    }

    public TabbedDialog(Dialog owner)
    {
        super(owner);
    }

    public TabbedDialog(Dialog owner, boolean modal)
    {
        super(owner, modal);
    }

    public TabbedDialog(Dialog owner, String title)
    {
        super(owner, title);
    }

    public TabbedDialog(Dialog owner, String title, boolean modal)
    {
        super(owner, title, modal);
    }

    public TabbedDialog(Frame owner)
    {
        super(owner);
    }

    public TabbedDialog(Frame owner, boolean modal)
    {
        super(owner, modal);
    }

    public TabbedDialog(Frame owner, String title)
    {
        super(owner, title);
    }

    public TabbedDialog(Frame owner, String title, boolean modal)
    {
        super(owner, title, modal);
    }

    protected final AbstractTabbedUI getTabbedUI()
    {
        return tabbedUI;
    }

    public void init(AbstractTabbedUI tabbedUI)
    {
        this.tabbedUI = tabbedUI;
        this.tabbedUI.addPropertyChangeListener("jMenuBar", new MenuBarChangeListener());
        addWindowListener(new WindowAdapter() {

            public void windowClosing(WindowEvent e)
            {
                getTabbedUI().getCloseAction().actionPerformed(new ActionEvent(this, 1001, null, 0));
            }

        }
);
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());
        panel.add(tabbedUI, "Center");
        setContentPane(panel);
        setJMenuBar(tabbedUI.getJMenuBar());
    }

    private AbstractTabbedUI tabbedUI;
}
