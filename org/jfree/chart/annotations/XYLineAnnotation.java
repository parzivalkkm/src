// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XYLineAnnotation.java

package org.jfree.chart.annotations;

import java.awt.*;
import java.awt.geom.Line2D;
import java.awt.geom.Rectangle2D;
import java.io.*;
import org.jfree.chart.axis.ValueAxis;
import org.jfree.chart.plot.*;
import org.jfree.chart.util.LineUtilities;
import org.jfree.io.SerialUtilities;
import org.jfree.util.*;

// Referenced classes of package org.jfree.chart.annotations:
//            AbstractXYAnnotation

public class XYLineAnnotation extends AbstractXYAnnotation
    implements Cloneable, PublicCloneable, Serializable
{

    public XYLineAnnotation(double x1, double y1, double x2, double y2)
    {
        this(x1, y1, x2, y2, ((Stroke) (new BasicStroke(1.0F))), ((Paint) (Color.black)));
    }

    public XYLineAnnotation(double x1, double y1, double x2, double y2, Stroke stroke, Paint paint)
    {
        if(stroke == null)
            throw new IllegalArgumentException("Null 'stroke' argument.");
        if(paint == null)
        {
            throw new IllegalArgumentException("Null 'paint' argument.");
        } else
        {
            this.x1 = x1;
            this.y1 = y1;
            this.x2 = x2;
            this.y2 = y2;
            this.stroke = stroke;
            this.paint = paint;
            return;
        }
    }

    public void draw(Graphics2D g2, XYPlot plot, Rectangle2D dataArea, ValueAxis domainAxis, ValueAxis rangeAxis, int rendererIndex, PlotRenderingInfo info)
    {
        PlotOrientation orientation = plot.getOrientation();
        org.jfree.ui.RectangleEdge domainEdge = Plot.resolveDomainAxisLocation(plot.getDomainAxisLocation(), orientation);
        org.jfree.ui.RectangleEdge rangeEdge = Plot.resolveRangeAxisLocation(plot.getRangeAxisLocation(), orientation);
        float j2DX1 = 0.0F;
        float j2DX2 = 0.0F;
        float j2DY1 = 0.0F;
        float j2DY2 = 0.0F;
        if(orientation == PlotOrientation.VERTICAL)
        {
            j2DX1 = (float)domainAxis.valueToJava2D(x1, dataArea, domainEdge);
            j2DY1 = (float)rangeAxis.valueToJava2D(y1, dataArea, rangeEdge);
            j2DX2 = (float)domainAxis.valueToJava2D(x2, dataArea, domainEdge);
            j2DY2 = (float)rangeAxis.valueToJava2D(y2, dataArea, rangeEdge);
        } else
        if(orientation == PlotOrientation.HORIZONTAL)
        {
            j2DY1 = (float)domainAxis.valueToJava2D(x1, dataArea, domainEdge);
            j2DX1 = (float)rangeAxis.valueToJava2D(y1, dataArea, rangeEdge);
            j2DY2 = (float)domainAxis.valueToJava2D(x2, dataArea, domainEdge);
            j2DX2 = (float)rangeAxis.valueToJava2D(y2, dataArea, rangeEdge);
        }
        g2.setPaint(paint);
        g2.setStroke(stroke);
        Line2D line = new java.awt.geom.Line2D.Float(j2DX1, j2DY1, j2DX2, j2DY2);
        boolean visible = LineUtilities.clipLine(line, dataArea);
        if(visible)
            g2.draw(line);
        String toolTip = getToolTipText();
        String url = getURL();
        if(toolTip != null || url != null)
            addEntity(info, ShapeUtilities.createLineRegion(line, 1.0F), rendererIndex, toolTip, url);
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!super.equals(obj))
            return false;
        if(!(obj instanceof XYLineAnnotation))
            return false;
        XYLineAnnotation that = (XYLineAnnotation)obj;
        if(x1 != that.x1)
            return false;
        if(y1 != that.y1)
            return false;
        if(x2 != that.x2)
            return false;
        if(y2 != that.y2)
            return false;
        if(!PaintUtilities.equal(paint, that.paint))
            return false;
        return ObjectUtilities.equal(stroke, that.stroke);
    }

    public int hashCode()
    {
        long temp = Double.doubleToLongBits(x1);
        int result = (int)(temp ^ temp >>> 32);
        temp = Double.doubleToLongBits(x2);
        result = 29 * result + (int)(temp ^ temp >>> 32);
        temp = Double.doubleToLongBits(y1);
        result = 29 * result + (int)(temp ^ temp >>> 32);
        temp = Double.doubleToLongBits(y2);
        result = 29 * result + (int)(temp ^ temp >>> 32);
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
        SerialUtilities.writeStroke(stroke, stream);
    }

    private void readObject(ObjectInputStream stream)
        throws IOException, ClassNotFoundException
    {
        stream.defaultReadObject();
        paint = SerialUtilities.readPaint(stream);
        stroke = SerialUtilities.readStroke(stream);
    }

    private static final long serialVersionUID = 0xfee1e16bca4e1c3aL;
    private double x1;
    private double y1;
    private double x2;
    private double y2;
    private transient Stroke stroke;
    private transient Paint paint;
}
