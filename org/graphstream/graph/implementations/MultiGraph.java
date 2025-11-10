// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MultiGraph.java

package org.graphstream.graph.implementations;

import org.graphstream.graph.*;

// Referenced classes of package org.graphstream.graph.implementations:
//            AdjacencyListGraph, MultiNode, AbstractGraph

public class MultiGraph extends AdjacencyListGraph
{

    public MultiGraph(String id, boolean strictChecking, boolean autoCreate, int initialNodeCapacity, int initialEdgeCapacity)
    {
        super(id, strictChecking, autoCreate, initialNodeCapacity, initialEdgeCapacity);
        setNodeFactory(new NodeFactory() {

            public MultiNode newInstance(String id, Graph graph)
            {
                return new MultiNode((AbstractGraph)graph, id);
            }

            public volatile Node newInstance(String x0, Graph x1)
            {
                return newInstance(x0, x1);
            }

            final MultiGraph this$0;

            
            {
                this$0 = MultiGraph.this;
                super();
            }
        }
);
    }

    public MultiGraph(String id, boolean strictChecking, boolean autoCreate)
    {
        this(id, strictChecking, autoCreate, 128, 1024);
    }

    public MultiGraph(String id)
    {
        this(id, true, false);
    }
}
