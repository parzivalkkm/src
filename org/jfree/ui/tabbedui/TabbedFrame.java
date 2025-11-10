// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TabbedFrame.java

package org.jfree.ui.tabbedui;

import java.awt.BorderLayout;
import java.awt.event.*;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import javax.swing.*;

// Referenced classes of package org.jfree.ui.tabbedui:
//            AbstractTabbedUI

public class TabbedFrame extends JFrame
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


    public TabbedFrame()
    {
    }

    public TabbedFrame(String title)
    {
        super(title);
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
