// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XYErrorRenderer.java

package org.jfree.chart.renderer.xy;

import java.awt.*;
import java.awt.geom.Line2D;
import java.awt.geom.Rectangle2D;
import java.io.*;
import org.jfree.chart.axis.ValueAxis;
import org.jfree.chart.plot.*;
import org.jfree.data.Range;
import org.jfree.data.xy.IntervalXYDataset;
import org.jfree.data.xy.XYDataset;
import org.jfree.io.SerialUtilities;
import org.jfree.util.ObjectUtilities;
import org.jfree.util.PaintUtilities;

// Referenced classes of package org.jfree.chart.renderer.xy:
//            XYLineAndShapeRenderer, XYItemRendererState

public class XYErrorRenderer extends XYLineAndShapeRenderer
{

    public XYErrorRenderer()
    {
        super(false, true);
        drawXError = true;
        drawYError = true;
        errorPaint = null;
        errorStroke = null;
        capLength = 4D;
    }

    public boolean getDrawXError()
    {
        return drawXError;
    }

    public void setDrawXError(boolean draw)
    {
        if(drawXError != draw)
        {
            drawXError = draw;
            fireChangeEvent();
        }
    }

    public boolean getDrawYError()
    {
        return drawYError;
    }

    public void setDrawYError(boolean draw)
    {
        if(drawYError != draw)
        {
            drawYError = draw;
            fireChangeEvent();
        }
    }

    public double getCapLength()
    {
        return capLength;
    }

    public void setCapLength(double length)
    {
        capLength = length;
        fireChangeEvent();
    }

    public Paint getErrorPaint()
    {
        return errorPaint;
    }

    public void setErrorPaint(Paint paint)
    {
        errorPaint = paint;
        fireChangeEvent();
    }

    public Stroke getErrorStroke()
    {
        return errorStroke;
    }

    public void setErrorStroke(Stroke stroke)
    {
        errorStroke = stroke;
        fireChangeEvent();
    }

    public Range findDomainBounds(XYDataset dataset)
    {
        return findDomainBounds(dataset, true);
    }

    public Range findRangeBounds(XYDataset dataset)
    {
        return findRangeBounds(dataset, true);
    }

    public void drawItem(Graphics2D g2, XYItemRendererState state, Rectangle2D dataArea, PlotRenderingInfo info, XYPlot plot, ValueAxis domainAxis, ValueAxis rangeAxis, 
            XYDataset dataset, int series, int item, CrosshairState crosshairState, int pass)
    {
        if(pass == 0 && (dataset instanceof IntervalXYDataset) && getItemVisible(series, item))
        {
            IntervalXYDataset ixyd = (IntervalXYDataset)dataset;
            PlotOrientation orientation = plot.getOrientation();
            if(drawXError)
            {
                double x0 = ixyd.getStartXValue(series, item);
                double x1 = ixyd.getEndXValue(series, item);
                double y = ixyd.getYValue(series, item);
                org.jfree.ui.RectangleEdge edge = plot.getDomainAxisEdge();
                double xx0 = domainAxis.valueToJava2D(x0, dataArea, edge);
                double xx1 = domainAxis.valueToJava2D(x1, dataArea, edge);
                double yy = rangeAxis.valueToJava2D(y, dataArea, plot.getRangeAxisEdge());
                Line2D cap1 = null;
                Line2D cap2 = null;
                double adj = capLength / 2D;
                Line2D line;
                if(orientation == PlotOrientation.VERTICAL)
                {
                    line = new java.awt.geom.Line2D.Double(xx0, yy, xx1, yy);
                    cap1 = new java.awt.geom.Line2D.Double(xx0, yy - adj, xx0, yy + adj);
                    cap2 = new java.awt.geom.Line2D.Double(xx1, yy - adj, xx1, yy + adj);
                } else
                {
                    line = new java.awt.geom.Line2D.Double(yy, xx0, yy, xx1);
                    cap1 = new java.awt.geom.Line2D.Double(yy - adj, xx0, yy + adj, xx0);
                    cap2 = new java.awt.geom.Line2D.Double(yy - adj, xx1, yy + adj, xx1);
                }
                if(errorPaint != null)
                    g2.setPaint(errorPaint);
                else
                    g2.setPaint(getItemPaint(series, item));
                if(errorStroke != null)
                    g2.setStroke(errorStroke);
                else
                    g2.setStroke(getItemStroke(series, item));
                g2.draw(line);
                g2.draw(cap1);
                g2.draw(cap2);
            }
            if(drawYError)
            {
                double y0 = ixyd.getStartYValue(series, item);
                double y1 = ixyd.getEndYValue(series, item);
                double x = ixyd.getXValue(series, item);
                org.jfree.ui.RectangleEdge edge = plot.getRangeAxisEdge();
                double yy0 = rangeAxis.valueToJava2D(y0, dataArea, edge);
                double yy1 = rangeAxis.valueToJava2D(y1, dataArea, edge);
                double xx = domainAxis.valueToJava2D(x, dataArea, plot.getDomainAxisEdge());
                Line2D cap1 = null;
                Line2D cap2 = null;
                double adj = capLength / 2D;
                Line2D line;
                if(orientation == PlotOrientation.VERTICAL)
                {
                    line = new java.awt.geom.Line2D.Double(xx, yy0, xx, yy1);
                    cap1 = new java.awt.geom.Line2D.Double(xx - adj, yy0, xx + adj, yy0);
                    cap2 = new java.awt.geom.Line2D.Double(xx - adj, yy1, xx + adj, yy1);
                } else
                {
                    line = new java.awt.geom.Line2D.Double(yy0, xx, yy1, xx);
                    cap1 = new java.awt.geom.Line2D.Double(yy0, xx - adj, yy0, xx + adj);
                    cap2 = new java.awt.geom.Line2D.Double(yy1, xx - adj, yy1, xx + adj);
                }
                if(errorPaint != null)
                    g2.setPaint(errorPaint);
                else
                    g2.setPaint(getItemPaint(series, item));
                if(errorStroke != null)
                    g2.setStroke(errorStroke);
                else
                    g2.setStroke(getItemStroke(series, item));
                g2.draw(line);
                g2.draw(cap1);
                g2.draw(cap2);
            }
        }
        super.drawItem(g2, state, dataArea, info, plot, domainAxis, rangeAxis, dataset, series, item, crosshairState, pass);
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof XYErrorRenderer))
            return false;
        XYErrorRenderer that = (XYErrorRenderer)obj;
        if(drawXError != that.drawXError)
            return false;
        if(drawYError != that.drawYError)
            return false;
        if(capLength != that.capLength)
            return false;
        if(!PaintUtilities.equal(errorPaint, that.errorPaint))
            return false;
        if(!ObjectUtilities.equal(errorStroke, that.errorStroke))
            return false;
        else
            return super.equals(obj);
    }

    private void readObject(ObjectInputStream stream)
        throws IOException, ClassNotFoundException
    {
        stream.defaultReadObject();
        errorPaint = SerialUtilities.readPaint(stream);
        errorStroke = SerialUtilities.readStroke(stream);
    }

    private void writeObject(ObjectOutputStream stream)
        throws IOException
    {
        stream.defaultWriteObject();
        SerialUtilities.writePaint(errorPaint, stream);
        SerialUtilities.writeStroke(errorStroke, stream);
    }

    static final long serialVersionUID = 0x47a41d8e8c9e3a48L;
    private boolean drawXError;
    private boolean drawYError;
    private double capLength;
    private transient Paint errorPaint;
    private transient Stroke errorStroke;
}
