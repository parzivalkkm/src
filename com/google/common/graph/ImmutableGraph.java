// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutableGraph.java

package com.google.common.graph;

import com.google.common.base.*;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Maps;
import java.util.Iterator;
import java.util.Set;

// Referenced classes of package com.google.common.graph:
//            ForwardingGraph, ConfigurableValueGraph, GraphConnections, GraphBuilder, 
//            Graph, DirectedGraphConnections, UndirectedGraphConnections, GraphConstants, 
//            BaseGraph, EndpointPair, ElementOrder

public class ImmutableGraph extends ForwardingGraph
{

    ImmutableGraph(BaseGraph backingGraph)
    {
        this.backingGraph = backingGraph;
    }

    public static ImmutableGraph copyOf(Graph graph)
    {
        return (graph instanceof ImmutableGraph) ? (ImmutableGraph)graph : new ImmutableGraph(new ConfigurableValueGraph(GraphBuilder.from(graph), getNodeConnections(graph), graph.edges().size()));
    }

    /**
     * @deprecated Method copyOf is deprecated
     */

    public static ImmutableGraph copyOf(ImmutableGraph graph)
    {
        return (ImmutableGraph)Preconditions.checkNotNull(graph);
    }

    private static ImmutableMap getNodeConnections(Graph graph)
    {
        com.google.common.collect.ImmutableMap.Builder nodeConnections = ImmutableMap.builder();
        Object node;
        for(Iterator iterator = graph.nodes().iterator(); iterator.hasNext(); nodeConnections.put(node, connectionsOf(graph, node)))
            node = iterator.next();

        return nodeConnections.build();
    }

    private static GraphConnections connectionsOf(Graph graph, Object node)
    {
        Function edgeValueFn = Functions.constant(GraphConstants.Presence.EDGE_EXISTS);
        return ((GraphConnections) (graph.isDirected() ? DirectedGraphConnections.ofImmutable(graph.predecessors(node), Maps.asMap(graph.successors(node), edgeValueFn)) : UndirectedGraphConnections.ofImmutable(Maps.asMap(graph.adjacentNodes(node), edgeValueFn))));
    }

    protected BaseGraph _mthdelegate()
    {
        return backingGraph;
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

    public volatile Set successors(Object obj)
    {
        return super.successors(obj);
    }

    public volatile Set predecessors(Object obj)
    {
        return super.predecessors(obj);
    }

    public volatile Set adjacentNodes(Object obj)
    {
        return super.adjacentNodes(obj);
    }

    public volatile ElementOrder nodeOrder()
    {
        return super.nodeOrder();
    }

    public volatile boolean allowsSelfLoops()
    {
        return super.allowsSelfLoops();
    }

    public volatile boolean isDirected()
    {
        return super.isDirected();
    }

    public volatile Set nodes()
    {
        return super.nodes();
    }

    private final BaseGraph backingGraph;
}
