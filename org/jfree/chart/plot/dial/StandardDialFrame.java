// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StandardDialFrame.java

package org.jfree.chart.plot.dial;

import java.awt.*;
import java.awt.geom.*;
import java.io.*;
import org.jfree.chart.HashUtilities;
import org.jfree.io.SerialUtilities;
import org.jfree.util.PaintUtilities;
import org.jfree.util.PublicCloneable;

// Referenced classes of package org.jfree.chart.plot.dial:
//            AbstractDialLayer, DialLayerChangeEvent, DialFrame, DialPlot

public class StandardDialFrame extends AbstractDialLayer
    implements DialFrame, Cloneable, PublicCloneable, Serializable
{

    public StandardDialFrame()
    {
        backgroundPaint = Color.gray;
        foregroundPaint = Color.black;
        stroke = new BasicStroke(2.0F);
        radius = 0.94999999999999996D;
    }

    public double getRadius()
    {
        return radius;
    }

    public void setRadius(double radius)
    {
        if(radius <= 0.0D)
        {
            throw new IllegalArgumentException("The 'radius' must be positive.");
        } else
        {
            this.radius = radius;
            notifyListeners(new DialLayerChangeEvent(this));
            return;
        }
    }

    public Paint getBackgroundPaint()
    {
        return backgroundPaint;
    }

    public void setBackgroundPaint(Paint paint)
    {
        if(paint == null)
        {
            throw new IllegalArgumentException("Null 'paint' argument.");
        } else
        {
            backgroundPaint = paint;
            notifyListeners(new DialLayerChangeEvent(this));
            return;
        }
    }

    public Paint getForegroundPaint()
    {
        return foregroundPaint;
    }

    public void setForegroundPaint(Paint paint)
    {
        if(paint == null)
        {
            throw new IllegalArgumentException("Null 'paint' argument.");
        } else
        {
            foregroundPaint = paint;
            notifyListeners(new DialLayerChangeEvent(this));
            return;
        }
    }

    public Stroke getStroke()
    {
        return stroke;
    }

    public void setStroke(Stroke stroke)
    {
        if(stroke == null)
        {
            throw new IllegalArgumentException("Null 'stroke' argument.");
        } else
        {
            this.stroke = stroke;
            notifyListeners(new DialLayerChangeEvent(this));
            return;
        }
    }

    public Shape getWindow(Rectangle2D frame)
    {
        Rectangle2D f = DialPlot.rectangleByRadius(frame, radius, radius);
        return new java.awt.geom.Ellipse2D.Double(f.getX(), f.getY(), f.getWidth(), f.getHeight());
    }

    public boolean isClippedToWindow()
    {
        return false;
    }

    public void draw(Graphics2D g2, DialPlot plot, Rectangle2D frame, Rectangle2D view)
    {
        Shape window = getWindow(frame);
        Rectangle2D f = DialPlot.rectangleByRadius(frame, radius + 0.02D, radius + 0.02D);
        Ellipse2D e = new java.awt.geom.Ellipse2D.Double(f.getX(), f.getY(), f.getWidth(), f.getHeight());
        Area area = new Area(e);
        Area area2 = new Area(window);
        area.subtract(area2);
        g2.setPaint(backgroundPaint);
        g2.fill(area);
        g2.setStroke(stroke);
        g2.setPaint(foregroundPaint);
        g2.draw(window);
        g2.draw(e);
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof StandardDialFrame))
            return false;
        StandardDialFrame that = (StandardDialFrame)obj;
        if(!PaintUtilities.equal(backgroundPaint, that.backgroundPaint))
            return false;
        if(!PaintUtilities.equal(foregroundPaint, that.foregroundPaint))
            return false;
        if(radius != that.radius)
            return false;
        if(!stroke.equals(that.stroke))
            return false;
        else
            return super.equals(obj);
    }

    public int hashCode()
    {
        int result = 193;
        long temp = java.lang.Double.doubleToLongBits(radius);
        result = 37 * result + (int)(temp ^ temp >>> 32);
        result = 37 * result + HashUtilities.hashCodeForPaint(backgroundPaint);
        result = 37 * result + HashUtilities.hashCodeForPaint(foregroundPaint);
        result = 37 * result + stroke.hashCode();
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
        SerialUtilities.writePaint(backgroundPaint, stream);
        SerialUtilities.writePaint(foregroundPaint, stream);
        SerialUtilities.writeStroke(stroke, stream);
    }

    private void readObject(ObjectInputStream stream)
        throws IOException, ClassNotFoundException
    {
        stream.defaultReadObject();
        backgroundPaint = SerialUtilities.readPaint(stream);
        foregroundPaint = SerialUtilities.readPaint(stream);
        stroke = SerialUtilities.readStroke(stream);
    }

    static final long serialVersionUID = 0xe1ba30ac24ec5bcL;
    private double radius;
    private transient Paint backgroundPaint;
    private transient Paint foregroundPaint;
    private transient Stroke stroke;
}
