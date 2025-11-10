// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   OverlayLayout.java

package org.jfree.ui;

import java.awt.*;

public final class OverlayLayout
    implements LayoutManager
{

    public OverlayLayout(boolean ignoreInvisible)
    {
        this.ignoreInvisible = ignoreInvisible;
    }

    public OverlayLayout()
    {
    }

    public void addLayoutComponent(String s, Component component)
    {
    }

    public void removeLayoutComponent(Component component)
    {
    }

    public void layoutContainer(Container parent)
    {
        synchronized(parent.getTreeLock())
        {
            Insets ins = parent.getInsets();
            Rectangle bounds = parent.getBounds();
            int width = bounds.width - ins.left - ins.right;
            int height = bounds.height - ins.top - ins.bottom;
            Component comps[] = parent.getComponents();
            for(int i = 0; i < comps.length; i++)
            {
                Component c = comps[i];
                if(comps[i].isVisible() || !ignoreInvisible)
                    c.setBounds(ins.left, ins.top, width, height);
            }

        }
    }

    public Dimension minimumLayoutSize(Container parent)
    {
        Object obj = parent.getTreeLock();
        JVM INSTR monitorenter ;
        Insets ins;
        int height;
        int width;
        ins = parent.getInsets();
        Component comps[] = parent.getComponents();
        height = 0;
        width = 0;
        for(int i = 0; i < comps.length; i++)
        {
            if(!comps[i].isVisible() && ignoreInvisible)
                continue;
            Dimension pref = comps[i].getMinimumSize();
            if(pref.height > height)
                height = pref.height;
            if(pref.width > width)
                width = pref.width;
        }

        return new Dimension(width + ins.left + ins.right, height + ins.top + ins.bottom);
        Exception exception;
        exception;
        throw exception;
    }

    public Dimension preferredLayoutSize(Container parent)
    {
        Object obj = parent.getTreeLock();
        JVM INSTR monitorenter ;
        Insets ins;
        int height;
        int width;
        ins = parent.getInsets();
        Component comps[] = parent.getComponents();
        height = 0;
        width = 0;
        for(int i = 0; i < comps.length; i++)
        {
            if(!comps[i].isVisible() && ignoreInvisible)
                continue;
            Dimension pref = comps[i].getPreferredSize();
            if(pref.height > height)
                height = pref.height;
            if(pref.width > width)
                width = pref.width;
        }

        return new Dimension(width + ins.left + ins.right, height + ins.top + ins.bottom);
        Exception exception;
        exception;
        throw exception;
    }

    private boolean ignoreInvisible;
}
