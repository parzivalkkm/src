// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DialCap.java

package org.jfree.chart.plot.dial;

import java.awt.*;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Rectangle2D;
import java.io.*;
import org.jfree.chart.HashUtilities;
import org.jfree.io.SerialUtilities;
import org.jfree.util.PaintUtilities;
import org.jfree.util.PublicCloneable;

// Referenced classes of package org.jfree.chart.plot.dial:
//            AbstractDialLayer, DialLayerChangeEvent, DialLayer, DialPlot

public class DialCap extends AbstractDialLayer
    implements DialLayer, Cloneable, PublicCloneable, Serializable
{

    public DialCap()
    {
        radius = 0.050000000000000003D;
        fillPaint = Color.white;
        outlinePaint = Color.black;
        outlineStroke = new BasicStroke(2.0F);
    }

    public double getRadius()
    {
        return radius;
    }

    public void setRadius(double radius)
    {
        if(radius <= 0.0D)
        {
            throw new IllegalArgumentException("Requires radius > 0.0.");
        } else
        {
            this.radius = radius;
            notifyListeners(new DialLayerChangeEvent(this));
            return;
        }
    }

    public Paint getFillPaint()
    {
        return fillPaint;
    }

    public void setFillPaint(Paint paint)
    {
        if(paint == null)
        {
            throw new IllegalArgumentException("Null 'paint' argument.");
        } else
        {
            fillPaint = paint;
            notifyListeners(new DialLayerChangeEvent(this));
            return;
        }
    }

    public Paint getOutlinePaint()
    {
        return outlinePaint;
    }

    public void setOutlinePaint(Paint paint)
    {
        if(paint == null)
        {
            throw new IllegalArgumentException("Null 'paint' argument.");
        } else
        {
            outlinePaint = paint;
            notifyListeners(new DialLayerChangeEvent(this));
            return;
        }
    }

    public Stroke getOutlineStroke()
    {
        return outlineStroke;
    }

    public void setOutlineStroke(Stroke stroke)
    {
        if(stroke == null)
        {
            throw new IllegalArgumentException("Null 'stroke' argument.");
        } else
        {
            outlineStroke = stroke;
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
        g2.setPaint(fillPaint);
        Rectangle2D f = DialPlot.rectangleByRadius(frame, radius, radius);
        Ellipse2D e = new java.awt.geom.Ellipse2D.Double(f.getX(), f.getY(), f.getWidth(), f.getHeight());
        g2.fill(e);
        g2.setPaint(outlinePaint);
        g2.setStroke(outlineStroke);
        g2.draw(e);
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof DialCap))
            return false;
        DialCap that = (DialCap)obj;
        if(radius != that.radius)
            return false;
        if(!PaintUtilities.equal(fillPaint, that.fillPaint))
            return false;
        if(!PaintUtilities.equal(outlinePaint, that.outlinePaint))
            return false;
        if(!outlineStroke.equals(that.outlineStroke))
            return false;
        else
            return super.equals(obj);
    }

    public int hashCode()
    {
        int result = 193;
        result = 37 * result + HashUtilities.hashCodeForPaint(fillPaint);
        result = 37 * result + HashUtilities.hashCodeForPaint(outlinePaint);
        result = 37 * result + outlineStroke.hashCode();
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
        SerialUtilities.writePaint(fillPaint, stream);
        SerialUtilities.writePaint(outlinePaint, stream);
        SerialUtilities.writeStroke(outlineStroke, stream);
    }

    private void readObject(ObjectInputStream stream)
        throws IOException, ClassNotFoundException
    {
        stream.defaultReadObject();
        fillPaint = SerialUtilities.readPaint(stream);
        outlinePaint = SerialUtilities.readPaint(stream);
        outlineStroke = SerialUtilities.readStroke(stream);
    }

    static final long serialVersionUID = 0xd7586195029ecdd1L;
    private double radius;
    private transient Paint fillPaint;
    private transient Paint outlinePaint;
    private transient Stroke outlineStroke;
}
