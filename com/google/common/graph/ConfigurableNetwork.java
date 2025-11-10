// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ConfigurableNetwork.java

package com.google.common.graph;

import com.google.common.base.Optional;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableSet;
import java.util.*;

// Referenced classes of package com.google.common.graph:
//            AbstractNetwork, GraphConstants, MapRetrievalCache, MapIteratorCache, 
//            NetworkConnections, NetworkBuilder, ElementOrder, EndpointPair

class ConfigurableNetwork extends AbstractNetwork
{

    ConfigurableNetwork(NetworkBuilder builder)
    {
        this(builder, builder.nodeOrder.createMap(((Integer)builder.expectedNodeCount.or(Integer.valueOf(10))).intValue()), builder.edgeOrder.createMap(((Integer)builder.expectedEdgeCount.or(Integer.valueOf(20))).intValue()));
    }

    ConfigurableNetwork(NetworkBuilder builder, Map nodeConnections, Map edgeToReferenceNode)
    {
        isDirected = builder.directed;
        allowsParallelEdges = builder.allowsParallelEdges;
        allowsSelfLoops = builder.allowsSelfLoops;
        nodeOrder = builder.nodeOrder.cast();
        edgeOrder = builder.edgeOrder.cast();
        this.nodeConnections = ((MapIteratorCache) ((nodeConnections instanceof TreeMap) ? ((MapIteratorCache) (new MapRetrievalCache(nodeConnections))) : new MapIteratorCache(nodeConnections)));
        this.edgeToReferenceNode = new MapIteratorCache(edgeToReferenceNode);
    }

    public Set nodes()
    {
        return nodeConnections.unmodifiableKeySet();
    }

    public Set edges()
    {
        return edgeToReferenceNode.unmodifiableKeySet();
    }

    public boolean isDirected()
    {
        return isDirected;
    }

    public boolean allowsParallelEdges()
    {
        return allowsParallelEdges;
    }

    public boolean allowsSelfLoops()
    {
        return allowsSelfLoops;
    }

    public ElementOrder nodeOrder()
    {
        return nodeOrder;
    }

    public ElementOrder edgeOrder()
    {
        return edgeOrder;
    }

    public Set incidentEdges(Object node)
    {
        return checkedConnections(node).incidentEdges();
    }

    public EndpointPair incidentNodes(Object edge)
    {
        Object nodeU = checkedReferenceNode(edge);
        Object nodeV = ((NetworkConnections)nodeConnections.get(nodeU)).adjacentNode(edge);
        return EndpointPair.of(this, nodeU, nodeV);
    }

    public Set adjacentNodes(Object node)
    {
        return checkedConnections(node).adjacentNodes();
    }

    public Set edgesConnecting(Object nodeU, Object nodeV)
    {
        NetworkConnections connectionsU = checkedConnections(nodeU);
        if(!allowsSelfLoops && nodeU == nodeV)
        {
            return ImmutableSet.of();
        } else
        {
            Preconditions.checkArgument(containsNode(nodeV), "Node %s is not an element of this graph.", nodeV);
            return connectionsU.edgesConnecting(nodeV);
        }
    }

    public Set inEdges(Object node)
    {
        return checkedConnections(node).inEdges();
    }

    public Set outEdges(Object node)
    {
        return checkedConnections(node).outEdges();
    }

    public Set predecessors(Object node)
    {
        return checkedConnections(node).predecessors();
    }

    public Set successors(Object node)
    {
        return checkedConnections(node).successors();
    }

    protected final NetworkConnections checkedConnections(Object node)
    {
        NetworkConnections connections = (NetworkConnections)nodeConnections.get(node);
        if(connections == null)
        {
            Preconditions.checkNotNull(node);
            throw new IllegalArgumentException(String.format("Node %s is not an element of this graph.", new Object[] {
                node
            }));
        } else
        {
            return connections;
        }
    }

    protected final Object checkedReferenceNode(Object edge)
    {
        Object referenceNode = edgeToReferenceNode.get(edge);
        if(referenceNode == null)
        {
            Preconditions.checkNotNull(edge);
            throw new IllegalArgumentException(String.format("Edge %s is not an element of this graph.", new Object[] {
                edge
            }));
        } else
        {
            return referenceNode;
        }
    }

    protected final boolean containsNode(Object node)
    {
        return nodeConnections.containsKey(node);
    }

    protected final boolean containsEdge(Object edge)
    {
        return edgeToReferenceNode.containsKey(edge);
    }

    public volatile Iterable successors(Object obj)
    {
        return successors(obj);
    }

    public volatile Iterable predecessors(Object obj)
    {
        return predecessors(obj);
    }

    private final boolean isDirected;
    private final boolean allowsParallelEdges;
    private final boolean allowsSelfLoops;
    private final ElementOrder nodeOrder;
    private final ElementOrder edgeOrder;
    protected final MapIteratorCache nodeConnections;
    protected final MapIteratorCache edgeToReferenceNode;
}
