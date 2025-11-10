// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ArrowPanel.java

package org.jfree.ui;

import java.awt.*;
import java.awt.geom.Rectangle2D;
import javax.swing.JPanel;

public class ArrowPanel extends JPanel
{

    public ArrowPanel(int type)
    {
        this.type = 0;
        available = new java.awt.geom.Rectangle2D.Float();
        this.type = type;
        setPreferredSize(new Dimension(14, 9));
    }

    public void paintComponent(Graphics g)
    {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D)g;
        Dimension size = getSize();
        Insets insets = getInsets();
        available.setRect(insets.left, insets.top, size.getWidth() - (double)insets.left - (double)insets.right, size.getHeight() - (double)insets.top - (double)insets.bottom);
        g2.translate(insets.left, insets.top);
        g2.fill(getArrow(type));
    }

    private Shape getArrow(int t)
    {
        switch(t)
        {
        case 0: // '\0'
            return getUpArrow();

        case 1: // '\001'
            return getDownArrow();
        }
        return getUpArrow();
    }

    private Shape getUpArrow()
    {
        Polygon result = new Polygon();
        result.addPoint(7, 2);
        result.addPoint(2, 7);
        result.addPoint(12, 7);
        return result;
    }

    private Shape getDownArrow()
    {
        Polygon result = new Polygon();
        result.addPoint(7, 7);
        result.addPoint(2, 2);
        result.addPoint(12, 2);
        return result;
    }

    public static final int UP = 0;
    public static final int DOWN = 1;
    private int type;
    private Rectangle2D available;
}
