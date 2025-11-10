// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LayeredBarRenderer.java

package org.jfree.chart.renderer.category;

import java.awt.GradientPaint;
import java.awt.Graphics2D;
import java.awt.geom.Rectangle2D;
import java.io.Serializable;
import org.jfree.chart.axis.CategoryAxis;
import org.jfree.chart.axis.ValueAxis;
import org.jfree.chart.plot.CategoryPlot;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.data.category.CategoryDataset;
import org.jfree.ui.GradientPaintTransformer;
import org.jfree.util.ObjectList;

// Referenced classes of package org.jfree.chart.renderer.category:
//            BarRenderer, CategoryItemRendererState

public class LayeredBarRenderer extends BarRenderer
    implements Serializable
{

    public LayeredBarRenderer()
    {
        seriesBarWidthList = new ObjectList();
    }

    public double getSeriesBarWidth(int series)
    {
        double result = (0.0D / 0.0D);
        Number n = (Number)seriesBarWidthList.get(series);
        if(n != null)
            result = n.doubleValue();
        return result;
    }

    public void setSeriesBarWidth(int series, double width)
    {
        seriesBarWidthList.set(series, new Double(width));
    }

    protected void calculateBarWidth(CategoryPlot plot, Rectangle2D dataArea, int rendererIndex, CategoryItemRendererState state)
    {
        CategoryAxis domainAxis = getDomainAxis(plot, rendererIndex);
        CategoryDataset dataset = plot.getDataset(rendererIndex);
        if(dataset != null)
        {
            int columns = dataset.getColumnCount();
            int rows = dataset.getRowCount();
            double space = 0.0D;
            PlotOrientation orientation = plot.getOrientation();
            if(orientation == PlotOrientation.HORIZONTAL)
                space = dataArea.getHeight();
            else
            if(orientation == PlotOrientation.VERTICAL)
                space = dataArea.getWidth();
            double maxWidth = space * getMaximumBarWidth();
            double categoryMargin = 0.0D;
            if(columns > 1)
                categoryMargin = domainAxis.getCategoryMargin();
            double used = space * (1.0D - domainAxis.getLowerMargin() - domainAxis.getUpperMargin() - categoryMargin);
            if(rows * columns > 0)
                state.setBarWidth(Math.min(used / (double)dataset.getColumnCount(), maxWidth));
            else
                state.setBarWidth(Math.min(used, maxWidth));
        }
    }

    public void drawItem(Graphics2D g2, CategoryItemRendererState state, Rectangle2D dataArea, CategoryPlot plot, CategoryAxis domainAxis, ValueAxis rangeAxis, CategoryDataset data, 
            int row, int column, int pass)
    {
        PlotOrientation orientation = plot.getOrientation();
        if(orientation == PlotOrientation.HORIZONTAL)
            drawHorizontalItem(g2, state, dataArea, plot, domainAxis, rangeAxis, data, row, column);
        else
        if(orientation == PlotOrientation.VERTICAL)
            drawVerticalItem(g2, state, dataArea, plot, domainAxis, rangeAxis, data, row, column);
    }

    protected void drawHorizontalItem(Graphics2D g2, CategoryItemRendererState state, Rectangle2D dataArea, CategoryPlot plot, CategoryAxis domainAxis, ValueAxis rangeAxis, CategoryDataset dataset, 
            int row, int column)
    {
        Number dataValue = dataset.getValue(row, column);
        if(dataValue == null)
            return;
        double value = dataValue.doubleValue();
        double base = 0.0D;
        double lclip = getLowerClip();
        double uclip = getUpperClip();
        if(uclip <= 0.0D)
        {
            if(value >= uclip)
                return;
            base = uclip;
            if(value <= lclip)
                value = lclip;
        } else
        if(lclip <= 0.0D)
        {
            if(value >= uclip)
                value = uclip;
            else
            if(value <= lclip)
                value = lclip;
        } else
        {
            if(value <= lclip)
                return;
            base = lclip;
            if(value >= uclip)
                value = uclip;
        }
        org.jfree.ui.RectangleEdge edge = plot.getRangeAxisEdge();
        double transX1 = rangeAxis.valueToJava2D(base, dataArea, edge);
        double transX2 = rangeAxis.valueToJava2D(value, dataArea, edge);
        double rectX = Math.min(transX1, transX2);
        double rectWidth = Math.abs(transX2 - transX1);
        double rectY = domainAxis.getCategoryMiddle(column, getColumnCount(), dataArea, plot.getDomainAxisEdge()) - state.getBarWidth() / 2D;
        int seriesCount = getRowCount();
        double shift = 0.0D;
        double rectHeight = 0.0D;
        double widthFactor = 1.0D;
        double seriesBarWidth = getSeriesBarWidth(row);
        if(!java.lang.Double.isNaN(seriesBarWidth))
            widthFactor = seriesBarWidth;
        rectHeight = widthFactor * state.getBarWidth();
        rectY += ((1.0D - widthFactor) * state.getBarWidth()) / 2D;
        if(seriesCount > 1)
            shift = (rectHeight * 0.20000000000000001D) / (double)(seriesCount - 1);
        Rectangle2D bar = new java.awt.geom.Rectangle2D.Double(rectX, rectY + (double)(seriesCount - 1 - row) * shift, rectWidth, rectHeight - (double)(seriesCount - 1 - row) * shift * 2D);
        java.awt.Paint itemPaint = getItemPaint(row, column);
        GradientPaintTransformer t = getGradientPaintTransformer();
        if(t != null && (itemPaint instanceof GradientPaint))
            itemPaint = t.transform((GradientPaint)itemPaint, bar);
        g2.setPaint(itemPaint);
        g2.fill(bar);
        if(isDrawBarOutline() && state.getBarWidth() > 3D)
        {
            java.awt.Stroke stroke = getItemOutlineStroke(row, column);
            java.awt.Paint paint = getItemOutlinePaint(row, column);
            if(stroke != null && paint != null)
            {
                g2.setStroke(stroke);
                g2.setPaint(paint);
                g2.draw(bar);
            }
        }
        org.jfree.chart.labels.CategoryItemLabelGenerator generator = getItemLabelGenerator(row, column);
        if(generator != null && isItemLabelVisible(row, column))
            drawItemLabel(g2, dataset, row, column, plot, generator, bar, transX1 > transX2);
        org.jfree.chart.entity.EntityCollection entities = state.getEntityCollection();
        if(entities != null)
            addItemEntity(entities, dataset, row, column, bar);
    }

    protected void drawVerticalItem(Graphics2D g2, CategoryItemRendererState state, Rectangle2D dataArea, CategoryPlot plot, CategoryAxis domainAxis, ValueAxis rangeAxis, CategoryDataset dataset, 
            int row, int column)
    {
        Number dataValue = dataset.getValue(row, column);
        if(dataValue == null)
            return;
        double rectX = domainAxis.getCategoryMiddle(column, getColumnCount(), dataArea, plot.getDomainAxisEdge()) - state.getBarWidth() / 2D;
        int seriesCount = getRowCount();
        double value = dataValue.doubleValue();
        double base = 0.0D;
        double lclip = getLowerClip();
        double uclip = getUpperClip();
        if(uclip <= 0.0D)
        {
            if(value >= uclip)
                return;
            base = uclip;
            if(value <= lclip)
                value = lclip;
        } else
        if(lclip <= 0.0D)
        {
            if(value >= uclip)
                value = uclip;
            else
            if(value <= lclip)
                value = lclip;
        } else
        {
            if(value <= lclip)
                return;
            base = getLowerClip();
            if(value >= uclip)
                value = uclip;
        }
        org.jfree.ui.RectangleEdge edge = plot.getRangeAxisEdge();
        double transY1 = rangeAxis.valueToJava2D(base, dataArea, edge);
        double transY2 = rangeAxis.valueToJava2D(value, dataArea, edge);
        double rectY = Math.min(transY2, transY1);
        double rectWidth = 0.0D;
        double rectHeight = Math.abs(transY2 - transY1);
        double shift = 0.0D;
        double widthFactor = 1.0D;
        double seriesBarWidth = getSeriesBarWidth(row);
        if(!java.lang.Double.isNaN(seriesBarWidth))
            widthFactor = seriesBarWidth;
        rectWidth = widthFactor * state.getBarWidth();
        rectX += ((1.0D - widthFactor) * state.getBarWidth()) / 2D;
        if(seriesCount > 1)
            shift = (rectWidth * 0.20000000000000001D) / (double)(seriesCount - 1);
        Rectangle2D bar = new java.awt.geom.Rectangle2D.Double(rectX + (double)(seriesCount - 1 - row) * shift, rectY, rectWidth - (double)(seriesCount - 1 - row) * shift * 2D, rectHeight);
        java.awt.Paint itemPaint = getItemPaint(row, column);
        GradientPaintTransformer t = getGradientPaintTransformer();
        if(t != null && (itemPaint instanceof GradientPaint))
            itemPaint = t.transform((GradientPaint)itemPaint, bar);
        g2.setPaint(itemPaint);
        g2.fill(bar);
        if(isDrawBarOutline() && state.getBarWidth() > 3D)
        {
            java.awt.Stroke stroke = getItemOutlineStroke(row, column);
            java.awt.Paint paint = getItemOutlinePaint(row, column);
            if(stroke != null && paint != null)
            {
                g2.setStroke(stroke);
                g2.setPaint(paint);
                g2.draw(bar);
            }
        }
        double transX1 = rangeAxis.valueToJava2D(base, dataArea, edge);
        double transX2 = rangeAxis.valueToJava2D(value, dataArea, edge);
        org.jfree.chart.labels.CategoryItemLabelGenerator generator = getItemLabelGenerator(row, column);
        if(generator != null && isItemLabelVisible(row, column))
            drawItemLabel(g2, dataset, row, column, plot, generator, bar, transX1 > transX2);
        org.jfree.chart.entity.EntityCollection entities = state.getEntityCollection();
        if(entities != null)
            addItemEntity(entities, dataset, row, column, bar);
    }

    private static final long serialVersionUID = 0x8708832273cfcf11L;
    protected ObjectList seriesBarWidthList;
}
