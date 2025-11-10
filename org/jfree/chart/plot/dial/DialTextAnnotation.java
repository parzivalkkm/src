// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DialTextAnnotation.java

package org.jfree.chart.plot.dial;

import java.awt.*;
import java.awt.geom.*;
import java.io.*;
import org.jfree.chart.HashUtilities;
import org.jfree.io.SerialUtilities;
import org.jfree.text.TextUtilities;
import org.jfree.ui.TextAnchor;
import org.jfree.util.PaintUtilities;
import org.jfree.util.PublicCloneable;

// Referenced classes of package org.jfree.chart.plot.dial:
//            AbstractDialLayer, DialLayerChangeEvent, DialLayer, DialPlot

public class DialTextAnnotation extends AbstractDialLayer
    implements DialLayer, Cloneable, PublicCloneable, Serializable
{

    public DialTextAnnotation(String label)
    {
        if(label == null)
        {
            throw new IllegalArgumentException("Null 'label' argument.");
        } else
        {
            angle = -90D;
            radius = 0.29999999999999999D;
            font = new Font("Dialog", 1, 14);
            paint = Color.black;
            this.label = label;
            anchor = TextAnchor.TOP_CENTER;
            return;
        }
    }

    public String getLabel()
    {
        return label;
    }

    public void setLabel(String label)
    {
        if(label == null)
        {
            throw new IllegalArgumentException("Null 'label' argument.");
        } else
        {
            this.label = label;
            notifyListeners(new DialLayerChangeEvent(this));
            return;
        }
    }

    public Font getFont()
    {
        return font;
    }

    public void setFont(Font font)
    {
        if(font == null)
        {
            throw new IllegalArgumentException("Null 'font' argument.");
        } else
        {
            this.font = font;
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

    public double getAngle()
    {
        return angle;
    }

    public void setAngle(double angle)
    {
        this.angle = angle;
        notifyListeners(new DialLayerChangeEvent(this));
    }

    public double getRadius()
    {
        return radius;
    }

    public void setRadius(double radius)
    {
        if(radius < 0.0D)
        {
            throw new IllegalArgumentException("The 'radius' cannot be negative.");
        } else
        {
            this.radius = radius;
            notifyListeners(new DialLayerChangeEvent(this));
            return;
        }
    }

    public TextAnchor getAnchor()
    {
        return anchor;
    }

    public void setAnchor(TextAnchor anchor)
    {
        if(anchor == null)
        {
            throw new IllegalArgumentException("Null 'anchor' argument.");
        } else
        {
            this.anchor = anchor;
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
        Rectangle2D f = DialPlot.rectangleByRadius(frame, radius, radius);
        Arc2D arc = new java.awt.geom.Arc2D.Double(f, angle, 0.0D, 0);
        Point2D pt = arc.getStartPoint();
        g2.setPaint(paint);
        g2.setFont(font);
        TextUtilities.drawAlignedString(label, g2, (float)pt.getX(), (float)pt.getY(), anchor);
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof DialTextAnnotation))
            return false;
        DialTextAnnotation that = (DialTextAnnotation)obj;
        if(!label.equals(that.label))
            return false;
        if(!font.equals(that.font))
            return false;
        if(!PaintUtilities.equal(paint, that.paint))
            return false;
        if(radius != that.radius)
            return false;
        if(angle != that.angle)
            return false;
        if(!anchor.equals(that.anchor))
            return false;
        else
            return super.equals(obj);
    }

    public int hashCode()
    {
        int result = 193;
        result = 37 * result + HashUtilities.hashCodeForPaint(paint);
        result = 37 * result + font.hashCode();
        result = 37 * result + label.hashCode();
        result = 37 * result + anchor.hashCode();
        long temp = java.lang.Double.doubleToLongBits(angle);
        result = 37 * result + (int)(temp ^ temp >>> 32);
        temp = java.lang.Double.doubleToLongBits(radius);
        result = 37 * result + (int)(temp ^ temp >>> 32);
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

    static final long serialVersionUID = 0x2a8a049298ce29a7L;
    private String label;
    private Font font;
    private transient Paint paint;
    private double angle;
    private double radius;
    private TextAnchor anchor;
}
