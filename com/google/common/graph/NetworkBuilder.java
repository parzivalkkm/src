// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NetworkBuilder.java

package com.google.common.graph;

import com.google.common.base.Optional;
import com.google.common.base.Preconditions;

// Referenced classes of package com.google.common.graph:
//            AbstractGraphBuilder, ElementOrder, ConfigurableMutableNetwork, Network, 
//            Graphs, MutableNetwork

public final class NetworkBuilder extends AbstractGraphBuilder
{

    private NetworkBuilder(boolean directed)
    {
        super(directed);
        allowsParallelEdges = false;
        edgeOrder = ElementOrder.insertion();
        expectedEdgeCount = Optional.absent();
    }

    public static NetworkBuilder directed()
    {
        return new NetworkBuilder(true);
    }

    public static NetworkBuilder undirected()
    {
        return new NetworkBuilder(false);
    }

    public static NetworkBuilder from(Network network)
    {
        return (new NetworkBuilder(network.isDirected())).allowsParallelEdges(network.allowsParallelEdges()).allowsSelfLoops(network.allowsSelfLoops()).nodeOrder(network.nodeOrder()).edgeOrder(network.edgeOrder());
    }

    public NetworkBuilder allowsParallelEdges(boolean allowsParallelEdges)
    {
        this.allowsParallelEdges = allowsParallelEdges;
        return this;
    }

    public NetworkBuilder allowsSelfLoops(boolean allowsSelfLoops)
    {
        this.allowsSelfLoops = allowsSelfLoops;
        return this;
    }

    public NetworkBuilder expectedNodeCount(int expectedNodeCount)
    {
        this.expectedNodeCount = Optional.of(Integer.valueOf(Graphs.checkNonNegative(expectedNodeCount)));
        return this;
    }

    public NetworkBuilder expectedEdgeCount(int expectedEdgeCount)
    {
        this.expectedEdgeCount = Optional.of(Integer.valueOf(Graphs.checkNonNegative(expectedEdgeCount)));
        return this;
    }

    public NetworkBuilder nodeOrder(ElementOrder nodeOrder)
    {
        NetworkBuilder newBuilder = cast();
        newBuilder.nodeOrder = (ElementOrder)Preconditions.checkNotNull(nodeOrder);
        return newBuilder;
    }

    public NetworkBuilder edgeOrder(ElementOrder edgeOrder)
    {
        NetworkBuilder newBuilder = cast();
        newBuilder.edgeOrder = (ElementOrder)Preconditions.checkNotNull(edgeOrder);
        return newBuilder;
    }

    public MutableNetwork build()
    {
        return new ConfigurableMutableNetwork(this);
    }

    private NetworkBuilder cast()
    {
        return this;
    }

    boolean allowsParallelEdges;
    ElementOrder edgeOrder;
    Optional expectedEdgeCount;
}
