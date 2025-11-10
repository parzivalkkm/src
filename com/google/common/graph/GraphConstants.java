// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GraphConstants.java

package com.google.common.graph;


final class GraphConstants
{
    static final class Presence extends Enum
    {

        public static Presence[] values()
        {
            return (Presence[])$VALUES.clone();
        }

        public static Presence valueOf(String name)
        {
            return (Presence)Enum.valueOf(com/google/common/graph/GraphConstants$Presence, name);
        }

        public static final Presence EDGE_EXISTS;
        private static final Presence $VALUES[];

        static 
        {
            EDGE_EXISTS = new Presence("EDGE_EXISTS", 0);
            $VALUES = (new Presence[] {
                EDGE_EXISTS
            });
        }

        private Presence(String s, int i)
        {
            super(s, i);
        }
    }


    private GraphConstants()
    {
    }

    static final int EXPECTED_DEGREE = 2;
    static final int DEFAULT_NODE_COUNT = 10;
    static final int DEFAULT_EDGE_COUNT = 20;
    static final float INNER_LOAD_FACTOR = 1F;
    static final int INNER_CAPACITY = 2;
    static final String NODE_NOT_IN_GRAPH = "Node %s is not an element of this graph.";
    static final String EDGE_NOT_IN_GRAPH = "Edge %s is not an element of this graph.";
    static final String REUSING_EDGE = "Edge %s already exists between the following nodes: %s, so it cannot be reused to connect the following nodes: %s.";
    static final String MULTIPLE_EDGES_CONNECTING = "Cannot call edgeConnecting() when parallel edges exist between %s and %s. Consider calling edgesConnecting() instead.";
    static final String PARALLEL_EDGES_NOT_ALLOWED = "Nodes %s and %s are already connected by a different edge. To construct a graph that allows parallel edges, call allowsParallelEdges(true) on the Builder.";
    static final String SELF_LOOPS_NOT_ALLOWED = "Cannot add self-loop edge on node %s, as self-loops are not allowed. To construct a graph that allows self-loops, call allowsSelfLoops(true) on the Builder.";
    static final String NOT_AVAILABLE_ON_UNDIRECTED = "Cannot call source()/target() on a EndpointPair from an undirected graph. Consider calling adjacentNode(node) if you already have a node, or nodeU()/nodeV() if you don't.";
    static final String EDGE_ALREADY_EXISTS = "Edge %s already exists in the graph.";
    static final String ENDPOINTS_MISMATCH = "Mismatch: unordered endpoints cannot be used with directed graphs";
}
