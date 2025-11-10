// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutableValueGraph.java

package com.google.common.graph;

import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Maps;
import java.util.Iterator;
import java.util.Set;

// Referenced classes of package com.google.common.graph:
//            ConfigurableValueGraph, ImmutableGraph, GraphConnections, ValueGraphBuilder, 
//            ValueGraph, DirectedGraphConnections, UndirectedGraphConnections, EndpointPair, 
//            ElementOrder, Graph

public final class ImmutableValueGraph extends ConfigurableValueGraph
{

    private ImmutableValueGraph(ValueGraph graph)
    {
        super(ValueGraphBuilder.from(graph), getNodeConnections(graph), graph.edges().size());
    }

    public static ImmutableValueGraph copyOf(ValueGraph graph)
    {
        return (graph instanceof ImmutableValueGraph) ? (ImmutableValueGraph)graph : new ImmutableValueGraph(graph);
    }

    /**
     * @deprecated Method copyOf is deprecated
     */

    public static ImmutableValueGraph copyOf(ImmutableValueGraph graph)
    {
        return (ImmutableValueGraph)Preconditions.checkNotNull(graph);
    }

    public ImmutableGraph asGraph()
    {
        return new ImmutableGraph(this);
    }

    private static ImmutableMap getNodeConnections(ValueGraph graph)
    {
        com.google.common.collect.ImmutableMap.Builder nodeConnections = ImmutableMap.builder();
        Object node;
        for(Iterator iterator = graph.nodes().iterator(); iterator.hasNext(); nodeConnections.put(node, connectionsOf(graph, node)))
            node = iterator.next();

        return nodeConnections.build();
    }

    private static GraphConnections connectionsOf(ValueGraph graph, Object node)
    {
        Function successorNodeToValueFn = new Function(graph, node) {

            public Object apply(Object successorNode)
            {
                return graph.edgeValueOrDefault(node, successorNode, null);
            }

            final ValueGraph val$graph;
            final Object val$node;

            
            {
                graph = valuegraph;
                node = obj;
                super();
            }
        }
;
        return ((GraphConnections) (graph.isDirected() ? DirectedGraphConnections.ofImmutable(graph.predecessors(node), Maps.asMap(graph.successors(node), successorNodeToValueFn)) : UndirectedGraphConnections.ofImmutable(Maps.asMap(graph.adjacentNodes(node), successorNodeToValueFn))));
    }

    public volatile Object edgeValueOrDefault(EndpointPair endpointpair, Object obj)
    {
        return super.edgeValueOrDefault(endpointpair, obj);
    }

    public volatile Object edgeValueOrDefault(Object obj, Object obj1, Object obj2)
    {
        return super.edgeValueOrDefault(obj, obj1, obj2);
    }

    public volatile boolean hasEdgeConnecting(EndpointPair endpointpair)
    {
        return super.hasEdgeConnecting(endpointpair);
    }

    public volatile boolean hasEdgeConnecting(Object obj, Object obj1)
    {
        return super.hasEdgeConnecting(obj, obj1);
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

    public volatile Graph asGraph()
    {
        return asGraph();
    }
}
