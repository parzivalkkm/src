// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   VerticalLayout.java

package org.jfree.ui.tabbedui;

import java.awt.*;

public class VerticalLayout
    implements LayoutManager
{

    public VerticalLayout()
    {
        this(true);
    }

    public VerticalLayout(boolean useParent)
    {
        useSizeFromParent = useParent;
    }

    public void addLayoutComponent(String s, Component component)
    {
    }

    public void removeLayoutComponent(Component component)
    {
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
        height = ins.top + ins.bottom;
        width = ins.left + ins.right;
        for(int i = 0; i < comps.length; i++)
        {
            if(!comps[i].isVisible())
                continue;
            Dimension pref = comps[i].getPreferredSize();
            height += pref.height;
            if(pref.width > width)
                width = pref.width;
        }

        return new Dimension(width + ins.left + ins.right, height + ins.top + ins.bottom);
        Exception exception;
        exception;
        throw exception;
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
        height = ins.top + ins.bottom;
        width = ins.left + ins.right;
        for(int i = 0; i < comps.length; i++)
        {
            if(!comps[i].isVisible())
                continue;
            Dimension min = comps[i].getMinimumSize();
            height += min.height;
            if(min.width > width)
                width = min.width;
        }

        return new Dimension(width + ins.left + ins.right, height + ins.top + ins.bottom);
        Exception exception;
        exception;
        throw exception;
    }

    public boolean isUseSizeFromParent()
    {
        return useSizeFromParent;
    }

    public void layoutContainer(Container parent)
    {
        synchronized(parent.getTreeLock())
        {
            Insets ins = parent.getInsets();
            int insHorizontal = ins.left + ins.right;
            int width;
            if(isUseSizeFromParent())
            {
                Rectangle bounds = parent.getBounds();
                width = bounds.width - insHorizontal;
            } else
            {
                width = preferredLayoutSize(parent).width - insHorizontal;
            }
            Component comps[] = parent.getComponents();
            int y = ins.top;
            for(int i = 0; i < comps.length; i++)
            {
                Component c = comps[i];
                if(c.isVisible())
                {
                    Dimension dim = c.getPreferredSize();
                    c.setBounds(ins.left, y, width, dim.height);
                    y += dim.height;
                }
            }

        }
    }

    private final boolean useSizeFromParent;
}
