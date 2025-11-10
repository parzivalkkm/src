// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BevelArrowIcon.java

package org.jfree.ui;

import java.awt.*;
import javax.swing.Icon;
import javax.swing.UIManager;

public class BevelArrowIcon
    implements Icon
{

    public BevelArrowIcon(int direction, boolean isRaisedView, boolean isPressedView)
    {
        if(isRaisedView)
        {
            if(isPressedView)
                init(UIManager.getColor("controlLtHighlight"), UIManager.getColor("controlDkShadow"), UIManager.getColor("controlShadow"), 11, direction);
            else
                init(UIManager.getColor("controlHighlight"), UIManager.getColor("controlShadow"), UIManager.getColor("control"), 11, direction);
        } else
        if(isPressedView)
            init(UIManager.getColor("controlDkShadow"), UIManager.getColor("controlLtHighlight"), UIManager.getColor("controlShadow"), 11, direction);
        else
            init(UIManager.getColor("controlShadow"), UIManager.getColor("controlHighlight"), UIManager.getColor("control"), 11, direction);
    }

    public BevelArrowIcon(Color edge1, Color edge2, Color fill, int size, int direction)
    {
        init(edge1, edge2, fill, size, direction);
    }

    public void paintIcon(Component c, Graphics g, int x, int y)
    {
        switch(direction)
        {
        case 1: // '\001'
            drawDownArrow(g, x, y);
            break;

        case 0: // '\0'
            drawUpArrow(g, x, y);
            break;
        }
    }

    public int getIconWidth()
    {
        return size;
    }

    public int getIconHeight()
    {
        return size;
    }

    private void init(Color edge1, Color edge2, Color fill, int size, int direction)
    {
        this.edge1 = edge1;
        this.edge2 = edge2;
        this.fill = fill;
        this.size = size;
        this.direction = direction;
    }

    private void drawDownArrow(Graphics g, int xo, int yo)
    {
        g.setColor(edge1);
        g.drawLine(xo, yo, (xo + size) - 1, yo);
        g.drawLine(xo, yo + 1, (xo + size) - 3, yo + 1);
        g.setColor(edge2);
        g.drawLine((xo + size) - 2, yo + 1, (xo + size) - 1, yo + 1);
        int x = xo + 1;
        int y = yo + 2;
        for(int dx = size - 6; y + 1 < yo + size; dx -= 2)
        {
            g.setColor(edge1);
            g.drawLine(x, y, x + 1, y);
            g.drawLine(x, y + 1, x + 1, y + 1);
            if(0 < dx)
            {
                g.setColor(fill);
                g.drawLine(x + 2, y, x + 1 + dx, y);
                g.drawLine(x + 2, y + 1, x + 1 + dx, y + 1);
            }
            g.setColor(edge2);
            g.drawLine(x + dx + 2, y, x + dx + 3, y);
            g.drawLine(x + dx + 2, y + 1, x + dx + 3, y + 1);
            x++;
            y += 2;
        }

        g.setColor(edge1);
        g.drawLine(xo + size / 2, (yo + size) - 1, xo + size / 2, (yo + size) - 1);
    }

    private void drawUpArrow(Graphics g, int xo, int yo)
    {
        g.setColor(edge1);
        int x = xo + size / 2;
        g.drawLine(x, yo, x, yo);
        x--;
        int y = yo + 1;
        for(int dx = 0; y + 3 < yo + size; dx += 2)
        {
            g.setColor(edge1);
            g.drawLine(x, y, x + 1, y);
            g.drawLine(x, y + 1, x + 1, y + 1);
            if(0 < dx)
            {
                g.setColor(fill);
                g.drawLine(x + 2, y, x + 1 + dx, y);
                g.drawLine(x + 2, y + 1, x + 1 + dx, y + 1);
            }
            g.setColor(edge2);
            g.drawLine(x + dx + 2, y, x + dx + 3, y);
            g.drawLine(x + dx + 2, y + 1, x + dx + 3, y + 1);
            x--;
            y += 2;
        }

        g.setColor(edge1);
        g.drawLine(xo, (yo + size) - 3, xo + 1, (yo + size) - 3);
        g.setColor(edge2);
        g.drawLine(xo + 2, (yo + size) - 2, (xo + size) - 1, (yo + size) - 2);
        g.drawLine(xo, (yo + size) - 1, xo + size, (yo + size) - 1);
    }

    public static final int UP = 0;
    public static final int DOWN = 1;
    private static final int DEFAULT_SIZE = 11;
    private Color edge1;
    private Color edge2;
    private Color fill;
    private int size;
    private int direction;
}
