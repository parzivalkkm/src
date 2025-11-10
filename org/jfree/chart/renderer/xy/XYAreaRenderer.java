// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XYAreaRenderer.java

package org.jfree.chart.renderer.xy;

import java.awt.*;
import java.awt.geom.*;
import java.io.*;
import org.jfree.chart.HashUtilities;
import org.jfree.chart.LegendItem;
import org.jfree.chart.axis.ValueAxis;
import org.jfree.chart.labels.XYSeriesLabelGenerator;
import org.jfree.chart.labels.XYToolTipGenerator;
import org.jfree.chart.plot.*;
import org.jfree.chart.urls.XYURLGenerator;
import org.jfree.data.xy.XYDataset;
import org.jfree.io.SerialUtilities;
import org.jfree.ui.GradientPaintTransformer;
import org.jfree.ui.StandardGradientPaintTransformer;
import org.jfree.util.PublicCloneable;
import org.jfree.util.ShapeUtilities;

// Referenced classes of package org.jfree.chart.renderer.xy:
//            AbstractXYItemRenderer, XYItemRenderer, XYItemRendererState

public class XYAreaRenderer extends AbstractXYItemRenderer
    implements XYItemRenderer, PublicCloneable
{
    static class XYAreaRendererState extends XYItemRendererState
    {

        public GeneralPath area;
        public Line2D line;

        public XYAreaRendererState(PlotRenderingInfo info)
        {
            super(info);
            area = new GeneralPath();
            line = new java.awt.geom.Line2D.Double();
        }
    }


    public XYAreaRenderer()
    {
        this(4);
    }

    public XYAreaRenderer(int type)
    {
        this(type, null, null);
    }

    public XYAreaRenderer(int type, XYToolTipGenerator toolTipGenerator, XYURLGenerator urlGenerator)
    {
        setBaseToolTipGenerator(toolTipGenerator);
        setURLGenerator(urlGenerator);
        if(type == 1)
            plotShapes = true;
        if(type == 2)
            plotLines = true;
        if(type == 3)
        {
            plotShapes = true;
            plotLines = true;
        }
        if(type == 4)
            plotArea = true;
        if(type == 5)
        {
            plotArea = true;
            plotShapes = true;
        }
        showOutline = false;
        GeneralPath area = new GeneralPath();
        area.moveTo(0.0F, -4F);
        area.lineTo(3F, -2F);
        area.lineTo(4F, 4F);
        area.lineTo(-4F, 4F);
        area.lineTo(-3F, -2F);
        area.closePath();
        legendArea = area;
        useFillPaint = false;
        gradientTransformer = new StandardGradientPaintTransformer();
    }

    public boolean getPlotShapes()
    {
        return plotShapes;
    }

    public boolean getPlotLines()
    {
        return plotLines;
    }

    public boolean getPlotArea()
    {
        return plotArea;
    }

    public boolean isOutline()
    {
        return showOutline;
    }

    public void setOutline(boolean show)
    {
        showOutline = show;
        fireChangeEvent();
    }

    public Shape getLegendArea()
    {
        return legendArea;
    }

    public void setLegendArea(Shape area)
    {
        if(area == null)
        {
            throw new IllegalArgumentException("Null 'area' argument.");
        } else
        {
            legendArea = area;
            fireChangeEvent();
            return;
        }
    }

    public boolean getUseFillPaint()
    {
        return useFillPaint;
    }

    public void setUseFillPaint(boolean use)
    {
        useFillPaint = use;
        fireChangeEvent();
    }

    public GradientPaintTransformer getGradientTransformer()
    {
        return gradientTransformer;
    }

    public void setGradientTransformer(GradientPaintTransformer transformer)
    {
        if(transformer == null)
        {
            throw new IllegalArgumentException("Null 'transformer' argument.");
        } else
        {
            gradientTransformer = transformer;
            fireChangeEvent();
            return;
        }
    }

    public XYItemRendererState initialise(Graphics2D g2, Rectangle2D dataArea, XYPlot plot, XYDataset data, PlotRenderingInfo info)
    {
        XYAreaRendererState state = new XYAreaRendererState(info);
        state.setProcessVisibleItemsOnly(false);
        return state;
    }

    public LegendItem getLegendItem(int datasetIndex, int series)
    {
        LegendItem result = null;
        XYPlot xyplot = getPlot();
        if(xyplot != null)
        {
            XYDataset dataset = xyplot.getDataset(datasetIndex);
            if(dataset != null)
            {
                XYSeriesLabelGenerator lg = getLegendItemLabelGenerator();
                String label = lg.generateLabel(dataset, series);
                String description = label;
                String toolTipText = null;
                if(getLegendItemToolTipGenerator() != null)
                    toolTipText = getLegendItemToolTipGenerator().generateLabel(dataset, series);
                String urlText = null;
                if(getLegendItemURLGenerator() != null)
                    urlText = getLegendItemURLGenerator().generateLabel(dataset, series);
                java.awt.Paint paint = lookupSeriesPaint(series);
                result = new LegendItem(label, description, toolTipText, urlText, legendArea, paint);
                result.setLabelFont(lookupLegendTextFont(series));
                java.awt.Paint labelPaint = lookupLegendTextPaint(series);
                if(labelPaint != null)
                    result.setLabelPaint(labelPaint);
                result.setDataset(dataset);
                result.setDatasetIndex(datasetIndex);
                result.setSeriesKey(dataset.getSeriesKey(series));
                result.setSeriesIndex(series);
            }
        }
        return result;
    }

    public void drawItem(Graphics2D g2, XYItemRendererState state, Rectangle2D dataArea, PlotRenderingInfo info, XYPlot plot, ValueAxis domainAxis, ValueAxis rangeAxis, 
            XYDataset dataset, int series, int item, CrosshairState crosshairState, int pass)
    {
        if(!getItemVisible(series, item))
            return;
        XYAreaRendererState areaState = (XYAreaRendererState)state;
        double x1 = dataset.getXValue(series, item);
        double y1 = dataset.getYValue(series, item);
        if(java.lang.Double.isNaN(y1))
            y1 = 0.0D;
        double transX1 = domainAxis.valueToJava2D(x1, dataArea, plot.getDomainAxisEdge());
        double transY1 = rangeAxis.valueToJava2D(y1, dataArea, plot.getRangeAxisEdge());
        int itemCount = dataset.getItemCount(series);
        double x0 = dataset.getXValue(series, Math.max(item - 1, 0));
        double y0 = dataset.getYValue(series, Math.max(item - 1, 0));
        if(java.lang.Double.isNaN(y0))
            y0 = 0.0D;
        double transX0 = domainAxis.valueToJava2D(x0, dataArea, plot.getDomainAxisEdge());
        double transY0 = rangeAxis.valueToJava2D(y0, dataArea, plot.getRangeAxisEdge());
        double x2 = dataset.getXValue(series, Math.min(item + 1, itemCount - 1));
        double y2 = dataset.getYValue(series, Math.min(item + 1, itemCount - 1));
        if(java.lang.Double.isNaN(y2))
            y2 = 0.0D;
        double transX2 = domainAxis.valueToJava2D(x2, dataArea, plot.getDomainAxisEdge());
        double transY2 = rangeAxis.valueToJava2D(y2, dataArea, plot.getRangeAxisEdge());
        double transZero = rangeAxis.valueToJava2D(0.0D, dataArea, plot.getRangeAxisEdge());
        GeneralPath hotspot = new GeneralPath();
        if(plot.getOrientation() == PlotOrientation.HORIZONTAL)
        {
            moveTo(hotspot, transZero, (transX0 + transX1) / 2D);
            lineTo(hotspot, (transY0 + transY1) / 2D, (transX0 + transX1) / 2D);
            lineTo(hotspot, transY1, transX1);
            lineTo(hotspot, (transY1 + transY2) / 2D, (transX1 + transX2) / 2D);
            lineTo(hotspot, transZero, (transX1 + transX2) / 2D);
        } else
        {
            moveTo(hotspot, (transX0 + transX1) / 2D, transZero);
            lineTo(hotspot, (transX0 + transX1) / 2D, (transY0 + transY1) / 2D);
            lineTo(hotspot, transX1, transY1);
            lineTo(hotspot, (transX1 + transX2) / 2D, (transY1 + transY2) / 2D);
            lineTo(hotspot, (transX1 + transX2) / 2D, transZero);
        }
        hotspot.closePath();
        if(item == 0)
        {
            areaState.area = new GeneralPath();
            double zero = rangeAxis.valueToJava2D(0.0D, dataArea, plot.getRangeAxisEdge());
            if(plot.getOrientation() == PlotOrientation.VERTICAL)
                moveTo(areaState.area, transX1, zero);
            else
            if(plot.getOrientation() == PlotOrientation.HORIZONTAL)
                moveTo(areaState.area, zero, transX1);
        }
        if(plot.getOrientation() == PlotOrientation.VERTICAL)
            lineTo(areaState.area, transX1, transY1);
        else
        if(plot.getOrientation() == PlotOrientation.HORIZONTAL)
            lineTo(areaState.area, transY1, transX1);
        PlotOrientation orientation = plot.getOrientation();
        java.awt.Paint paint = getItemPaint(series, item);
        java.awt.Stroke stroke = getItemStroke(series, item);
        g2.setPaint(paint);
        g2.setStroke(stroke);
        Shape shape = null;
        if(getPlotShapes())
        {
            shape = getItemShape(series, item);
            if(orientation == PlotOrientation.VERTICAL)
                shape = ShapeUtilities.createTranslatedShape(shape, transX1, transY1);
            else
            if(orientation == PlotOrientation.HORIZONTAL)
                shape = ShapeUtilities.createTranslatedShape(shape, transY1, transX1);
            g2.draw(shape);
        }
        if(getPlotLines() && item > 0)
        {
            if(plot.getOrientation() == PlotOrientation.VERTICAL)
                areaState.line.setLine(transX0, transY0, transX1, transY1);
            else
            if(plot.getOrientation() == PlotOrientation.HORIZONTAL)
                areaState.line.setLine(transY0, transX0, transY1, transX1);
            g2.draw(areaState.line);
        }
        if(getPlotArea() && item > 0 && item == itemCount - 1)
        {
            if(orientation == PlotOrientation.VERTICAL)
            {
                lineTo(areaState.area, transX1, transZero);
                areaState.area.closePath();
            } else
            if(orientation == PlotOrientation.HORIZONTAL)
            {
                lineTo(areaState.area, transZero, transX1);
                areaState.area.closePath();
            }
            if(useFillPaint)
                paint = lookupSeriesFillPaint(series);
            if(paint instanceof GradientPaint)
            {
                GradientPaint gp = (GradientPaint)paint;
                GradientPaint adjGP = gradientTransformer.transform(gp, dataArea);
                g2.setPaint(adjGP);
            }
            g2.fill(areaState.area);
            if(isOutline())
            {
                Shape area = areaState.area;
                java.awt.Stroke outlineStroke = lookupSeriesOutlineStroke(series);
                if(outlineStroke instanceof BasicStroke)
                {
                    BasicStroke bs = (BasicStroke)outlineStroke;
                    if(bs.getDashArray() != null)
                    {
                        Area poly = new Area(areaState.area);
                        Area clip = new Area(new java.awt.geom.Rectangle2D.Double(dataArea.getX() - 5D, dataArea.getY() - 5D, dataArea.getWidth() + 10D, dataArea.getHeight() + 10D));
                        poly.intersect(clip);
                        area = poly;
                    }
                }
                g2.setStroke(outlineStroke);
                g2.setPaint(lookupSeriesOutlinePaint(series));
                g2.draw(area);
            }
        }
        int domainAxisIndex = plot.getDomainAxisIndex(domainAxis);
        int rangeAxisIndex = plot.getRangeAxisIndex(rangeAxis);
        updateCrosshairValues(crosshairState, x1, y1, domainAxisIndex, rangeAxisIndex, transX1, transY1, orientation);
        org.jfree.chart.entity.EntityCollection entities = state.getEntityCollection();
        if(entities != null)
            addEntity(entities, hotspot, dataset, series, item, 0.0D, 0.0D);
    }

    public Object clone()
        throws CloneNotSupportedException
    {
        XYAreaRenderer clone = (XYAreaRenderer)super.clone();
        clone.legendArea = ShapeUtilities.clone(legendArea);
        return clone;
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof XYAreaRenderer))
            return false;
        XYAreaRenderer that = (XYAreaRenderer)obj;
        if(plotArea != that.plotArea)
            return false;
        if(plotLines != that.plotLines)
            return false;
        if(plotShapes != that.plotShapes)
            return false;
        if(showOutline != that.showOutline)
            return false;
        if(useFillPaint != that.useFillPaint)
            return false;
        if(!gradientTransformer.equals(that.gradientTransformer))
            return false;
        return ShapeUtilities.equal(legendArea, that.legendArea);
    }

    public int hashCode()
    {
        int result = super.hashCode();
        result = HashUtilities.hashCode(result, plotArea);
        result = HashUtilities.hashCode(result, plotLines);
        result = HashUtilities.hashCode(result, plotShapes);
        result = HashUtilities.hashCode(result, useFillPaint);
        return result;
    }

    private void readObject(ObjectInputStream stream)
        throws IOException, ClassNotFoundException
    {
        stream.defaultReadObject();
        legendArea = SerialUtilities.readShape(stream);
    }

    private void writeObject(ObjectOutputStream stream)
        throws IOException
    {
        stream.defaultWriteObject();
        SerialUtilities.writeShape(legendArea, stream);
    }

    private static final long serialVersionUID = 0xc1ccd6ccd0e917f5L;
    public static final int SHAPES = 1;
    public static final int LINES = 2;
    public static final int SHAPES_AND_LINES = 3;
    public static final int AREA = 4;
    public static final int AREA_AND_SHAPES = 5;
    private boolean plotShapes;
    private boolean plotLines;
    private boolean plotArea;
    private boolean showOutline;
    private transient Shape legendArea;
    private boolean useFillPaint;
    private GradientPaintTransformer gradientTransformer;
}
