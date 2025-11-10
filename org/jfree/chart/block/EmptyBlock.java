// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EmptyBlock.java

package org.jfree.chart.block;

import java.awt.Graphics2D;
import java.awt.geom.Rectangle2D;
import java.io.Serializable;
import org.jfree.ui.Size2D;
import org.jfree.util.PublicCloneable;

// Referenced classes of package org.jfree.chart.block:
//            AbstractBlock, Block, RectangleConstraint

public class EmptyBlock extends AbstractBlock
    implements Block, Cloneable, PublicCloneable, Serializable
{

    public EmptyBlock(double width, double height)
    {
        setWidth(width);
        setHeight(height);
    }

    public Size2D arrange(Graphics2D g2, RectangleConstraint constraint)
    {
        Size2D base = new Size2D(calculateTotalWidth(getWidth()), calculateTotalHeight(getHeight()));
        return constraint.calculateConstrainedSize(base);
    }

    public void draw(Graphics2D g2, Rectangle2D area)
    {
        draw(g2, area, null);
    }

    public Object draw(Graphics2D g2, Rectangle2D area, Object params)
    {
        area = trimMargin(area);
        drawBorder(g2, area);
        return null;
    }

    public Object clone()
        throws CloneNotSupportedException
    {
        return super.clone();
    }

    private static final long serialVersionUID = 0xc755912be606f97dL;
}
