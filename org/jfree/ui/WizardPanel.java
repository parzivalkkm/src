// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   WizardPanel.java

package org.jfree.ui;

import java.awt.LayoutManager;
import javax.swing.JPanel;

// Referenced classes of package org.jfree.ui:
//            WizardDialog

public abstract class WizardPanel extends JPanel
{

    protected WizardPanel(LayoutManager layout)
    {
        super(layout);
    }

    public WizardDialog getOwner()
    {
        return owner;
    }

    public void setOwner(WizardDialog owner)
    {
        this.owner = owner;
    }

    public Object getResult()
    {
        return null;
    }

    public abstract void returnFromLaterStep();

    public abstract boolean canRedisplayNextPanel();

    public abstract boolean hasNextPanel();

    public abstract boolean canFinish();

    public abstract WizardPanel getNextPanel();

    private WizardDialog owner;
}
