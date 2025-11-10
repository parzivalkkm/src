// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Timeline.java

package org.graphstream.stream;

import java.io.PrintStream;
import java.util.Iterator;
import java.util.LinkedList;
import org.graphstream.graph.*;
import org.graphstream.graph.implementations.AdjacencyListGraph;
import org.graphstream.graph.implementations.Graphs;
import org.graphstream.util.GraphDiff;
import org.graphstream.util.VerboseSink;

// Referenced classes of package org.graphstream.stream:
//            PipeBase, Source, Replayable, Sink, 
//            AttributeSink, ElementSink, SinkAdapter

public class Timeline
    implements Source, Replayable, Iterable
{
    protected class TimelineIterator
        implements Iterator
    {

        public boolean hasNext()
        {
            return idx < diffs.size();
        }

        public Graph next()
        {
            if(idx >= diffs.size())
            {
                return null;
            } else
            {
                ((StepDiff)diffs.get(idx++)).diff.apply(current);
                return Graphs.clone(current);
            }
        }

        public void remove()
        {
        }

        public volatile Object next()
        {
            return next();
        }

        Graph current;
        int idx;
        final Timeline this$0;

        public TimelineIterator()
        {
            this$0 = Timeline.this;
            super();
            current = Graphs.clone(initialGraph);
            idx = 0;
        }
    }

    protected class TimelineReplayController extends PipeBase
        implements Replayable.Controller
    {

        public void replay()
        {
            play(this);
        }

        public void replay(String sourceId)
        {
            String tmp = this.sourceId;
            this.sourceId = sourceId;
            play(this);
            this.sourceId = tmp;
        }

        final Timeline this$0;

        protected TimelineReplayController()
        {
            this$0 = Timeline.this;
            super();
        }
    }

    protected class Connector extends SinkAdapter
    {

        public void stepBegins(String sourceId, long timeId, double step)
        {
            pushDiff();
        }

        final Timeline this$0;

        protected Connector()
        {
            this$0 = Timeline.this;
            super();
        }
    }

    private class StepDiff
    {

        double step;
        GraphDiff diff;
        final Timeline this$0;

        StepDiff(double step, GraphDiff diff)
        {
            this$0 = Timeline.this;
            super();
            this.step = step;
            this.diff = diff;
        }
    }


    public Timeline()
    {
        diffs = new LinkedList();
        changed = false;
        connector = new Connector();
        currentDiff = null;
        pipe = new PipeBase();
    }

    public void reset()
    {
    }

    public void play(double from, double to)
    {
        play(from, to, ((Sink) (pipe)));
    }

    public void play(double from, double to, Sink sink)
    {
        if(diffs.size() == 0)
            return;
        if(from > to)
        {
            int i;
            for(i = diffs.size() - 1; i > 0 && ((StepDiff)diffs.get(i)).step > from; i--);
            int j;
            for(j = i; j > 0 && ((StepDiff)diffs.get(j)).step >= to; j--);
            for(int k = i; k >= j; k--)
                ((StepDiff)diffs.get(k)).diff.reverse(sink);

        } else
        {
            int i;
            for(i = 0; i < diffs.size() - 1 && ((StepDiff)diffs.get(i)).step < from; i++);
            int j;
            for(j = i; j < diffs.size() - 1 && ((StepDiff)diffs.get(j)).step <= to; j++);
            for(int k = i; k <= j; k++)
                ((StepDiff)diffs.get(k)).diff.apply(sink);

        }
    }

    public void play()
    {
        play(initialGraph.getStep(), currentGraph.getStep());
    }

    public void play(Sink sink)
    {
        play(initialGraph.getStep(), currentGraph.getStep(), sink);
    }

    public void playback()
    {
        play(currentGraph.getStep(), initialGraph.getStep());
    }

    public void playback(Sink sink)
    {
        play(currentGraph.getStep(), initialGraph.getStep(), sink);
    }

    public void seek(int i)
    {
        seeker = i;
    }

    public void seekStart()
    {
        seeker = 0;
    }

    public void seekEnd()
    {
        seeker = diffs.size();
    }

    public boolean hasNext()
    {
        return seeker < diffs.size();
    }

    public void next()
    {
        if(seeker >= diffs.size())
        {
            return;
        } else
        {
            ((StepDiff)diffs.get(seeker++)).diff.apply(pipe);
            return;
        }
    }

    public boolean hasPrevious()
    {
        return seeker > 0;
    }

    public void previous()
    {
        if(seeker <= 0)
        {
            return;
        } else
        {
            ((StepDiff)diffs.get(--seeker)).diff.reverse(pipe);
            return;
        }
    }

    public void begin(Source source)
    {
        initialGraph = new AdjacencyListGraph("initial");
        currentGraph = new AdjacencyListGraph("initial");
        begin();
    }

    public void begin(Graph source)
    {
        initialGraph = Graphs.clone(source);
        currentGraph = source;
        begin();
    }

    protected void begin()
    {
        currentGraph.addSink(connector);
        pushDiff();
    }

    public void end()
    {
        if(currentDiff != null)
        {
            currentDiff.end();
            diffs.add(new StepDiff(currentGraph.getStep(), currentDiff));
        }
        currentGraph.removeSink(connector);
        currentGraph = Graphs.clone(currentGraph);
    }

    protected void pushDiff()
    {
        if(currentDiff != null)
        {
            currentDiff.end();
            diffs.add(new StepDiff(currentGraph.getStep(), currentDiff));
        }
        currentDiff = new GraphDiff();
        currentDiff.start(currentGraph);
    }

    public Iterator iterator()
    {
        return new TimelineIterator();
    }

    public Replayable.Controller getReplayController()
    {
        return new TimelineReplayController();
    }

    public void addSink(Sink sink)
    {
        pipe.addSink(sink);
    }

    public void removeSink(Sink sink)
    {
        pipe.removeSink(sink);
    }

    public void addAttributeSink(AttributeSink sink)
    {
        pipe.addAttributeSink(sink);
    }

    public void removeAttributeSink(AttributeSink sink)
    {
        pipe.removeAttributeSink(sink);
    }

    public void addElementSink(ElementSink sink)
    {
        pipe.addElementSink(sink);
    }

    public void removeElementSink(ElementSink sink)
    {
        pipe.removeElementSink(sink);
    }

    public void clearElementSinks()
    {
        pipe.clearElementSinks();
    }

    public void clearAttributeSinks()
    {
        pipe.clearAttributeSinks();
    }

    public void clearSinks()
    {
        pipe.clearSinks();
    }

    public static transient void main(String strings[])
        throws Exception
    {
        Graph g = new AdjacencyListGraph("g");
        Timeline timeline = new Timeline();
        timeline.addSink(new VerboseSink());
        timeline.begin(g);
        g.stepBegins(0.0D);
        g.addNode("A");
        g.addNode("B");
        g.stepBegins(1.0D);
        g.addNode("C");
        timeline.end();
        System.out.printf("############\n", new Object[0]);
        System.out.printf("# Play :\n", new Object[0]);
        timeline.play();
        System.out.printf("############\n", new Object[0]);
        System.out.printf("# Playback :\n", new Object[0]);
        timeline.playback();
        System.out.printf("############\n", new Object[0]);
        System.out.printf("# Sequence :\n", new Object[0]);
        int i = 0;
        Graph it;
        for(Iterator i$ = timeline.iterator(); i$.hasNext(); System.out.printf(" Graph#%d %s\n", new Object[] {
    Integer.valueOf(i), toString(it)
}))
            it = (Graph)i$.next();

        System.out.printf("############\n", new Object[0]);
    }

    private static String toString(Graph g)
    {
        StringBuilder buffer = new StringBuilder();
        buffer.append("id=\"").append(g.getId()).append("\" node={");
        Node n;
        for(Iterator i$ = g.iterator(); i$.hasNext(); buffer.append("\"").append(n.getId()).append("\", "))
            n = (Node)i$.next();

        buffer.append("}, edges={");
        Edge e;
        for(Iterator i$ = g.getEachEdge().iterator(); i$.hasNext(); buffer.append("\"").append(e.getId()).append("\":\"").append(e.getSourceNode().getId()).append("\"--\"").append(e.getTargetNode().getId()).append("\", "))
            e = (Edge)i$.next();

        buffer.append("}");
        return buffer.toString();
    }

    public static final String TIME_PREFIX = "time";
    LinkedList diffs;
    protected boolean changed;
    protected Graph initialGraph;
    protected Graph currentGraph;
    protected GraphDiff currentDiff;
    protected Connector connector;
    protected PipeBase pipe;
    protected int seeker;
}
