// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DrawStringPanel.java

package org.jfree.demo;

import java.awt.*;
import java.awt.geom.Line2D;
import java.awt.geom.Rectangle2D;
import javax.swing.JPanel;
import org.jfree.text.TextUtilities;
import org.jfree.ui.TextAnchor;

public class DrawStringPanel extends JPanel
{

    public DrawStringPanel(String text, boolean rotate)
    {
        this.text = "Hello World";
        anchor = TextAnchor.TOP_LEFT;
        rotationAnchor = TextAnchor.TOP_LEFT;
        font = new Font("Serif", 0, 12);
        this.text = text;
        this.rotate = rotate;
    }

    public Dimension getPreferredSize()
    {
        return PREFERRED_SIZE;
    }

    public void setAnchor(TextAnchor anchor)
    {
        this.anchor = anchor;
    }

    public void setRotationAnchor(TextAnchor anchor)
    {
        rotationAnchor = anchor;
    }

    public void setAngle(double angle)
    {
        this.angle = angle;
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
        double x = available.getCenterX();
        double y = available.getCenterY();
        Line2D line1 = new java.awt.geom.Line2D.Double(x - 2D, y + 2D, x + 2D, y - 2D);
        Line2D line2 = new java.awt.geom.Line2D.Double(x - 2D, y - 2D, x + 2D, y + 2D);
        g2.setPaint(Color.red);
        g2.draw(line1);
        g2.draw(line2);
        g2.setFont(font);
        g2.setPaint(Color.black);
        if(rotate)
            TextUtilities.drawRotatedString(text, g2, (float)x, (float)y, anchor, angle, rotationAnchor);
        else
            TextUtilities.drawAlignedString(text, g2, (float)x, (float)y, anchor);
    }

    private static final Dimension PREFERRED_SIZE = new Dimension(500, 300);
    private boolean rotate;
    private String text;
    private TextAnchor anchor;
    private TextAnchor rotationAnchor;
    private Font font;
    private double angle;

}
