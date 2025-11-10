// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BlockContainer.java

package org.jfree.chart.block;

import java.awt.Graphics2D;
import java.awt.geom.Rectangle2D;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import org.jfree.chart.entity.StandardEntityCollection;
import org.jfree.ui.Size2D;
import org.jfree.util.PublicCloneable;

// Referenced classes of package org.jfree.chart.block:
//            AbstractBlock, BorderArrangement, EntityBlockParams, Block, 
//            EntityBlockResult, BlockResult, Arrangement, RectangleConstraint

public class BlockContainer extends AbstractBlock
    implements Block, Cloneable, PublicCloneable, Serializable
{

    public BlockContainer()
    {
        this(((Arrangement) (new BorderArrangement())));
    }

    public BlockContainer(Arrangement arrangement)
    {
        if(arrangement == null)
        {
            throw new IllegalArgumentException("Null 'arrangement' argument.");
        } else
        {
            this.arrangement = arrangement;
            blocks = new ArrayList();
            return;
        }
    }

    public Arrangement getArrangement()
    {
        return arrangement;
    }

    public void setArrangement(Arrangement arrangement)
    {
        if(arrangement == null)
        {
            throw new IllegalArgumentException("Null 'arrangement' argument.");
        } else
        {
            this.arrangement = arrangement;
            return;
        }
    }

    public boolean isEmpty()
    {
        return blocks.isEmpty();
    }

    public java.util.List getBlocks()
    {
        return Collections.unmodifiableList(blocks);
    }

    public void add(Block block)
    {
        add(block, null);
    }

    public void add(Block block, Object key)
    {
        blocks.add(block);
        arrangement.add(block, key);
    }

    public void clear()
    {
        blocks.clear();
        arrangement.clear();
    }

    public Size2D arrange(Graphics2D g2, RectangleConstraint constraint)
    {
        return arrangement.arrange(this, g2, constraint);
    }

    public void draw(Graphics2D g2, Rectangle2D area)
    {
        draw(g2, area, null);
    }

    public Object draw(Graphics2D g2, Rectangle2D area, Object params)
    {
        EntityBlockParams ebp = null;
        StandardEntityCollection sec = null;
        if(params instanceof EntityBlockParams)
        {
            ebp = (EntityBlockParams)params;
            if(ebp.getGenerateEntities())
                sec = new StandardEntityCollection();
        }
        Rectangle2D contentArea = (Rectangle2D)area.clone();
        contentArea = trimMargin(contentArea);
        drawBorder(g2, contentArea);
        contentArea = trimBorder(contentArea);
        contentArea = trimPadding(contentArea);
        Iterator iterator = blocks.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Block block = (Block)iterator.next();
            Rectangle2D bounds = block.getBounds();
            Rectangle2D drawArea = new java.awt.geom.Rectangle2D.Double(bounds.getX() + area.getX(), bounds.getY() + area.getY(), bounds.getWidth(), bounds.getHeight());
            Object r = block.draw(g2, drawArea, params);
            if(sec != null && (r instanceof EntityBlockResult))
            {
                EntityBlockResult ebr = (EntityBlockResult)r;
                org.jfree.chart.entity.EntityCollection ec = ebr.getEntityCollection();
                sec.addAll(ec);
            }
        } while(true);
        BlockResult result = null;
        if(sec != null)
        {
            result = new BlockResult();
            result.setEntityCollection(sec);
        }
        return result;
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof BlockContainer))
            return false;
        if(!super.equals(obj))
            return false;
        BlockContainer that = (BlockContainer)obj;
        if(!arrangement.equals(that.arrangement))
            return false;
        return blocks.equals(that.blocks);
    }

    public Object clone()
        throws CloneNotSupportedException
    {
        BlockContainer clone = (BlockContainer)super.clone();
        return clone;
    }

    private static final long serialVersionUID = 0x71ca8126e8c2449dL;
    private java.util.List blocks;
    private Arrangement arrangement;
}
