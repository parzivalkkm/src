// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DepthFirstIterator.java

package org.graphstream.graph;

import java.util.Iterator;
import java.util.NoSuchElementException;

// Referenced classes of package org.graphstream.graph:
//            Node, Edge, Graph

public class DepthFirstIterator
    implements Iterator
{

    public DepthFirstIterator(Node startNode, boolean directed)
    {
        this.directed = directed;
        graph = startNode.getGraph();
        int n = graph.getNodeCount();
        parent = new Node[n];
        iterator = new Iterator[n];
        depth = new int[n];
        int s = startNode.getIndex();
        for(int i = 0; i < n; i++)
            depth[i] = i != s ? -1 : 0;

        next = startNode;
    }

    protected void gotoNext()
    {
        do
        {
            if(next == null)
                break;
            int i;
            for(i = next.getIndex(); iterator[i].hasNext();)
            {
                Node neighbor = ((Edge)iterator[i].next()).getOpposite(next);
                int j = neighbor.getIndex();
                if(iterator[j] == null)
                {
                    parent[j] = next;
                    iterator[j] = directed ? neighbor.getLeavingEdgeIterator() : neighbor.getEnteringEdgeIterator();
                    depth[j] = depth[i] + 1;
                    if(depth[j] > maxDepth)
                        maxDepth = depth[j];
                    next = neighbor;
                    return;
                }
            }

            next = parent[i];
        } while(true);
    }

    public DepthFirstIterator(Node startNode)
    {
        this(startNode, true);
    }

    public boolean hasNext()
    {
        return next != null;
    }

    public Node next()
    {
        if(next == null)
        {
            throw new NoSuchElementException();
        } else
        {
            iterator[next.getIndex()] = directed ? next.getLeavingEdgeIterator() : next.getEnteringEdgeIterator();
            Node previous = next;
            gotoNext();
            return previous;
        }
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
        return maxDepth;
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

    boolean directed;
    Graph graph;
    Node parent[];
    Iterator iterator[];
    int depth[];
    Node next;
    int maxDepth;
}
