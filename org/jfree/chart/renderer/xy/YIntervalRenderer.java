// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   YIntervalRenderer.java

package org.jfree.chart.renderer.xy;

import java.awt.Graphics2D;
import java.awt.geom.*;
import java.io.Serializable;
import org.jfree.chart.ChartRenderingInfo;
import org.jfree.chart.axis.ValueAxis;
import org.jfree.chart.labels.ItemLabelPosition;
import org.jfree.chart.labels.XYItemLabelGenerator;
import org.jfree.chart.plot.*;
import org.jfree.data.Range;
import org.jfree.data.xy.IntervalXYDataset;
import org.jfree.data.xy.XYDataset;
import org.jfree.text.TextUtilities;
import org.jfree.util.*;

// Referenced classes of package org.jfree.chart.renderer.xy:
//            AbstractXYItemRenderer, XYItemRenderer, XYItemRendererState

public class YIntervalRenderer extends AbstractXYItemRenderer
    implements XYItemRenderer, Cloneable, PublicCloneable, Serializable
{

    public YIntervalRenderer()
    {
        additionalItemLabelGenerator = null;
    }

    public XYItemLabelGenerator getAdditionalItemLabelGenerator()
    {
        return additionalItemLabelGenerator;
    }

    public void setAdditionalItemLabelGenerator(XYItemLabelGenerator generator)
    {
        additionalItemLabelGenerator = generator;
        fireChangeEvent();
    }

    public Range findRangeBounds(XYDataset dataset)
    {
        return findRangeBounds(dataset, true);
    }

    public void drawItem(Graphics2D g2, XYItemRendererState state, Rectangle2D dataArea, PlotRenderingInfo info, XYPlot plot, ValueAxis domainAxis, ValueAxis rangeAxis, 
            XYDataset dataset, int series, int item, CrosshairState crosshairState, int pass)
    {
        org.jfree.chart.entity.EntityCollection entities = null;
        if(info != null)
            entities = info.getOwner().getEntityCollection();
        IntervalXYDataset intervalDataset = (IntervalXYDataset)dataset;
        double x = intervalDataset.getXValue(series, item);
        double yLow = intervalDataset.getStartYValue(series, item);
        double yHigh = intervalDataset.getEndYValue(series, item);
        org.jfree.ui.RectangleEdge xAxisLocation = plot.getDomainAxisEdge();
        org.jfree.ui.RectangleEdge yAxisLocation = plot.getRangeAxisEdge();
        double xx = domainAxis.valueToJava2D(x, dataArea, xAxisLocation);
        double yyLow = rangeAxis.valueToJava2D(yLow, dataArea, yAxisLocation);
        double yyHigh = rangeAxis.valueToJava2D(yHigh, dataArea, yAxisLocation);
        java.awt.Paint p = getItemPaint(series, item);
        java.awt.Stroke s = getItemStroke(series, item);
        Line2D line = null;
        java.awt.Shape shape = getItemShape(series, item);
        java.awt.Shape top = null;
        java.awt.Shape bottom = null;
        PlotOrientation orientation = plot.getOrientation();
        if(orientation == PlotOrientation.HORIZONTAL)
        {
            line = new java.awt.geom.Line2D.Double(yyLow, xx, yyHigh, xx);
            top = ShapeUtilities.createTranslatedShape(shape, yyHigh, xx);
            bottom = ShapeUtilities.createTranslatedShape(shape, yyLow, xx);
        } else
        if(orientation == PlotOrientation.VERTICAL)
        {
            line = new java.awt.geom.Line2D.Double(xx, yyLow, xx, yyHigh);
            top = ShapeUtilities.createTranslatedShape(shape, xx, yyHigh);
            bottom = ShapeUtilities.createTranslatedShape(shape, xx, yyLow);
        }
        g2.setPaint(p);
        g2.setStroke(s);
        g2.draw(line);
        g2.fill(top);
        g2.fill(bottom);
        if(isItemLabelVisible(series, item))
        {
            drawItemLabel(g2, orientation, dataset, series, item, xx, yyHigh, false);
            drawAdditionalItemLabel(g2, orientation, dataset, series, item, xx, yyLow);
        }
        if(entities != null)
            addEntity(entities, line.getBounds(), dataset, series, item, 0.0D, 0.0D);
    }

    private void drawAdditionalItemLabel(Graphics2D g2, PlotOrientation orientation, XYDataset dataset, int series, int item, double x, 
            double y)
    {
        if(additionalItemLabelGenerator == null)
        {
            return;
        } else
        {
            java.awt.Font labelFont = getItemLabelFont(series, item);
            java.awt.Paint paint = getItemLabelPaint(series, item);
            g2.setFont(labelFont);
            g2.setPaint(paint);
            String label = additionalItemLabelGenerator.generateLabel(dataset, series, item);
            ItemLabelPosition position = getNegativeItemLabelPosition(series, item);
            Point2D anchorPoint = calculateLabelAnchorPoint(position.getItemLabelAnchor(), x, y, orientation);
            TextUtilities.drawRotatedString(label, g2, (float)anchorPoint.getX(), (float)anchorPoint.getY(), position.getTextAnchor(), position.getAngle(), position.getRotationAnchor());
            return;
        }
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof YIntervalRenderer))
            return false;
        YIntervalRenderer that = (YIntervalRenderer)obj;
        if(!ObjectUtilities.equal(additionalItemLabelGenerator, that.additionalItemLabelGenerator))
            return false;
        else
            return super.equals(obj);
    }

    public Object clone()
        throws CloneNotSupportedException
    {
        return super.clone();
    }

    private static final long serialVersionUID = 0xd709dbaebcedfe64L;
    private XYItemLabelGenerator additionalItemLabelGenerator;
}
