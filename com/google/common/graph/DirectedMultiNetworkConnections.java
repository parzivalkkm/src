// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DirectedMultiNetworkConnections.java

package com.google.common.graph;

import com.google.common.base.Preconditions;
import com.google.common.collect.*;
import java.lang.ref.Reference;
import java.lang.ref.SoftReference;
import java.util.*;

// Referenced classes of package com.google.common.graph:
//            AbstractDirectedNetworkConnections, GraphConstants, MultiEdgesConnecting

final class DirectedMultiNetworkConnections extends AbstractDirectedNetworkConnections
{

    private DirectedMultiNetworkConnections(Map inEdges, Map outEdges, int selfLoopCount)
    {
        super(inEdges, outEdges, selfLoopCount);
    }

    static DirectedMultiNetworkConnections of()
    {
        return new DirectedMultiNetworkConnections(new HashMap(2, 1.0F), new HashMap(2, 1.0F), 0);
    }

    static DirectedMultiNetworkConnections ofImmutable(Map inEdges, Map outEdges, int selfLoopCount)
    {
        return new DirectedMultiNetworkConnections(ImmutableMap.copyOf(inEdges), ImmutableMap.copyOf(outEdges), selfLoopCount);
    }

    public Set predecessors()
    {
        return Collections.unmodifiableSet(predecessorsMultiset().elementSet());
    }

    private Multiset predecessorsMultiset()
    {
        Multiset predecessors = (Multiset)getReference(predecessorsReference);
        if(predecessors == null)
        {
            predecessors = HashMultiset.create(inEdgeMap.values());
            predecessorsReference = new SoftReference(predecessors);
        }
        return predecessors;
    }

    public Set successors()
    {
        return Collections.unmodifiableSet(successorsMultiset().elementSet());
    }

    private Multiset successorsMultiset()
    {
        Multiset successors = (Multiset)getReference(successorsReference);
        if(successors == null)
        {
            successors = HashMultiset.create(outEdgeMap.values());
            successorsReference = new SoftReference(successors);
        }
        return successors;
    }

    public Set edgesConnecting(Object node)
    {
        return new MultiEdgesConnecting(node, node) {

            public int size()
            {
                return successorsMultiset().count(node);
            }

            final Object val$node;
            final DirectedMultiNetworkConnections this$0;

            
            {
                this.this$0 = DirectedMultiNetworkConnections.this;
                node = obj;
                super(outEdgeToNode, targetNode);
            }
        }
;
    }

    public Object removeInEdge(Object edge, boolean isSelfLoop)
    {
        Object node = super.removeInEdge(edge, isSelfLoop);
        Multiset predecessors = (Multiset)getReference(predecessorsReference);
        if(predecessors != null)
            Preconditions.checkState(predecessors.remove(node));
        return node;
    }

    public Object removeOutEdge(Object edge)
    {
        Object node = super.removeOutEdge(edge);
        Multiset successors = (Multiset)getReference(successorsReference);
        if(successors != null)
            Preconditions.checkState(successors.remove(node));
        return node;
    }

    public void addInEdge(Object edge, Object node, boolean isSelfLoop)
    {
        super.addInEdge(edge, node, isSelfLoop);
        Multiset predecessors = (Multiset)getReference(predecessorsReference);
        if(predecessors != null)
            Preconditions.checkState(predecessors.add(node));
    }

    public void addOutEdge(Object edge, Object node)
    {
        super.addOutEdge(edge, node);
        Multiset successors = (Multiset)getReference(successorsReference);
        if(successors != null)
            Preconditions.checkState(successors.add(node));
    }

    private static Object getReference(Reference reference)
    {
        return reference != null ? reference.get() : null;
    }

    private transient Reference predecessorsReference;
    private transient Reference successorsReference;

}
