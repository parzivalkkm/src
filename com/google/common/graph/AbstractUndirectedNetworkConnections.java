// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractUndirectedNetworkConnections.java

package com.google.common.graph;

import com.google.common.base.Preconditions;
import java.util.*;

// Referenced classes of package com.google.common.graph:
//            NetworkConnections

abstract class AbstractUndirectedNetworkConnections
    implements NetworkConnections
{

    protected AbstractUndirectedNetworkConnections(Map incidentEdgeMap)
    {
        this.incidentEdgeMap = (Map)Preconditions.checkNotNull(incidentEdgeMap);
    }

    public Set predecessors()
    {
        return adjacentNodes();
    }

    public Set successors()
    {
        return adjacentNodes();
    }

    public Set incidentEdges()
    {
        return Collections.unmodifiableSet(incidentEdgeMap.keySet());
    }

    public Set inEdges()
    {
        return incidentEdges();
    }

    public Set outEdges()
    {
        return incidentEdges();
    }

    public Object adjacentNode(Object edge)
    {
        return Preconditions.checkNotNull(incidentEdgeMap.get(edge));
    }

    public Object removeInEdge(Object edge, boolean isSelfLoop)
    {
        if(!isSelfLoop)
            return removeOutEdge(edge);
        else
            return null;
    }

    public Object removeOutEdge(Object edge)
    {
        Object previousNode = incidentEdgeMap.remove(edge);
        return Preconditions.checkNotNull(previousNode);
    }

    public void addInEdge(Object edge, Object node, boolean isSelfLoop)
    {
        if(!isSelfLoop)
            addOutEdge(edge, node);
    }

    public void addOutEdge(Object edge, Object node)
    {
        Object previousNode = incidentEdgeMap.put(edge, node);
        Preconditions.checkState(previousNode == null);
    }

    protected final Map incidentEdgeMap;
}
