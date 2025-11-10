// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XYStepRenderer.java

package org.jfree.chart.renderer.xy;

import java.awt.Graphics2D;
import java.awt.geom.Line2D;
import java.awt.geom.Rectangle2D;
import java.io.Serializable;
import org.jfree.chart.HashUtilities;
import org.jfree.chart.axis.ValueAxis;
import org.jfree.chart.labels.XYToolTipGenerator;
import org.jfree.chart.plot.*;
import org.jfree.chart.urls.XYURLGenerator;
import org.jfree.data.xy.XYDataset;
import org.jfree.util.PublicCloneable;

// Referenced classes of package org.jfree.chart.renderer.xy:
//            XYLineAndShapeRenderer, XYItemRenderer, XYItemRendererState

public class XYStepRenderer extends XYLineAndShapeRenderer
    implements XYItemRenderer, Cloneable, PublicCloneable, Serializable
{

    public XYStepRenderer()
    {
        this(null, null);
    }

    public XYStepRenderer(XYToolTipGenerator toolTipGenerator, XYURLGenerator urlGenerator)
    {
        stepPoint = 1.0D;
        setBaseToolTipGenerator(toolTipGenerator);
        setURLGenerator(urlGenerator);
        setBaseShapesVisible(false);
    }

    public double getStepPoint()
    {
        return stepPoint;
    }

    public void setStepPoint(double stepPoint)
    {
        if(stepPoint < 0.0D || stepPoint > 1.0D)
        {
            throw new IllegalArgumentException("Requires stepPoint in [0.0;1.0]");
        } else
        {
            this.stepPoint = stepPoint;
            fireChangeEvent();
            return;
        }
    }

    public void drawItem(Graphics2D g2, XYItemRendererState state, Rectangle2D dataArea, PlotRenderingInfo info, XYPlot plot, ValueAxis domainAxis, ValueAxis rangeAxis, 
            XYDataset dataset, int series, int item, CrosshairState crosshairState, int pass)
    {
        if(!getItemVisible(series, item))
            return;
        PlotOrientation orientation = plot.getOrientation();
        java.awt.Paint seriesPaint = getItemPaint(series, item);
        java.awt.Stroke seriesStroke = getItemStroke(series, item);
        g2.setPaint(seriesPaint);
        g2.setStroke(seriesStroke);
        double x1 = dataset.getXValue(series, item);
        double y1 = dataset.getYValue(series, item);
        org.jfree.ui.RectangleEdge xAxisLocation = plot.getDomainAxisEdge();
        org.jfree.ui.RectangleEdge yAxisLocation = plot.getRangeAxisEdge();
        double transX1 = domainAxis.valueToJava2D(x1, dataArea, xAxisLocation);
        double transY1 = Double.isNaN(y1) ? (0.0D / 0.0D) : rangeAxis.valueToJava2D(y1, dataArea, yAxisLocation);
        if(pass == 0 && item > 0)
        {
            double x0 = dataset.getXValue(series, item - 1);
            double y0 = dataset.getYValue(series, item - 1);
            double transX0 = domainAxis.valueToJava2D(x0, dataArea, xAxisLocation);
            double transY0 = Double.isNaN(y0) ? (0.0D / 0.0D) : rangeAxis.valueToJava2D(y0, dataArea, yAxisLocation);
            if(orientation == PlotOrientation.HORIZONTAL)
            {
                if(transY0 == transY1)
                {
                    drawLine(g2, state.workingLine, transY0, transX0, transY1, transX1);
                } else
                {
                    double transXs = transX0 + getStepPoint() * (transX1 - transX0);
                    drawLine(g2, state.workingLine, transY0, transX0, transY0, transXs);
                    drawLine(g2, state.workingLine, transY0, transXs, transY1, transXs);
                    drawLine(g2, state.workingLine, transY1, transXs, transY1, transX1);
                }
            } else
            if(orientation == PlotOrientation.VERTICAL)
                if(transY0 == transY1)
                {
                    drawLine(g2, state.workingLine, transX0, transY0, transX1, transY1);
                } else
                {
                    double transXs = transX0 + getStepPoint() * (transX1 - transX0);
                    drawLine(g2, state.workingLine, transX0, transY0, transXs, transY0);
                    drawLine(g2, state.workingLine, transXs, transY0, transXs, transY1);
                    drawLine(g2, state.workingLine, transXs, transY1, transX1, transY1);
                }
            int domainAxisIndex = plot.getDomainAxisIndex(domainAxis);
            int rangeAxisIndex = plot.getRangeAxisIndex(rangeAxis);
            updateCrosshairValues(crosshairState, x1, y1, domainAxisIndex, rangeAxisIndex, transX1, transY1, orientation);
            org.jfree.chart.entity.EntityCollection entities = state.getEntityCollection();
            if(entities != null)
                addEntity(entities, null, dataset, series, item, transX1, transY1);
        }
        if(pass == 1 && isItemLabelVisible(series, item))
        {
            double xx = transX1;
            double yy = transY1;
            if(orientation == PlotOrientation.HORIZONTAL)
            {
                xx = transY1;
                yy = transX1;
            }
            drawItemLabel(g2, orientation, dataset, series, item, xx, yy, y1 < 0.0D);
        }
    }

    private void drawLine(Graphics2D g2, Line2D line, double x0, double y0, double x1, double y1)
    {
        if(Double.isNaN(x0) || Double.isNaN(x1) || Double.isNaN(y0) || Double.isNaN(y1))
        {
            return;
        } else
        {
            line.setLine(x0, y0, x1, y1);
            g2.draw(line);
            return;
        }
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof XYLineAndShapeRenderer))
            return false;
        XYStepRenderer that = (XYStepRenderer)obj;
        if(stepPoint != that.stepPoint)
            return false;
        else
            return super.equals(obj);
    }

    public int hashCode()
    {
        return HashUtilities.hashCode(super.hashCode(), stepPoint);
    }

    public Object clone()
        throws CloneNotSupportedException
    {
        return super.clone();
    }

    private static final long serialVersionUID = 0x843c652a804e0534L;
    private double stepPoint;
}
