// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Graphs.java

package com.google.common.graph;

import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.collect.Iterables;
import com.google.common.collect.Maps;
import java.util.*;

// Referenced classes of package com.google.common.graph:
//            GraphConstants, EndpointPair, MutableGraph, Graph, 
//            MutableValueGraph, MutableNetwork, Network, GraphBuilder, 
//            ValueGraph, ValueGraphBuilder, NetworkBuilder, ForwardingNetwork, 
//            ForwardingValueGraph, ForwardingGraph, BaseGraph

public final class Graphs
{
    private static final class NodeVisitState extends Enum
    {

        public static NodeVisitState[] values()
        {
            return (NodeVisitState[])$VALUES.clone();
        }

        public static NodeVisitState valueOf(String name)
        {
            return (NodeVisitState)Enum.valueOf(com/google/common/graph/Graphs$NodeVisitState, name);
        }

        public static final NodeVisitState PENDING;
        public static final NodeVisitState COMPLETE;
        private static final NodeVisitState $VALUES[];

        static 
        {
            PENDING = new NodeVisitState("PENDING", 0);
            COMPLETE = new NodeVisitState("COMPLETE", 1);
            $VALUES = (new NodeVisitState[] {
                PENDING, COMPLETE
            });
        }

        private NodeVisitState(String s, int i)
        {
            super(s, i);
        }
    }

    private static class TransposedNetwork extends ForwardingNetwork
    {

        protected Network _mthdelegate()
        {
            return network;
        }

        public Set predecessors(Object node)
        {
            return _mthdelegate().successors(node);
        }

        public Set successors(Object node)
        {
            return _mthdelegate().predecessors(node);
        }

        public int inDegree(Object node)
        {
            return _mthdelegate().outDegree(node);
        }

        public int outDegree(Object node)
        {
            return _mthdelegate().inDegree(node);
        }

        public Set inEdges(Object node)
        {
            return _mthdelegate().outEdges(node);
        }

        public Set outEdges(Object node)
        {
            return _mthdelegate().inEdges(node);
        }

        public EndpointPair incidentNodes(Object edge)
        {
            EndpointPair endpointPair = _mthdelegate().incidentNodes(edge);
            return EndpointPair.of(network, endpointPair.nodeV(), endpointPair.nodeU());
        }

        public Set edgesConnecting(Object nodeU, Object nodeV)
        {
            return _mthdelegate().edgesConnecting(nodeV, nodeU);
        }

        public Set edgesConnecting(EndpointPair endpoints)
        {
            return _mthdelegate().edgesConnecting(Graphs.transpose(endpoints));
        }

        public Object edgeConnectingOrNull(Object nodeU, Object nodeV)
        {
            return _mthdelegate().edgeConnectingOrNull(nodeV, nodeU);
        }

        public Object edgeConnectingOrNull(EndpointPair endpoints)
        {
            return _mthdelegate().edgeConnectingOrNull(Graphs.transpose(endpoints));
        }

        public boolean hasEdgeConnecting(Object nodeU, Object nodeV)
        {
            return _mthdelegate().hasEdgeConnecting(nodeV, nodeU);
        }

        public boolean hasEdgeConnecting(EndpointPair endpoints)
        {
            return _mthdelegate().hasEdgeConnecting(Graphs.transpose(endpoints));
        }

        public volatile Iterable successors(Object obj)
        {
            return successors(obj);
        }

        public volatile Iterable predecessors(Object obj)
        {
            return predecessors(obj);
        }

        private final Network network;


        TransposedNetwork(Network network)
        {
            this.network = network;
        }
    }

    private static class TransposedValueGraph extends ForwardingValueGraph
    {

        protected ValueGraph _mthdelegate()
        {
            return graph;
        }

        public Set predecessors(Object node)
        {
            return _mthdelegate().successors(node);
        }

        public Set successors(Object node)
        {
            return _mthdelegate().predecessors(node);
        }

        public int inDegree(Object node)
        {
            return _mthdelegate().outDegree(node);
        }

        public int outDegree(Object node)
        {
            return _mthdelegate().inDegree(node);
        }

        public boolean hasEdgeConnecting(Object nodeU, Object nodeV)
        {
            return _mthdelegate().hasEdgeConnecting(nodeV, nodeU);
        }

        public boolean hasEdgeConnecting(EndpointPair endpoints)
        {
            return _mthdelegate().hasEdgeConnecting(Graphs.transpose(endpoints));
        }

        public Object edgeValueOrDefault(Object nodeU, Object nodeV, Object defaultValue)
        {
            return _mthdelegate().edgeValueOrDefault(nodeV, nodeU, defaultValue);
        }

        public Object edgeValueOrDefault(EndpointPair endpoints, Object defaultValue)
        {
            return _mthdelegate().edgeValueOrDefault(Graphs.transpose(endpoints), defaultValue);
        }

        public volatile Iterable successors(Object obj)
        {
            return successors(obj);
        }

        public volatile Iterable predecessors(Object obj)
        {
            return predecessors(obj);
        }

        private final ValueGraph graph;


        TransposedValueGraph(ValueGraph graph)
        {
            this.graph = graph;
        }
    }

    private static class TransposedGraph extends ForwardingGraph
    {

        protected Graph _mthdelegate()
        {
            return graph;
        }

        public Set predecessors(Object node)
        {
            return _mthdelegate().successors(node);
        }

        public Set successors(Object node)
        {
            return _mthdelegate().predecessors(node);
        }

        public int inDegree(Object node)
        {
            return _mthdelegate().outDegree(node);
        }

        public int outDegree(Object node)
        {
            return _mthdelegate().inDegree(node);
        }

        public boolean hasEdgeConnecting(Object nodeU, Object nodeV)
        {
            return _mthdelegate().hasEdgeConnecting(nodeV, nodeU);
        }

        public boolean hasEdgeConnecting(EndpointPair endpoints)
        {
            return _mthdelegate().hasEdgeConnecting(Graphs.transpose(endpoints));
        }

        protected volatile BaseGraph _mthdelegate()
        {
            return _mthdelegate();
        }

        public volatile Iterable successors(Object obj)
        {
            return successors(obj);
        }

        public volatile Iterable predecessors(Object obj)
        {
            return predecessors(obj);
        }

        private final Graph graph;


        TransposedGraph(Graph graph)
        {
            this.graph = graph;
        }
    }


    private Graphs()
    {
    }

    public static boolean hasCycle(Graph graph)
    {
        int numEdges = graph.edges().size();
        if(numEdges == 0)
            return false;
        if(!graph.isDirected() && numEdges >= graph.nodes().size())
            return true;
        Map visitedNodes = Maps.newHashMapWithExpectedSize(graph.nodes().size());
        for(Iterator iterator = graph.nodes().iterator(); iterator.hasNext();)
        {
            Object node = iterator.next();
            if(subgraphHasCycle(graph, visitedNodes, node, null))
                return true;
        }

        return false;
    }

    public static boolean hasCycle(Network network)
    {
        if(!network.isDirected() && network.allowsParallelEdges() && network.edges().size() > network.asGraph().edges().size())
            return true;
        else
            return hasCycle(network.asGraph());
    }

    private static boolean subgraphHasCycle(Graph graph, Map visitedNodes, Object node, Object previousNode)
    {
        NodeVisitState state = (NodeVisitState)visitedNodes.get(node);
        if(state == NodeVisitState.COMPLETE)
            return false;
        if(state == NodeVisitState.PENDING)
            return true;
        visitedNodes.put(node, NodeVisitState.PENDING);
        for(Iterator iterator = graph.successors(node).iterator(); iterator.hasNext();)
        {
            Object nextNode = iterator.next();
            if(canTraverseWithoutReusingEdge(graph, nextNode, previousNode) && subgraphHasCycle(graph, visitedNodes, nextNode, node))
                return true;
        }

        visitedNodes.put(node, NodeVisitState.COMPLETE);
        return false;
    }

    private static boolean canTraverseWithoutReusingEdge(Graph graph, Object nextNode, Object previousNode)
    {
        return graph.isDirected() || !Objects.equal(previousNode, nextNode);
    }

    public static Graph transitiveClosure(Graph graph)
    {
        MutableGraph transitiveClosure = GraphBuilder.from(graph).allowsSelfLoops(true).build();
        if(graph.isDirected())
        {
            for(Iterator iterator = graph.nodes().iterator(); iterator.hasNext();)
            {
                Object node = iterator.next();
                Iterator iterator2 = reachableNodes(graph, node).iterator();
                while(iterator2.hasNext()) 
                {
                    Object reachableNode = iterator2.next();
                    transitiveClosure.putEdge(node, reachableNode);
                }
            }

        } else
        {
            Set visitedNodes = new HashSet();
            Iterator iterator1 = graph.nodes().iterator();
            do
            {
                if(!iterator1.hasNext())
                    break;
                Object node = iterator1.next();
                if(!visitedNodes.contains(node))
                {
                    Set reachableNodes = reachableNodes(graph, node);
                    visitedNodes.addAll(reachableNodes);
                    int pairwiseMatch = 1;
                    Iterator iterator3 = reachableNodes.iterator();
                    while(iterator3.hasNext()) 
                    {
                        Object nodeU = iterator3.next();
                        Iterator iterator4 = Iterables.limit(reachableNodes, pairwiseMatch++).iterator();
                        while(iterator4.hasNext()) 
                        {
                            Object nodeV = iterator4.next();
                            transitiveClosure.putEdge(nodeU, nodeV);
                        }
                    }
                }
            } while(true);
        }
        return transitiveClosure;
    }

    public static Set reachableNodes(Graph graph, Object node)
    {
        Preconditions.checkArgument(graph.nodes().contains(node), "Node %s is not an element of this graph.", node);
        Set visitedNodes = new LinkedHashSet();
        Queue queuedNodes = new ArrayDeque();
        visitedNodes.add(node);
        queuedNodes.add(node);
        while(!queuedNodes.isEmpty()) 
        {
            Object currentNode = queuedNodes.remove();
            Iterator iterator = graph.successors(currentNode).iterator();
            while(iterator.hasNext()) 
            {
                Object successor = iterator.next();
                if(visitedNodes.add(successor))
                    queuedNodes.add(successor);
            }
        }
        return Collections.unmodifiableSet(visitedNodes);
    }

    public static Graph transpose(Graph graph)
    {
        if(!graph.isDirected())
            return graph;
        if(graph instanceof TransposedGraph)
            return ((TransposedGraph)graph).graph;
        else
            return new TransposedGraph(graph);
    }

    public static ValueGraph transpose(ValueGraph graph)
    {
        if(!graph.isDirected())
            return graph;
        if(graph instanceof TransposedValueGraph)
            return ((TransposedValueGraph)graph).graph;
        else
            return new TransposedValueGraph(graph);
    }

    public static Network transpose(Network network)
    {
        if(!network.isDirected())
            return network;
        if(network instanceof TransposedNetwork)
            return ((TransposedNetwork)network).network;
        else
            return new TransposedNetwork(network);
    }

    static EndpointPair transpose(EndpointPair endpoints)
    {
        if(endpoints.isOrdered())
            return EndpointPair.ordered(endpoints.target(), endpoints.source());
        else
            return endpoints;
    }

    public static MutableGraph inducedSubgraph(Graph graph, Iterable nodes)
    {
        MutableGraph subgraph = (nodes instanceof Collection) ? GraphBuilder.from(graph).expectedNodeCount(((Collection)nodes).size()).build() : GraphBuilder.from(graph).build();
        Object node;
        for(Iterator iterator = nodes.iterator(); iterator.hasNext(); subgraph.addNode(node))
            node = iterator.next();

        for(Iterator iterator1 = subgraph.nodes().iterator(); iterator1.hasNext();)
        {
            Object node = iterator1.next();
            Iterator iterator2 = graph.successors(node).iterator();
            while(iterator2.hasNext()) 
            {
                Object successorNode = iterator2.next();
                if(subgraph.nodes().contains(successorNode))
                    subgraph.putEdge(node, successorNode);
            }
        }

        return subgraph;
    }

    public static MutableValueGraph inducedSubgraph(ValueGraph graph, Iterable nodes)
    {
        MutableValueGraph subgraph = (nodes instanceof Collection) ? ValueGraphBuilder.from(graph).expectedNodeCount(((Collection)nodes).size()).build() : ValueGraphBuilder.from(graph).build();
        Object node;
        for(Iterator iterator = nodes.iterator(); iterator.hasNext(); subgraph.addNode(node))
            node = iterator.next();

        for(Iterator iterator1 = subgraph.nodes().iterator(); iterator1.hasNext();)
        {
            Object node = iterator1.next();
            Iterator iterator2 = graph.successors(node).iterator();
            while(iterator2.hasNext()) 
            {
                Object successorNode = iterator2.next();
                if(subgraph.nodes().contains(successorNode))
                    subgraph.putEdgeValue(node, successorNode, graph.edgeValueOrDefault(node, successorNode, null));
            }
        }

        return subgraph;
    }

    public static MutableNetwork inducedSubgraph(Network network, Iterable nodes)
    {
        MutableNetwork subgraph = (nodes instanceof Collection) ? NetworkBuilder.from(network).expectedNodeCount(((Collection)nodes).size()).build() : NetworkBuilder.from(network).build();
        Object node;
        for(Iterator iterator = nodes.iterator(); iterator.hasNext(); subgraph.addNode(node))
            node = iterator.next();

        for(Iterator iterator1 = subgraph.nodes().iterator(); iterator1.hasNext();)
        {
            Object node = iterator1.next();
            Iterator iterator2 = network.outEdges(node).iterator();
            while(iterator2.hasNext()) 
            {
                Object edge = iterator2.next();
                Object successorNode = network.incidentNodes(edge).adjacentNode(node);
                if(subgraph.nodes().contains(successorNode))
                    subgraph.addEdge(node, successorNode, edge);
            }
        }

        return subgraph;
    }

    public static MutableGraph copyOf(Graph graph)
    {
        MutableGraph copy = GraphBuilder.from(graph).expectedNodeCount(graph.nodes().size()).build();
        Object node;
        for(Iterator iterator = graph.nodes().iterator(); iterator.hasNext(); copy.addNode(node))
            node = iterator.next();

        EndpointPair edge;
        for(Iterator iterator1 = graph.edges().iterator(); iterator1.hasNext(); copy.putEdge(edge.nodeU(), edge.nodeV()))
            edge = (EndpointPair)iterator1.next();

        return copy;
    }

    public static MutableValueGraph copyOf(ValueGraph graph)
    {
        MutableValueGraph copy = ValueGraphBuilder.from(graph).expectedNodeCount(graph.nodes().size()).build();
        Object node;
        for(Iterator iterator = graph.nodes().iterator(); iterator.hasNext(); copy.addNode(node))
            node = iterator.next();

        EndpointPair edge;
        for(Iterator iterator1 = graph.edges().iterator(); iterator1.hasNext(); copy.putEdgeValue(edge.nodeU(), edge.nodeV(), graph.edgeValueOrDefault(edge.nodeU(), edge.nodeV(), null)))
            edge = (EndpointPair)iterator1.next();

        return copy;
    }

    public static MutableNetwork copyOf(Network network)
    {
        MutableNetwork copy = NetworkBuilder.from(network).expectedNodeCount(network.nodes().size()).expectedEdgeCount(network.edges().size()).build();
        Object node;
        for(Iterator iterator = network.nodes().iterator(); iterator.hasNext(); copy.addNode(node))
            node = iterator.next();

        Object edge;
        EndpointPair endpointPair;
        for(Iterator iterator1 = network.edges().iterator(); iterator1.hasNext(); copy.addEdge(endpointPair.nodeU(), endpointPair.nodeV(), edge))
        {
            edge = iterator1.next();
            endpointPair = network.incidentNodes(edge);
        }

        return copy;
    }

    static int checkNonNegative(int value)
    {
        Preconditions.checkArgument(value >= 0, "Not true that %s is non-negative.", value);
        return value;
    }

    static long checkNonNegative(long value)
    {
        Preconditions.checkArgument(value >= 0L, "Not true that %s is non-negative.", value);
        return value;
    }

    static int checkPositive(int value)
    {
        Preconditions.checkArgument(value > 0, "Not true that %s is positive.", value);
        return value;
    }

    static long checkPositive(long value)
    {
        Preconditions.checkArgument(value > 0L, "Not true that %s is positive.", value);
        return value;
    }
}
