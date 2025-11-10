// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ChartSeriesMeasure.java

package org.graphstream.algorithm.measure;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.JFreeChart;
import org.jfree.data.xy.XYSeries;
import org.jfree.data.xy.XYSeriesCollection;

// Referenced classes of package org.graphstream.algorithm.measure:
//            ChartMeasure

public abstract class ChartSeriesMeasure extends ChartMeasure
{

    public ChartSeriesMeasure(String name)
    {
        super(name);
        series = new XYSeries(name);
        series.setMaximumItemCount(100);
    }

    public XYSeries getXYSeries()
    {
        return series;
    }

    public void setWindowSize(int size)
    {
        series.setMaximumItemCount(size);
    }

    public void plot(ChartMeasure.PlotParameters params)
        throws ChartMeasure.PlotException
    {
        outputPlot(params, new JFreeChart[] {
            createChart(params)
        });
    }

    public ChartMeasure.PlotParameters getDefaultPlotParameters()
    {
        ChartMeasure.PlotParameters params = new ChartMeasure.PlotParameters();
        params.title = name;
        params.type = ChartMeasure.PlotType.LINE;
        return params;
    }

    public JFreeChart createChart(ChartMeasure.PlotParameters params)
        throws ChartMeasure.PlotException
    {
        XYSeriesCollection dataset = new XYSeriesCollection();
        dataset.addSeries(getXYSeries());
        static class _cls1
        {

            static final int $SwitchMap$org$graphstream$algorithm$measure$ChartMeasure$PlotType[];

            static 
            {
                $SwitchMap$org$graphstream$algorithm$measure$ChartMeasure$PlotType = new int[ChartMeasure.PlotType.values().length];
                try
                {
                    $SwitchMap$org$graphstream$algorithm$measure$ChartMeasure$PlotType[ChartMeasure.PlotType.LINE.ordinal()] = 1;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$graphstream$algorithm$measure$ChartMeasure$PlotType[ChartMeasure.PlotType.BAR.ordinal()] = 2;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$graphstream$algorithm$measure$ChartMeasure$PlotType[ChartMeasure.PlotType.SCATTER.ordinal()] = 3;
                }
                catch(NoSuchFieldError ex) { }
            }
        }

        JFreeChart chart;
        switch(_cls1..SwitchMap.org.graphstream.algorithm.measure.ChartMeasure.PlotType[params.type.ordinal()])
        {
        case 1: // '\001'
            chart = ChartFactory.createXYLineChart(params.title, params.xAxisLabel, params.yAxisLabel, dataset, params.orientation, params.showLegend, false, false);
            break;

        case 2: // '\002'
            chart = ChartFactory.createXYBarChart(params.title, params.xAxisLabel, false, params.yAxisLabel, dataset, params.orientation, params.showLegend, false, false);
            break;

        case 3: // '\003'
            chart = ChartFactory.createScatterPlot(params.title, params.xAxisLabel, params.yAxisLabel, dataset, params.orientation, params.showLegend, false, false);
            break;

        default:
            throw new ChartMeasure.PlotException("unsupported plot type");
        }
        return chart;
    }

    public static final int DEFAULT_WINDOW_SIZE = 100;
    protected XYSeries series;
}
