// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LCBLayout.java

package org.jfree.layout;

import java.awt.*;
import java.io.Serializable;

public class LCBLayout
    implements LayoutManager, Serializable
{

    public LCBLayout(int maxrows)
    {
        labelGap = 10;
        buttonGap = 6;
        vGap = 2;
        colWidth = new int[3];
        rowHeight = new int[maxrows];
    }

    public Dimension preferredLayoutSize(Container parent)
    {
        Object obj = parent.getTreeLock();
        JVM INSTR monitorenter ;
        Insets insets;
        int totalHeight;
        int totalWidth;
        insets = parent.getInsets();
        int ncomponents = parent.getComponentCount();
        int nrows = ncomponents / 3;
        for(int c = 0; c < 3; c++)
        {
            for(int r = 0; r < nrows; r++)
            {
                Component component = parent.getComponent(r * 3 + c);
                Dimension d = component.getPreferredSize();
                if(colWidth[c] < d.width)
                    colWidth[c] = d.width;
                if(rowHeight[r] < d.height)
                    rowHeight[r] = d.height;
            }

        }

        totalHeight = vGap * (nrows - 1);
        for(int r = 0; r < nrows; r++)
            totalHeight += rowHeight[r];

        totalWidth = colWidth[0] + labelGap + colWidth[1] + buttonGap + colWidth[2];
        return new Dimension(insets.left + insets.right + totalWidth + labelGap + buttonGap, insets.top + insets.bottom + totalHeight + vGap);
        Exception exception;
        exception;
        throw exception;
    }

    public Dimension minimumLayoutSize(Container parent)
    {
        Object obj = parent.getTreeLock();
        JVM INSTR monitorenter ;
        Insets insets;
        int totalHeight;
        int totalWidth;
        insets = parent.getInsets();
        int ncomponents = parent.getComponentCount();
        int nrows = ncomponents / 3;
        for(int c = 0; c < 3; c++)
        {
            for(int r = 0; r < nrows; r++)
            {
                Component component = parent.getComponent(r * 3 + c);
                Dimension d = component.getMinimumSize();
                if(colWidth[c] < d.width)
                    colWidth[c] = d.width;
                if(rowHeight[r] < d.height)
                    rowHeight[r] = d.height;
            }

        }

        totalHeight = vGap * (nrows - 1);
        for(int r = 0; r < nrows; r++)
            totalHeight += rowHeight[r];

        totalWidth = colWidth[0] + labelGap + colWidth[1] + buttonGap + colWidth[2];
        return new Dimension(insets.left + insets.right + totalWidth + labelGap + buttonGap, insets.top + insets.bottom + totalHeight + vGap);
        Exception exception;
        exception;
        throw exception;
    }

    public void layoutContainer(Container parent)
    {
        synchronized(parent.getTreeLock())
        {
            Insets insets = parent.getInsets();
            int ncomponents = parent.getComponentCount();
            int nrows = ncomponents / 3;
            for(int c = 0; c < 3; c++)
            {
                for(int r = 0; r < nrows; r++)
                {
                    Component component = parent.getComponent(r * 3 + c);
                    Dimension d = component.getPreferredSize();
                    if(colWidth[c] < d.width)
                        colWidth[c] = d.width;
                    if(rowHeight[r] < d.height)
                        rowHeight[r] = d.height;
                }

            }

            int totalHeight = vGap * (nrows - 1);
            for(int r = 0; r < nrows; r++)
                totalHeight += rowHeight[r];

            int totalWidth = colWidth[0] + colWidth[1] + colWidth[2];
            int available = parent.getWidth() - insets.left - insets.right - labelGap - buttonGap;
            colWidth[1] = colWidth[1] + (available - totalWidth);
            int x = insets.left;
            for(int c = 0; c < 3; c++)
            {
                int y = insets.top;
                for(int r = 0; r < nrows; r++)
                {
                    int i = r * 3 + c;
                    if(i < ncomponents)
                    {
                        Component component = parent.getComponent(i);
                        Dimension d = component.getPreferredSize();
                        int h = d.height;
                        int adjust = (rowHeight[r] - h) / 2;
                        parent.getComponent(i).setBounds(x, y + adjust, colWidth[c], h);
                    }
                    y = y + rowHeight[r] + vGap;
                }

                x += colWidth[c];
                if(c == 0)
                    x += labelGap;
                if(c == 1)
                    x += buttonGap;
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

    private static final long serialVersionUID = 0xdcdd4ebf3349ae87L;
    private static final int COLUMNS = 3;
    private int colWidth[];
    private int rowHeight[];
    private int labelGap;
    private int buttonGap;
    private int vGap;
}
