// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ValueGraphBuilder.java

package com.google.common.graph;

import com.google.common.base.Optional;
import com.google.common.base.Preconditions;

// Referenced classes of package com.google.common.graph:
//            AbstractGraphBuilder, ElementOrder, ConfigurableMutableValueGraph, ValueGraph, 
//            Graphs, MutableValueGraph

public final class ValueGraphBuilder extends AbstractGraphBuilder
{

    private ValueGraphBuilder(boolean directed)
    {
        super(directed);
    }

    public static ValueGraphBuilder directed()
    {
        return new ValueGraphBuilder(true);
    }

    public static ValueGraphBuilder undirected()
    {
        return new ValueGraphBuilder(false);
    }

    public static ValueGraphBuilder from(ValueGraph graph)
    {
        return (new ValueGraphBuilder(graph.isDirected())).allowsSelfLoops(graph.allowsSelfLoops()).nodeOrder(graph.nodeOrder());
    }

    public ValueGraphBuilder allowsSelfLoops(boolean allowsSelfLoops)
    {
        this.allowsSelfLoops = allowsSelfLoops;
        return this;
    }

    public ValueGraphBuilder expectedNodeCount(int expectedNodeCount)
    {
        this.expectedNodeCount = Optional.of(Integer.valueOf(Graphs.checkNonNegative(expectedNodeCount)));
        return this;
    }

    public ValueGraphBuilder nodeOrder(ElementOrder nodeOrder)
    {
        ValueGraphBuilder newBuilder = cast();
        newBuilder.nodeOrder = (ElementOrder)Preconditions.checkNotNull(nodeOrder);
        return newBuilder;
    }

    public MutableValueGraph build()
    {
        return new ConfigurableMutableValueGraph(this);
    }

    private ValueGraphBuilder cast()
    {
        return this;
    }
}
