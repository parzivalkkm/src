// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XYDataImageAnnotation.java

package org.jfree.chart.annotations;

import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.geom.Rectangle2D;
import java.io.*;
import org.jfree.chart.axis.ValueAxis;
import org.jfree.chart.plot.*;
import org.jfree.data.Range;
import org.jfree.util.ObjectUtilities;
import org.jfree.util.PublicCloneable;

// Referenced classes of package org.jfree.chart.annotations:
//            AbstractXYAnnotation, XYAnnotationBoundsInfo

public class XYDataImageAnnotation extends AbstractXYAnnotation
    implements Cloneable, PublicCloneable, XYAnnotationBoundsInfo
{

    public XYDataImageAnnotation(Image image, double x, double y, double w, 
            double h)
    {
        this(image, x, y, w, h, false);
    }

    public XYDataImageAnnotation(Image image, double x, double y, double w, 
            double h, boolean includeInDataBounds)
    {
        if(image == null)
        {
            throw new IllegalArgumentException("Null 'image' argument.");
        } else
        {
            this.image = image;
            this.x = x;
            this.y = y;
            this.w = w;
            this.h = h;
            this.includeInDataBounds = includeInDataBounds;
            return;
        }
    }

    public Image getImage()
    {
        return image;
    }

    public double getX()
    {
        return x;
    }

    public double getY()
    {
        return y;
    }

    public double getWidth()
    {
        return w;
    }

    public double getHeight()
    {
        return h;
    }

    public boolean getIncludeInDataBounds()
    {
        return includeInDataBounds;
    }

    public Range getXRange()
    {
        return new Range(x, x + w);
    }

    public Range getYRange()
    {
        return new Range(y, y + h);
    }

    public void draw(Graphics2D g2, XYPlot plot, Rectangle2D dataArea, ValueAxis domainAxis, ValueAxis rangeAxis, int rendererIndex, PlotRenderingInfo info)
    {
        PlotOrientation orientation = plot.getOrientation();
        org.jfree.chart.axis.AxisLocation xAxisLocation = plot.getDomainAxisLocation();
        org.jfree.chart.axis.AxisLocation yAxisLocation = plot.getRangeAxisLocation();
        org.jfree.ui.RectangleEdge xEdge = Plot.resolveDomainAxisLocation(xAxisLocation, orientation);
        org.jfree.ui.RectangleEdge yEdge = Plot.resolveRangeAxisLocation(yAxisLocation, orientation);
        float j2DX0 = (float)domainAxis.valueToJava2D(x, dataArea, xEdge);
        float j2DY0 = (float)rangeAxis.valueToJava2D(y, dataArea, yEdge);
        float j2DX1 = (float)domainAxis.valueToJava2D(x + w, dataArea, xEdge);
        float j2DY1 = (float)rangeAxis.valueToJava2D(y + h, dataArea, yEdge);
        float xx0 = 0.0F;
        float yy0 = 0.0F;
        float xx1 = 0.0F;
        float yy1 = 0.0F;
        if(orientation == PlotOrientation.HORIZONTAL)
        {
            xx0 = j2DY0;
            xx1 = j2DY1;
            yy0 = j2DX0;
            yy1 = j2DX1;
        } else
        if(orientation == PlotOrientation.VERTICAL)
        {
            xx0 = j2DX0;
            xx1 = j2DX1;
            yy0 = j2DY0;
            yy1 = j2DY1;
        }
        g2.drawImage(image, (int)xx0, (int)Math.min(yy0, yy1), (int)(xx1 - xx0), (int)Math.abs(yy1 - yy0), null);
        String toolTip = getToolTipText();
        String url = getURL();
        if(toolTip != null || url != null)
            addEntity(info, new java.awt.geom.Rectangle2D.Float(xx0, yy0, xx1 - xx0, yy1 - yy0), rendererIndex, toolTip, url);
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!super.equals(obj))
            return false;
        if(!(obj instanceof XYDataImageAnnotation))
            return false;
        XYDataImageAnnotation that = (XYDataImageAnnotation)obj;
        if(x != that.x)
            return false;
        if(y != that.y)
            return false;
        if(w != that.w)
            return false;
        if(h != that.h)
            return false;
        if(includeInDataBounds != that.includeInDataBounds)
            return false;
        return ObjectUtilities.equal(image, that.image);
    }

    public int hashCode()
    {
        return image.hashCode();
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
    }

    private void readObject(ObjectInputStream stream)
        throws IOException, ClassNotFoundException
    {
        stream.defaultReadObject();
    }

    private transient Image image;
    private double x;
    private double y;
    private double w;
    private double h;
    private boolean includeInDataBounds;
}
