// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LevelRenderer.java

package org.jfree.chart.renderer.category;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.geom.Line2D;
import java.awt.geom.Rectangle2D;
import java.io.Serializable;
import org.jfree.chart.HashUtilities;
import org.jfree.chart.axis.CategoryAxis;
import org.jfree.chart.axis.ValueAxis;
import org.jfree.chart.plot.*;
import org.jfree.data.category.CategoryDataset;
import org.jfree.ui.RectangleEdge;
import org.jfree.util.PublicCloneable;

// Referenced classes of package org.jfree.chart.renderer.category:
//            AbstractCategoryItemRenderer, CategoryItemRendererState

public class LevelRenderer extends AbstractCategoryItemRenderer
    implements Cloneable, PublicCloneable, Serializable
{

    public LevelRenderer()
    {
        itemMargin = 0.20000000000000001D;
        maxItemWidth = 1.0D;
        setBaseLegendShape(new java.awt.geom.Rectangle2D.Float(-5F, -1F, 10F, 2.0F));
        setBaseOutlinePaint(new Color(0, 0, 0, 0));
    }

    public double getItemMargin()
    {
        return itemMargin;
    }

    public void setItemMargin(double percent)
    {
        itemMargin = percent;
        fireChangeEvent();
    }

    public double getMaximumItemWidth()
    {
        return getMaxItemWidth();
    }

    public void setMaximumItemWidth(double percent)
    {
        setMaxItemWidth(percent);
    }

    public CategoryItemRendererState initialise(Graphics2D g2, Rectangle2D dataArea, CategoryPlot plot, int rendererIndex, PlotRenderingInfo info)
    {
        CategoryItemRendererState state = super.initialise(g2, dataArea, plot, rendererIndex, info);
        calculateItemWidth(plot, dataArea, rendererIndex, state);
        return state;
    }

    protected void calculateItemWidth(CategoryPlot plot, Rectangle2D dataArea, int rendererIndex, CategoryItemRendererState state)
    {
        CategoryAxis domainAxis = getDomainAxis(plot, rendererIndex);
        CategoryDataset dataset = plot.getDataset(rendererIndex);
        if(dataset != null)
        {
            int columns = dataset.getColumnCount();
            int rows = state.getVisibleSeriesCount() < 0 ? dataset.getRowCount() : state.getVisibleSeriesCount();
            double space = 0.0D;
            PlotOrientation orientation = plot.getOrientation();
            if(orientation == PlotOrientation.HORIZONTAL)
                space = dataArea.getHeight();
            else
            if(orientation == PlotOrientation.VERTICAL)
                space = dataArea.getWidth();
            double maxWidth = space * getMaximumItemWidth();
            double categoryMargin = 0.0D;
            double currentItemMargin = 0.0D;
            if(columns > 1)
                categoryMargin = domainAxis.getCategoryMargin();
            if(rows > 1)
                currentItemMargin = getItemMargin();
            double used = space * (1.0D - domainAxis.getLowerMargin() - domainAxis.getUpperMargin() - categoryMargin - currentItemMargin);
            if(rows * columns > 0)
                state.setBarWidth(Math.min(used / (double)(rows * columns), maxWidth));
            else
                state.setBarWidth(Math.min(used, maxWidth));
        }
    }

    protected double calculateBarW0(CategoryPlot plot, PlotOrientation orientation, Rectangle2D dataArea, CategoryAxis domainAxis, CategoryItemRendererState state, int row, int column)
    {
        double space = 0.0D;
        if(orientation == PlotOrientation.HORIZONTAL)
            space = dataArea.getHeight();
        else
            space = dataArea.getWidth();
        double barW0 = domainAxis.getCategoryStart(column, getColumnCount(), dataArea, plot.getDomainAxisEdge());
        int seriesCount = state.getVisibleSeriesCount();
        if(seriesCount < 0)
            seriesCount = getRowCount();
        int categoryCount = getColumnCount();
        if(seriesCount > 1)
        {
            double seriesGap = (space * getItemMargin()) / (double)(categoryCount * (seriesCount - 1));
            double seriesW = calculateSeriesWidth(space, domainAxis, categoryCount, seriesCount);
            barW0 = (barW0 + (double)row * (seriesW + seriesGap) + seriesW / 2D) - state.getBarWidth() / 2D;
        } else
        {
            barW0 = domainAxis.getCategoryMiddle(column, getColumnCount(), dataArea, plot.getDomainAxisEdge()) - state.getBarWidth() / 2D;
        }
        return barW0;
    }

    public void drawItem(Graphics2D g2, CategoryItemRendererState state, Rectangle2D dataArea, CategoryPlot plot, CategoryAxis domainAxis, ValueAxis rangeAxis, CategoryDataset dataset, 
            int row, int column, int pass)
    {
        int visibleRow = state.getVisibleSeriesIndex(row);
        if(visibleRow < 0)
            return;
        Number dataValue = dataset.getValue(row, column);
        if(dataValue == null)
            return;
        double value = dataValue.doubleValue();
        PlotOrientation orientation = plot.getOrientation();
        double barW0 = calculateBarW0(plot, orientation, dataArea, domainAxis, state, visibleRow, column);
        RectangleEdge edge = plot.getRangeAxisEdge();
        double barL = rangeAxis.valueToJava2D(value, dataArea, edge);
        Line2D line = null;
        double x = 0.0D;
        double y = 0.0D;
        if(orientation == PlotOrientation.HORIZONTAL)
        {
            x = barL;
            y = barW0 + state.getBarWidth() / 2D;
            line = new java.awt.geom.Line2D.Double(barL, barW0, barL, barW0 + state.getBarWidth());
        } else
        {
            x = barW0 + state.getBarWidth() / 2D;
            y = barL;
            line = new java.awt.geom.Line2D.Double(barW0, barL, barW0 + state.getBarWidth(), barL);
        }
        java.awt.Stroke itemStroke = getItemStroke(row, column);
        java.awt.Paint itemPaint = getItemPaint(row, column);
        g2.setStroke(itemStroke);
        g2.setPaint(itemPaint);
        g2.draw(line);
        org.jfree.chart.labels.CategoryItemLabelGenerator generator = getItemLabelGenerator(row, column);
        if(generator != null && isItemLabelVisible(row, column))
            drawItemLabel(g2, orientation, dataset, row, column, x, y, value < 0.0D);
        int datasetIndex = plot.indexOf(dataset);
        updateCrosshairValues(state.getCrosshairState(), dataset.getRowKey(row), dataset.getColumnKey(column), value, datasetIndex, barW0, barL, orientation);
        org.jfree.chart.entity.EntityCollection entities = state.getEntityCollection();
        if(entities != null)
            addItemEntity(entities, dataset, row, column, line.getBounds());
    }

    protected double calculateSeriesWidth(double space, CategoryAxis axis, int categories, int series)
    {
        double factor = 1.0D - getItemMargin() - axis.getLowerMargin() - axis.getUpperMargin();
        if(categories > 1)
            factor -= axis.getCategoryMargin();
        return (space * factor) / (double)(categories * series);
    }

    public double getItemMiddle(Comparable rowKey, Comparable columnKey, CategoryDataset dataset, CategoryAxis axis, Rectangle2D area, RectangleEdge edge)
    {
        return axis.getCategorySeriesMiddle(columnKey, rowKey, dataset, itemMargin, area, edge);
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof LevelRenderer))
            return false;
        LevelRenderer that = (LevelRenderer)obj;
        if(itemMargin != that.itemMargin)
            return false;
        if(maxItemWidth != that.maxItemWidth)
            return false;
        else
            return super.equals(obj);
    }

    public int hashCode()
    {
        int hash = super.hashCode();
        hash = HashUtilities.hashCode(hash, itemMargin);
        hash = HashUtilities.hashCode(hash, maxItemWidth);
        return hash;
    }

    /**
     * @deprecated Method getMaxItemWidth is deprecated
     */

    public double getMaxItemWidth()
    {
        return maxItemWidth;
    }

    /**
     * @deprecated Method setMaxItemWidth is deprecated
     */

    public void setMaxItemWidth(double percent)
    {
        maxItemWidth = percent;
        fireChangeEvent();
    }

    private static final long serialVersionUID = 0x8e227e5f104edf23L;
    public static final double DEFAULT_ITEM_MARGIN = 0.20000000000000001D;
    private double itemMargin;
    private double maxItemWidth;
}
