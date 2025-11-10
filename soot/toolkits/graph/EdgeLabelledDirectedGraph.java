// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EdgeLabelledDirectedGraph.java

package soot.toolkits.graph;

import java.util.List;

// Referenced classes of package soot.toolkits.graph:
//            DirectedGraph

public interface EdgeLabelledDirectedGraph
    extends DirectedGraph
{

    public abstract List getLabelsForEdges(Object obj, Object obj1);

    public abstract DirectedGraph getEdgesForLabel(Object obj);

    public abstract boolean containsEdge(Object obj, Object obj1, Object obj2);

    public abstract boolean containsAnyEdge(Object obj, Object obj1);

    public abstract boolean containsAnyEdge(Object obj);

    public abstract boolean containsNode(Object obj);
}
