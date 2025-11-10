// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DegreeMeasure.java

package org.graphstream.algorithm.measure;

import java.util.Iterator;
import org.graphstream.algorithm.DynamicAlgorithm;
import org.graphstream.graph.Graph;
import org.graphstream.graph.Node;
import org.graphstream.stream.Sink;
import org.graphstream.stream.SinkAdapter;

// Referenced classes of package org.graphstream.algorithm.measure:
//            ChartMinMaxAverageSeriesMeasure

public class DegreeMeasure extends ChartMinMaxAverageSeriesMeasure
    implements DynamicAlgorithm
{
    private class StepTrigger extends SinkAdapter
    {

        public void stepBegins(String sourceId, long timeId, double step)
        {
            compute();
        }

        final DegreeMeasure this$0;

        private StepTrigger()
        {
            this$0 = DegreeMeasure.this;
            super();
        }

    }


    public DegreeMeasure()
    {
        super("Degree");
        trigger = new StepTrigger();
    }

    public void terminate()
    {
        g.removeSink(trigger);
        g = null;
    }

    public void compute()
    {
        double min = 1.7976931348623157E+308D;
        double max = 4.9406564584124654E-324D;
        double avg = 0.0D;
        for(Iterator i$ = g.iterator(); i$.hasNext();)
        {
            Node n = (Node)i$.next();
            min = Math.min(min, n.getDegree());
            max = Math.max(max, n.getDegree());
            avg += n.getDegree();
        }

        avg /= g.getNodeCount();
        addValue(g.getStep(), min, avg, max);
    }

    public void init(Graph graph)
    {
        g = graph;
        g.addSink(trigger);
    }

    protected Graph g;
    private Sink trigger;
}
