// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DrawablePanel.java

package org.jfree.ui;

import java.awt.*;
import java.awt.geom.Rectangle2D;
import javax.swing.JPanel;

// Referenced classes of package org.jfree.ui:
//            ExtendedDrawable, Drawable

public class DrawablePanel extends JPanel
{

    public DrawablePanel()
    {
        setOpaque(false);
    }

    public Drawable getDrawable()
    {
        return drawable;
    }

    public void setDrawable(Drawable drawable)
    {
        this.drawable = drawable;
        revalidate();
        repaint();
    }

    public Dimension getPreferredSize()
    {
        if(drawable instanceof ExtendedDrawable)
        {
            ExtendedDrawable ed = (ExtendedDrawable)drawable;
            return ed.getPreferredSize();
        } else
        {
            return super.getPreferredSize();
        }
    }

    public Dimension getMinimumSize()
    {
        if(drawable instanceof ExtendedDrawable)
        {
            ExtendedDrawable ed = (ExtendedDrawable)drawable;
            return ed.getPreferredSize();
        } else
        {
            return super.getMinimumSize();
        }
    }

    public boolean isOpaque()
    {
        if(drawable == null)
            return false;
        else
            return super.isOpaque();
    }

    protected void paintComponent(Graphics g)
    {
        super.paintComponent(g);
        if(drawable == null)
        {
            return;
        } else
        {
            Graphics2D g2 = (Graphics2D)g.create(0, 0, getWidth(), getHeight());
            drawable.draw(g2, new java.awt.geom.Rectangle2D.Double(0.0D, 0.0D, getWidth(), getHeight()));
            g2.dispose();
            return;
        }
    }

    private Drawable drawable;
}
