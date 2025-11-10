// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CategoryItemRenderer.java

package org.jfree.chart.renderer.category;

import java.awt.*;
import java.awt.geom.Rectangle2D;
import org.jfree.chart.LegendItem;
import org.jfree.chart.LegendItemSource;
import org.jfree.chart.axis.CategoryAxis;
import org.jfree.chart.axis.ValueAxis;
import org.jfree.chart.event.RendererChangeListener;
import org.jfree.chart.labels.*;
import org.jfree.chart.plot.*;
import org.jfree.chart.urls.CategoryURLGenerator;
import org.jfree.data.Range;
import org.jfree.data.category.CategoryDataset;
import org.jfree.ui.RectangleEdge;

// Referenced classes of package org.jfree.chart.renderer.category:
//            CategoryItemRendererState

public interface CategoryItemRenderer
    extends LegendItemSource
{

    public abstract int getPassCount();

    public abstract CategoryPlot getPlot();

    public abstract void setPlot(CategoryPlot categoryplot);

    public abstract void addChangeListener(RendererChangeListener rendererchangelistener);

    public abstract void removeChangeListener(RendererChangeListener rendererchangelistener);

    public abstract Range findRangeBounds(CategoryDataset categorydataset);

    public abstract CategoryItemRendererState initialise(Graphics2D graphics2d, Rectangle2D rectangle2d, CategoryPlot categoryplot, int i, PlotRenderingInfo plotrenderinginfo);

    public abstract boolean getItemVisible(int i, int j);

    public abstract boolean isSeriesVisible(int i);

    /**
     * @deprecated Method getSeriesVisible is deprecated
     */

    public abstract Boolean getSeriesVisible();

    /**
     * @deprecated Method setSeriesVisible is deprecated
     */

    public abstract void setSeriesVisible(Boolean boolean1);

    /**
     * @deprecated Method setSeriesVisible is deprecated
     */

    public abstract void setSeriesVisible(Boolean boolean1, boolean flag);

    public abstract Boolean getSeriesVisible(int i);

    public abstract void setSeriesVisible(int i, Boolean boolean1);

    public abstract void setSeriesVisible(int i, Boolean boolean1, boolean flag);

    public abstract boolean getBaseSeriesVisible();

    public abstract void setBaseSeriesVisible(boolean flag);

    public abstract void setBaseSeriesVisible(boolean flag, boolean flag1);

    public abstract boolean isSeriesVisibleInLegend(int i);

    /**
     * @deprecated Method getSeriesVisibleInLegend is deprecated
     */

    public abstract Boolean getSeriesVisibleInLegend();

    /**
     * @deprecated Method setSeriesVisibleInLegend is deprecated
     */

    public abstract void setSeriesVisibleInLegend(Boolean boolean1);

    /**
     * @deprecated Method setSeriesVisibleInLegend is deprecated
     */

    public abstract void setSeriesVisibleInLegend(Boolean boolean1, boolean flag);

    public abstract Boolean getSeriesVisibleInLegend(int i);

    public abstract void setSeriesVisibleInLegend(int i, Boolean boolean1);

    public abstract void setSeriesVisibleInLegend(int i, Boolean boolean1, boolean flag);

    public abstract boolean getBaseSeriesVisibleInLegend();

    public abstract void setBaseSeriesVisibleInLegend(boolean flag);

    public abstract void setBaseSeriesVisibleInLegend(boolean flag, boolean flag1);

    public abstract Paint getItemPaint(int i, int j);

    /**
     * @deprecated Method setPaint is deprecated
     */

    public abstract void setPaint(Paint paint);

    public abstract Paint getSeriesPaint(int i);

    public abstract void setSeriesPaint(int i, Paint paint);

    public abstract Paint getBasePaint();

    public abstract void setBasePaint(Paint paint);

    public abstract Paint getItemOutlinePaint(int i, int j);

    /**
     * @deprecated Method setOutlinePaint is deprecated
     */

    public abstract void setOutlinePaint(Paint paint);

    public abstract Paint getSeriesOutlinePaint(int i);

    public abstract void setSeriesOutlinePaint(int i, Paint paint);

    public abstract Paint getBaseOutlinePaint();

    public abstract void setBaseOutlinePaint(Paint paint);

    public abstract Stroke getItemStroke(int i, int j);

    /**
     * @deprecated Method setStroke is deprecated
     */

    public abstract void setStroke(Stroke stroke);

    public abstract Stroke getSeriesStroke(int i);

    public abstract void setSeriesStroke(int i, Stroke stroke);

    public abstract Stroke getBaseStroke();

    public abstract void setBaseStroke(Stroke stroke);

    public abstract Stroke getItemOutlineStroke(int i, int j);

    /**
     * @deprecated Method setOutlineStroke is deprecated
     */

    public abstract void setOutlineStroke(Stroke stroke);

    public abstract Stroke getSeriesOutlineStroke(int i);

    public abstract void setSeriesOutlineStroke(int i, Stroke stroke);

    public abstract Stroke getBaseOutlineStroke();

    public abstract void setBaseOutlineStroke(Stroke stroke);

    public abstract Shape getItemShape(int i, int j);

    /**
     * @deprecated Method setShape is deprecated
     */

    public abstract void setShape(Shape shape);

    public abstract Shape getSeriesShape(int i);

    public abstract void setSeriesShape(int i, Shape shape);

    public abstract Shape getBaseShape();

    public abstract void setBaseShape(Shape shape);

    public abstract boolean isItemLabelVisible(int i, int j);

    /**
     * @deprecated Method setItemLabelsVisible is deprecated
     */

    public abstract void setItemLabelsVisible(boolean flag);

    /**
     * @deprecated Method setItemLabelsVisible is deprecated
     */

    public abstract void setItemLabelsVisible(Boolean boolean1);

    /**
     * @deprecated Method setItemLabelsVisible is deprecated
     */

    public abstract void setItemLabelsVisible(Boolean boolean1, boolean flag);

    public abstract boolean isSeriesItemLabelsVisible(int i);

    public abstract void setSeriesItemLabelsVisible(int i, boolean flag);

    public abstract void setSeriesItemLabelsVisible(int i, Boolean boolean1);

    public abstract void setSeriesItemLabelsVisible(int i, Boolean boolean1, boolean flag);

    public abstract Boolean getBaseItemLabelsVisible();

    public abstract void setBaseItemLabelsVisible(boolean flag);

    public abstract void setBaseItemLabelsVisible(Boolean boolean1);

    public abstract void setBaseItemLabelsVisible(Boolean boolean1, boolean flag);

    public abstract CategoryItemLabelGenerator getItemLabelGenerator(int i, int j);

    /**
     * @deprecated Method setItemLabelGenerator is deprecated
     */

    public abstract void setItemLabelGenerator(CategoryItemLabelGenerator categoryitemlabelgenerator);

    public abstract CategoryItemLabelGenerator getSeriesItemLabelGenerator(int i);

    public abstract void setSeriesItemLabelGenerator(int i, CategoryItemLabelGenerator categoryitemlabelgenerator);

    public abstract CategoryItemLabelGenerator getBaseItemLabelGenerator();

    public abstract void setBaseItemLabelGenerator(CategoryItemLabelGenerator categoryitemlabelgenerator);

    public abstract CategoryToolTipGenerator getToolTipGenerator(int i, int j);

    /**
     * @deprecated Method getToolTipGenerator is deprecated
     */

    public abstract CategoryToolTipGenerator getToolTipGenerator();

    /**
     * @deprecated Method setToolTipGenerator is deprecated
     */

    public abstract void setToolTipGenerator(CategoryToolTipGenerator categorytooltipgenerator);

    public abstract CategoryToolTipGenerator getSeriesToolTipGenerator(int i);

    public abstract void setSeriesToolTipGenerator(int i, CategoryToolTipGenerator categorytooltipgenerator);

    public abstract CategoryToolTipGenerator getBaseToolTipGenerator();

    public abstract void setBaseToolTipGenerator(CategoryToolTipGenerator categorytooltipgenerator);

    public abstract Font getItemLabelFont(int i, int j);

    /**
     * @deprecated Method getItemLabelFont is deprecated
     */

    public abstract Font getItemLabelFont();

    /**
     * @deprecated Method setItemLabelFont is deprecated
     */

    public abstract void setItemLabelFont(Font font);

    public abstract Font getSeriesItemLabelFont(int i);

    public abstract void setSeriesItemLabelFont(int i, Font font);

    public abstract Font getBaseItemLabelFont();

    public abstract void setBaseItemLabelFont(Font font);

    public abstract Paint getItemLabelPaint(int i, int j);

    /**
     * @deprecated Method getItemLabelPaint is deprecated
     */

    public abstract Paint getItemLabelPaint();

    /**
     * @deprecated Method setItemLabelPaint is deprecated
     */

    public abstract void setItemLabelPaint(Paint paint);

    public abstract Paint getSeriesItemLabelPaint(int i);

    public abstract void setSeriesItemLabelPaint(int i, Paint paint);

    public abstract Paint getBaseItemLabelPaint();

    public abstract void setBaseItemLabelPaint(Paint paint);

    public abstract ItemLabelPosition getPositiveItemLabelPosition(int i, int j);

    /**
     * @deprecated Method getPositiveItemLabelPosition is deprecated
     */

    public abstract ItemLabelPosition getPositiveItemLabelPosition();

    /**
     * @deprecated Method setPositiveItemLabelPosition is deprecated
     */

    public abstract void setPositiveItemLabelPosition(ItemLabelPosition itemlabelposition);

    /**
     * @deprecated Method setPositiveItemLabelPosition is deprecated
     */

    public abstract void setPositiveItemLabelPosition(ItemLabelPosition itemlabelposition, boolean flag);

    public abstract ItemLabelPosition getSeriesPositiveItemLabelPosition(int i);

    public abstract void setSeriesPositiveItemLabelPosition(int i, ItemLabelPosition itemlabelposition);

    public abstract void setSeriesPositiveItemLabelPosition(int i, ItemLabelPosition itemlabelposition, boolean flag);

    public abstract ItemLabelPosition getBasePositiveItemLabelPosition();

    public abstract void setBasePositiveItemLabelPosition(ItemLabelPosition itemlabelposition);

    public abstract void setBasePositiveItemLabelPosition(ItemLabelPosition itemlabelposition, boolean flag);

    public abstract ItemLabelPosition getNegativeItemLabelPosition(int i, int j);

    /**
     * @deprecated Method getNegativeItemLabelPosition is deprecated
     */

    public abstract ItemLabelPosition getNegativeItemLabelPosition();

    /**
     * @deprecated Method setNegativeItemLabelPosition is deprecated
     */

    public abstract void setNegativeItemLabelPosition(ItemLabelPosition itemlabelposition);

    /**
     * @deprecated Method setNegativeItemLabelPosition is deprecated
     */

    public abstract void setNegativeItemLabelPosition(ItemLabelPosition itemlabelposition, boolean flag);

    public abstract ItemLabelPosition getSeriesNegativeItemLabelPosition(int i);

    public abstract void setSeriesNegativeItemLabelPosition(int i, ItemLabelPosition itemlabelposition);

    public abstract void setSeriesNegativeItemLabelPosition(int i, ItemLabelPosition itemlabelposition, boolean flag);

    public abstract ItemLabelPosition getBaseNegativeItemLabelPosition();

    public abstract void setBaseNegativeItemLabelPosition(ItemLabelPosition itemlabelposition);

    public abstract void setBaseNegativeItemLabelPosition(ItemLabelPosition itemlabelposition, boolean flag);

    public abstract CategoryURLGenerator getItemURLGenerator(int i, int j);

    /**
     * @deprecated Method setItemURLGenerator is deprecated
     */

    public abstract void setItemURLGenerator(CategoryURLGenerator categoryurlgenerator);

    public abstract CategoryURLGenerator getSeriesItemURLGenerator(int i);

    public abstract void setSeriesItemURLGenerator(int i, CategoryURLGenerator categoryurlgenerator);

    public abstract CategoryURLGenerator getBaseItemURLGenerator();

    public abstract void setBaseItemURLGenerator(CategoryURLGenerator categoryurlgenerator);

    public abstract LegendItem getLegendItem(int i, int j);

    public abstract void drawBackground(Graphics2D graphics2d, CategoryPlot categoryplot, Rectangle2D rectangle2d);

    public abstract void drawOutline(Graphics2D graphics2d, CategoryPlot categoryplot, Rectangle2D rectangle2d);

    public abstract void drawItem(Graphics2D graphics2d, CategoryItemRendererState categoryitemrendererstate, Rectangle2D rectangle2d, CategoryPlot categoryplot, CategoryAxis categoryaxis, ValueAxis valueaxis, CategoryDataset categorydataset, 
            int i, int j, int k);

    public abstract void drawDomainGridline(Graphics2D graphics2d, CategoryPlot categoryplot, Rectangle2D rectangle2d, double d);

    public abstract void drawRangeGridline(Graphics2D graphics2d, CategoryPlot categoryplot, ValueAxis valueaxis, Rectangle2D rectangle2d, double d);

    public abstract void drawDomainMarker(Graphics2D graphics2d, CategoryPlot categoryplot, CategoryAxis categoryaxis, CategoryMarker categorymarker, Rectangle2D rectangle2d);

    public abstract void drawRangeMarker(Graphics2D graphics2d, CategoryPlot categoryplot, ValueAxis valueaxis, Marker marker, Rectangle2D rectangle2d);

    public abstract double getItemMiddle(Comparable comparable, Comparable comparable1, CategoryDataset categorydataset, CategoryAxis categoryaxis, Rectangle2D rectangle2d, RectangleEdge rectangleedge);
}
