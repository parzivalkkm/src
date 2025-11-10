// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MutableValueGraph.java

package com.google.common.graph;


// Referenced classes of package com.google.common.graph:
//            ValueGraph, EndpointPair

public interface MutableValueGraph
    extends ValueGraph
{

    public abstract boolean addNode(Object obj);

    public abstract Object putEdgeValue(Object obj, Object obj1, Object obj2);

    public abstract Object putEdgeValue(EndpointPair endpointpair, Object obj);

    public abstract boolean removeNode(Object obj);

    public abstract Object removeEdge(Object obj, Object obj1);

    public abstract Object removeEdge(EndpointPair endpointpair);
}
