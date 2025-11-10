// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BreadthFirstIterator.java

package org.graphstream.graph;

import java.util.Iterator;
import java.util.NoSuchElementException;

// Referenced classes of package org.graphstream.graph:
//            Node, Edge, Graph

public class BreadthFirstIterator
    implements Iterator
{

    public BreadthFirstIterator(Node startNode, boolean directed)
    {
        this.directed = directed;
        graph = startNode.getGraph();
        int n = graph.getNodeCount();
        queue = new Node[n];
        depth = new int[n];
        int s = startNode.getIndex();
        for(int i = 0; i < n; i++)
            depth[i] = i != s ? -1 : 0;

        queue[0] = startNode;
        qHead = 0;
        qTail = 1;
    }

    public BreadthFirstIterator(Node startNode)
    {
        this(startNode, true);
    }

    public boolean hasNext()
    {
        return qHead < qTail;
    }

    public Node next()
    {
        if(qHead >= qTail)
            throw new NoSuchElementException();
        Node current = queue[qHead++];
        int level = depth[current.getIndex()] + 1;
        Iterable edges = directed ? current.getEachLeavingEdge() : current.getEachEdge();
        Iterator i$ = edges.iterator();
        do
        {
            if(!i$.hasNext())
                break;
            Edge e = (Edge)i$.next();
            Node node = e.getOpposite(current);
            int j = node.getIndex();
            if(depth[j] == -1)
            {
                queue[qTail++] = node;
                depth[j] = level;
            }
        } while(true);
        return current;
    }

    public void remove()
    {
        throw new UnsupportedOperationException("This iterator does not support remove");
    }

    public int getDepthOf(Node node)
    {
        return depth[node.getIndex()];
    }

    public int getDepthMax()
    {
        return depth[queue[qTail - 1].getIndex()];
    }

    public boolean tabu(Node node)
    {
        return depth[node.getIndex()] != -1;
    }

    public boolean isDirected()
    {
        return directed;
    }

    public volatile Object next()
    {
        return next();
    }

    protected boolean directed;
    protected Graph graph;
    protected Node queue[];
    protected int depth[];
    protected int qHead;
    protected int qTail;
}
