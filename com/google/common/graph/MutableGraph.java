// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MutableGraph.java

package com.google.common.graph;


// Referenced classes of package com.google.common.graph:
//            Graph, EndpointPair

public interface MutableGraph
    extends Graph
{

    public abstract boolean addNode(Object obj);

    public abstract boolean putEdge(Object obj, Object obj1);

    public abstract boolean putEdge(EndpointPair endpointpair);

    public abstract boolean removeNode(Object obj);

    public abstract boolean removeEdge(Object obj, Object obj1);

    public abstract boolean removeEdge(EndpointPair endpointpair);
}
