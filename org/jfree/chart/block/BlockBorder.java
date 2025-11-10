// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BlockBorder.java

package org.jfree.chart.block;

import java.awt.*;
import java.awt.geom.Rectangle2D;
import java.io.*;
import org.jfree.io.SerialUtilities;
import org.jfree.ui.RectangleInsets;
import org.jfree.util.PaintUtilities;

// Referenced classes of package org.jfree.chart.block:
//            BlockFrame

public class BlockBorder
    implements BlockFrame, Serializable
{

    public BlockBorder()
    {
        this(((Paint) (Color.black)));
    }

    public BlockBorder(Paint paint)
    {
        this(new RectangleInsets(1.0D, 1.0D, 1.0D, 1.0D), paint);
    }

    public BlockBorder(double top, double left, double bottom, double right)
    {
        this(new RectangleInsets(top, left, bottom, right), ((Paint) (Color.black)));
    }

    public BlockBorder(double top, double left, double bottom, double right, Paint paint)
    {
        this(new RectangleInsets(top, left, bottom, right), paint);
    }

    public BlockBorder(RectangleInsets insets, Paint paint)
    {
        if(insets == null)
            throw new IllegalArgumentException("Null 'insets' argument.");
        if(paint == null)
        {
            throw new IllegalArgumentException("Null 'paint' argument.");
        } else
        {
            this.insets = insets;
            this.paint = paint;
            return;
        }
    }

    public RectangleInsets getInsets()
    {
        return insets;
    }

    public Paint getPaint()
    {
        return paint;
    }

    public void draw(Graphics2D g2, Rectangle2D area)
    {
        double t = insets.calculateTopInset(area.getHeight());
        double b = insets.calculateBottomInset(area.getHeight());
        double l = insets.calculateLeftInset(area.getWidth());
        double r = insets.calculateRightInset(area.getWidth());
        double x = area.getX();
        double y = area.getY();
        double w = area.getWidth();
        double h = area.getHeight();
        g2.setPaint(paint);
        Rectangle2D rect = new java.awt.geom.Rectangle2D.Double();
        if(t > 0.0D)
        {
            rect.setRect(x, y, w, t);
            g2.fill(rect);
        }
        if(b > 0.0D)
        {
            rect.setRect(x, (y + h) - b, w, b);
            g2.fill(rect);
        }
        if(l > 0.0D)
        {
            rect.setRect(x, y, l, h);
            g2.fill(rect);
        }
        if(r > 0.0D)
        {
            rect.setRect((x + w) - r, y, r, h);
            g2.fill(rect);
        }
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof BlockBorder))
            return false;
        BlockBorder that = (BlockBorder)obj;
        if(!insets.equals(that.insets))
            return false;
        return PaintUtilities.equal(paint, that.paint);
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

    private static final long serialVersionUID = 0x44db12036d82de3bL;
    public static final BlockBorder NONE;
    private RectangleInsets insets;
    private transient Paint paint;

    static 
    {
        NONE = new BlockBorder(RectangleInsets.ZERO_INSETS, Color.white);
    }
}
