// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ForwardingValueGraph.java

package com.google.common.graph;

import java.util.Set;

// Referenced classes of package com.google.common.graph:
//            AbstractValueGraph, ValueGraph, ElementOrder, EndpointPair

abstract class ForwardingValueGraph extends AbstractValueGraph
{

    ForwardingValueGraph()
    {
    }

    protected abstract ValueGraph _mthdelegate();

    public Set nodes()
    {
        return _mthdelegate().nodes();
    }

    protected long edgeCount()
    {
        return (long)_mthdelegate().edges().size();
    }

    public boolean isDirected()
    {
        return _mthdelegate().isDirected();
    }

    public boolean allowsSelfLoops()
    {
        return _mthdelegate().allowsSelfLoops();
    }

    public ElementOrder nodeOrder()
    {
        return _mthdelegate().nodeOrder();
    }

    public Set adjacentNodes(Object node)
    {
        return _mthdelegate().adjacentNodes(node);
    }

    public Set predecessors(Object node)
    {
        return _mthdelegate().predecessors(node);
    }

    public Set successors(Object node)
    {
        return _mthdelegate().successors(node);
    }

    public int degree(Object node)
    {
        return _mthdelegate().degree(node);
    }

    public int inDegree(Object node)
    {
        return _mthdelegate().inDegree(node);
    }

    public int outDegree(Object node)
    {
        return _mthdelegate().outDegree(node);
    }

    public boolean hasEdgeConnecting(Object nodeU, Object nodeV)
    {
        return _mthdelegate().hasEdgeConnecting(nodeU, nodeV);
    }

    public boolean hasEdgeConnecting(EndpointPair endpoints)
    {
        return _mthdelegate().hasEdgeConnecting(endpoints);
    }

    public Object edgeValueOrDefault(Object nodeU, Object nodeV, Object defaultValue)
    {
        return _mthdelegate().edgeValueOrDefault(nodeU, nodeV, defaultValue);
    }

    public Object edgeValueOrDefault(EndpointPair endpoints, Object defaultValue)
    {
        return _mthdelegate().edgeValueOrDefault(endpoints, defaultValue);
    }

    public volatile Iterable successors(Object obj)
    {
        return successors(obj);
    }

    public volatile Iterable predecessors(Object obj)
    {
        return predecessors(obj);
    }
}
