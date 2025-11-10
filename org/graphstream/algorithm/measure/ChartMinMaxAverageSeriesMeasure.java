// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ChartMinMaxAverageSeriesMeasure.java

package org.graphstream.algorithm.measure;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.axis.AxisLocation;
import org.jfree.chart.axis.NumberAxis;
import org.jfree.chart.plot.XYPlot;
import org.jfree.chart.renderer.xy.StandardXYBarPainter;
import org.jfree.chart.renderer.xy.XYBarRenderer;
import org.jfree.data.xy.XYSeries;
import org.jfree.data.xy.XYSeriesCollection;

// Referenced classes of package org.graphstream.algorithm.measure:
//            ChartSeries2DMeasure, ChartMeasure

public class ChartMinMaxAverageSeriesMeasure extends ChartSeries2DMeasure
{

    public ChartMinMaxAverageSeriesMeasure(String name)
    {
        super("avg");
        title = name;
        min = new XYSeries("min");
        max = new XYSeries("max");
        min.setMaximumItemCount(100);
        max.setMaximumItemCount(100);
        separateMinMaxAxis = true;
    }

    public void setSeparateMinMaxAxis(boolean on)
    {
        separateMinMaxAxis = on;
    }

    public boolean isSeparateMinMaxAxis()
    {
        return separateMinMaxAxis;
    }

    public void setWindowSize(int size)
    {
        super.setWindowSize(size);
        min.setMaximumItemCount(size);
        max.setMaximumItemCount(size);
    }

    public void addValue(double x, double min, double avg, double max)
    {
        addValue(x, avg);
        this.min.add(x, min);
        this.max.add(x, max);
    }

    public JFreeChart createChart(ChartMeasure.PlotParameters params)
        throws ChartMeasure.PlotException
    {
        XYSeriesCollection minMax = new XYSeriesCollection();
        XYSeriesCollection avgCol = new XYSeriesCollection();
        XYBarRenderer r = new XYBarRenderer();
        r.setBarPainter(new StandardXYBarPainter());
        r.setMargin(0.34999999999999998D);
        minMax.addSeries(min);
        avgCol.addSeries(series);
        minMax.addSeries(max);
        JFreeChart chart = ChartFactory.createXYLineChart(params.title, params.xAxisLabel, params.yAxisLabel, avgCol, params.orientation, params.showLegend, true, false);
        XYPlot plot = (XYPlot)chart.getPlot();
        plot.setDataset(1, minMax);
        plot.setRenderer(1, r);
        if(separateMinMaxAxis)
        {
            NumberAxis minMaxAxis = new NumberAxis("min/max");
            plot.setRangeAxis(1, minMaxAxis);
            plot.setRangeAxisLocation(1, AxisLocation.BOTTOM_OR_RIGHT);
            plot.mapDatasetToRangeAxis(1, 1);
        }
        return chart;
    }

    public ChartMeasure.PlotParameters getDefaultPlotParameters()
    {
        ChartMeasure.PlotParameters params = new ChartMeasure.PlotParameters();
        params.title = title;
        params.xAxisLabel = "x";
        params.yAxisLabel = "average";
        return params;
    }

    protected String title;
    protected XYSeries min;
    protected XYSeries max;
    protected boolean separateMinMaxAxis;
}
