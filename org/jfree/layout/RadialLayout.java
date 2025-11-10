// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RadialLayout.java

package org.jfree.layout;

import java.awt.*;
import java.io.Serializable;

public class RadialLayout
    implements LayoutManager, Serializable
{

    public RadialLayout()
    {
        minWidth = 0;
        minHeight = 0;
        maxCompWidth = 0;
        maxCompHeight = 0;
        preferredWidth = 0;
        preferredHeight = 0;
        sizeUnknown = true;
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

    private void setSizes(Container parent)
    {
        int nComps = parent.getComponentCount();
        preferredWidth = 0;
        preferredHeight = 0;
        minWidth = 0;
        minHeight = 0;
        for(int i = 0; i < nComps; i++)
        {
            Component c = parent.getComponent(i);
            if(!c.isVisible())
                continue;
            Dimension d = c.getPreferredSize();
            if(maxCompWidth < d.width)
                maxCompWidth = d.width;
            if(maxCompHeight < d.height)
                maxCompHeight = d.height;
            preferredWidth += d.width;
            preferredHeight += d.height;
        }

        preferredWidth = preferredWidth / 2;
        preferredHeight = preferredHeight / 2;
        minWidth = preferredWidth;
        minHeight = preferredHeight;
    }

    public Dimension preferredLayoutSize(Container parent)
    {
        Dimension dim = new Dimension(0, 0);
        setSizes(parent);
        Insets insets = parent.getInsets();
        dim.width = preferredWidth + insets.left + insets.right;
        dim.height = preferredHeight + insets.top + insets.bottom;
        sizeUnknown = false;
        return dim;
    }

    public Dimension minimumLayoutSize(Container parent)
    {
        Dimension dim = new Dimension(0, 0);
        Insets insets = parent.getInsets();
        dim.width = minWidth + insets.left + insets.right;
        dim.height = minHeight + insets.top + insets.bottom;
        sizeUnknown = false;
        return dim;
    }

    public void layoutContainer(Container parent)
    {
        Insets insets = parent.getInsets();
        int maxWidth = parent.getSize().width - (insets.left + insets.right);
        int maxHeight = parent.getSize().height - (insets.top + insets.bottom);
        int nComps = parent.getComponentCount();
        int x = 0;
        int y = 0;
        if(sizeUnknown)
            setSizes(parent);
        if(nComps < 2)
        {
            Component c = parent.getComponent(0);
            if(c.isVisible())
            {
                Dimension d = c.getPreferredSize();
                c.setBounds(x, y, d.width, d.height);
            }
        } else
        {
            double radialCurrent = Math.toRadians(90D);
            double radialIncrement = 6.2831853071795862D / (double)nComps;
            int midX = maxWidth / 2;
            int midY = maxHeight / 2;
            int a = midX - maxCompWidth;
            int b = midY - maxCompHeight;
            for(int i = 0; i < nComps; i++)
            {
                Component c = parent.getComponent(i);
                if(c.isVisible())
                {
                    Dimension d = c.getPreferredSize();
                    x = (int)(((double)midX - (double)a * Math.cos(radialCurrent) - d.getWidth() / 2D) + (double)insets.left);
                    y = (int)(((double)midY - (double)b * Math.sin(radialCurrent) - d.getHeight() / 2D) + (double)insets.top);
                    c.setBounds(x, y, d.width, d.height);
                }
                radialCurrent += radialIncrement;
            }

        }
    }

    public String toString()
    {
        return getClass().getName();
    }

    public static void main(String args[])
        throws Exception
    {
        Frame frame = new Frame();
        Panel panel = new Panel();
        panel.setLayout(new RadialLayout());
        panel.add(new Checkbox("One"));
        panel.add(new Checkbox("Two"));
        panel.add(new Checkbox("Three"));
        panel.add(new Checkbox("Four"));
        panel.add(new Checkbox("Five"));
        panel.add(new Checkbox("One"));
        panel.add(new Checkbox("Two"));
        panel.add(new Checkbox("Three"));
        panel.add(new Checkbox("Four"));
        panel.add(new Checkbox("Five"));
        frame.add(panel);
        frame.setSize(300, 500);
        frame.setVisible(true);
    }

    private static final long serialVersionUID = 0x96c6c490257dcb72L;
    private int minWidth;
    private int minHeight;
    private int maxCompWidth;
    private int maxCompHeight;
    private int preferredWidth;
    private int preferredHeight;
    private boolean sizeUnknown;
}
