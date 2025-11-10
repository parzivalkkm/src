// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GraphBuilder.java

package com.google.common.graph;

import com.google.common.base.Optional;
import com.google.common.base.Preconditions;

// Referenced classes of package com.google.common.graph:
//            AbstractGraphBuilder, ElementOrder, ConfigurableMutableGraph, Graph, 
//            Graphs, MutableGraph

public final class GraphBuilder extends AbstractGraphBuilder
{

    private GraphBuilder(boolean directed)
    {
        super(directed);
    }

    public static GraphBuilder directed()
    {
        return new GraphBuilder(true);
    }

    public static GraphBuilder undirected()
    {
        return new GraphBuilder(false);
    }

    public static GraphBuilder from(Graph graph)
    {
        return (new GraphBuilder(graph.isDirected())).allowsSelfLoops(graph.allowsSelfLoops()).nodeOrder(graph.nodeOrder());
    }

    public GraphBuilder allowsSelfLoops(boolean allowsSelfLoops)
    {
        this.allowsSelfLoops = allowsSelfLoops;
        return this;
    }

    public GraphBuilder expectedNodeCount(int expectedNodeCount)
    {
        this.expectedNodeCount = Optional.of(Integer.valueOf(Graphs.checkNonNegative(expectedNodeCount)));
        return this;
    }

    public GraphBuilder nodeOrder(ElementOrder nodeOrder)
    {
        GraphBuilder newBuilder = cast();
        newBuilder.nodeOrder = (ElementOrder)Preconditions.checkNotNull(nodeOrder);
        return newBuilder;
    }

    public MutableGraph build()
    {
        return new ConfigurableMutableGraph(this);
    }

    private GraphBuilder cast()
    {
        return this;
    }
}
