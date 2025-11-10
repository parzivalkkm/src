// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Network.java

package com.google.common.graph;

import java.util.Set;

// Referenced classes of package com.google.common.graph:
//            SuccessorsFunction, PredecessorsFunction, Graph, ElementOrder, 
//            EndpointPair

public interface Network
    extends SuccessorsFunction, PredecessorsFunction
{

    public abstract Set nodes();

    public abstract Set edges();

    public abstract Graph asGraph();

    public abstract boolean isDirected();

    public abstract boolean allowsParallelEdges();

    public abstract boolean allowsSelfLoops();

    public abstract ElementOrder nodeOrder();

    public abstract ElementOrder edgeOrder();

    public abstract Set adjacentNodes(Object obj);

    public abstract Set predecessors(Object obj);

    public abstract Set successors(Object obj);

    public abstract Set incidentEdges(Object obj);

    public abstract Set inEdges(Object obj);

    public abstract Set outEdges(Object obj);

    public abstract int degree(Object obj);

    public abstract int inDegree(Object obj);

    public abstract int outDegree(Object obj);

    public abstract EndpointPair incidentNodes(Object obj);

    public abstract Set adjacentEdges(Object obj);

    public abstract Set edgesConnecting(Object obj, Object obj1);

    public abstract Set edgesConnecting(EndpointPair endpointpair);

    public abstract Object edgeConnectingOrNull(Object obj, Object obj1);

    public abstract Object edgeConnectingOrNull(EndpointPair endpointpair);

    public abstract boolean hasEdgeConnecting(Object obj, Object obj1);

    public abstract boolean hasEdgeConnecting(EndpointPair endpointpair);

    public abstract boolean equals(Object obj);

    public abstract int hashCode();
}
