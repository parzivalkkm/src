// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DStar.java

package org.graphstream.algorithm;

import java.util.*;
import org.graphstream.algorithm.generator.DorogovtsevMendesGenerator;
import org.graphstream.algorithm.generator.Generator;
import org.graphstream.graph.*;
import org.graphstream.graph.implementations.AdjacencyListGraph;
import org.graphstream.stream.Sink;

// Referenced classes of package org.graphstream.algorithm:
//            DynamicAlgorithm, Toolkit

public class DStar
    implements DynamicAlgorithm, Sink
{
    protected class NeighborStateIterator
        implements Iterator
    {

        public boolean hasNext()
        {
            return it.hasNext();
        }

        public State next()
        {
            return getState(((Edge)it.next()).getOpposite(source));
        }

        public void remove()
        {
        }

        public volatile Object next()
        {
            return next();
        }

        Node source;
        Iterator it;
        final DStar this$0;

        public NeighborStateIterator(State x)
        {
            this$0 = DStar.this;
            super();
            source = x.node;
            it = source.iterator();
        }
    }

    protected class State
        implements Iterable
    {

        public Iterator iterator()
        {
            return new NeighborStateIterator(this);
        }

        Node node;
        Tag t;
        State b;
        double p;
        double h;
        final DStar this$0;

        public State(Node node)
        {
            this$0 = DStar.this;
            super();
            this.node = node;
            t = Tag.NEW;
            b = null;
            p = 0.0D;
            h = 0.0D;
        }
    }

    protected static final class Tag extends Enum
    {

        public static Tag[] values()
        {
            return (Tag[])$VALUES.clone();
        }

        public static Tag valueOf(String name)
        {
            return (Tag)Enum.valueOf(org/graphstream/algorithm/DStar$Tag, name);
        }

        public static final Tag NEW;
        public static final Tag OPEN;
        public static final Tag CLOSED;
        public static final Tag LOWER;
        public static final Tag RAISE;
        private static final Tag $VALUES[];

        static 
        {
            NEW = new Tag("NEW", 0);
            OPEN = new Tag("OPEN", 1);
            CLOSED = new Tag("CLOSED", 2);
            LOWER = new Tag("LOWER", 3);
            RAISE = new Tag("RAISE", 4);
            $VALUES = (new Tag[] {
                NEW, OPEN, CLOSED, LOWER, RAISE
            });
        }

        private Tag(String s, int i)
        {
            super(s, i);
        }
    }


    public DStar()
    {
        edgeWeightAttribute = "weight";
        defaultEdgeWeight = 1.0D;
        g = null;
        env = null;
        openList = new LinkedList();
    }

    public void terminate()
    {
        env.removeSink(this);
    }

    public void compute()
    {
        while(processState() >= 0.0D && position.t != Tag.CLOSED) ;
    }

    public void init(Graph graph)
    {
        openList.clear();
        env = graph;
        env.addSink(this);
    }

    public void init(Node source, Node target, Graph graph)
    {
        init(graph);
        g = getState(target);
        g.h = 0.0D;
        insert(g);
        position = getState(source);
    }

    protected State minState()
    {
        Collections.sort(openList, stateComparator);
        return (State)openList.getFirst();
    }

    protected double getKMin()
    {
        double kmin = 1.7976931348623157E+308D;
        for(Iterator i$ = openList.iterator(); i$.hasNext();)
        {
            State x = (State)i$.next();
            kmin = Math.min(kmin, k(x));
        }

        return kmin;
    }

    protected double processState()
    {
        State x = minState();
        if(x == null)
            return -1D;
        double kOld = getKMin();
        delete(x);
        Iterator i$;
        for(i$ = x.iterator(); i$.hasNext();)
        {
            State y = (State)i$.next();
            if(y.t == Tag.CLOSED && y.h <= kOld && x.h > y.h + c(y, x))
            {
                x.b = y;
                x.h = y.h + c(y, x);
                if(!$assertionsDisabled && Double.isNaN(x.h))
                    throw new AssertionError();
            }
        }

        i$ = x.iterator();
        do
        {
            if(!i$.hasNext())
                break;
            State y = (State)i$.next();
            if(y.t == Tag.NEW)
            {
                y.b = x;
                y.h = x.h + c(x, y);
                y.p = y.h;
                if(!$assertionsDisabled && Double.isNaN(y.h))
                    throw new AssertionError();
                insert(y);
            } else
            if(y.b == x && y.h != x.h + c(x, y))
            {
                if(y.t == Tag.OPEN)
                {
                    if(y.h < y.p)
                        y.p = y.h;
                    y.h = x.h + c(x, y);
                    if(!$assertionsDisabled && Double.isNaN(y.h))
                        throw new AssertionError();
                } else
                {
                    y.h = x.h + c(x, y);
                    y.p = y.h;
                    if(!$assertionsDisabled && Double.isNaN(y.h))
                        throw new AssertionError();
                }
                insert(y);
            } else
            if(y.b != x && y.h > x.h + c(x, y))
            {
                if(x.p >= x.h)
                {
                    y.b = x;
                    y.h = x.h + c(x, y);
                    if(y.t == Tag.CLOSED)
                        y.p = y.h;
                    if(!$assertionsDisabled && Double.isNaN(y.h))
                        throw new AssertionError();
                    insert(y);
                } else
                {
                    x.p = x.h;
                    insert(x);
                }
            } else
            if(y.b != x && x.h > y.h + c(y, x) && y.t == Tag.CLOSED && y.h > kOld)
            {
                y.p = y.h;
                if(!$assertionsDisabled && Double.isNaN(y.h))
                    throw new AssertionError();
                insert(y);
            }
        } while(true);
        return getKMin();
    }

    protected void modifyCost(String edgeId, double cval)
    {
        Edge e = env.getEdge(edgeId);
        if(e.isDirected())
        {
            modifyCost(getState(e.getSourceNode()), getState(e.getTargetNode()), cval);
        } else
        {
            modifyCost(getState(e.getNode0()), getState(e.getNode1()), cval);
            modifyCost(getState(e.getNode1()), getState(e.getNode0()), cval);
        }
    }

    protected void modifyCost(State x, State y, double cval)
    {
        Edge e = x.node.getEdgeBetween(y.node);
        if(e != null)
            e.setAttribute("d*.cost", new Object[] {
                Double.valueOf(cval)
            });
        if(x.b == y)
            x.b = null;
        if(x.t == Tag.CLOSED)
        {
            x.p = x.h;
            insert(x);
        }
    }

    public State getState(Node n)
    {
        State s = (State)n.getAttribute("d*.state");
        if(s == null)
        {
            s = new State(n);
            n.addAttribute("d*.state", new Object[] {
                s
            });
        }
        return s;
    }

    protected double c(State x, State y)
    {
        Edge e = x.node.getEdgeBetween(y.node);
        if(e != null)
        {
            if(e.hasNumber("d*.cost"))
                return e.getNumber("d*.cost");
            else
                return defaultEdgeWeight;
        } else
        {
            return (0.0D / 0.0D);
        }
    }

    protected double k(State x)
    {
        if(x.t != Tag.OPEN)
            return (0.0D / 0.0D);
        else
            return Math.min(x.h, x.p);
    }

    protected void insert(State x)
    {
        openList.add(x);
        x.t = Tag.OPEN;
        x.p = x.h;
    }

    protected void delete(State x)
    {
        openList.remove(x);
        x.t = Tag.CLOSED;
    }

    protected boolean isMonotonic(State xn, int n)
    {
        State xi1 = xn;
        State xi = xi1.b;
        for(int i = n; i > 0; i--)
        {
            if((xi.t != Tag.CLOSED || xi.h >= xi1.h) && (xi.t != Tag.OPEN || xi.p >= xi1.h))
                return false;
            xi1 = xi;
            xi = xi1.b;
        }

        return true;
    }

    public void markPath(String attribute, Object on, Object off)
    {
        Node n;
        for(Iterator i$ = env.iterator(); i$.hasNext(); n.setAttribute(attribute, new Object[] {
    off
}))
            n = (Node)i$.next();

        Edge e;
        for(Iterator i$ = env.getEachEdge().iterator(); i$.hasNext(); e.setAttribute(attribute, new Object[] {
    off
}))
            e = (Edge)i$.next();

        State s = position;
        do
        {
            s.node.setAttribute(attribute, new Object[] {
                on
            });
            s.node.getEdgeBetween(s.b.node).setAttribute(attribute, new Object[] {
                on
            });
            s = s.b;
        } while(s != g);
        g.node.setAttribute(attribute, new Object[] {
            on
        });
    }

    public void edgeAttributeAdded(String sourceId, long timeId, String edgeId, String attribute, Object value)
    {
        if(attribute.equals(edgeWeightAttribute) && value != null && (value instanceof Number))
            modifyCost(edgeId, ((Number)value).doubleValue());
    }

    public void edgeAttributeChanged(String sourceId, long timeId, String edgeId, String attribute, Object oldValue, Object newValue)
    {
        if(attribute.equals(edgeWeightAttribute) && newValue != null && (newValue instanceof Number))
            modifyCost(edgeId, ((Number)newValue).doubleValue());
    }

    public void edgeAttributeRemoved(String s, long l, String s1, String s2)
    {
    }

    public void graphAttributeAdded(String s, long l, String s1, Object obj)
    {
    }

    public void graphAttributeChanged(String s, long l, String s1, Object obj, Object obj1)
    {
    }

    public void graphAttributeRemoved(String s, long l, String s1)
    {
    }

    public void nodeAttributeAdded(String s, long l, String s1, String s2, Object obj)
    {
    }

    public void nodeAttributeChanged(String s, long l, String s1, String s2, Object obj, Object obj1)
    {
    }

    public void nodeAttributeRemoved(String s, long l, String s1, String s2)
    {
    }

    public void edgeAdded(String sourceId, long timeId, String edgeId, String fromNodeId, String toNodeId, boolean directed)
    {
        modifyCost(edgeId, defaultEdgeWeight);
    }

    public void edgeRemoved(String sourceId, long timeId, String edgeId)
    {
        modifyCost(edgeId, (0.0D / 0.0D));
    }

    public void graphCleared(String sourceId, long timeId)
    {
        throw new RuntimeException();
    }

    public void nodeAdded(String s, long l, String s1)
    {
    }

    public void nodeRemoved(String sourceId, long timeId, String nodeId)
    {
        Node n = env.getNode(nodeId);
        State s = getState(n);
        if(s == g || s == position)
            throw new RuntimeException();
        State o;
        for(Iterator it = new NeighborStateIterator(s); it.hasNext(); modifyCost(o, s, (0.0D / 0.0D)))
        {
            o = (State)it.next();
            modifyCost(s, o, (0.0D / 0.0D));
        }

    }

    public void stepBegins(String s, long l, double d)
    {
    }

    public static transient void main(String args[])
    {
        Generator gen = new DorogovtsevMendesGenerator();
        AdjacencyListGraph g = new AdjacencyListGraph("g");
        DStar dstar = new DStar();
        Random r = new Random();
        boolean alive = true;
        g.addAttribute("ui.stylesheet", new Object[] {
            "node.on { fill-color: red; } node.off { fill-color: black; } edge.on { fill-color: red; } edge.off { fill-color: black; }"
        });
        gen.addSink(g);
        g.display(true);
        gen.begin();
        for(int i = 0; i < 150; i++)
            gen.nextEvents();

        dstar.init(Toolkit.randomNode(g), Toolkit.randomNode(g), g);
        do
        {
            dstar.compute();
            dstar.markPath("ui.class", "on", "off");
            try
            {
                Thread.sleep(2000L);
            }
            catch(Exception e) { }
            State s;
            for(s = dstar.position; s.b != dstar.g && s.b != null && r.nextBoolean(); s = s.b);
            if(r.nextBoolean() && s != dstar.position && s.b != dstar.g)
                g.removeNode(s.node);
            else
                g.removeEdge(s.node.getEdgeBetween(s.b.node));
            gen.nextEvents();
        } while(alive);
        gen.end();
        dstar.terminate();
    }

    public static final String STATE_ATTRIBUTE = "d*.state";
    public static final String COST_ATTRIBUTE = "d*.cost";
    protected String edgeWeightAttribute;
    protected double defaultEdgeWeight;
    protected State g;
    protected State position;
    protected LinkedList openList;
    protected Graph env;
    protected final Comparator stateComparator = new Comparator() {

        public int compare(State o1, State o2)
        {
            return (int)Math.signum(k(o1) - k(o2));
        }

        public volatile int compare(Object x0, Object x1)
        {
            return compare((State)x0, (State)x1);
        }

        final DStar this$0;

            
            {
                this$0 = DStar.this;
                super();
            }
    }
;
    static final boolean $assertionsDisabled = !org/graphstream/algorithm/DStar.desiredAssertionStatus();

}
