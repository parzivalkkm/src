// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UndirectedNetworkConnections.java

package com.google.common.graph;

import com.google.common.collect.*;
import java.util.*;

// Referenced classes of package com.google.common.graph:
//            AbstractUndirectedNetworkConnections, GraphConstants, EdgesConnecting

final class UndirectedNetworkConnections extends AbstractUndirectedNetworkConnections
{

    protected UndirectedNetworkConnections(Map incidentEdgeMap)
    {
        super(incidentEdgeMap);
    }

    static UndirectedNetworkConnections of()
    {
        return new UndirectedNetworkConnections(HashBiMap.create(2));
    }

    static UndirectedNetworkConnections ofImmutable(Map incidentEdges)
    {
        return new UndirectedNetworkConnections(ImmutableBiMap.copyOf(incidentEdges));
    }

    public Set adjacentNodes()
    {
        return Collections.unmodifiableSet(((BiMap)incidentEdgeMap).values());
    }

    public Set edgesConnecting(Object node)
    {
        return new EdgesConnecting(((BiMap)incidentEdgeMap).inverse(), node);
    }
}
