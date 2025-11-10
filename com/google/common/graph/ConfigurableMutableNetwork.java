// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ConfigurableMutableNetwork.java

package com.google.common.graph;

import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import java.util.Set;

// Referenced classes of package com.google.common.graph:
//            ConfigurableNetwork, GraphConstants, NetworkConnections, MutableNetwork, 
//            MapIteratorCache, EndpointPair, DirectedMultiNetworkConnections, DirectedNetworkConnections, 
//            UndirectedMultiNetworkConnections, UndirectedNetworkConnections, NetworkBuilder

final class ConfigurableMutableNetwork extends ConfigurableNetwork
    implements MutableNetwork
{

    ConfigurableMutableNetwork(NetworkBuilder builder)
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

    private NetworkConnections addNodeInternal(Object node)
    {
        NetworkConnections connections = newConnections();
        Preconditions.checkState(nodeConnections.put(node, connections) == null);
        return connections;
    }

    public boolean addEdge(Object nodeU, Object nodeV, Object edge)
    {
        Preconditions.checkNotNull(nodeU, "nodeU");
        Preconditions.checkNotNull(nodeV, "nodeV");
        Preconditions.checkNotNull(edge, "edge");
        if(containsEdge(edge))
        {
            EndpointPair existingIncidentNodes = incidentNodes(edge);
            EndpointPair newIncidentNodes = EndpointPair.of(this, nodeU, nodeV);
            Preconditions.checkArgument(existingIncidentNodes.equals(newIncidentNodes), "Edge %s already exists between the following nodes: %s, so it cannot be reused to connect the following nodes: %s.", edge, existingIncidentNodes, newIncidentNodes);
            return false;
        }
        NetworkConnections connectionsU = (NetworkConnections)nodeConnections.get(nodeU);
        if(!allowsParallelEdges())
            Preconditions.checkArgument(connectionsU == null || !connectionsU.successors().contains(nodeV), "Nodes %s and %s are already connected by a different edge. To construct a graph that allows parallel edges, call allowsParallelEdges(true) on the Builder.", nodeU, nodeV);
        boolean isSelfLoop = nodeU.equals(nodeV);
        if(!allowsSelfLoops())
            Preconditions.checkArgument(!isSelfLoop, "Cannot add self-loop edge on node %s, as self-loops are not allowed. To construct a graph that allows self-loops, call allowsSelfLoops(true) on the Builder.", nodeU);
        if(connectionsU == null)
            connectionsU = addNodeInternal(nodeU);
        connectionsU.addOutEdge(edge, nodeV);
        NetworkConnections connectionsV = (NetworkConnections)nodeConnections.get(nodeV);
        if(connectionsV == null)
            connectionsV = addNodeInternal(nodeV);
        connectionsV.addInEdge(edge, nodeU, isSelfLoop);
        edgeToReferenceNode.put(edge, nodeU);
        return true;
    }

    public boolean addEdge(EndpointPair endpoints, Object edge)
    {
        validateEndpoints(endpoints);
        return addEdge(endpoints.nodeU(), endpoints.nodeV(), edge);
    }

    public boolean removeNode(Object node)
    {
        Preconditions.checkNotNull(node, "node");
        NetworkConnections connections = (NetworkConnections)nodeConnections.get(node);
        if(connections == null)
            return false;
        Object edge;
        for(com.google.common.collect.UnmodifiableIterator unmodifiableiterator = ImmutableList.copyOf(connections.incidentEdges()).iterator(); unmodifiableiterator.hasNext(); removeEdge(edge))
            edge = unmodifiableiterator.next();

        nodeConnections.remove(node);
        return true;
    }

    public boolean removeEdge(Object edge)
    {
        Preconditions.checkNotNull(edge, "edge");
        Object nodeU = edgeToReferenceNode.get(edge);
        if(nodeU == null)
        {
            return false;
        } else
        {
            NetworkConnections connectionsU = (NetworkConnections)nodeConnections.get(nodeU);
            Object nodeV = connectionsU.adjacentNode(edge);
            NetworkConnections connectionsV = (NetworkConnections)nodeConnections.get(nodeV);
            connectionsU.removeOutEdge(edge);
            connectionsV.removeInEdge(edge, allowsSelfLoops() && nodeU.equals(nodeV));
            edgeToReferenceNode.remove(edge);
            return true;
        }
    }

    private NetworkConnections newConnections()
    {
        return ((NetworkConnections) (isDirected() ? allowsParallelEdges() ? ((Object) (DirectedMultiNetworkConnections.of())) : ((Object) (DirectedNetworkConnections.of())) : allowsParallelEdges() ? ((Object) (UndirectedMultiNetworkConnections.of())) : ((Object) (UndirectedNetworkConnections.of()))));
    }
}
