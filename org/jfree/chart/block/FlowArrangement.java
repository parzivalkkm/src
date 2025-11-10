// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FlowArrangement.java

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

public class FlowArrangement
    implements Arrangement, Serializable
{

    public FlowArrangement()
    {
        this(HorizontalAlignment.CENTER, VerticalAlignment.CENTER, 2D, 2D);
    }

    public FlowArrangement(HorizontalAlignment hAlign, VerticalAlignment vAlign, double hGap, double vGap)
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
                return arrangeNF(container, g2, constraint);
            if(h == LengthConstraintType.RANGE)
                throw new RuntimeException("Not implemented.");
        } else
        if(w == LengthConstraintType.FIXED)
        {
            if(h == LengthConstraintType.NONE)
                return arrangeFN(container, g2, constraint);
            if(h == LengthConstraintType.FIXED)
                return arrangeFF(container, g2, constraint);
            if(h == LengthConstraintType.RANGE)
                return arrangeFR(container, g2, constraint);
        } else
        if(w == LengthConstraintType.RANGE)
        {
            if(h == LengthConstraintType.NONE)
                return arrangeRN(container, g2, constraint);
            if(h == LengthConstraintType.FIXED)
                return arrangeRF(container, g2, constraint);
            if(h == LengthConstraintType.RANGE)
                return arrangeRR(container, g2, constraint);
        }
        throw new RuntimeException("Unrecognised constraint type.");
    }

    protected Size2D arrangeFN(BlockContainer container, java.awt.Graphics2D g2, RectangleConstraint constraint)
    {
        List blocks = container.getBlocks();
        double width = constraint.getWidth();
        double x = 0.0D;
        double y = 0.0D;
        double maxHeight = 0.0D;
        List itemsInRow = new ArrayList();
        for(int i = 0; i < blocks.size(); i++)
        {
            Block block = (Block)blocks.get(i);
            Size2D size = block.arrange(g2, RectangleConstraint.NONE);
            if(x + size.width <= width)
            {
                itemsInRow.add(block);
                block.setBounds(new java.awt.geom.Rectangle2D.Double(x, y, size.width, size.height));
                x = x + size.width + horizontalGap;
                maxHeight = Math.max(maxHeight, size.height);
                continue;
            }
            if(itemsInRow.isEmpty())
            {
                block.setBounds(new java.awt.geom.Rectangle2D.Double(x, y, Math.min(size.width, width - x), size.height));
                x = 0.0D;
                y = y + size.height + verticalGap;
            } else
            {
                itemsInRow.clear();
                x = 0.0D;
                y = y + maxHeight + verticalGap;
                maxHeight = size.height;
                block.setBounds(new java.awt.geom.Rectangle2D.Double(x, y, Math.min(size.width, width), size.height));
                x = size.width + horizontalGap;
                itemsInRow.add(block);
            }
        }

        return new Size2D(constraint.getWidth(), y + maxHeight);
    }

    protected Size2D arrangeFR(BlockContainer container, java.awt.Graphics2D g2, RectangleConstraint constraint)
    {
        Size2D s = arrangeFN(container, g2, constraint);
        if(constraint.getHeightRange().contains(s.height))
        {
            return s;
        } else
        {
            RectangleConstraint c = constraint.toFixedHeight(constraint.getHeightRange().constrain(s.getHeight()));
            return arrangeFF(container, g2, c);
        }
    }

    protected Size2D arrangeFF(BlockContainer container, java.awt.Graphics2D g2, RectangleConstraint constraint)
    {
        return arrangeFN(container, g2, constraint);
    }

    protected Size2D arrangeRR(BlockContainer container, java.awt.Graphics2D g2, RectangleConstraint constraint)
    {
        Size2D s1 = arrangeNN(container, g2);
        if(constraint.getWidthRange().contains(s1.width))
        {
            return s1;
        } else
        {
            RectangleConstraint c = constraint.toFixedWidth(constraint.getWidthRange().getUpperBound());
            return arrangeFR(container, g2, c);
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

    protected Size2D arrangeRN(BlockContainer container, java.awt.Graphics2D g2, RectangleConstraint constraint)
    {
        Size2D s1 = arrangeNN(container, g2);
        if(constraint.getWidthRange().contains(s1.width))
        {
            return s1;
        } else
        {
            RectangleConstraint c = constraint.toFixedWidth(constraint.getWidthRange().getUpperBound());
            return arrangeFN(container, g2, c);
        }
    }

    protected Size2D arrangeNN(BlockContainer container, java.awt.Graphics2D g2)
    {
        double x = 0.0D;
        double width = 0.0D;
        double maxHeight = 0.0D;
        List blocks = container.getBlocks();
        int blockCount = blocks.size();
        if(blockCount > 0)
        {
            Size2D sizes[] = new Size2D[blocks.size()];
            for(int i = 0; i < blocks.size(); i++)
            {
                Block block = (Block)blocks.get(i);
                sizes[i] = block.arrange(g2, RectangleConstraint.NONE);
                width += sizes[i].getWidth();
                maxHeight = Math.max(sizes[i].height, maxHeight);
                block.setBounds(new java.awt.geom.Rectangle2D.Double(x, 0.0D, sizes[i].width, sizes[i].height));
                x = x + sizes[i].width + horizontalGap;
            }

            if(blockCount > 1)
                width += horizontalGap * (double)(blockCount - 1);
            if(verticalAlignment != VerticalAlignment.TOP)
            {
                for(int i = 0; i < blocks.size(); i++)
                    if(verticalAlignment != VerticalAlignment.CENTER)
                        if(verticalAlignment != VerticalAlignment.BOTTOM);

            }
        }
        return new Size2D(width, maxHeight);
    }

    protected Size2D arrangeNF(BlockContainer container, java.awt.Graphics2D g2, RectangleConstraint constraint)
    {
        return arrangeNN(container, g2);
    }

    public void clear()
    {
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof FlowArrangement))
            return false;
        FlowArrangement that = (FlowArrangement)obj;
        if(horizontalAlignment != that.horizontalAlignment)
            return false;
        if(verticalAlignment != that.verticalAlignment)
            return false;
        if(horizontalGap != that.horizontalGap)
            return false;
        return verticalGap == that.verticalGap;
    }

    private static final long serialVersionUID = 0x3f0e39ac1ee0c328L;
    private HorizontalAlignment horizontalAlignment;
    private VerticalAlignment verticalAlignment;
    private double horizontalGap;
    private double verticalGap;
}
