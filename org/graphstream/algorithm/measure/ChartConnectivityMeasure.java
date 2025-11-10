// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ChartConnectivityMeasure.java

package org.graphstream.algorithm.measure;

import org.graphstream.algorithm.AlgorithmComputationTrigger;
import org.graphstream.algorithm.DynamicAlgorithm;
import org.graphstream.graph.Graph;
import org.graphstream.stream.Sink;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.JFreeChart;
import org.jfree.data.xy.XYSeriesCollection;

// Referenced classes of package org.graphstream.algorithm.measure:
//            ChartMeasure, ChartSeries2DMeasure, ConnectivityMeasure

public class ChartConnectivityMeasure extends ChartMeasure
    implements DynamicAlgorithm
{
    public static class ChartEdgeConnectivityMeasure extends ChartSeries2DMeasure
        implements DynamicAlgorithm
    {

        public void terminate()
        {
            g.removeSink(trigger);
            g = null;
        }

        public void compute()
        {
            addValue(g.getStep(), ConnectivityMeasure.getEdgeConnectivity(g));
        }

        public void init(Graph graph)
        {
            g = graph;
            g.addSink(trigger);
        }

        Graph g;
        Sink trigger;

        public ChartEdgeConnectivityMeasure()
        {
            super("edge-connectivity");
            trigger = new AlgorithmComputationTrigger(org.graphstream.algorithm.AlgorithmComputationTrigger.Mode.BY_STEP, this);
        }
    }

    public static class ChartVertexConnectivityMeasure extends ChartSeries2DMeasure
        implements DynamicAlgorithm
    {

        public void terminate()
        {
            g.removeSink(trigger);
            g = null;
        }

        public void compute()
        {
            addValue(g.getStep(), ConnectivityMeasure.getVertexConnectivity(g));
        }

        public void init(Graph graph)
        {
            g = graph;
            g.addSink(trigger);
        }

        Graph g;
        Sink trigger;

        public ChartVertexConnectivityMeasure()
        {
            super("vertex-connectivity");
            trigger = new AlgorithmComputationTrigger(org.graphstream.algorithm.AlgorithmComputationTrigger.Mode.BY_STEP, this);
        }
    }


    public ChartConnectivityMeasure()
    {
        this(new ChartVertexConnectivityMeasure(), new ChartEdgeConnectivityMeasure());
    }

    public ChartConnectivityMeasure(ChartVertexConnectivityMeasure vertexConnectivity, ChartEdgeConnectivityMeasure edgeConnectivity)
    {
        super("connectivity");
        this.vertexConnectivity = vertexConnectivity;
        this.edgeConnectivity = edgeConnectivity;
    }

    public ChartVertexConnectivityMeasure getVertexConnectivityMeasure()
    {
        return vertexConnectivity;
    }

    public ChartEdgeConnectivityMeasure getEdgeConnectivityMeasure()
    {
        return edgeConnectivity;
    }

    public void terminate()
    {
        vertexConnectivity.terminate();
        edgeConnectivity.terminate();
    }

    public void compute()
    {
    }

    public void init(Graph graph)
    {
        vertexConnectivity.init(graph);
        edgeConnectivity.init(graph);
    }

    public JFreeChart createChart(ChartMeasure.PlotParameters params)
        throws ChartMeasure.PlotException
    {
        XYSeriesCollection dataset = new XYSeriesCollection();
        dataset.addSeries(vertexConnectivity.getXYSeries());
        dataset.addSeries(edgeConnectivity.getXYSeries());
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
        params.xAxisLabel = "steps";
        params.yAxisLabel = "connectivity";
        return params;
    }

    protected ChartVertexConnectivityMeasure vertexConnectivity;
    protected ChartEdgeConnectivityMeasure edgeConnectivity;
}
