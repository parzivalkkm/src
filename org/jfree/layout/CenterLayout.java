// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CenterLayout.java

package org.jfree.layout;

import java.awt.*;
import java.io.Serializable;

public class CenterLayout
    implements LayoutManager, Serializable
{

    public CenterLayout()
    {
    }

    public Dimension preferredLayoutSize(Container parent)
    {
        Object obj = parent.getTreeLock();
        JVM INSTR monitorenter ;
        Insets insets;
        Dimension d;
        insets = parent.getInsets();
        if(parent.getComponentCount() <= 0)
            break MISSING_BLOCK_LABEL_75;
        Component component = parent.getComponent(0);
        d = component.getPreferredSize();
        return new Dimension((int)d.getWidth() + insets.left + insets.right, (int)d.getHeight() + insets.top + insets.bottom);
        new Dimension(insets.left + insets.right, insets.top + insets.bottom);
        obj;
        JVM INSTR monitorexit ;
        return;
        Exception exception;
        exception;
        throw exception;
    }

    public Dimension minimumLayoutSize(Container parent)
    {
        Object obj = parent.getTreeLock();
        JVM INSTR monitorenter ;
        Insets insets;
        Dimension d;
        insets = parent.getInsets();
        if(parent.getComponentCount() <= 0)
            break MISSING_BLOCK_LABEL_73;
        Component component = parent.getComponent(0);
        d = component.getMinimumSize();
        return new Dimension(d.width + insets.left + insets.right, d.height + insets.top + insets.bottom);
        new Dimension(insets.left + insets.right, insets.top + insets.bottom);
        obj;
        JVM INSTR monitorexit ;
        return;
        Exception exception;
        exception;
        throw exception;
    }

    public void layoutContainer(Container parent)
    {
        synchronized(parent.getTreeLock())
        {
            if(parent.getComponentCount() > 0)
            {
                Insets insets = parent.getInsets();
                Dimension parentSize = parent.getSize();
                Component component = parent.getComponent(0);
                Dimension componentSize = component.getPreferredSize();
                int xx = insets.left + Math.max((parentSize.width - insets.left - insets.right - componentSize.width) / 2, 0);
                int yy = insets.top + Math.max((parentSize.height - insets.top - insets.bottom - componentSize.height) / 2, 0);
                component.setBounds(xx, yy, componentSize.width, componentSize.height);
            }
        }
    }

    public void addLayoutComponent(Component component)
    {
    }

    public void removeLayoutComponent(Component component)
    {
    }

    public void addLayoutComponent(String s, Component component)
    {
    }

    public void removeLayoutComponent(String s, Component component)
    {
    }

    private static final long serialVersionUID = 0x6835ba0cadca002L;
}
