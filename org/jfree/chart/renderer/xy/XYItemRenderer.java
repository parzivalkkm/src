// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XYItemRenderer.java

package org.jfree.chart.renderer.xy;

import java.awt.*;
import java.awt.geom.Rectangle2D;
import org.jfree.chart.LegendItem;
import org.jfree.chart.LegendItemSource;
import org.jfree.chart.annotations.XYAnnotation;
import org.jfree.chart.axis.ValueAxis;
import org.jfree.chart.event.RendererChangeListener;
import org.jfree.chart.labels.*;
import org.jfree.chart.plot.*;
import org.jfree.chart.urls.XYURLGenerator;
import org.jfree.data.Range;
import org.jfree.data.xy.XYDataset;
import org.jfree.ui.Layer;

// Referenced classes of package org.jfree.chart.renderer.xy:
//            XYItemRendererState

public interface XYItemRenderer
    extends LegendItemSource
{

    public abstract XYPlot getPlot();

    public abstract void setPlot(XYPlot xyplot);

    public abstract int getPassCount();

    public abstract Range findDomainBounds(XYDataset xydataset);

    public abstract Range findRangeBounds(XYDataset xydataset);

    public abstract void addChangeListener(RendererChangeListener rendererchangelistener);

    public abstract void removeChangeListener(RendererChangeListener rendererchangelistener);

    public abstract boolean getItemVisible(int i, int j);

    public abstract boolean isSeriesVisible(int i);

    public abstract Boolean getSeriesVisible(int i);

    public abstract void setSeriesVisible(int i, Boolean boolean1);

    public abstract void setSeriesVisible(int i, Boolean boolean1, boolean flag);

    public abstract boolean getBaseSeriesVisible();

    public abstract void setBaseSeriesVisible(boolean flag);

    public abstract void setBaseSeriesVisible(boolean flag, boolean flag1);

    public abstract boolean isSeriesVisibleInLegend(int i);

    public abstract Boolean getSeriesVisibleInLegend(int i);

    public abstract void setSeriesVisibleInLegend(int i, Boolean boolean1);

    public abstract void setSeriesVisibleInLegend(int i, Boolean boolean1, boolean flag);

    public abstract boolean getBaseSeriesVisibleInLegend();

    public abstract void setBaseSeriesVisibleInLegend(boolean flag);

    public abstract void setBaseSeriesVisibleInLegend(boolean flag, boolean flag1);

    public abstract Paint getItemPaint(int i, int j);

    public abstract Paint getSeriesPaint(int i);

    public abstract void setSeriesPaint(int i, Paint paint);

    public abstract Paint getBasePaint();

    public abstract void setBasePaint(Paint paint);

    public abstract Paint getItemOutlinePaint(int i, int j);

    public abstract Paint getSeriesOutlinePaint(int i);

    public abstract void setSeriesOutlinePaint(int i, Paint paint);

    public abstract Paint getBaseOutlinePaint();

    public abstract void setBaseOutlinePaint(Paint paint);

    public abstract Stroke getItemStroke(int i, int j);

    public abstract Stroke getSeriesStroke(int i);

    public abstract void setSeriesStroke(int i, Stroke stroke);

    public abstract Stroke getBaseStroke();

    public abstract void setBaseStroke(Stroke stroke);

    public abstract Stroke getItemOutlineStroke(int i, int j);

    public abstract Stroke getSeriesOutlineStroke(int i);

    public abstract void setSeriesOutlineStroke(int i, Stroke stroke);

    public abstract Stroke getBaseOutlineStroke();

    public abstract void setBaseOutlineStroke(Stroke stroke);

    public abstract Shape getItemShape(int i, int j);

    public abstract Shape getSeriesShape(int i);

    public abstract void setSeriesShape(int i, Shape shape);

    public abstract Shape getBaseShape();

    public abstract void setBaseShape(Shape shape);

    public abstract LegendItem getLegendItem(int i, int j);

    public abstract XYSeriesLabelGenerator getLegendItemLabelGenerator();

    public abstract void setLegendItemLabelGenerator(XYSeriesLabelGenerator xyserieslabelgenerator);

    public abstract XYToolTipGenerator getToolTipGenerator(int i, int j);

    public abstract XYToolTipGenerator getSeriesToolTipGenerator(int i);

    public abstract void setSeriesToolTipGenerator(int i, XYToolTipGenerator xytooltipgenerator);

    public abstract XYToolTipGenerator getBaseToolTipGenerator();

    public abstract void setBaseToolTipGenerator(XYToolTipGenerator xytooltipgenerator);

    public abstract XYURLGenerator getURLGenerator();

    public abstract void setURLGenerator(XYURLGenerator xyurlgenerator);

    public abstract boolean isItemLabelVisible(int i, int j);

    public abstract boolean isSeriesItemLabelsVisible(int i);

    public abstract void setSeriesItemLabelsVisible(int i, boolean flag);

    public abstract void setSeriesItemLabelsVisible(int i, Boolean boolean1);

    public abstract void setSeriesItemLabelsVisible(int i, Boolean boolean1, boolean flag);

    public abstract Boolean getBaseItemLabelsVisible();

    public abstract void setBaseItemLabelsVisible(boolean flag);

    public abstract void setBaseItemLabelsVisible(Boolean boolean1);

    public abstract void setBaseItemLabelsVisible(Boolean boolean1, boolean flag);

    public abstract XYItemLabelGenerator getItemLabelGenerator(int i, int j);

    public abstract XYItemLabelGenerator getSeriesItemLabelGenerator(int i);

    public abstract void setSeriesItemLabelGenerator(int i, XYItemLabelGenerator xyitemlabelgenerator);

    public abstract XYItemLabelGenerator getBaseItemLabelGenerator();

    public abstract void setBaseItemLabelGenerator(XYItemLabelGenerator xyitemlabelgenerator);

    public abstract Font getItemLabelFont(int i, int j);

    public abstract Font getSeriesItemLabelFont(int i);

    public abstract void setSeriesItemLabelFont(int i, Font font);

    public abstract Font getBaseItemLabelFont();

    public abstract void setBaseItemLabelFont(Font font);

    public abstract Paint getItemLabelPaint(int i, int j);

    public abstract Paint getSeriesItemLabelPaint(int i);

    public abstract void setSeriesItemLabelPaint(int i, Paint paint);

    public abstract Paint getBaseItemLabelPaint();

    public abstract void setBaseItemLabelPaint(Paint paint);

    public abstract ItemLabelPosition getPositiveItemLabelPosition(int i, int j);

    public abstract ItemLabelPosition getSeriesPositiveItemLabelPosition(int i);

    public abstract void setSeriesPositiveItemLabelPosition(int i, ItemLabelPosition itemlabelposition);

    public abstract void setSeriesPositiveItemLabelPosition(int i, ItemLabelPosition itemlabelposition, boolean flag);

    public abstract ItemLabelPosition getBasePositiveItemLabelPosition();

    public abstract void setBasePositiveItemLabelPosition(ItemLabelPosition itemlabelposition);

    public abstract void setBasePositiveItemLabelPosition(ItemLabelPosition itemlabelposition, boolean flag);

    public abstract ItemLabelPosition getNegativeItemLabelPosition(int i, int j);

    public abstract ItemLabelPosition getSeriesNegativeItemLabelPosition(int i);

    public abstract void setSeriesNegativeItemLabelPosition(int i, ItemLabelPosition itemlabelposition);

    public abstract void setSeriesNegativeItemLabelPosition(int i, ItemLabelPosition itemlabelposition, boolean flag);

    public abstract ItemLabelPosition getBaseNegativeItemLabelPosition();

    public abstract void setBaseNegativeItemLabelPosition(ItemLabelPosition itemlabelposition);

    public abstract void setBaseNegativeItemLabelPosition(ItemLabelPosition itemlabelposition, boolean flag);

    public abstract void addAnnotation(XYAnnotation xyannotation);

    public abstract void addAnnotation(XYAnnotation xyannotation, Layer layer);

    public abstract boolean removeAnnotation(XYAnnotation xyannotation);

    public abstract void removeAnnotations();

    public abstract void drawAnnotations(Graphics2D graphics2d, Rectangle2D rectangle2d, ValueAxis valueaxis, ValueAxis valueaxis1, Layer layer, PlotRenderingInfo plotrenderinginfo);

    public abstract XYItemRendererState initialise(Graphics2D graphics2d, Rectangle2D rectangle2d, XYPlot xyplot, XYDataset xydataset, PlotRenderingInfo plotrenderinginfo);

    public abstract void drawItem(Graphics2D graphics2d, XYItemRendererState xyitemrendererstate, Rectangle2D rectangle2d, PlotRenderingInfo plotrenderinginfo, XYPlot xyplot, ValueAxis valueaxis, ValueAxis valueaxis1, 
            XYDataset xydataset, int i, int j, CrosshairState crosshairstate, int k);

    public abstract void fillDomainGridBand(Graphics2D graphics2d, XYPlot xyplot, ValueAxis valueaxis, Rectangle2D rectangle2d, double d, double d1);

    public abstract void fillRangeGridBand(Graphics2D graphics2d, XYPlot xyplot, ValueAxis valueaxis, Rectangle2D rectangle2d, double d, double d1);

    public abstract void drawDomainGridLine(Graphics2D graphics2d, XYPlot xyplot, ValueAxis valueaxis, Rectangle2D rectangle2d, double d);

    public abstract void drawRangeLine(Graphics2D graphics2d, XYPlot xyplot, ValueAxis valueaxis, Rectangle2D rectangle2d, double d, Paint paint, 
            Stroke stroke);

    public abstract void drawDomainMarker(Graphics2D graphics2d, XYPlot xyplot, ValueAxis valueaxis, Marker marker, Rectangle2D rectangle2d);

    public abstract void drawRangeMarker(Graphics2D graphics2d, XYPlot xyplot, ValueAxis valueaxis, Marker marker, Rectangle2D rectangle2d);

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

    /**
     * @deprecated Method setPaint is deprecated
     */

    public abstract void setPaint(Paint paint);

    /**
     * @deprecated Method setOutlinePaint is deprecated
     */

    public abstract void setOutlinePaint(Paint paint);

    /**
     * @deprecated Method setStroke is deprecated
     */

    public abstract void setStroke(Stroke stroke);

    /**
     * @deprecated Method setOutlineStroke is deprecated
     */

    public abstract void setOutlineStroke(Stroke stroke);

    /**
     * @deprecated Method setShape is deprecated
     */

    public abstract void setShape(Shape shape);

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

    /**
     * @deprecated Method setItemLabelGenerator is deprecated
     */

    public abstract void setItemLabelGenerator(XYItemLabelGenerator xyitemlabelgenerator);

    /**
     * @deprecated Method setToolTipGenerator is deprecated
     */

    public abstract void setToolTipGenerator(XYToolTipGenerator xytooltipgenerator);

    /**
     * @deprecated Method getItemLabelFont is deprecated
     */

    public abstract Font getItemLabelFont();

    /**
     * @deprecated Method setItemLabelFont is deprecated
     */

    public abstract void setItemLabelFont(Font font);

    /**
     * @deprecated Method getItemLabelPaint is deprecated
     */

    public abstract Paint getItemLabelPaint();

    /**
     * @deprecated Method setItemLabelPaint is deprecated
     */

    public abstract void setItemLabelPaint(Paint paint);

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
}
