// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractGraph.java

package com.google.common.graph;

import java.util.Set;

// Referenced classes of package com.google.common.graph:
//            AbstractBaseGraph, Graph, EndpointPair

public abstract class AbstractGraph extends AbstractBaseGraph
    implements Graph
{

    public AbstractGraph()
    {
    }

    public final boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof Graph))
        {
            return false;
        } else
        {
            Graph other = (Graph)obj;
            return isDirected() == other.isDirected() && nodes().equals(other.nodes()) && edges().equals(other.edges());
        }
    }

    public final int hashCode()
    {
        return edges().hashCode();
    }

    public String toString()
    {
        return (new StringBuilder()).append("isDirected: ").append(isDirected()).append(", allowsSelfLoops: ").append(allowsSelfLoops()).append(", nodes: ").append(nodes()).append(", edges: ").append(edges()).toString();
    }

    public volatile boolean hasEdgeConnecting(EndpointPair endpointpair)
    {
        return super.hasEdgeConnecting(endpointpair);
    }

    public volatile boolean hasEdgeConnecting(Object obj, Object obj1)
    {
        return super.hasEdgeConnecting(obj, obj1);
    }

    public volatile int outDegree(Object obj)
    {
        return super.outDegree(obj);
    }

    public volatile int inDegree(Object obj)
    {
        return super.inDegree(obj);
    }

    public volatile int degree(Object obj)
    {
        return super.degree(obj);
    }

    public volatile Set incidentEdges(Object obj)
    {
        return super.incidentEdges(obj);
    }

    public volatile Set edges()
    {
        return super.edges();
    }
}
