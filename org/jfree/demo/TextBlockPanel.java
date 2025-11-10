// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TextBlockPanel.java

package org.jfree.demo;

import java.awt.*;
import java.awt.geom.Rectangle2D;
import javax.swing.JPanel;
import org.jfree.text.*;

public class TextBlockPanel extends JPanel
{

    public TextBlockPanel(String text, Font font)
    {
        this.text = text;
        this.font = font;
    }

    public Dimension getPreferredSize()
    {
        return PREFERRED_SIZE;
    }

    public Font getFont()
    {
        return font;
    }

    public void setFont(Font font)
    {
        this.font = font;
    }

    public void paintComponent(Graphics g)
    {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D)g;
        Dimension size = getSize();
        Insets insets = getInsets();
        Rectangle2D available = new java.awt.geom.Rectangle2D.Double(insets.left, insets.top, size.getWidth() - (double)insets.left - (double)insets.right, size.getHeight() - (double)insets.top - (double)insets.bottom);
        double x = available.getX();
        double y = available.getY();
        float width = (float)available.getWidth();
        TextBlock block = TextUtilities.createTextBlock(text, font, Color.black, width, new G2TextMeasurer(g2));
        g2.setPaint(Color.black);
        block.draw(g2, (float)x, (float)y, TextBlockAnchor.TOP_LEFT, 0.0F, 0.0F, 0.0D);
    }

    private static final Dimension PREFERRED_SIZE = new Dimension(500, 300);
    private String text;
    private Font font;

}
