// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TabbedApplet.java

package org.jfree.ui.tabbedui;

import java.awt.BorderLayout;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import javax.swing.JApplet;
import javax.swing.JPanel;

// Referenced classes of package org.jfree.ui.tabbedui:
//            AbstractTabbedUI

public class TabbedApplet extends JApplet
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


    public TabbedApplet()
    {
    }

    protected final AbstractTabbedUI getTabbedUI()
    {
        return tabbedUI;
    }

    public void init(AbstractTabbedUI tabbedUI)
    {
        this.tabbedUI = tabbedUI;
        this.tabbedUI.addPropertyChangeListener("jMenuBar", new MenuBarChangeListener());
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());
        panel.add(tabbedUI, "Center");
        setContentPane(panel);
        setJMenuBar(tabbedUI.getJMenuBar());
    }

    private AbstractTabbedUI tabbedUI;
}
