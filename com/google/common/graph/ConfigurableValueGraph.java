// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ConfigurableValueGraph.java

package com.google.common.graph;

import com.google.common.base.Optional;
import com.google.common.base.Preconditions;
import java.util.*;

// Referenced classes of package com.google.common.graph:
//            AbstractValueGraph, GraphConstants, MapRetrievalCache, MapIteratorCache, 
//            GraphConnections, AbstractGraphBuilder, ElementOrder, Graphs, 
//            EndpointPair

class ConfigurableValueGraph extends AbstractValueGraph
{

    ConfigurableValueGraph(AbstractGraphBuilder builder)
    {
        this(builder, builder.nodeOrder.createMap(((Integer)builder.expectedNodeCount.or(Integer.valueOf(10))).intValue()), 0L);
    }

    ConfigurableValueGraph(AbstractGraphBuilder builder, Map nodeConnections, long edgeCount)
    {
        isDirected = builder.directed;
        allowsSelfLoops = builder.allowsSelfLoops;
        nodeOrder = builder.nodeOrder.cast();
        this.nodeConnections = ((MapIteratorCache) ((nodeConnections instanceof TreeMap) ? ((MapIteratorCache) (new MapRetrievalCache(nodeConnections))) : new MapIteratorCache(nodeConnections)));
        this.edgeCount = Graphs.checkNonNegative(edgeCount);
    }

    public Set nodes()
    {
        return nodeConnections.unmodifiableKeySet();
    }

    public boolean isDirected()
    {
        return isDirected;
    }

    public boolean allowsSelfLoops()
    {
        return allowsSelfLoops;
    }

    public ElementOrder nodeOrder()
    {
        return nodeOrder;
    }

    public Set adjacentNodes(Object node)
    {
        return checkedConnections(node).adjacentNodes();
    }

    public Set predecessors(Object node)
    {
        return checkedConnections(node).predecessors();
    }

    public Set successors(Object node)
    {
        return checkedConnections(node).successors();
    }

    public boolean hasEdgeConnecting(Object nodeU, Object nodeV)
    {
        return hasEdgeConnecting_internal(Preconditions.checkNotNull(nodeU), Preconditions.checkNotNull(nodeV));
    }

    public boolean hasEdgeConnecting(EndpointPair endpoints)
    {
        Preconditions.checkNotNull(endpoints);
        return isOrderingCompatible(endpoints) && hasEdgeConnecting_internal(endpoints.nodeU(), endpoints.nodeV());
    }

    public Object edgeValueOrDefault(Object nodeU, Object nodeV, Object defaultValue)
    {
        return edgeValueOrDefault_internal(Preconditions.checkNotNull(nodeU), Preconditions.checkNotNull(nodeV), defaultValue);
    }

    public Object edgeValueOrDefault(EndpointPair endpoints, Object defaultValue)
    {
        validateEndpoints(endpoints);
        return edgeValueOrDefault_internal(endpoints.nodeU(), endpoints.nodeV(), defaultValue);
    }

    protected long edgeCount()
    {
        return edgeCount;
    }

    protected final GraphConnections checkedConnections(Object node)
    {
        GraphConnections connections = (GraphConnections)nodeConnections.get(node);
        if(connections == null)
        {
            Preconditions.checkNotNull(node);
            throw new IllegalArgumentException((new StringBuilder()).append("Node ").append(node).append(" is not an element of this graph.").toString());
        } else
        {
            return connections;
        }
    }

    protected final boolean containsNode(Object node)
    {
        return nodeConnections.containsKey(node);
    }

    protected final boolean hasEdgeConnecting_internal(Object nodeU, Object nodeV)
    {
        GraphConnections connectionsU = (GraphConnections)nodeConnections.get(nodeU);
        return connectionsU != null && connectionsU.successors().contains(nodeV);
    }

    protected final Object edgeValueOrDefault_internal(Object nodeU, Object nodeV, Object defaultValue)
    {
        GraphConnections connectionsU = (GraphConnections)nodeConnections.get(nodeU);
        Object value = connectionsU != null ? connectionsU.value(nodeV) : null;
        return value != null ? value : defaultValue;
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
    private final boolean allowsSelfLoops;
    private final ElementOrder nodeOrder;
    protected final MapIteratorCache nodeConnections;
    protected long edgeCount;
}
