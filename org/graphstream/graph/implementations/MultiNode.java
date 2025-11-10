// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MultiNode.java

package org.graphstream.graph.implementations;

import java.util.*;
import org.graphstream.graph.Edge;
import org.graphstream.graph.Node;

// Referenced classes of package org.graphstream.graph.implementations:
//            AdjacencyListNode, AbstractEdge, AbstractNode, AbstractGraph

public class MultiNode extends AdjacencyListNode
{

    public MultiNode(AbstractGraph graph, String id)
    {
        super(graph, id);
        neighborMap = new HashMap((4 * INITIAL_EDGE_CAPACITY) / 3 + 1);
    }

    protected Edge locateEdge(Node opposite, char type)
    {
        List l = (List)neighborMap.get(opposite);
        if(l == null)
            return null;
        for(Iterator i$ = l.iterator(); i$.hasNext();)
        {
            AbstractEdge e = (AbstractEdge)i$.next();
            char etype = edgeType(e);
            if((type != 0 || etype != '\002') && (type != '\002' || etype != 0))
                return e;
        }

        return null;
    }

    protected void removeEdge(int i)
    {
        AbstractNode opposite = (AbstractNode)edges[i].getOpposite(this);
        List l = (List)neighborMap.get(opposite);
        l.remove(edges[i]);
        if(l.isEmpty())
            neighborMap.remove(opposite);
        super.removeEdge(i);
    }

    protected boolean addEdgeCallback(AbstractEdge edge)
    {
        AbstractNode opposite = (AbstractNode)edge.getOpposite(this);
        List l = (List)neighborMap.get(opposite);
        if(l == null)
        {
            l = new LinkedList();
            neighborMap.put(opposite, l);
        }
        l.add(edge);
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

    public Collection getEdgeSetBetween(Node node)
    {
        List l = (List)neighborMap.get(node);
        if(l == null)
            return Collections.emptyList();
        else
            return Collections.unmodifiableList(l);
    }

    public Collection getEdgeSetBetween(String id)
    {
        return getEdgeSetBetween(graph.getNode(id));
    }

    public Collection getEdgeSetBetween(int index)
    {
        return getEdgeSetBetween(graph.getNode(index));
    }

    protected HashMap neighborMap;
}
