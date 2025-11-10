// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RootPanel.java

package org.jfree.ui.tabbedui;

import javax.swing.JComponent;

// Referenced classes of package org.jfree.ui.tabbedui:
//            RootEditor

public abstract class RootPanel extends JComponent
    implements RootEditor
{

    public RootPanel()
    {
    }

    public final boolean isActive()
    {
        return active;
    }

    protected void panelActivated()
    {
    }

    protected void panelDeactivated()
    {
    }

    public final void setActive(boolean active)
    {
        if(this.active == active)
            return;
        this.active = active;
        if(active)
            panelActivated();
        else
            panelDeactivated();
    }

    public JComponent getMainPanel()
    {
        return this;
    }

    public JComponent getToolbar()
    {
        return null;
    }

    private boolean active;
}
