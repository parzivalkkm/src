// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ColorBlock.java

package org.jfree.chart.block;

import java.awt.Graphics2D;
import java.awt.Paint;
import java.awt.geom.Rectangle2D;
import java.io.*;
import org.jfree.io.SerialUtilities;
import org.jfree.ui.Size2D;
import org.jfree.util.PaintUtilities;

// Referenced classes of package org.jfree.chart.block:
//            AbstractBlock, Block, RectangleConstraint

public class ColorBlock extends AbstractBlock
    implements Block
{

    public ColorBlock(Paint paint, double width, double height)
    {
        if(paint == null)
        {
            throw new IllegalArgumentException("Null 'paint' argument.");
        } else
        {
            this.paint = paint;
            setWidth(width);
            setHeight(height);
            return;
        }
    }

    public Paint getPaint()
    {
        return paint;
    }

    public Size2D arrange(Graphics2D g2, RectangleConstraint constraint)
    {
        return new Size2D(calculateTotalWidth(getWidth()), calculateTotalHeight(getHeight()));
    }

    public void draw(Graphics2D g2, Rectangle2D area)
    {
        area = trimMargin(area);
        drawBorder(g2, area);
        area = trimBorder(area);
        area = trimPadding(area);
        g2.setPaint(paint);
        g2.fill(area);
    }

    public Object draw(Graphics2D g2, Rectangle2D area, Object params)
    {
        draw(g2, area);
        return null;
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof ColorBlock))
            return false;
        ColorBlock that = (ColorBlock)obj;
        if(!PaintUtilities.equal(paint, that.paint))
            return false;
        else
            return super.equals(obj);
    }

    private void writeObject(ObjectOutputStream stream)
        throws IOException
    {
        stream.defaultWriteObject();
        SerialUtilities.writePaint(paint, stream);
    }

    private void readObject(ObjectInputStream stream)
        throws IOException, ClassNotFoundException
    {
        stream.defaultReadObject();
        paint = SerialUtilities.readPaint(stream);
    }

    static final long serialVersionUID = 0x2ef5e854b9fc46f1L;
    private transient Paint paint;
}
