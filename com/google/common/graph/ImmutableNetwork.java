// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutableNetwork.java

package com.google.common.graph;

import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Maps;
import java.util.*;

// Referenced classes of package com.google.common.graph:
//            ConfigurableNetwork, ImmutableGraph, AbstractDirectedNetworkConnections, AbstractUndirectedNetworkConnections, 
//            NetworkBuilder, Network, EndpointPair, DirectedMultiNetworkConnections, 
//            DirectedNetworkConnections, UndirectedMultiNetworkConnections, UndirectedNetworkConnections, NetworkConnections, 
//            ElementOrder, Graph

public final class ImmutableNetwork extends ConfigurableNetwork
{

    private ImmutableNetwork(Network network)
    {
        super(NetworkBuilder.from(network), getNodeConnections(network), getEdgeToReferenceNode(network));
    }

    public static ImmutableNetwork copyOf(Network network)
    {
        return (network instanceof ImmutableNetwork) ? (ImmutableNetwork)network : new ImmutableNetwork(network);
    }

    /**
     * @deprecated Method copyOf is deprecated
     */

    public static ImmutableNetwork copyOf(ImmutableNetwork network)
    {
        return (ImmutableNetwork)Preconditions.checkNotNull(network);
    }

    public ImmutableGraph asGraph()
    {
        return new ImmutableGraph(super.asGraph());
    }

    private static Map getNodeConnections(Network network)
    {
        com.google.common.collect.ImmutableMap.Builder nodeConnections = ImmutableMap.builder();
        Object node;
        for(Iterator iterator = network.nodes().iterator(); iterator.hasNext(); nodeConnections.put(node, connectionsOf(network, node)))
            node = iterator.next();

        return nodeConnections.build();
    }

    private static Map getEdgeToReferenceNode(Network network)
    {
        com.google.common.collect.ImmutableMap.Builder edgeToReferenceNode = ImmutableMap.builder();
        Object edge;
        for(Iterator iterator = network.edges().iterator(); iterator.hasNext(); edgeToReferenceNode.put(edge, network.incidentNodes(edge).nodeU()))
            edge = iterator.next();

        return edgeToReferenceNode.build();
    }

    private static NetworkConnections connectionsOf(Network network, Object node)
    {
        if(network.isDirected())
        {
            Map inEdgeMap = Maps.asMap(network.inEdges(node), sourceNodeFn(network));
            Map outEdgeMap = Maps.asMap(network.outEdges(node), targetNodeFn(network));
            int selfLoopCount = network.edgesConnecting(node, node).size();
            return ((NetworkConnections) (network.allowsParallelEdges() ? DirectedMultiNetworkConnections.ofImmutable(inEdgeMap, outEdgeMap, selfLoopCount) : DirectedNetworkConnections.ofImmutable(inEdgeMap, outEdgeMap, selfLoopCount)));
        } else
        {
            Map incidentEdgeMap = Maps.asMap(network.incidentEdges(node), adjacentNodeFn(network, node));
            return ((NetworkConnections) (network.allowsParallelEdges() ? UndirectedMultiNetworkConnections.ofImmutable(incidentEdgeMap) : UndirectedNetworkConnections.ofImmutable(incidentEdgeMap)));
        }
    }

    private static Function sourceNodeFn(Network network)
    {
        return new Function(network) {

            public Object apply(Object edge)
            {
                return network.incidentNodes(edge).source();
            }

            final Network val$network;

            
            {
                network = network1;
                super();
            }
        }
;
    }

    private static Function targetNodeFn(Network network)
    {
        return new Function(network) {

            public Object apply(Object edge)
            {
                return network.incidentNodes(edge).target();
            }

            final Network val$network;

            
            {
                network = network1;
                super();
            }
        }
;
    }

    private static Function adjacentNodeFn(Network network, Object node)
    {
        return new Function(network, node) {

            public Object apply(Object edge)
            {
                return network.incidentNodes(edge).adjacentNode(node);
            }

            final Network val$network;
            final Object val$node;

            
            {
                network = network1;
                node = obj;
                super();
            }
        }
;
    }

    public volatile Set successors(Object obj)
    {
        return super.successors(obj);
    }

    public volatile Set predecessors(Object obj)
    {
        return super.predecessors(obj);
    }

    public volatile Set outEdges(Object obj)
    {
        return super.outEdges(obj);
    }

    public volatile Set inEdges(Object obj)
    {
        return super.inEdges(obj);
    }

    public volatile Set edgesConnecting(Object obj, Object obj1)
    {
        return super.edgesConnecting(obj, obj1);
    }

    public volatile Set adjacentNodes(Object obj)
    {
        return super.adjacentNodes(obj);
    }

    public volatile EndpointPair incidentNodes(Object obj)
    {
        return super.incidentNodes(obj);
    }

    public volatile Set incidentEdges(Object obj)
    {
        return super.incidentEdges(obj);
    }

    public volatile ElementOrder edgeOrder()
    {
        return super.edgeOrder();
    }

    public volatile ElementOrder nodeOrder()
    {
        return super.nodeOrder();
    }

    public volatile boolean allowsSelfLoops()
    {
        return super.allowsSelfLoops();
    }

    public volatile boolean allowsParallelEdges()
    {
        return super.allowsParallelEdges();
    }

    public volatile boolean isDirected()
    {
        return super.isDirected();
    }

    public volatile Set edges()
    {
        return super.edges();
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
