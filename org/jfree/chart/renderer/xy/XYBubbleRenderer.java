// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XYBubbleRenderer.java

package org.jfree.chart.renderer.xy;

import java.awt.Graphics2D;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Rectangle2D;
import org.jfree.chart.ChartRenderingInfo;
import org.jfree.chart.LegendItem;
import org.jfree.chart.axis.ValueAxis;
import org.jfree.chart.labels.XYSeriesLabelGenerator;
import org.jfree.chart.plot.*;
import org.jfree.data.xy.XYDataset;
import org.jfree.data.xy.XYZDataset;
import org.jfree.util.PublicCloneable;

// Referenced classes of package org.jfree.chart.renderer.xy:
//            AbstractXYItemRenderer, XYItemRenderer, XYItemRendererState

public class XYBubbleRenderer extends AbstractXYItemRenderer
    implements XYItemRenderer, PublicCloneable
{

    public XYBubbleRenderer()
    {
        this(0);
    }

    public XYBubbleRenderer(int scaleType)
    {
        if(scaleType < 0 || scaleType > 2)
        {
            throw new IllegalArgumentException("Invalid 'scaleType'.");
        } else
        {
            this.scaleType = scaleType;
            setBaseLegendShape(new java.awt.geom.Ellipse2D.Double(-4D, -4D, 8D, 8D));
            return;
        }
    }

    public int getScaleType()
    {
        return scaleType;
    }

    public void drawItem(Graphics2D g2, XYItemRendererState state, Rectangle2D dataArea, PlotRenderingInfo info, XYPlot plot, ValueAxis domainAxis, ValueAxis rangeAxis, 
            XYDataset dataset, int series, int item, CrosshairState crosshairState, int pass)
    {
        if(!getItemVisible(series, item))
            return;
        PlotOrientation orientation = plot.getOrientation();
        double x = dataset.getXValue(series, item);
        double y = dataset.getYValue(series, item);
        double z = (0.0D / 0.0D);
        if(dataset instanceof XYZDataset)
        {
            XYZDataset xyzData = (XYZDataset)dataset;
            z = xyzData.getZValue(series, item);
        }
        if(!java.lang.Double.isNaN(z))
        {
            org.jfree.ui.RectangleEdge domainAxisLocation = plot.getDomainAxisEdge();
            org.jfree.ui.RectangleEdge rangeAxisLocation = plot.getRangeAxisEdge();
            double transX = domainAxis.valueToJava2D(x, dataArea, domainAxisLocation);
            double transY = rangeAxis.valueToJava2D(y, dataArea, rangeAxisLocation);
            double transDomain = 0.0D;
            double transRange = 0.0D;
            switch(getScaleType())
            {
            case 1: // '\001'
            {
                double zero = domainAxis.valueToJava2D(0.0D, dataArea, domainAxisLocation);
                transDomain = domainAxis.valueToJava2D(z, dataArea, domainAxisLocation) - zero;
                transRange = transDomain;
                break;
            }

            case 2: // '\002'
            {
                double zero = rangeAxis.valueToJava2D(0.0D, dataArea, rangeAxisLocation);
                transRange = zero - rangeAxis.valueToJava2D(z, dataArea, rangeAxisLocation);
                transDomain = transRange;
                break;
            }

            default:
            {
                double zero1 = domainAxis.valueToJava2D(0.0D, dataArea, domainAxisLocation);
                double zero2 = rangeAxis.valueToJava2D(0.0D, dataArea, rangeAxisLocation);
                transDomain = domainAxis.valueToJava2D(z, dataArea, domainAxisLocation) - zero1;
                transRange = zero2 - rangeAxis.valueToJava2D(z, dataArea, rangeAxisLocation);
                break;
            }
            }
            transDomain = Math.abs(transDomain);
            transRange = Math.abs(transRange);
            Ellipse2D circle = null;
            if(orientation == PlotOrientation.VERTICAL)
                circle = new java.awt.geom.Ellipse2D.Double(transX - transDomain / 2D, transY - transRange / 2D, transDomain, transRange);
            else
            if(orientation == PlotOrientation.HORIZONTAL)
                circle = new java.awt.geom.Ellipse2D.Double(transY - transRange / 2D, transX - transDomain / 2D, transRange, transDomain);
            g2.setPaint(getItemPaint(series, item));
            g2.fill(circle);
            g2.setStroke(getItemOutlineStroke(series, item));
            g2.setPaint(getItemOutlinePaint(series, item));
            g2.draw(circle);
            if(isItemLabelVisible(series, item))
                if(orientation == PlotOrientation.VERTICAL)
                    drawItemLabel(g2, orientation, dataset, series, item, transX, transY, false);
                else
                if(orientation == PlotOrientation.HORIZONTAL)
                    drawItemLabel(g2, orientation, dataset, series, item, transY, transX, false);
            org.jfree.chart.entity.EntityCollection entities = null;
            if(info != null)
            {
                entities = info.getOwner().getEntityCollection();
                if(entities != null && circle.intersects(dataArea))
                    addEntity(entities, circle, dataset, series, item, circle.getCenterX(), circle.getCenterY());
            }
            int domainAxisIndex = plot.getDomainAxisIndex(domainAxis);
            int rangeAxisIndex = plot.getRangeAxisIndex(rangeAxis);
            updateCrosshairValues(crosshairState, x, y, domainAxisIndex, rangeAxisIndex, transX, transY, orientation);
        }
    }

    public LegendItem getLegendItem(int datasetIndex, int series)
    {
        LegendItem result = null;
        XYPlot plot = getPlot();
        if(plot == null)
            return null;
        XYDataset dataset = plot.getDataset(datasetIndex);
        if(dataset != null && getItemVisible(series, 0))
        {
            String label = getLegendItemLabelGenerator().generateLabel(dataset, series);
            String description = label;
            String toolTipText = null;
            if(getLegendItemToolTipGenerator() != null)
                toolTipText = getLegendItemToolTipGenerator().generateLabel(dataset, series);
            String urlText = null;
            if(getLegendItemURLGenerator() != null)
                urlText = getLegendItemURLGenerator().generateLabel(dataset, series);
            java.awt.Shape shape = lookupLegendShape(series);
            java.awt.Paint paint = lookupSeriesPaint(series);
            java.awt.Paint outlinePaint = lookupSeriesOutlinePaint(series);
            java.awt.Stroke outlineStroke = lookupSeriesOutlineStroke(series);
            result = new LegendItem(label, description, toolTipText, urlText, shape, paint, outlineStroke, outlinePaint);
            result.setLabelFont(lookupLegendTextFont(series));
            java.awt.Paint labelPaint = lookupLegendTextPaint(series);
            if(labelPaint != null)
                result.setLabelPaint(labelPaint);
            result.setDataset(dataset);
            result.setDatasetIndex(datasetIndex);
            result.setSeriesKey(dataset.getSeriesKey(series));
            result.setSeriesIndex(series);
        }
        return result;
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof XYBubbleRenderer))
            return false;
        XYBubbleRenderer that = (XYBubbleRenderer)obj;
        if(scaleType != that.scaleType)
            return false;
        else
            return super.equals(obj);
    }

    public Object clone()
        throws CloneNotSupportedException
    {
        return super.clone();
    }

    public static final long serialVersionUID = 0xb787c24eecf27a5bL;
    public static final int SCALE_ON_BOTH_AXES = 0;
    public static final int SCALE_ON_DOMAIN_AXIS = 1;
    public static final int SCALE_ON_RANGE_AXIS = 2;
    private int scaleType;
}
