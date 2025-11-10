// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ForwardingNetwork.java

package com.google.common.graph;

import java.util.Set;

// Referenced classes of package com.google.common.graph:
//            AbstractNetwork, Network, ElementOrder, EndpointPair

abstract class ForwardingNetwork extends AbstractNetwork
{

    ForwardingNetwork()
    {
    }

    protected abstract Network _mthdelegate();

    public Set nodes()
    {
        return _mthdelegate().nodes();
    }

    public Set edges()
    {
        return _mthdelegate().edges();
    }

    public boolean isDirected()
    {
        return _mthdelegate().isDirected();
    }

    public boolean allowsParallelEdges()
    {
        return _mthdelegate().allowsParallelEdges();
    }

    public boolean allowsSelfLoops()
    {
        return _mthdelegate().allowsSelfLoops();
    }

    public ElementOrder nodeOrder()
    {
        return _mthdelegate().nodeOrder();
    }

    public ElementOrder edgeOrder()
    {
        return _mthdelegate().edgeOrder();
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

    public Set incidentEdges(Object node)
    {
        return _mthdelegate().incidentEdges(node);
    }

    public Set inEdges(Object node)
    {
        return _mthdelegate().inEdges(node);
    }

    public Set outEdges(Object node)
    {
        return _mthdelegate().outEdges(node);
    }

    public EndpointPair incidentNodes(Object edge)
    {
        return _mthdelegate().incidentNodes(edge);
    }

    public Set adjacentEdges(Object edge)
    {
        return _mthdelegate().adjacentEdges(edge);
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

    public Set edgesConnecting(Object nodeU, Object nodeV)
    {
        return _mthdelegate().edgesConnecting(nodeU, nodeV);
    }

    public Set edgesConnecting(EndpointPair endpoints)
    {
        return _mthdelegate().edgesConnecting(endpoints);
    }

    public Object edgeConnectingOrNull(Object nodeU, Object nodeV)
    {
        return _mthdelegate().edgeConnectingOrNull(nodeU, nodeV);
    }

    public Object edgeConnectingOrNull(EndpointPair endpoints)
    {
        return _mthdelegate().edgeConnectingOrNull(endpoints);
    }

    public boolean hasEdgeConnecting(Object nodeU, Object nodeV)
    {
        return _mthdelegate().hasEdgeConnecting(nodeU, nodeV);
    }

    public boolean hasEdgeConnecting(EndpointPair endpoints)
    {
        return _mthdelegate().hasEdgeConnecting(endpoints);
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
