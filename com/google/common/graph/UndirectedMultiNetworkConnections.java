// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UndirectedMultiNetworkConnections.java

package com.google.common.graph;

import com.google.common.base.Preconditions;
import com.google.common.collect.*;
import java.lang.ref.Reference;
import java.lang.ref.SoftReference;
import java.util.*;

// Referenced classes of package com.google.common.graph:
//            AbstractUndirectedNetworkConnections, GraphConstants, MultiEdgesConnecting

final class UndirectedMultiNetworkConnections extends AbstractUndirectedNetworkConnections
{

    private UndirectedMultiNetworkConnections(Map incidentEdges)
    {
        super(incidentEdges);
    }

    static UndirectedMultiNetworkConnections of()
    {
        return new UndirectedMultiNetworkConnections(new HashMap(2, 1.0F));
    }

    static UndirectedMultiNetworkConnections ofImmutable(Map incidentEdges)
    {
        return new UndirectedMultiNetworkConnections(ImmutableMap.copyOf(incidentEdges));
    }

    public Set adjacentNodes()
    {
        return Collections.unmodifiableSet(adjacentNodesMultiset().elementSet());
    }

    private Multiset adjacentNodesMultiset()
    {
        Multiset adjacentNodes = (Multiset)getReference(adjacentNodesReference);
        if(adjacentNodes == null)
        {
            adjacentNodes = HashMultiset.create(incidentEdgeMap.values());
            adjacentNodesReference = new SoftReference(adjacentNodes);
        }
        return adjacentNodes;
    }

    public Set edgesConnecting(Object node)
    {
        return new MultiEdgesConnecting(node, node) {

            public int size()
            {
                return adjacentNodesMultiset().count(node);
            }

            final Object val$node;
            final UndirectedMultiNetworkConnections this$0;

            
            {
                this.this$0 = UndirectedMultiNetworkConnections.this;
                node = obj;
                super(outEdgeToNode, targetNode);
            }
        }
;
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
        Object node = super.removeOutEdge(edge);
        Multiset adjacentNodes = (Multiset)getReference(adjacentNodesReference);
        if(adjacentNodes != null)
            Preconditions.checkState(adjacentNodes.remove(node));
        return node;
    }

    public void addInEdge(Object edge, Object node, boolean isSelfLoop)
    {
        if(!isSelfLoop)
            addOutEdge(edge, node);
    }

    public void addOutEdge(Object edge, Object node)
    {
        super.addOutEdge(edge, node);
        Multiset adjacentNodes = (Multiset)getReference(adjacentNodesReference);
        if(adjacentNodes != null)
            Preconditions.checkState(adjacentNodes.add(node));
    }

    private static Object getReference(Reference reference)
    {
        return reference != null ? reference.get() : null;
    }

    private transient Reference adjacentNodesReference;

}
