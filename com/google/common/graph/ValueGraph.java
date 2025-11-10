// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ValueGraph.java

package com.google.common.graph;

import java.util.Set;

// Referenced classes of package com.google.common.graph:
//            BaseGraph, Graph, ElementOrder, EndpointPair

public interface ValueGraph
    extends BaseGraph
{

    public abstract Set nodes();

    public abstract Set edges();

    public abstract Graph asGraph();

    public abstract boolean isDirected();

    public abstract boolean allowsSelfLoops();

    public abstract ElementOrder nodeOrder();

    public abstract Set adjacentNodes(Object obj);

    public abstract Set predecessors(Object obj);

    public abstract Set successors(Object obj);

    public abstract Set incidentEdges(Object obj);

    public abstract int degree(Object obj);

    public abstract int inDegree(Object obj);

    public abstract int outDegree(Object obj);

    public abstract boolean hasEdgeConnecting(Object obj, Object obj1);

    public abstract boolean hasEdgeConnecting(EndpointPair endpointpair);

    public abstract Object edgeValueOrDefault(Object obj, Object obj1, Object obj2);

    public abstract Object edgeValueOrDefault(EndpointPair endpointpair, Object obj);

    public abstract boolean equals(Object obj);

    public abstract int hashCode();
}
