// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CompositeTitle.java

package org.jfree.chart.title;

import java.awt.Graphics2D;
import java.awt.Paint;
import java.awt.geom.Rectangle2D;
import java.io.*;
import org.jfree.chart.block.*;
import org.jfree.chart.event.TitleChangeEvent;
import org.jfree.io.SerialUtilities;
import org.jfree.ui.Size2D;
import org.jfree.util.PaintUtilities;

// Referenced classes of package org.jfree.chart.title:
//            Title

public class CompositeTitle extends Title
    implements Cloneable, Serializable
{

    public CompositeTitle()
    {
        this(new BlockContainer(new BorderArrangement()));
    }

    public CompositeTitle(BlockContainer container)
    {
        if(container == null)
        {
            throw new IllegalArgumentException("Null 'container' argument.");
        } else
        {
            this.container = container;
            backgroundPaint = null;
            return;
        }
    }

    public Paint getBackgroundPaint()
    {
        return backgroundPaint;
    }

    public void setBackgroundPaint(Paint paint)
    {
        backgroundPaint = paint;
        notifyListeners(new TitleChangeEvent(this));
    }

    public BlockContainer getContainer()
    {
        return container;
    }

    public void setTitleContainer(BlockContainer container)
    {
        if(container == null)
        {
            throw new IllegalArgumentException("Null 'container' argument.");
        } else
        {
            this.container = container;
            return;
        }
    }

    public Size2D arrange(Graphics2D g2, RectangleConstraint constraint)
    {
        RectangleConstraint contentConstraint = toContentConstraint(constraint);
        Size2D contentSize = container.arrange(g2, contentConstraint);
        return new Size2D(calculateTotalWidth(contentSize.getWidth()), calculateTotalHeight(contentSize.getHeight()));
    }

    public void draw(Graphics2D g2, Rectangle2D area)
    {
        draw(g2, area, null);
    }

    public Object draw(Graphics2D g2, Rectangle2D area, Object params)
    {
        area = trimMargin(area);
        drawBorder(g2, area);
        area = trimBorder(area);
        if(backgroundPaint != null)
        {
            g2.setPaint(backgroundPaint);
            g2.fill(area);
        }
        area = trimPadding(area);
        return container.draw(g2, area, params);
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof CompositeTitle))
            return false;
        CompositeTitle that = (CompositeTitle)obj;
        if(!container.equals(that.container))
            return false;
        if(!PaintUtilities.equal(backgroundPaint, that.backgroundPaint))
            return false;
        else
            return super.equals(obj);
    }

    private void writeObject(ObjectOutputStream stream)
        throws IOException
    {
        stream.defaultWriteObject();
        SerialUtilities.writePaint(backgroundPaint, stream);
    }

    private void readObject(ObjectInputStream stream)
        throws IOException, ClassNotFoundException
    {
        stream.defaultReadObject();
        backgroundPaint = SerialUtilities.readPaint(stream);
    }

    private static final long serialVersionUID = 0xa2091820a856998eL;
    private transient Paint backgroundPaint;
    private BlockContainer container;
}
