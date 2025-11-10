// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   HighLowRenderer.java

package org.jfree.chart.renderer.xy;

import java.awt.Graphics2D;
import java.awt.Paint;
import java.awt.geom.Line2D;
import java.awt.geom.Rectangle2D;
import java.io.*;
import org.jfree.chart.ChartRenderingInfo;
import org.jfree.chart.axis.ValueAxis;
import org.jfree.chart.plot.*;
import org.jfree.data.Range;
import org.jfree.data.general.DatasetUtilities;
import org.jfree.data.xy.OHLCDataset;
import org.jfree.data.xy.XYDataset;
import org.jfree.io.SerialUtilities;
import org.jfree.util.PaintUtilities;
import org.jfree.util.PublicCloneable;

// Referenced classes of package org.jfree.chart.renderer.xy:
//            AbstractXYItemRenderer, XYItemRenderer, XYItemRendererState

public class HighLowRenderer extends AbstractXYItemRenderer
    implements XYItemRenderer, Cloneable, PublicCloneable, Serializable
{

    public HighLowRenderer()
    {
        drawOpenTicks = true;
        drawCloseTicks = true;
        tickLength = 2D;
    }

    public boolean getDrawOpenTicks()
    {
        return drawOpenTicks;
    }

    public void setDrawOpenTicks(boolean draw)
    {
        drawOpenTicks = draw;
        fireChangeEvent();
    }

    public boolean getDrawCloseTicks()
    {
        return drawCloseTicks;
    }

    public void setDrawCloseTicks(boolean draw)
    {
        drawCloseTicks = draw;
        fireChangeEvent();
    }

    public Paint getOpenTickPaint()
    {
        return openTickPaint;
    }

    public void setOpenTickPaint(Paint paint)
    {
        openTickPaint = paint;
        fireChangeEvent();
    }

    public Paint getCloseTickPaint()
    {
        return closeTickPaint;
    }

    public void setCloseTickPaint(Paint paint)
    {
        closeTickPaint = paint;
        fireChangeEvent();
    }

    public double getTickLength()
    {
        return tickLength;
    }

    public void setTickLength(double length)
    {
        tickLength = length;
        fireChangeEvent();
    }

    public Range findRangeBounds(XYDataset dataset)
    {
        if(dataset != null)
            return DatasetUtilities.findRangeBounds(dataset, true);
        else
            return null;
    }

    public void drawItem(Graphics2D g2, XYItemRendererState state, Rectangle2D dataArea, PlotRenderingInfo info, XYPlot plot, ValueAxis domainAxis, ValueAxis rangeAxis, 
            XYDataset dataset, int series, int item, CrosshairState crosshairState, int pass)
    {
        double x = dataset.getXValue(series, item);
        if(!domainAxis.getRange().contains(x))
            return;
        double xx = domainAxis.valueToJava2D(x, dataArea, plot.getDomainAxisEdge());
        java.awt.Shape entityArea = null;
        org.jfree.chart.entity.EntityCollection entities = null;
        if(info != null)
            entities = info.getOwner().getEntityCollection();
        PlotOrientation orientation = plot.getOrientation();
        org.jfree.ui.RectangleEdge location = plot.getRangeAxisEdge();
        Paint itemPaint = getItemPaint(series, item);
        java.awt.Stroke itemStroke = getItemStroke(series, item);
        g2.setPaint(itemPaint);
        g2.setStroke(itemStroke);
        if(dataset instanceof OHLCDataset)
        {
            OHLCDataset hld = (OHLCDataset)dataset;
            double yHigh = hld.getHighValue(series, item);
            double yLow = hld.getLowValue(series, item);
            if(!java.lang.Double.isNaN(yHigh) && !java.lang.Double.isNaN(yLow))
            {
                double yyHigh = rangeAxis.valueToJava2D(yHigh, dataArea, location);
                double yyLow = rangeAxis.valueToJava2D(yLow, dataArea, location);
                if(orientation == PlotOrientation.HORIZONTAL)
                {
                    g2.draw(new java.awt.geom.Line2D.Double(yyLow, xx, yyHigh, xx));
                    entityArea = new java.awt.geom.Rectangle2D.Double(Math.min(yyLow, yyHigh), xx - 1.0D, Math.abs(yyHigh - yyLow), 2D);
                } else
                if(orientation == PlotOrientation.VERTICAL)
                {
                    g2.draw(new java.awt.geom.Line2D.Double(xx, yyLow, xx, yyHigh));
                    entityArea = new java.awt.geom.Rectangle2D.Double(xx - 1.0D, Math.min(yyLow, yyHigh), 2D, Math.abs(yyHigh - yyLow));
                }
            }
            double delta = getTickLength();
            if(domainAxis.isInverted())
                delta = -delta;
            if(getDrawOpenTicks())
            {
                double yOpen = hld.getOpenValue(series, item);
                if(!java.lang.Double.isNaN(yOpen))
                {
                    double yyOpen = rangeAxis.valueToJava2D(yOpen, dataArea, location);
                    if(openTickPaint != null)
                        g2.setPaint(openTickPaint);
                    else
                        g2.setPaint(itemPaint);
                    if(orientation == PlotOrientation.HORIZONTAL)
                        g2.draw(new java.awt.geom.Line2D.Double(yyOpen, xx + delta, yyOpen, xx));
                    else
                    if(orientation == PlotOrientation.VERTICAL)
                        g2.draw(new java.awt.geom.Line2D.Double(xx - delta, yyOpen, xx, yyOpen));
                }
            }
            if(getDrawCloseTicks())
            {
                double yClose = hld.getCloseValue(series, item);
                if(!java.lang.Double.isNaN(yClose))
                {
                    double yyClose = rangeAxis.valueToJava2D(yClose, dataArea, location);
                    if(closeTickPaint != null)
                        g2.setPaint(closeTickPaint);
                    else
                        g2.setPaint(itemPaint);
                    if(orientation == PlotOrientation.HORIZONTAL)
                        g2.draw(new java.awt.geom.Line2D.Double(yyClose, xx, yyClose, xx - delta));
                    else
                    if(orientation == PlotOrientation.VERTICAL)
                        g2.draw(new java.awt.geom.Line2D.Double(xx, yyClose, xx + delta, yyClose));
                }
            }
        } else
        if(item > 0)
        {
            double x0 = dataset.getXValue(series, item - 1);
            double y0 = dataset.getYValue(series, item - 1);
            double y = dataset.getYValue(series, item);
            if(java.lang.Double.isNaN(x0) || java.lang.Double.isNaN(y0) || java.lang.Double.isNaN(y))
                return;
            double xx0 = domainAxis.valueToJava2D(x0, dataArea, plot.getDomainAxisEdge());
            double yy0 = rangeAxis.valueToJava2D(y0, dataArea, location);
            double yy = rangeAxis.valueToJava2D(y, dataArea, location);
            if(orientation == PlotOrientation.HORIZONTAL)
                g2.draw(new java.awt.geom.Line2D.Double(yy0, xx0, yy, xx));
            else
            if(orientation == PlotOrientation.VERTICAL)
                g2.draw(new java.awt.geom.Line2D.Double(xx0, yy0, xx, yy));
        }
        if(entities != null)
            addEntity(entities, entityArea, dataset, series, item, 0.0D, 0.0D);
    }

    public Object clone()
        throws CloneNotSupportedException
    {
        return super.clone();
    }

    public boolean equals(Object obj)
    {
        if(this == obj)
            return true;
        if(!(obj instanceof HighLowRenderer))
            return false;
        HighLowRenderer that = (HighLowRenderer)obj;
        if(drawOpenTicks != that.drawOpenTicks)
            return false;
        if(drawCloseTicks != that.drawCloseTicks)
            return false;
        if(!PaintUtilities.equal(openTickPaint, that.openTickPaint))
            return false;
        if(!PaintUtilities.equal(closeTickPaint, that.closeTickPaint))
            return false;
        if(tickLength != that.tickLength)
            return false;
        return super.equals(obj);
    }

    private void readObject(ObjectInputStream stream)
        throws IOException, ClassNotFoundException
    {
        stream.defaultReadObject();
        openTickPaint = SerialUtilities.readPaint(stream);
        closeTickPaint = SerialUtilities.readPaint(stream);
    }

    private void writeObject(ObjectOutputStream stream)
        throws IOException
    {
        stream.defaultWriteObject();
        SerialUtilities.writePaint(openTickPaint, stream);
        SerialUtilities.writePaint(closeTickPaint, stream);
    }

    private static final long serialVersionUID = 0x8f1847c4e43b38bcL;
    private boolean drawOpenTicks;
    private boolean drawCloseTicks;
    private transient Paint openTickPaint;
    private transient Paint closeTickPaint;
    private double tickLength;
}
