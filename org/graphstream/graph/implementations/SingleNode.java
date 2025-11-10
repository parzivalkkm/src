// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SingleNode.java

package org.graphstream.graph.implementations;

import java.util.*;
import org.graphstream.graph.Edge;
import org.graphstream.graph.Node;

// Referenced classes of package org.graphstream.graph.implementations:
//            AdjacencyListNode, AbstractNode, AbstractEdge, AbstractGraph

public class SingleNode extends AdjacencyListNode
{
    protected static class TwoEdges
    {

        AbstractEdge in;
        AbstractEdge out;

        protected TwoEdges()
        {
        }
    }


    protected SingleNode(AbstractGraph graph, String id)
    {
        super(graph, id);
        neighborMap = new HashMap((4 * INITIAL_EDGE_CAPACITY) / 3 + 1);
    }

    protected Edge locateEdge(Node opposite, char type)
    {
        TwoEdges ee = (TwoEdges)neighborMap.get(opposite);
        if(ee == null)
            return null;
        else
            return type != 0 ? ee.out : ee.in;
    }

    protected void removeEdge(int i)
    {
        AbstractNode opposite = (AbstractNode)edges[i].getOpposite(this);
        TwoEdges ee = (TwoEdges)neighborMap.get(opposite);
        char type = edgeType(edges[i]);
        if(type != '\002')
            ee.in = null;
        if(type != 0)
            ee.out = null;
        if(ee.in == null && ee.out == null)
            neighborMap.remove(opposite);
        super.removeEdge(i);
    }

    protected boolean addEdgeCallback(AbstractEdge edge)
    {
        AbstractNode opposite = (AbstractNode)edge.getOpposite(this);
        TwoEdges ee = (TwoEdges)neighborMap.get(opposite);
        if(ee == null)
            ee = new TwoEdges();
        char type = edgeType(edge);
        if(type != '\002')
        {
            if(ee.in != null)
                return false;
            ee.in = edge;
        }
        if(type != 0)
        {
            if(ee.out != null)
                return false;
            ee.out = edge;
        }
        neighborMap.put(opposite, ee);
        return super.addEdgeCallback(edge);
    }

    protected void clearCallback()
    {
        neighborMap.clear();
        super.clearCallback();
    }

    public Iterator getNeighborNodeIterator()
    {
        return Collections.unmodifiableSet(neighborMap.keySet()).iterator();
    }

    protected HashMap neighborMap;
}
