// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StrokeSample.java

package org.jfree.ui;

import java.awt.*;
import java.awt.geom.*;
import javax.swing.*;

public class StrokeSample extends JComponent
    implements ListCellRenderer
{

    public StrokeSample(Stroke stroke)
    {
        this.stroke = stroke;
        preferredSize = new Dimension(80, 18);
        setPreferredSize(preferredSize);
    }

    public Stroke getStroke()
    {
        return stroke;
    }

    public void setStroke(Stroke stroke)
    {
        this.stroke = stroke;
        repaint();
    }

    public Dimension getPreferredSize()
    {
        return preferredSize;
    }

    public void paintComponent(Graphics g)
    {
        Graphics2D g2 = (Graphics2D)g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        Dimension size = getSize();
        Insets insets = getInsets();
        double xx = insets.left;
        double yy = insets.top;
        double ww = size.getWidth() - (double)insets.left - (double)insets.right;
        double hh = size.getHeight() - (double)insets.top - (double)insets.bottom;
        Point2D one = new java.awt.geom.Point2D.Double(xx + 6D, yy + hh / 2D);
        Point2D two = new java.awt.geom.Point2D.Double((xx + ww) - 6D, yy + hh / 2D);
        Ellipse2D circle1 = new java.awt.geom.Ellipse2D.Double(one.getX() - 5D, one.getY() - 5D, 10D, 10D);
        Ellipse2D circle2 = new java.awt.geom.Ellipse2D.Double(two.getX() - 6D, two.getY() - 5D, 10D, 10D);
        g2.draw(circle1);
        g2.fill(circle1);
        g2.draw(circle2);
        g2.fill(circle2);
        Line2D line = new java.awt.geom.Line2D.Double(one, two);
        if(stroke != null)
        {
            g2.setStroke(stroke);
            g2.draw(line);
        }
    }

    public Component getListCellRendererComponent(JList list, Object value, int index, boolean isSelected, boolean cellHasFocus)
    {
        if(value instanceof Stroke)
            setStroke((Stroke)value);
        else
            setStroke(null);
        return this;
    }

    private Stroke stroke;
    private Dimension preferredSize;
}
