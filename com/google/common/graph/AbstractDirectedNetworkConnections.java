// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractDirectedNetworkConnections.java

package com.google.common.graph;

import com.google.common.base.Preconditions;
import com.google.common.collect.*;
import com.google.common.math.IntMath;
import java.util.*;

// Referenced classes of package com.google.common.graph:
//            NetworkConnections, Graphs

abstract class AbstractDirectedNetworkConnections
    implements NetworkConnections
{

    protected AbstractDirectedNetworkConnections(Map inEdgeMap, Map outEdgeMap, int selfLoopCount)
    {
        this.inEdgeMap = (Map)Preconditions.checkNotNull(inEdgeMap);
        this.outEdgeMap = (Map)Preconditions.checkNotNull(outEdgeMap);
        this.selfLoopCount = Graphs.checkNonNegative(selfLoopCount);
        Preconditions.checkState(selfLoopCount <= inEdgeMap.size() && selfLoopCount <= outEdgeMap.size());
    }

    public Set adjacentNodes()
    {
        return Sets.union(predecessors(), successors());
    }

    public Set incidentEdges()
    {
        return new AbstractSet() {

            public UnmodifiableIterator iterator()
            {
                Iterable incidentEdges = ((Iterable) (selfLoopCount != 0 ? ((Iterable) (Sets.union(inEdgeMap.keySet(), outEdgeMap.keySet()))) : Iterables.concat(inEdgeMap.keySet(), outEdgeMap.keySet())));
                return Iterators.unmodifiableIterator(incidentEdges.iterator());
            }

            public int size()
            {
                return IntMath.saturatedAdd(inEdgeMap.size(), outEdgeMap.size() - selfLoopCount);
            }

            public boolean contains(Object obj)
            {
                return inEdgeMap.containsKey(obj) || outEdgeMap.containsKey(obj);
            }

            public volatile Iterator iterator()
            {
                return iterator();
            }

            final AbstractDirectedNetworkConnections this$0;

            
            {
                this.this$0 = AbstractDirectedNetworkConnections.this;
                super();
            }
        }
;
    }

    public Set inEdges()
    {
        return Collections.unmodifiableSet(inEdgeMap.keySet());
    }

    public Set outEdges()
    {
        return Collections.unmodifiableSet(outEdgeMap.keySet());
    }

    public Object adjacentNode(Object edge)
    {
        return Preconditions.checkNotNull(outEdgeMap.get(edge));
    }

    public Object removeInEdge(Object edge, boolean isSelfLoop)
    {
        if(isSelfLoop)
            Graphs.checkNonNegative(--selfLoopCount);
        Object previousNode = inEdgeMap.remove(edge);
        return Preconditions.checkNotNull(previousNode);
    }

    public Object removeOutEdge(Object edge)
    {
        Object previousNode = outEdgeMap.remove(edge);
        return Preconditions.checkNotNull(previousNode);
    }

    public void addInEdge(Object edge, Object node, boolean isSelfLoop)
    {
        if(isSelfLoop)
            Graphs.checkPositive(++selfLoopCount);
        Object previousNode = inEdgeMap.put(edge, node);
        Preconditions.checkState(previousNode == null);
    }

    public void addOutEdge(Object edge, Object node)
    {
        Object previousNode = outEdgeMap.put(edge, node);
        Preconditions.checkState(previousNode == null);
    }

    protected final Map inEdgeMap;
    protected final Map outEdgeMap;
    private int selfLoopCount;

}
