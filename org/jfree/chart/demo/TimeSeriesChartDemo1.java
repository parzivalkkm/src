// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TimeSeriesChartDemo1.java

package org.jfree.chart.demo;

import java.awt.Color;
import java.awt.Dimension;
import java.text.SimpleDateFormat;
import javax.swing.JPanel;
import org.jfree.chart.*;
import org.jfree.chart.axis.DateAxis;
import org.jfree.chart.plot.XYPlot;
import org.jfree.chart.renderer.xy.XYLineAndShapeRenderer;
import org.jfree.data.time.*;
import org.jfree.data.xy.XYDataset;
import org.jfree.ui.*;

public class TimeSeriesChartDemo1 extends ApplicationFrame
{

    public TimeSeriesChartDemo1(String title)
    {
        super(title);
        ChartFactory.setChartTheme(new StandardChartTheme("JFree/Shadow", true));
        ChartPanel chartPanel = (ChartPanel)createDemoPanel();
        chartPanel.setPreferredSize(new Dimension(500, 270));
        setContentPane(chartPanel);
    }

    private static JFreeChart createChart(XYDataset dataset)
    {
        JFreeChart chart = ChartFactory.createTimeSeriesChart("Legal & General Unit Trust Prices", "Date", "Price Per Unit", dataset, true, true, false);
        chart.setBackgroundPaint(Color.white);
        XYPlot plot = (XYPlot)chart.getPlot();
        plot.setBackgroundPaint(Color.lightGray);
        plot.setDomainGridlinePaint(Color.white);
        plot.setRangeGridlinePaint(Color.white);
        plot.setAxisOffset(new RectangleInsets(5D, 5D, 5D, 5D));
        plot.setDomainCrosshairVisible(true);
        plot.setRangeCrosshairVisible(true);
        org.jfree.chart.renderer.xy.XYItemRenderer r = plot.getRenderer();
        if(r instanceof XYLineAndShapeRenderer)
        {
            XYLineAndShapeRenderer renderer = (XYLineAndShapeRenderer)r;
            renderer.setBaseShapesVisible(true);
            renderer.setBaseShapesFilled(true);
            renderer.setDrawSeriesLineAsPath(true);
        }
        DateAxis axis = (DateAxis)plot.getDomainAxis();
        axis.setDateFormatOverride(new SimpleDateFormat("MMM-yyyy"));
        return chart;
    }

    private static XYDataset createDataset()
    {
        TimeSeries s1 = new TimeSeries("L&G European Index Trust");
        s1.add(new Month(2, 2001), 181.80000000000001D);
        s1.add(new Month(3, 2001), 167.30000000000001D);
        s1.add(new Month(4, 2001), 153.80000000000001D);
        s1.add(new Month(5, 2001), 167.59999999999999D);
        s1.add(new Month(6, 2001), 158.80000000000001D);
        s1.add(new Month(7, 2001), 148.30000000000001D);
        s1.add(new Month(8, 2001), 153.90000000000001D);
        s1.add(new Month(9, 2001), 142.69999999999999D);
        s1.add(new Month(10, 2001), 123.2D);
        s1.add(new Month(11, 2001), 131.80000000000001D);
        s1.add(new Month(12, 2001), 139.59999999999999D);
        s1.add(new Month(1, 2002), 142.90000000000001D);
        s1.add(new Month(2, 2002), 138.69999999999999D);
        s1.add(new Month(3, 2002), 137.30000000000001D);
        s1.add(new Month(4, 2002), 143.90000000000001D);
        s1.add(new Month(5, 2002), 139.80000000000001D);
        s1.add(new Month(6, 2002), 137D);
        s1.add(new Month(7, 2002), 132.80000000000001D);
        TimeSeries s2 = new TimeSeries("L&G UK Index Trust");
        s2.add(new Month(2, 2001), 129.59999999999999D);
        s2.add(new Month(3, 2001), 123.2D);
        s2.add(new Month(4, 2001), 117.2D);
        s2.add(new Month(5, 2001), 124.09999999999999D);
        s2.add(new Month(6, 2001), 122.59999999999999D);
        s2.add(new Month(7, 2001), 119.2D);
        s2.add(new Month(8, 2001), 116.5D);
        s2.add(new Month(9, 2001), 112.7D);
        s2.add(new Month(10, 2001), 101.5D);
        s2.add(new Month(11, 2001), 106.09999999999999D);
        s2.add(new Month(12, 2001), 110.3D);
        s2.add(new Month(1, 2002), 111.7D);
        s2.add(new Month(2, 2002), 111D);
        s2.add(new Month(3, 2002), 109.59999999999999D);
        s2.add(new Month(4, 2002), 113.2D);
        s2.add(new Month(5, 2002), 111.59999999999999D);
        s2.add(new Month(6, 2002), 108.8D);
        s2.add(new Month(7, 2002), 101.59999999999999D);
        TimeSeriesCollection dataset = new TimeSeriesCollection();
        dataset.addSeries(s1);
        dataset.addSeries(s2);
        return dataset;
    }

    public static JPanel createDemoPanel()
    {
        JFreeChart chart = createChart(createDataset());
        ChartPanel panel = new ChartPanel(chart);
        panel.setFillZoomRectangle(true);
        panel.setMouseWheelEnabled(true);
        return panel;
    }

    public static void main(String args[])
    {
        TimeSeriesChartDemo1 demo = new TimeSeriesChartDemo1("Time Series Chart Demo 1");
        demo.pack();
        RefineryUtilities.centerFrameOnScreen(demo);
        demo.setVisible(true);
    }

    private static final long serialVersionUID = 1L;
}
