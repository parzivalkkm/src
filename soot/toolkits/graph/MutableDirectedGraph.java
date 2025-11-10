// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MutableDirectedGraph.java

package soot.toolkits.graph;

import java.util.List;

// Referenced classes of package soot.toolkits.graph:
//            DirectedGraph

public interface MutableDirectedGraph
    extends DirectedGraph
{

    public abstract void addEdge(Object obj, Object obj1);

    public abstract void removeEdge(Object obj, Object obj1);

    public abstract boolean containsEdge(Object obj, Object obj1);

    public abstract List getNodes();

    public abstract void addNode(Object obj);

    public abstract void removeNode(Object obj);

    public abstract boolean containsNode(Object obj);
}
