// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XYBoxAnnotation.java

package org.jfree.chart.annotations;

import java.awt.*;
import java.awt.geom.Rectangle2D;
import java.io.*;
import org.jfree.chart.axis.ValueAxis;
import org.jfree.chart.plot.*;
import org.jfree.io.SerialUtilities;
import org.jfree.util.*;

// Referenced classes of package org.jfree.chart.annotations:
//            AbstractXYAnnotation

public class XYBoxAnnotation extends AbstractXYAnnotation
    implements Cloneable, PublicCloneable, Serializable
{

    public XYBoxAnnotation(double x0, double y0, double x1, double y1)
    {
        this(x0, y0, x1, y1, ((Stroke) (new BasicStroke(1.0F))), ((Paint) (Color.black)));
    }

    public XYBoxAnnotation(double x0, double y0, double x1, double y1, Stroke stroke, Paint outlinePaint)
    {
        this(x0, y0, x1, y1, stroke, outlinePaint, null);
    }

    public XYBoxAnnotation(double x0, double y0, double x1, double y1, Stroke stroke, Paint outlinePaint, Paint fillPaint)
    {
        this.x0 = x0;
        this.y0 = y0;
        this.x1 = x1;
        this.y1 = y1;
        this.stroke = stroke;
        this.outlinePaint = outlinePaint;
        this.fillPaint = fillPaint;
    }

    public void draw(Graphics2D g2, XYPlot plot, Rectangle2D dataArea, ValueAxis domainAxis, ValueAxis rangeAxis, int rendererIndex, PlotRenderingInfo info)
    {
        PlotOrientation orientation = plot.getOrientation();
        org.jfree.ui.RectangleEdge domainEdge = Plot.resolveDomainAxisLocation(plot.getDomainAxisLocation(), orientation);
        org.jfree.ui.RectangleEdge rangeEdge = Plot.resolveRangeAxisLocation(plot.getRangeAxisLocation(), orientation);
        double transX0 = domainAxis.valueToJava2D(x0, dataArea, domainEdge);
        double transY0 = rangeAxis.valueToJava2D(y0, dataArea, rangeEdge);
        double transX1 = domainAxis.valueToJava2D(x1, dataArea, domainEdge);
        double transY1 = rangeAxis.valueToJava2D(y1, dataArea, rangeEdge);
        Rectangle2D box = null;
        if(orientation == PlotOrientation.HORIZONTAL)
            box = new java.awt.geom.Rectangle2D.Double(transY0, transX1, transY1 - transY0, transX0 - transX1);
        else
        if(orientation == PlotOrientation.VERTICAL)
            box = new java.awt.geom.Rectangle2D.Double(transX0, transY1, transX1 - transX0, transY0 - transY1);
        if(fillPaint != null)
        {
            g2.setPaint(fillPaint);
            g2.fill(box);
        }
        if(stroke != null && outlinePaint != null)
        {
            g2.setPaint(outlinePaint);
            g2.setStroke(stroke);
            g2.draw(box);
        }
        addEntity(info, box, rendererIndex, getToolTipText(), getURL());
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!super.equals(obj))
            return false;
        if(!(obj instanceof XYBoxAnnotation))
            return false;
        XYBoxAnnotation that = (XYBoxAnnotation)obj;
        if(x0 != that.x0)
            return false;
        if(y0 != that.y0)
            return false;
        if(x1 != that.x1)
            return false;
        if(y1 != that.y1)
            return false;
        if(!ObjectUtilities.equal(stroke, that.stroke))
            return false;
        if(!PaintUtilities.equal(outlinePaint, that.outlinePaint))
            return false;
        return PaintUtilities.equal(fillPaint, that.fillPaint);
    }

    public int hashCode()
    {
        long temp = java.lang.Double.doubleToLongBits(x0);
        int result = (int)(temp ^ temp >>> 32);
        temp = java.lang.Double.doubleToLongBits(x1);
        result = 29 * result + (int)(temp ^ temp >>> 32);
        temp = java.lang.Double.doubleToLongBits(y0);
        result = 29 * result + (int)(temp ^ temp >>> 32);
        temp = java.lang.Double.doubleToLongBits(y1);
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
        SerialUtilities.writeStroke(stroke, stream);
        SerialUtilities.writePaint(outlinePaint, stream);
        SerialUtilities.writePaint(fillPaint, stream);
    }

    private void readObject(ObjectInputStream stream)
        throws IOException, ClassNotFoundException
    {
        stream.defaultReadObject();
        stroke = SerialUtilities.readStroke(stream);
        outlinePaint = SerialUtilities.readPaint(stream);
        fillPaint = SerialUtilities.readPaint(stream);
    }

    private static final long serialVersionUID = 0x5de10e3d7c33c651L;
    private double x0;
    private double y0;
    private double x1;
    private double y1;
    private transient Stroke stroke;
    private transient Paint outlinePaint;
    private transient Paint fillPaint;
}
