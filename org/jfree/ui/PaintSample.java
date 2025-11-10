// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PaintSample.java

package org.jfree.ui;

import java.awt.*;
import java.awt.geom.Rectangle2D;
import javax.swing.JComponent;

public class PaintSample extends JComponent
{

    public PaintSample(Paint paint)
    {
        this.paint = paint;
        preferredSize = new Dimension(80, 12);
    }

    public Paint getPaint()
    {
        return paint;
    }

    public void setPaint(Paint paint)
    {
        this.paint = paint;
        repaint();
    }

    public Dimension getPreferredSize()
    {
        return preferredSize;
    }

    public void paintComponent(Graphics g)
    {
        Graphics2D g2 = (Graphics2D)g;
        Dimension size = getSize();
        Insets insets = getInsets();
        double xx = insets.left;
        double yy = insets.top;
        double ww = size.getWidth() - (double)insets.left - (double)insets.right - 1.0D;
        double hh = size.getHeight() - (double)insets.top - (double)insets.bottom - 1.0D;
        Rectangle2D area = new java.awt.geom.Rectangle2D.Double(xx, yy, ww, hh);
        g2.setPaint(paint);
        g2.fill(area);
        g2.setPaint(Color.black);
        g2.draw(area);
    }

    private Paint paint;
    private Dimension preferredSize;
}
