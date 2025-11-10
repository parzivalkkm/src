// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Kruskal.java

package org.graphstream.algorithm;

import java.util.*;
import org.graphstream.algorithm.util.DisjointSets;
import org.graphstream.graph.*;

// Referenced classes of package org.graphstream.algorithm:
//            AbstractSpanningTree

public class Kruskal extends AbstractSpanningTree
{
    protected class TreeIterator
        implements Iterator
    {

        public boolean hasNext()
        {
            return it.hasNext();
        }

        public Edge next()
        {
            return (Edge)it.next();
        }

        public void remove()
        {
            throw new UnsupportedOperationException("This iterator does not support remove.");
        }

        public volatile Object next()
        {
            return next();
        }

        protected Iterator it;
        final Kruskal this$0;

        protected TreeIterator()
        {
            this$0 = Kruskal.this;
            super();
            it = treeEdges.iterator();
        }
    }

    protected class EdgeComparator
        implements Comparator
    {

        public int compare(Edge arg0, Edge arg1)
        {
            double w0 = getWeight(arg0);
            double w1 = getWeight(arg1);
            if(w0 < w1)
                return -1;
            return w0 <= w1 ? 0 : 1;
        }

        public volatile int compare(Object x0, Object x1)
        {
            return compare((Edge)x0, (Edge)x1);
        }

        final Kruskal this$0;

        protected EdgeComparator()
        {
            this$0 = Kruskal.this;
            super();
        }
    }


    public Kruskal()
    {
        this("weight", null);
    }

    public Kruskal(String weightAttribute, String flagAttribute)
    {
        this(weightAttribute, flagAttribute, Boolean.valueOf(true), Boolean.valueOf(false));
    }

    public Kruskal(String flagAttribute, Object flagOn, Object flagOff)
    {
        this("weight", flagAttribute, flagOn, flagOff);
    }

    public Kruskal(String weightAttribute, String flagAttribute, Object flagOn, Object flagOff)
    {
        super(flagAttribute, flagOn, flagOff);
        this.weightAttribute = weightAttribute;
    }

    public String getWeightAttribute()
    {
        return weightAttribute;
    }

    public void setWeightAttribute(String newWeightAttribute)
    {
        weightAttribute = newWeightAttribute;
    }

    protected void makeTree()
    {
        if(treeEdges == null)
            treeEdges = new LinkedList();
        else
            treeEdges.clear();
        List sortedEdges = new ArrayList(graph.getEdgeSet());
        Collections.sort(sortedEdges, new EdgeComparator());
        DisjointSets components = new DisjointSets(graph.getNodeCount());
        Iterator i$;
        Node node;
        for(i$ = graph.iterator(); i$.hasNext(); components.add(node))
            node = (Node)i$.next();

        treeWeight = 0.0D;
        i$ = sortedEdges.iterator();
label0:
        do
        {
            Edge edge;
            do
            {
                if(!i$.hasNext())
                    break label0;
                edge = (Edge)i$.next();
            } while(!components.union(edge.getNode0(), edge.getNode1()));
            treeEdges.add(edge);
            edgeOn(edge);
            treeWeight += getWeight(edge);
        } while(treeEdges.size() != graph.getNodeCount() - 1);
        sortedEdges.clear();
        components.clear();
    }

    public Iterator getTreeEdgesIterator()
    {
        return new TreeIterator();
    }

    public void clear()
    {
        super.clear();
        treeEdges.clear();
    }

    public double getTreeWeight()
    {
        return treeWeight;
    }

    protected double getWeight(Edge e)
    {
        if(weightAttribute == null)
            return 1.0D;
        double w = e.getNumber(weightAttribute);
        if(Double.isNaN(w))
            return 1.0D;
        else
            return w;
    }

    public static final String DEFAULT_WEIGHT_ATTRIBUTE = "weight";
    protected String weightAttribute;
    protected List treeEdges;
    protected double treeWeight;
}
