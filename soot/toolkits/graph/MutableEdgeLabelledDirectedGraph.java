// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MutableEdgeLabelledDirectedGraph.java

package soot.toolkits.graph;


// Referenced classes of package soot.toolkits.graph:
//            EdgeLabelledDirectedGraph

public interface MutableEdgeLabelledDirectedGraph
    extends EdgeLabelledDirectedGraph
{

    public abstract void addEdge(Object obj, Object obj1, Object obj2);

    public abstract void removeEdge(Object obj, Object obj1, Object obj2);

    public abstract void removeAllEdges(Object obj, Object obj1);

    public abstract void removeAllEdges(Object obj);

    public abstract void addNode(Object obj);

    public abstract void removeNode(Object obj);
}
