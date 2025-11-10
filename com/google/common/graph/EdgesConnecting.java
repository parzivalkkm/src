// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EdgesConnecting.java

package com.google.common.graph;

import com.google.common.base.Preconditions;
import com.google.common.collect.*;
import java.util.*;

final class EdgesConnecting extends AbstractSet
{

    EdgesConnecting(Map nodeToEdgeMap, Object targetNode)
    {
        nodeToOutEdge = (Map)Preconditions.checkNotNull(nodeToEdgeMap);
        this.targetNode = Preconditions.checkNotNull(targetNode);
    }

    public UnmodifiableIterator iterator()
    {
        Object connectingEdge = getConnectingEdge();
        return connectingEdge != null ? Iterators.singletonIterator(connectingEdge) : ImmutableSet.of().iterator();
    }

    public int size()
    {
        return getConnectingEdge() != null ? 1 : 0;
    }

    public boolean contains(Object edge)
    {
        Object connectingEdge = getConnectingEdge();
        return connectingEdge != null && connectingEdge.equals(edge);
    }

    private Object getConnectingEdge()
    {
        return nodeToOutEdge.get(targetNode);
    }

    public volatile Iterator iterator()
    {
        return iterator();
    }

    private final Map nodeToOutEdge;
    private final Object targetNode;
}
