// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StackedXYBarRenderer.java

package org.jfree.chart.renderer.xy;

import java.awt.Graphics2D;
import java.awt.geom.Rectangle2D;
import org.jfree.chart.ChartRenderingInfo;
import org.jfree.chart.axis.ValueAxis;
import org.jfree.chart.labels.ItemLabelAnchor;
import org.jfree.chart.labels.ItemLabelPosition;
import org.jfree.chart.plot.*;
import org.jfree.data.Range;
import org.jfree.data.general.DatasetUtilities;
import org.jfree.data.xy.*;
import org.jfree.ui.RectangleEdge;
import org.jfree.ui.TextAnchor;

// Referenced classes of package org.jfree.chart.renderer.xy:
//            XYBarRenderer, XYBarPainter, XYItemRendererState

public class StackedXYBarRenderer extends XYBarRenderer
{

    public StackedXYBarRenderer()
    {
        this(0.0D);
    }

    public StackedXYBarRenderer(double margin)
    {
        super(margin);
        renderAsPercentages = false;
        ItemLabelPosition p = new ItemLabelPosition(ItemLabelAnchor.CENTER, TextAnchor.CENTER);
        setBasePositiveItemLabelPosition(p);
        setBaseNegativeItemLabelPosition(p);
        setPositiveItemLabelPositionFallback(null);
        setNegativeItemLabelPositionFallback(null);
    }

    public boolean getRenderAsPercentages()
    {
        return renderAsPercentages;
    }

    public void setRenderAsPercentages(boolean asPercentages)
    {
        renderAsPercentages = asPercentages;
        fireChangeEvent();
    }

    public int getPassCount()
    {
        return 3;
    }

    public XYItemRendererState initialise(Graphics2D g2, Rectangle2D dataArea, XYPlot plot, XYDataset data, PlotRenderingInfo info)
    {
        return new XYBarRenderer.XYBarRendererState(this, info);
    }

    public Range findRangeBounds(XYDataset dataset)
    {
        if(dataset != null)
        {
            if(renderAsPercentages)
                return new Range(0.0D, 1.0D);
            else
                return DatasetUtilities.findStackedRangeBounds((TableXYDataset)dataset);
        } else
        {
            return null;
        }
    }

    public void drawItem(Graphics2D g2, XYItemRendererState state, Rectangle2D dataArea, PlotRenderingInfo info, XYPlot plot, ValueAxis domainAxis, ValueAxis rangeAxis, 
            XYDataset dataset, int series, int item, CrosshairState crosshairState, int pass)
    {
        if(!getItemVisible(series, item))
            return;
        if(!(dataset instanceof IntervalXYDataset) || !(dataset instanceof TableXYDataset))
        {
            String message = "dataset (type " + dataset.getClass().getName() + ") has wrong type:";
            boolean and = false;
            if(!(org.jfree.data.xy.IntervalXYDataset.class).isAssignableFrom(dataset.getClass()))
            {
                message = message + " it is no IntervalXYDataset";
                and = true;
            }
            if(!(org.jfree.data.xy.TableXYDataset.class).isAssignableFrom(dataset.getClass()))
            {
                if(and)
                    message = message + " and";
                message = message + " it is no TableXYDataset";
            }
            throw new IllegalArgumentException(message);
        }
        IntervalXYDataset intervalDataset = (IntervalXYDataset)dataset;
        double value = intervalDataset.getYValue(series, item);
        if(java.lang.Double.isNaN(value))
            return;
        double total = 0.0D;
        if(renderAsPercentages)
        {
            total = DatasetUtilities.calculateStackTotal((TableXYDataset)dataset, item);
            value /= total;
        }
        double positiveBase = 0.0D;
        double negativeBase = 0.0D;
        for(int i = 0; i < series; i++)
        {
            double v = dataset.getYValue(i, item);
            if(java.lang.Double.isNaN(v) || !isSeriesVisible(i))
                continue;
            if(renderAsPercentages)
                v /= total;
            if(v > 0.0D)
                positiveBase += v;
            else
                negativeBase += v;
        }

        RectangleEdge edgeR = plot.getRangeAxisEdge();
        double translatedBase;
        double translatedValue;
        if(value > 0.0D)
        {
            translatedBase = rangeAxis.valueToJava2D(positiveBase, dataArea, edgeR);
            translatedValue = rangeAxis.valueToJava2D(positiveBase + value, dataArea, edgeR);
        } else
        {
            translatedBase = rangeAxis.valueToJava2D(negativeBase, dataArea, edgeR);
            translatedValue = rangeAxis.valueToJava2D(negativeBase + value, dataArea, edgeR);
        }
        RectangleEdge edgeD = plot.getDomainAxisEdge();
        double startX = intervalDataset.getStartXValue(series, item);
        if(java.lang.Double.isNaN(startX))
            return;
        double translatedStartX = domainAxis.valueToJava2D(startX, dataArea, edgeD);
        double endX = intervalDataset.getEndXValue(series, item);
        if(java.lang.Double.isNaN(endX))
            return;
        double translatedEndX = domainAxis.valueToJava2D(endX, dataArea, edgeD);
        double translatedWidth = Math.max(1.0D, Math.abs(translatedEndX - translatedStartX));
        double translatedHeight = Math.abs(translatedValue - translatedBase);
        if(getMargin() > 0.0D)
        {
            double cut = translatedWidth * getMargin();
            translatedWidth -= cut;
            translatedStartX += cut / 2D;
        }
        Rectangle2D bar = null;
        PlotOrientation orientation = plot.getOrientation();
        if(orientation == PlotOrientation.HORIZONTAL)
            bar = new java.awt.geom.Rectangle2D.Double(Math.min(translatedBase, translatedValue), Math.min(translatedEndX, translatedStartX), translatedHeight, translatedWidth);
        else
        if(orientation == PlotOrientation.VERTICAL)
            bar = new java.awt.geom.Rectangle2D.Double(Math.min(translatedStartX, translatedEndX), Math.min(translatedBase, translatedValue), translatedWidth, translatedHeight);
        boolean positive = value > 0.0D;
        boolean inverted = rangeAxis.isInverted();
        RectangleEdge barBase;
        if(orientation == PlotOrientation.HORIZONTAL)
        {
            if(positive && inverted || !positive && !inverted)
                barBase = RectangleEdge.RIGHT;
            else
                barBase = RectangleEdge.LEFT;
        } else
        if(positive && !inverted || !positive && inverted)
            barBase = RectangleEdge.BOTTOM;
        else
            barBase = RectangleEdge.TOP;
        if(pass == 0)
        {
            if(getShadowsVisible())
                getBarPainter().paintBarShadow(g2, this, series, item, bar, barBase, false);
        } else
        if(pass == 1)
        {
            getBarPainter().paintBar(g2, this, series, item, bar, barBase);
            if(info != null)
            {
                org.jfree.chart.entity.EntityCollection entities = info.getOwner().getEntityCollection();
                if(entities != null)
                    addEntity(entities, bar, dataset, series, item, bar.getCenterX(), bar.getCenterY());
            }
        } else
        if(pass == 2 && isItemLabelVisible(series, item))
        {
            org.jfree.chart.labels.XYItemLabelGenerator generator = getItemLabelGenerator(series, item);
            drawItemLabel(g2, dataset, series, item, plot, generator, bar, value < 0.0D);
        }
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof StackedXYBarRenderer))
            return false;
        StackedXYBarRenderer that = (StackedXYBarRenderer)obj;
        if(renderAsPercentages != that.renderAsPercentages)
            return false;
        else
            return super.equals(obj);
    }

    public int hashCode()
    {
        int result = super.hashCode();
        result = result * 37 + (renderAsPercentages ? 1 : 0);
        return result;
    }

    private static final long serialVersionUID = 0x9e2c8ff00f1931e4L;
    private boolean renderAsPercentages;
}
