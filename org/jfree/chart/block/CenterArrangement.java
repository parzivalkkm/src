// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CenterArrangement.java

package org.jfree.chart.block;

import java.io.Serializable;
import java.util.List;
import org.jfree.data.Range;
import org.jfree.ui.Size2D;

// Referenced classes of package org.jfree.chart.block:
//            Block, Arrangement, RectangleConstraint, LengthConstraintType, 
//            BlockContainer

public class CenterArrangement
    implements Arrangement, Serializable
{

    public CenterArrangement()
    {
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
                return arrangeFN(container, g2, constraint);
            if(h == LengthConstraintType.FIXED)
                throw new RuntimeException("Not implemented.");
            if(h == LengthConstraintType.RANGE)
                throw new RuntimeException("Not implemented.");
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
        throw new IllegalArgumentException("Unknown LengthConstraintType.");
    }

    protected Size2D arrangeFN(BlockContainer container, java.awt.Graphics2D g2, RectangleConstraint constraint)
    {
        List blocks = container.getBlocks();
        Block b = (Block)blocks.get(0);
        Size2D s = b.arrange(g2, RectangleConstraint.NONE);
        double width = constraint.getWidth();
        java.awt.geom.Rectangle2D bounds = new java.awt.geom.Rectangle2D.Double((width - s.width) / 2D, 0.0D, s.width, s.height);
        b.setBounds(bounds);
        return new Size2D((width - s.width) / 2D, s.height);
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
        List blocks = container.getBlocks();
        Block b = (Block)blocks.get(0);
        Size2D s = b.arrange(g2, RectangleConstraint.NONE);
        b.setBounds(new java.awt.geom.Rectangle2D.Double(0.0D, 0.0D, s.width, s.height));
        return new Size2D(s.width, s.height);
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
        return obj instanceof CenterArrangement;
    }

    private static final long serialVersionUID = 0xfb18cc1c3577eaa1L;
}
