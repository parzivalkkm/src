// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AdjacencyListNode.java

package org.graphstream.graph.implementations;

import java.security.AccessControlException;
import java.util.*;
import org.graphstream.graph.Edge;
import org.graphstream.graph.Node;

// Referenced classes of package org.graphstream.graph.implementations:
//            AbstractNode, AbstractEdge, AbstractGraph

public class AdjacencyListNode extends AbstractNode
{
    protected class EdgeIterator
        implements Iterator
    {

        public boolean hasNext()
        {
            return iNext < iEnd;
        }

        public Edge next()
        {
            if(iNext >= iEnd)
            {
                throw new NoSuchElementException();
            } else
            {
                iPrev = iNext++;
                return edges[iPrev];
            }
        }

        public void remove()
        {
            if(iPrev == -1)
            {
                throw new IllegalStateException();
            } else
            {
                AbstractEdge e = edges[iPrev];
                graph.removeEdge(e, true, e.source != AdjacencyListNode.this, e.target != AdjacencyListNode.this);
                removeEdge(iPrev);
                iNext = iPrev;
                iPrev = -1;
                iEnd--;
                return;
            }
        }

        public volatile Object next()
        {
            return next();
        }

        protected int iPrev;
        protected int iNext;
        protected int iEnd;
        final AdjacencyListNode this$0;

        protected EdgeIterator(char type)
        {
            this$0 = AdjacencyListNode.this;
            super();
            iPrev = -1;
            iNext = 0;
            iEnd = degree;
            if(type == 0)
                iEnd = oStart;
            else
            if(type == '\002')
                iNext = ioStart;
        }
    }


    protected AdjacencyListNode(AbstractGraph graph, String id)
    {
        super(graph, id);
        edges = new AbstractEdge[INITIAL_EDGE_CAPACITY];
        ioStart = oStart = degree = 0;
    }

    protected char edgeType(AbstractEdge e)
    {
        if(!e.directed || e.source == e.target)
            return '\001';
        else
            return e.source != this ? '\0' : '\002';
    }

    protected Edge locateEdge(Node opposite, char type)
    {
        int start = 0;
        int end = degree;
        if(type == 0)
            end = oStart;
        else
        if(type == '\002')
            start = ioStart;
        for(int i = start; i < end; i++)
            if(edges[i].getOpposite(this) == opposite)
                return edges[i];

        return null;
    }

    protected void removeEdge(int i)
    {
        if(i >= oStart)
        {
            edges[i] = edges[--degree];
            edges[degree] = null;
            return;
        }
        if(i >= ioStart)
        {
            edges[i] = edges[--oStart];
            edges[oStart] = edges[--degree];
            edges[degree] = null;
            return;
        } else
        {
            edges[i] = edges[--ioStart];
            edges[ioStart] = edges[--oStart];
            edges[oStart] = edges[--degree];
            edges[degree] = null;
            return;
        }
    }

    protected boolean addEdgeCallback(AbstractEdge edge)
    {
        if(edges.length == degree)
        {
            AbstractEdge tmp[] = new AbstractEdge[(int)(1.1000000000000001D * (double)edges.length) + 1];
            System.arraycopy(edges, 0, tmp, 0, edges.length);
            Arrays.fill(edges, null);
            edges = tmp;
        }
        char type = edgeType(edge);
        if(type == '\002')
        {
            edges[degree++] = edge;
            return true;
        }
        if(type == '\001')
        {
            edges[degree++] = edges[oStart];
            edges[oStart++] = edge;
            return true;
        } else
        {
            edges[degree++] = edges[oStart];
            edges[oStart++] = edges[ioStart];
            edges[ioStart++] = edge;
            return true;
        }
    }

    protected void removeEdgeCallback(AbstractEdge edge)
    {
        char type = edgeType(edge);
        int i = 0;
        if(type == '\001')
            i = ioStart;
        else
        if(type == '\002')
            i = oStart;
        for(; edges[i] != edge; i++);
        removeEdge(i);
    }

    protected void clearCallback()
    {
        Arrays.fill(edges, 0, degree, null);
        ioStart = oStart = degree = 0;
    }

    public int getDegree()
    {
        return degree;
    }

    public int getInDegree()
    {
        return oStart;
    }

    public int getOutDegree()
    {
        return degree - ioStart;
    }

    public Edge getEdge(int i)
    {
        if(i < 0 || i >= degree)
            throw new IndexOutOfBoundsException((new StringBuilder()).append("Node \"").append(this).append("\"").append(" has no edge ").append(i).toString());
        else
            return edges[i];
    }

    public Edge getEnteringEdge(int i)
    {
        if(i < 0 || i >= getInDegree())
            throw new IndexOutOfBoundsException((new StringBuilder()).append("Node \"").append(this).append("\"").append(" has no entering edge ").append(i).toString());
        else
            return edges[i];
    }

    public Edge getLeavingEdge(int i)
    {
        if(i < 0 || i >= getOutDegree())
            throw new IndexOutOfBoundsException((new StringBuilder()).append("Node \"").append(this).append("\"").append(" has no edge ").append(i).toString());
        else
            return edges[ioStart + i];
    }

    public Edge getEdgeBetween(Node node)
    {
        return locateEdge(node, '\001');
    }

    public Edge getEdgeFrom(Node node)
    {
        return locateEdge(node, '\0');
    }

    public Edge getEdgeToward(Node node)
    {
        return locateEdge(node, '\002');
    }

    public Iterator getEdgeIterator()
    {
        return new EdgeIterator('\001');
    }

    public Iterator getEnteringEdgeIterator()
    {
        return new EdgeIterator('\0');
    }

    public Iterator getLeavingEdgeIterator()
    {
        return new EdgeIterator('\002');
    }

    protected static final int INITIAL_EDGE_CAPACITY;
    protected static final double GROWTH_FACTOR = 1.1000000000000001D;
    protected static final char I_EDGE = 0;
    protected static final char IO_EDGE = 1;
    protected static final char O_EDGE = 2;
    protected AbstractEdge edges[];
    protected int ioStart;
    protected int oStart;
    protected int degree;

    static 
    {
        String p = "org.graphstream.graph.node.initialEdgeCapacity";
        int initialEdgeCapacity = 16;
        try
        {
            initialEdgeCapacity = Integer.valueOf(System.getProperty(p, "16")).intValue();
        }
        catch(AccessControlException e) { }
        INITIAL_EDGE_CAPACITY = initialEdgeCapacity;
    }
}
