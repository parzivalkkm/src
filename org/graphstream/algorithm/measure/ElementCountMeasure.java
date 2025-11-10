// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ElementCountMeasure.java

package org.graphstream.algorithm.measure;

import org.graphstream.algorithm.DynamicAlgorithm;
import org.graphstream.graph.Graph;
import org.graphstream.stream.Sink;
import org.graphstream.stream.SinkAdapter;

// Referenced classes of package org.graphstream.algorithm.measure:
//            ChartSeries2DMeasure

public abstract class ElementCountMeasure extends ChartSeries2DMeasure
    implements DynamicAlgorithm
{
    private class StepTrigger extends SinkAdapter
    {

        public void stepBegins(String sourceId, long timeId, double step)
        {
            compute();
        }

        final ElementCountMeasure this$0;

        private StepTrigger()
        {
            this$0 = ElementCountMeasure.this;
            super();
        }

    }

    public static class EdgeCountMeasure extends ElementCountMeasure
    {

        public double getElementCount()
        {
            return (double)g.getEdgeCount();
        }

        public EdgeCountMeasure()
        {
            super("edges");
        }

        public EdgeCountMeasure(String name)
        {
            super(name);
        }
    }

    public static class NodeCountMeasure extends ElementCountMeasure
    {

        public double getElementCount()
        {
            return (double)g.getNodeCount();
        }

        public NodeCountMeasure()
        {
            super("nodes");
        }

        public NodeCountMeasure(String name)
        {
            super(name);
        }
    }


    protected ElementCountMeasure(String name)
    {
        super(name);
        trigger = new StepTrigger();
    }

    public abstract double getElementCount();

    public void terminate()
    {
        g.removeSink(trigger);
        g = null;
    }

    public void compute()
    {
        addValue(g.getStep(), getElementCount());
    }

    public void init(Graph graph)
    {
        g = graph;
        g.addSink(trigger);
    }

    protected Graph g;
    private Sink trigger;
}
