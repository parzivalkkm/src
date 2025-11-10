// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PaletteSample.java

package org.jfree.chart.editor;

import java.awt.*;
import java.awt.geom.Line2D;
import javax.swing.*;
import org.jfree.chart.plot.ColorPalette;

/**
 * @deprecated Class PaletteSample is deprecated
 */

public class PaletteSample extends JComponent
    implements ListCellRenderer
{

    public PaletteSample(ColorPalette palette)
    {
        this.palette = palette;
        preferredSize = new Dimension(80, 18);
    }

    public Component getListCellRendererComponent(JList list, Object value, int index, boolean isSelected, boolean cellHasFocus)
    {
        if(value instanceof PaletteSample)
        {
            PaletteSample in = (PaletteSample)value;
            setPalette(in.getPalette());
        }
        return this;
    }

    public ColorPalette getPalette()
    {
        return palette;
    }

    public Dimension getPreferredSize()
    {
        return preferredSize;
    }

    public void paintComponent(Graphics g)
    {
        Graphics2D g2 = (Graphics2D)g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_OFF);
        Dimension size = getSize();
        Insets insets = getInsets();
        double ww = size.getWidth() - (double)insets.left - (double)insets.right;
        double hh = size.getHeight() - (double)insets.top - (double)insets.bottom;
        g2.setStroke(new BasicStroke(1.0F));
        double y1 = insets.top;
        double y2 = y1 + hh;
        double xx = insets.left;
        Line2D line = new java.awt.geom.Line2D.Double();
        int count = 0;
        for(; xx <= (double)insets.left + ww; xx++)
        {
            count++;
            line.setLine(xx, y1, xx, y2);
            g2.setPaint(palette.getColor(count));
            g2.draw(line);
        }

    }

    public void setPalette(ColorPalette palette)
    {
        this.palette = palette;
        repaint();
    }

    private ColorPalette palette;
    private Dimension preferredSize;
}
