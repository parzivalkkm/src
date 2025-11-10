// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ColumnArrangement.java

package org.jfree.chart.block;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import org.jfree.data.Range;
import org.jfree.ui.HorizontalAlignment;
import org.jfree.ui.Size2D;
import org.jfree.ui.VerticalAlignment;

// Referenced classes of package org.jfree.chart.block:
//            Block, Arrangement, RectangleConstraint, LengthConstraintType, 
//            BlockContainer

public class ColumnArrangement
    implements Arrangement, Serializable
{

    public ColumnArrangement()
    {
    }

    public ColumnArrangement(HorizontalAlignment hAlign, VerticalAlignment vAlign, double hGap, double vGap)
    {
        horizontalAlignment = hAlign;
        verticalAlignment = vAlign;
        horizontalGap = hGap;
        verticalGap = vGap;
    }

    public void add(Block block1, Object obj)
    {
    }

    public Size2D arrange(BlockContainer container, java.awt.Graphics2D g2, RectangleConstraint constraint)
    {
        LengthConstraintType w = constraint.getWidthConstraintType();
        LengthConstraintType h = constraint.getHeightConstraintType();
        if(w == LengthConstraintType.NONE)
        {
            if(h == LengthConstraintType.NONE)
                return arrangeNN(container, g2);
            if(h == LengthConstraintType.FIXED)
                throw new RuntimeException("Not implemented.");
            if(h == LengthConstraintType.RANGE)
                throw new RuntimeException("Not implemented.");
        } else
        if(w == LengthConstraintType.FIXED)
        {
            if(h == LengthConstraintType.NONE)
                throw new RuntimeException("Not implemented.");
            if(h == LengthConstraintType.FIXED)
                return arrangeFF(container, g2, constraint);
            if(h == LengthConstraintType.RANGE)
                throw new RuntimeException("Not implemented.");
        } else
        if(w == LengthConstraintType.RANGE)
        {
            if(h == LengthConstraintType.NONE)
                throw new RuntimeException("Not implemented.");
            if(h == LengthConstraintType.FIXED)
                return arrangeRF(container, g2, constraint);
            if(h == LengthConstraintType.RANGE)
                return arrangeRR(container, g2, constraint);
        }
        return new Size2D();
    }

    protected Size2D arrangeFF(BlockContainer container, java.awt.Graphics2D g2, RectangleConstraint constraint)
    {
        return arrangeNF(container, g2, constraint);
    }

    protected Size2D arrangeNF(BlockContainer container, java.awt.Graphics2D g2, RectangleConstraint constraint)
    {
        List blocks = container.getBlocks();
        double height = constraint.getHeight();
        if(height <= 0.0D)
            height = (1.0D / 0.0D);
        double x = 0.0D;
        double y = 0.0D;
        double maxWidth = 0.0D;
        List itemsInColumn = new ArrayList();
        for(int i = 0; i < blocks.size(); i++)
        {
            Block block = (Block)blocks.get(i);
            Size2D size = block.arrange(g2, RectangleConstraint.NONE);
            if(y + size.height <= height)
            {
                itemsInColumn.add(block);
                block.setBounds(new java.awt.geom.Rectangle2D.Double(x, y, size.width, size.height));
                y = y + size.height + verticalGap;
                maxWidth = Math.max(maxWidth, size.width);
                continue;
            }
            if(itemsInColumn.isEmpty())
            {
                block.setBounds(new java.awt.geom.Rectangle2D.Double(x, y, size.width, Math.min(size.height, height - y)));
                y = 0.0D;
                x = x + size.width + horizontalGap;
            } else
            {
                itemsInColumn.clear();
                x = x + maxWidth + horizontalGap;
                y = 0.0D;
                maxWidth = size.width;
                block.setBounds(new java.awt.geom.Rectangle2D.Double(x, y, size.width, Math.min(size.height, height)));
                y = size.height + verticalGap;
                itemsInColumn.add(block);
            }
        }

        return new Size2D(x + maxWidth, constraint.getHeight());
    }

    protected Size2D arrangeRR(BlockContainer container, java.awt.Graphics2D g2, RectangleConstraint constraint)
    {
        Size2D s1 = arrangeNN(container, g2);
        if(constraint.getHeightRange().contains(s1.height))
        {
            return s1;
        } else
        {
            RectangleConstraint c = constraint.toFixedHeight(constraint.getHeightRange().getUpperBound());
            return arrangeRF(container, g2, c);
        }
    }

    protected Size2D arrangeRF(BlockContainer container, java.awt.Graphics2D g2, RectangleConstraint constraint)
    {
        Size2D s = arrangeNF(container, g2, constraint);
        if(constraint.getWidthRange().contains(s.width))
        {
            return s;
        } else
        {
            RectangleConstraint c = constraint.toFixedWidth(constraint.getWidthRange().constrain(s.getWidth()));
            return arrangeFF(container, g2, c);
        }
    }

    protected Size2D arrangeNN(BlockContainer container, java.awt.Graphics2D g2)
    {
        double y = 0.0D;
        double height = 0.0D;
        double maxWidth = 0.0D;
        List blocks = container.getBlocks();
        int blockCount = blocks.size();
        if(blockCount > 0)
        {
            Size2D sizes[] = new Size2D[blocks.size()];
            for(int i = 0; i < blocks.size(); i++)
            {
                Block block = (Block)blocks.get(i);
                sizes[i] = block.arrange(g2, RectangleConstraint.NONE);
                height += sizes[i].getHeight();
                maxWidth = Math.max(sizes[i].width, maxWidth);
                block.setBounds(new java.awt.geom.Rectangle2D.Double(0.0D, y, sizes[i].width, sizes[i].height));
                y = y + sizes[i].height + verticalGap;
            }

            if(blockCount > 1)
                height += verticalGap * (double)(blockCount - 1);
            if(horizontalAlignment != HorizontalAlignment.LEFT)
            {
                for(int i = 0; i < blocks.size(); i++)
                    if(horizontalAlignment != HorizontalAlignment.CENTER)
                        if(horizontalAlignment != HorizontalAlignment.RIGHT);

            }
        }
        return new Size2D(maxWidth, height);
    }

    public void clear()
    {
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof ColumnArrangement))
            return false;
        ColumnArrangement that = (ColumnArrangement)obj;
        if(horizontalAlignment != that.horizontalAlignment)
            return false;
        if(verticalAlignment != that.verticalAlignment)
            return false;
        if(horizontalGap != that.horizontalGap)
            return false;
        return verticalGap == that.verticalGap;
    }

    private static final long serialVersionUID = 0xb63bf25641a0a7cdL;
    private HorizontalAlignment horizontalAlignment;
    private VerticalAlignment verticalAlignment;
    private double horizontalGap;
    private double verticalGap;
}
