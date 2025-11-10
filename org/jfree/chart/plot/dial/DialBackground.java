// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DialBackground.java

package org.jfree.chart.plot.dial;

import java.awt.*;
import java.awt.geom.Rectangle2D;
import java.io.*;
import org.jfree.chart.HashUtilities;
import org.jfree.io.SerialUtilities;
import org.jfree.ui.GradientPaintTransformer;
import org.jfree.ui.StandardGradientPaintTransformer;
import org.jfree.util.PaintUtilities;
import org.jfree.util.PublicCloneable;

// Referenced classes of package org.jfree.chart.plot.dial:
//            AbstractDialLayer, DialLayerChangeEvent, DialLayer, DialPlot

public class DialBackground extends AbstractDialLayer
    implements DialLayer, Cloneable, PublicCloneable, Serializable
{

    public DialBackground()
    {
        this(((Paint) (Color.white)));
    }

    public DialBackground(Paint paint)
    {
        if(paint == null)
        {
            throw new IllegalArgumentException("Null 'paint' argument.");
        } else
        {
            this.paint = paint;
            gradientPaintTransformer = new StandardGradientPaintTransformer();
            return;
        }
    }

    public Paint getPaint()
    {
        return paint;
    }

    public void setPaint(Paint paint)
    {
        if(paint == null)
        {
            throw new IllegalArgumentException("Null 'paint' argument.");
        } else
        {
            this.paint = paint;
            notifyListeners(new DialLayerChangeEvent(this));
            return;
        }
    }

    public GradientPaintTransformer getGradientPaintTransformer()
    {
        return gradientPaintTransformer;
    }

    public void setGradientPaintTransformer(GradientPaintTransformer t)
    {
        if(t == null)
        {
            throw new IllegalArgumentException("Null 't' argument.");
        } else
        {
            gradientPaintTransformer = t;
            notifyListeners(new DialLayerChangeEvent(this));
            return;
        }
    }

    public boolean isClippedToWindow()
    {
        return true;
    }

    public void draw(Graphics2D g2, DialPlot plot, Rectangle2D frame, Rectangle2D view)
    {
        Paint p = paint;
        if(p instanceof GradientPaint)
            p = gradientPaintTransformer.transform((GradientPaint)p, view);
        g2.setPaint(p);
        g2.fill(view);
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof DialBackground))
            return false;
        DialBackground that = (DialBackground)obj;
        if(!PaintUtilities.equal(paint, that.paint))
            return false;
        if(!gradientPaintTransformer.equals(that.gradientPaintTransformer))
            return false;
        else
            return super.equals(obj);
    }

    public int hashCode()
    {
        int result = 193;
        result = 37 * result + HashUtilities.hashCodeForPaint(paint);
        result = 37 * result + gradientPaintTransformer.hashCode();
        return result;
    }

    public Object clone()
        throws CloneNotSupportedException
    {
        return super.clone();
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

    static final long serialVersionUID = 0x82d5d40b660e3ca9L;
    private transient Paint paint;
    private GradientPaintTransformer gradientPaintTransformer;
}
