// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MouseWheelHandler.java

package org.jfree.chart;

import java.awt.event.MouseWheelEvent;
import java.awt.event.MouseWheelListener;
import java.awt.geom.Rectangle2D;
import java.io.Serializable;
import org.jfree.chart.plot.PiePlot;
import org.jfree.chart.plot.Plot;
import org.jfree.chart.plot.PlotRenderingInfo;
import org.jfree.chart.plot.Zoomable;

// Referenced classes of package org.jfree.chart:
//            ChartPanel, JFreeChart, ChartRenderingInfo

class MouseWheelHandler
    implements MouseWheelListener, Serializable
{

    public MouseWheelHandler(ChartPanel chartPanel)
    {
        this.chartPanel = chartPanel;
        zoomFactor = 0.10000000000000001D;
        this.chartPanel.addMouseWheelListener(this);
    }

    public double getZoomFactor()
    {
        return zoomFactor;
    }

    public void setZoomFactor(double zoomFactor)
    {
        this.zoomFactor = zoomFactor;
    }

    public void mouseWheelMoved(MouseWheelEvent e)
    {
        JFreeChart chart = chartPanel.getChart();
        if(chart == null)
            return;
        Plot plot = chart.getPlot();
        if(plot instanceof Zoomable)
        {
            Zoomable zoomable = (Zoomable)plot;
            handleZoomable(zoomable, e);
        } else
        if(plot instanceof PiePlot)
        {
            PiePlot pp = (PiePlot)plot;
            pp.handleMouseWheelRotation(e.getWheelRotation());
        }
    }

    private void handleZoomable(Zoomable zoomable, MouseWheelEvent e)
    {
        ChartRenderingInfo info = chartPanel.getChartRenderingInfo();
        PlotRenderingInfo pinfo = info.getPlotInfo();
        java.awt.geom.Point2D p = chartPanel.translateScreenToJava2D(e.getPoint());
        if(!pinfo.getDataArea().contains(p))
            return;
        Plot plot = (Plot)zoomable;
        boolean notifyState = plot.isNotify();
        plot.setNotify(false);
        int clicks = e.getWheelRotation();
        double zf = 1.0D + zoomFactor;
        if(clicks < 0)
            zf = 1.0D / zf;
        if(chartPanel.isDomainZoomable())
            zoomable.zoomDomainAxes(zf, pinfo, p, true);
        if(chartPanel.isRangeZoomable())
            zoomable.zoomRangeAxes(zf, pinfo, p, true);
        plot.setNotify(notifyState);
    }

    private ChartPanel chartPanel;
    double zoomFactor;
}
