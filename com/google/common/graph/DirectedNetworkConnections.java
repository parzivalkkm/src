// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DirectedNetworkConnections.java

package com.google.common.graph;

import com.google.common.collect.*;
import java.util.*;

// Referenced classes of package com.google.common.graph:
//            AbstractDirectedNetworkConnections, GraphConstants, EdgesConnecting

final class DirectedNetworkConnections extends AbstractDirectedNetworkConnections
{

    protected DirectedNetworkConnections(Map inEdgeMap, Map outEdgeMap, int selfLoopCount)
    {
        super(inEdgeMap, outEdgeMap, selfLoopCount);
    }

    static DirectedNetworkConnections of()
    {
        return new DirectedNetworkConnections(HashBiMap.create(2), HashBiMap.create(2), 0);
    }

    static DirectedNetworkConnections ofImmutable(Map inEdges, Map outEdges, int selfLoopCount)
    {
        return new DirectedNetworkConnections(ImmutableBiMap.copyOf(inEdges), ImmutableBiMap.copyOf(outEdges), selfLoopCount);
    }

    public Set predecessors()
    {
        return Collections.unmodifiableSet(((BiMap)inEdgeMap).values());
    }

    public Set successors()
    {
        return Collections.unmodifiableSet(((BiMap)outEdgeMap).values());
    }

    public Set edgesConnecting(Object node)
    {
        return new EdgesConnecting(((BiMap)outEdgeMap).inverse(), node);
    }
}
