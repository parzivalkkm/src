// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MutableNetwork.java

package com.google.common.graph;


// Referenced classes of package com.google.common.graph:
//            Network, EndpointPair

public interface MutableNetwork
    extends Network
{

    public abstract boolean addNode(Object obj);

    public abstract boolean addEdge(Object obj, Object obj1, Object obj2);

    public abstract boolean addEdge(EndpointPair endpointpair, Object obj);

    public abstract boolean removeNode(Object obj);

    public abstract boolean removeEdge(Object obj);
}
