// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ConfigurableMutableGraph.java

package com.google.common.graph;


// Referenced classes of package com.google.common.graph:
//            ForwardingGraph, ConfigurableMutableValueGraph, MutableGraph, MutableValueGraph, 
//            EndpointPair, GraphConstants, AbstractGraphBuilder, BaseGraph

final class ConfigurableMutableGraph extends ForwardingGraph
    implements MutableGraph
{

    ConfigurableMutableGraph(AbstractGraphBuilder builder)
    {
        backingValueGraph = new ConfigurableMutableValueGraph(builder);
    }

    protected BaseGraph _mthdelegate()
    {
        return backingValueGraph;
    }

    public boolean addNode(Object node)
    {
        return backingValueGraph.addNode(node);
    }

    public boolean putEdge(Object nodeU, Object nodeV)
    {
        return backingValueGraph.putEdgeValue(nodeU, nodeV, GraphConstants.Presence.EDGE_EXISTS) == null;
    }

    public boolean putEdge(EndpointPair endpoints)
    {
        validateEndpoints(endpoints);
        return putEdge(endpoints.nodeU(), endpoints.nodeV());
    }

    public boolean removeNode(Object node)
    {
        return backingValueGraph.removeNode(node);
    }

    public boolean removeEdge(Object nodeU, Object nodeV)
    {
        return backingValueGraph.removeEdge(nodeU, nodeV) != null;
    }

    public boolean removeEdge(EndpointPair endpoints)
    {
        validateEndpoints(endpoints);
        return removeEdge(endpoints.nodeU(), endpoints.nodeV());
    }

    private final MutableValueGraph backingValueGraph;
}
