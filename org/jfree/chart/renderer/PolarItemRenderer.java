// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PolarItemRenderer.java

package org.jfree.chart.renderer;

import java.awt.Graphics2D;
import java.awt.geom.Rectangle2D;
import org.jfree.chart.LegendItem;
import org.jfree.chart.axis.ValueAxis;
import org.jfree.chart.event.RendererChangeListener;
import org.jfree.chart.labels.XYToolTipGenerator;
import org.jfree.chart.plot.PlotRenderingInfo;
import org.jfree.chart.plot.PolarPlot;
import org.jfree.chart.urls.XYURLGenerator;
import org.jfree.data.xy.XYDataset;

public interface PolarItemRenderer
{

    public abstract void drawSeries(Graphics2D graphics2d, Rectangle2D rectangle2d, PlotRenderingInfo plotrenderinginfo, PolarPlot polarplot, XYDataset xydataset, int i);

    public abstract void drawAngularGridLines(Graphics2D graphics2d, PolarPlot polarplot, java.util.List list, Rectangle2D rectangle2d);

    public abstract void drawRadialGridLines(Graphics2D graphics2d, PolarPlot polarplot, ValueAxis valueaxis, java.util.List list, Rectangle2D rectangle2d);

    public abstract LegendItem getLegendItem(int i);

    public abstract PolarPlot getPlot();

    public abstract void setPlot(PolarPlot polarplot);

    public abstract void addChangeListener(RendererChangeListener rendererchangelistener);

    public abstract void removeChangeListener(RendererChangeListener rendererchangelistener);

    public abstract XYToolTipGenerator getToolTipGenerator(int i, int j);

    public abstract XYToolTipGenerator getSeriesToolTipGenerator(int i);

    public abstract void setSeriesToolTipGenerator(int i, XYToolTipGenerator xytooltipgenerator);

    public abstract XYToolTipGenerator getBaseToolTipGenerator();

    public abstract void setBaseToolTipGenerator(XYToolTipGenerator xytooltipgenerator);

    public abstract XYURLGenerator getURLGenerator();

    public abstract void setURLGenerator(XYURLGenerator xyurlgenerator);
}
