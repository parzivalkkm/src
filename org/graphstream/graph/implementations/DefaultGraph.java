// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DefaultGraph.java

package org.graphstream.graph.implementations;


// Referenced classes of package org.graphstream.graph.implementations:
//            SingleGraph

public class DefaultGraph extends SingleGraph
{

    public DefaultGraph(String id, boolean strictChecking, boolean autoCreate, int initialNodeCapacity, int initialEdgeCapacity)
    {
        super(id, strictChecking, autoCreate, initialNodeCapacity, initialEdgeCapacity);
    }

    public DefaultGraph(String id, boolean strictChecking, boolean autoCreate)
    {
        super(id, strictChecking, autoCreate);
    }

    public DefaultGraph(String id)
    {
        super(id);
    }
}
