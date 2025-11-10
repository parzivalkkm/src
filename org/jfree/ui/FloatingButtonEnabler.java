// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FloatingButtonEnabler.java

package org.jfree.ui;

import java.awt.Container;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.AbstractButton;

public final class FloatingButtonEnabler extends MouseAdapter
{

    private FloatingButtonEnabler()
    {
    }

    public static FloatingButtonEnabler getInstance()
    {
        if(singleton == null)
            singleton = new FloatingButtonEnabler();
        return singleton;
    }

    public void addButton(AbstractButton button)
    {
        button.addMouseListener(this);
        button.setBorderPainted(false);
    }

    public void removeButton(AbstractButton button)
    {
        button.addMouseListener(this);
        button.setBorderPainted(true);
    }

    public void mouseEntered(MouseEvent e)
    {
        if(e.getSource() instanceof AbstractButton)
        {
            AbstractButton button = (AbstractButton)e.getSource();
            if(button.isEnabled())
                button.setBorderPainted(true);
        }
    }

    public void mouseExited(MouseEvent e)
    {
        if(e.getSource() instanceof AbstractButton)
        {
            AbstractButton button = (AbstractButton)e.getSource();
            button.setBorderPainted(false);
            if(button.getParent() != null)
                button.getParent().repaint();
        }
    }

    private static FloatingButtonEnabler singleton;
}
