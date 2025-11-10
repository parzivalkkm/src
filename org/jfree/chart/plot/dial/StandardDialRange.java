// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StandardDialRange.java

package org.jfree.chart.plot.dial;

import java.awt.*;
import java.awt.geom.Arc2D;
import java.awt.geom.Rectangle2D;
import java.io.*;
import org.jfree.chart.HashUtilities;
import org.jfree.io.SerialUtilities;
import org.jfree.util.PaintUtilities;
import org.jfree.util.PublicCloneable;

// Referenced classes of package org.jfree.chart.plot.dial:
//            AbstractDialLayer, DialLayerChangeEvent, DialLayer, DialPlot, 
//            DialScale

public class StandardDialRange extends AbstractDialLayer
    implements DialLayer, Cloneable, PublicCloneable, Serializable
{

    public StandardDialRange()
    {
        this(0.0D, 100D, ((Paint) (Color.white)));
    }

    public StandardDialRange(double lower, double upper, Paint paint)
    {
        if(paint == null)
        {
            throw new IllegalArgumentException("Null 'paint' argument.");
        } else
        {
            scaleIndex = 0;
            lowerBound = lower;
            upperBound = upper;
            innerRadius = 0.47999999999999998D;
            outerRadius = 0.52000000000000002D;
            this.paint = paint;
            return;
        }
    }

    public int getScaleIndex()
    {
        return scaleIndex;
    }

    public void setScaleIndex(int index)
    {
        scaleIndex = index;
        notifyListeners(new DialLayerChangeEvent(this));
    }

    public double getLowerBound()
    {
        return lowerBound;
    }

    public void setLowerBound(double bound)
    {
        if(bound >= upperBound)
        {
            throw new IllegalArgumentException("Lower bound must be less than upper bound.");
        } else
        {
            lowerBound = bound;
            notifyListeners(new DialLayerChangeEvent(this));
            return;
        }
    }

    public double getUpperBound()
    {
        return upperBound;
    }

    public void setUpperBound(double bound)
    {
        if(bound <= lowerBound)
        {
            throw new IllegalArgumentException("Lower bound must be less than upper bound.");
        } else
        {
            upperBound = bound;
            notifyListeners(new DialLayerChangeEvent(this));
            return;
        }
    }

    public void setBounds(double lower, double upper)
    {
        if(lower >= upper)
        {
            throw new IllegalArgumentException("Lower must be less than upper.");
        } else
        {
            lowerBound = lower;
            upperBound = upper;
            notifyListeners(new DialLayerChangeEvent(this));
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

    public double getInnerRadius()
    {
        return innerRadius;
    }

    public void setInnerRadius(double radius)
    {
        innerRadius = radius;
        notifyListeners(new DialLayerChangeEvent(this));
    }

    public double getOuterRadius()
    {
        return outerRadius;
    }

    public void setOuterRadius(double radius)
    {
        outerRadius = radius;
        notifyListeners(new DialLayerChangeEvent(this));
    }

    public boolean isClippedToWindow()
    {
        return true;
    }

    public void draw(Graphics2D g2, DialPlot plot, Rectangle2D frame, Rectangle2D view)
    {
        Rectangle2D arcRectInner = DialPlot.rectangleByRadius(frame, innerRadius, innerRadius);
        Rectangle2D arcRectOuter = DialPlot.rectangleByRadius(frame, outerRadius, outerRadius);
        DialScale scale = plot.getScale(scaleIndex);
        if(scale == null)
        {
            throw new RuntimeException("No scale for scaleIndex = " + scaleIndex);
        } else
        {
            double angleMin = scale.valueToAngle(lowerBound);
            double angleMax = scale.valueToAngle(upperBound);
            Arc2D arcInner = new java.awt.geom.Arc2D.Double(arcRectInner, angleMin, angleMax - angleMin, 0);
            Arc2D arcOuter = new java.awt.geom.Arc2D.Double(arcRectOuter, angleMax, angleMin - angleMax, 0);
            g2.setPaint(paint);
            g2.setStroke(new BasicStroke(2.0F));
            g2.draw(arcInner);
            g2.draw(arcOuter);
            return;
        }
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof StandardDialRange))
            return false;
        StandardDialRange that = (StandardDialRange)obj;
        if(scaleIndex != that.scaleIndex)
            return false;
        if(lowerBound != that.lowerBound)
            return false;
        if(upperBound != that.upperBound)
            return false;
        if(!PaintUtilities.equal(paint, that.paint))
            return false;
        if(innerRadius != that.innerRadius)
            return false;
        if(outerRadius != that.outerRadius)
            return false;
        else
            return super.equals(obj);
    }

    public int hashCode()
    {
        int result = 193;
        long temp = java.lang.Double.doubleToLongBits(lowerBound);
        result = 37 * result + (int)(temp ^ temp >>> 32);
        temp = java.lang.Double.doubleToLongBits(upperBound);
        result = 37 * result + (int)(temp ^ temp >>> 32);
        temp = java.lang.Double.doubleToLongBits(innerRadius);
        result = 37 * result + (int)(temp ^ temp >>> 32);
        temp = java.lang.Double.doubleToLongBits(outerRadius);
        result = 37 * result + (int)(temp ^ temp >>> 32);
        result = 37 * result + HashUtilities.hashCodeForPaint(paint);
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

    static final long serialVersionUID = 0x4cb84a6c63e01a8L;
    private int scaleIndex;
    private double lowerBound;
    private double upperBound;
    private transient Paint paint;
    private double innerRadius;
    private double outerRadius;
}
