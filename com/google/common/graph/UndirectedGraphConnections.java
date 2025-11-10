// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UndirectedGraphConnections.java

package com.google.common.graph;

import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableMap;
import java.util.*;

// Referenced classes of package com.google.common.graph:
//            GraphConstants, GraphConnections

final class UndirectedGraphConnections
    implements GraphConnections
{

    private UndirectedGraphConnections(Map adjacentNodeValues)
    {
        this.adjacentNodeValues = (Map)Preconditions.checkNotNull(adjacentNodeValues);
    }

    static UndirectedGraphConnections of()
    {
        return new UndirectedGraphConnections(new HashMap(2, 1.0F));
    }

    static UndirectedGraphConnections ofImmutable(Map adjacentNodeValues)
    {
        return new UndirectedGraphConnections(ImmutableMap.copyOf(adjacentNodeValues));
    }

    public Set adjacentNodes()
    {
        return Collections.unmodifiableSet(adjacentNodeValues.keySet());
    }

    public Set predecessors()
    {
        return adjacentNodes();
    }

    public Set successors()
    {
        return adjacentNodes();
    }

    public Object value(Object node)
    {
        return adjacentNodeValues.get(node);
    }

    public void removePredecessor(Object node)
    {
        Object unused = removeSuccessor(node);
    }

    public Object removeSuccessor(Object node)
    {
        return adjacentNodeValues.remove(node);
    }

    public void addPredecessor(Object node, Object value)
    {
        Object unused = addSuccessor(node, value);
    }

    public Object addSuccessor(Object node, Object value)
    {
        return adjacentNodeValues.put(node, value);
    }

    private final Map adjacentNodeValues;
}
