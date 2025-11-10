// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ConfigurableMutableValueGraph.java

package com.google.common.graph;

import com.google.common.base.Preconditions;
import java.util.Iterator;
import java.util.Set;

// Referenced classes of package com.google.common.graph:
//            ConfigurableValueGraph, GraphConstants, GraphConnections, MutableValueGraph, 
//            MapIteratorCache, Graphs, EndpointPair, DirectedGraphConnections, 
//            UndirectedGraphConnections, AbstractGraphBuilder

final class ConfigurableMutableValueGraph extends ConfigurableValueGraph
    implements MutableValueGraph
{

    ConfigurableMutableValueGraph(AbstractGraphBuilder builder)
    {
        super(builder);
    }

    public boolean addNode(Object node)
    {
        Preconditions.checkNotNull(node, "node");
        if(containsNode(node))
        {
            return false;
        } else
        {
            addNodeInternal(node);
            return true;
        }
    }

    private GraphConnections addNodeInternal(Object node)
    {
        GraphConnections connections = newConnections();
        Preconditions.checkState(nodeConnections.put(node, connections) == null);
        return connections;
    }

    public Object putEdgeValue(Object nodeU, Object nodeV, Object value)
    {
        Preconditions.checkNotNull(nodeU, "nodeU");
        Preconditions.checkNotNull(nodeV, "nodeV");
        Preconditions.checkNotNull(value, "value");
        if(!allowsSelfLoops())
            Preconditions.checkArgument(!nodeU.equals(nodeV), "Cannot add self-loop edge on node %s, as self-loops are not allowed. To construct a graph that allows self-loops, call allowsSelfLoops(true) on the Builder.", nodeU);
        GraphConnections connectionsU = (GraphConnections)nodeConnections.get(nodeU);
        if(connectionsU == null)
            connectionsU = addNodeInternal(nodeU);
        Object previousValue = connectionsU.addSuccessor(nodeV, value);
        GraphConnections connectionsV = (GraphConnections)nodeConnections.get(nodeV);
        if(connectionsV == null)
            connectionsV = addNodeInternal(nodeV);
        connectionsV.addPredecessor(nodeU, value);
        if(previousValue == null)
            Graphs.checkPositive(++edgeCount);
        return previousValue;
    }

    public Object putEdgeValue(EndpointPair endpoints, Object value)
    {
        validateEndpoints(endpoints);
        return putEdgeValue(endpoints.nodeU(), endpoints.nodeV(), value);
    }

    public boolean removeNode(Object node)
    {
        Preconditions.checkNotNull(node, "node");
        GraphConnections connections = (GraphConnections)nodeConnections.get(node);
        if(connections == null)
            return false;
        if(allowsSelfLoops() && connections.removeSuccessor(node) != null)
        {
            connections.removePredecessor(node);
            edgeCount--;
        }
        for(Iterator iterator = connections.successors().iterator(); iterator.hasNext();)
        {
            Object successor = iterator.next();
            ((GraphConnections)nodeConnections.getWithoutCaching(successor)).removePredecessor(node);
            edgeCount--;
        }

        if(isDirected())
        {
            for(Iterator iterator1 = connections.predecessors().iterator(); iterator1.hasNext();)
            {
                Object predecessor = iterator1.next();
                Preconditions.checkState(((GraphConnections)nodeConnections.getWithoutCaching(predecessor)).removeSuccessor(node) != null);
                edgeCount--;
            }

        }
        nodeConnections.remove(node);
        Graphs.checkNonNegative(edgeCount);
        return true;
    }

    public Object removeEdge(Object nodeU, Object nodeV)
    {
        Preconditions.checkNotNull(nodeU, "nodeU");
        Preconditions.checkNotNull(nodeV, "nodeV");
        GraphConnections connectionsU = (GraphConnections)nodeConnections.get(nodeU);
        GraphConnections connectionsV = (GraphConnections)nodeConnections.get(nodeV);
        if(connectionsU == null || connectionsV == null)
            return null;
        Object previousValue = connectionsU.removeSuccessor(nodeV);
        if(previousValue != null)
        {
            connectionsV.removePredecessor(nodeU);
            Graphs.checkNonNegative(--edgeCount);
        }
        return previousValue;
    }

    public Object removeEdge(EndpointPair endpoints)
    {
        validateEndpoints(endpoints);
        return removeEdge(endpoints.nodeU(), endpoints.nodeV());
    }

    private GraphConnections newConnections()
    {
        return ((GraphConnections) (isDirected() ? DirectedGraphConnections.of() : UndirectedGraphConnections.of()));
    }
}
