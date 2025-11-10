// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AdjacencyListGraph.java

package org.graphstream.graph.implementations;

import java.util.*;
import org.graphstream.graph.*;

// Referenced classes of package org.graphstream.graph.implementations:
//            AbstractGraph, AbstractNode, AbstractEdge, AdjacencyListNode

public class AdjacencyListGraph extends AbstractGraph
{
    protected class NodeIterator
        implements Iterator
    {

        public boolean hasNext()
        {
            return iNext < nodeCount;
        }

        public Node next()
        {
            if(iNext >= nodeCount)
            {
                throw new NoSuchElementException();
            } else
            {
                iPrev = iNext++;
                return nodeArray[iPrev];
            }
        }

        public void remove()
        {
            if(iPrev == -1)
            {
                throw new IllegalStateException();
            } else
            {
                removeNode(nodeArray[iPrev], true);
                iNext = iPrev;
                iPrev = -1;
                return;
            }
        }

        public volatile Object next()
        {
            return next();
        }

        int iNext;
        int iPrev;
        final AdjacencyListGraph this$0;

        protected NodeIterator()
        {
            this$0 = AdjacencyListGraph.this;
            super();
            iNext = 0;
            iPrev = -1;
        }
    }

    protected class EdgeIterator
        implements Iterator
    {

        public boolean hasNext()
        {
            return iNext < edgeCount;
        }

        public Edge next()
        {
            if(iNext >= edgeCount)
            {
                throw new NoSuchElementException();
            } else
            {
                iPrev = iNext++;
                return edgeArray[iPrev];
            }
        }

        public void remove()
        {
            if(iPrev == -1)
            {
                throw new IllegalStateException();
            } else
            {
                removeEdge(edgeArray[iPrev], true, true, true);
                iNext = iPrev;
                iPrev = -1;
                return;
            }
        }

        public volatile Object next()
        {
            return next();
        }

        int iNext;
        int iPrev;
        final AdjacencyListGraph this$0;

        protected EdgeIterator()
        {
            this$0 = AdjacencyListGraph.this;
            super();
            iNext = 0;
            iPrev = -1;
        }
    }


    public AdjacencyListGraph(String id, boolean strictChecking, boolean autoCreate, int initialNodeCapacity, int initialEdgeCapacity)
    {
        super(id, strictChecking, autoCreate);
        setNodeFactory(new NodeFactory() {

            public AdjacencyListNode newInstance(String id, Graph graph)
            {
                return new AdjacencyListNode((AbstractGraph)graph, id);
            }

            public volatile Node newInstance(String x0, Graph x1)
            {
                return newInstance(x0, x1);
            }

            final AdjacencyListGraph this$0;

            
            {
                this$0 = AdjacencyListGraph.this;
                super();
            }
        }
);
        setEdgeFactory(new EdgeFactory() {

            public AbstractEdge newInstance(String id, Node src, Node dst, boolean directed)
            {
                return new AbstractEdge(id, (AbstractNode)src, (AbstractNode)dst, directed);
            }

            public volatile Edge newInstance(String x0, Node x1, Node x2, boolean x3)
            {
                return newInstance(x0, x1, x2, x3);
            }

            final AdjacencyListGraph this$0;

            
            {
                this$0 = AdjacencyListGraph.this;
                super();
            }
        }
);
        if(initialNodeCapacity < 128)
            initialNodeCapacity = 128;
        if(initialEdgeCapacity < 1024)
            initialEdgeCapacity = 1024;
        nodeMap = new HashMap((4 * initialNodeCapacity) / 3 + 1);
        edgeMap = new HashMap((4 * initialEdgeCapacity) / 3 + 1);
        nodeArray = new AbstractNode[initialNodeCapacity];
        edgeArray = new AbstractEdge[initialEdgeCapacity];
        nodeCount = edgeCount = 0;
    }

    public AdjacencyListGraph(String id, boolean strictChecking, boolean autoCreate)
    {
        this(id, strictChecking, autoCreate, 128, 1024);
    }

    public AdjacencyListGraph(String id)
    {
        this(id, true, false);
    }

    protected void addEdgeCallback(AbstractEdge edge)
    {
        edgeMap.put(edge.getId(), edge);
        if(edgeCount == edgeArray.length)
        {
            AbstractEdge tmp[] = new AbstractEdge[(int)((double)edgeArray.length * 1.1000000000000001D) + 1];
            System.arraycopy(edgeArray, 0, tmp, 0, edgeArray.length);
            Arrays.fill(edgeArray, null);
            edgeArray = tmp;
        }
        edgeArray[edgeCount] = edge;
        edge.setIndex(edgeCount++);
    }

    protected void addNodeCallback(AbstractNode node)
    {
        nodeMap.put(node.getId(), node);
        if(nodeCount == nodeArray.length)
        {
            AbstractNode tmp[] = new AbstractNode[(int)((double)nodeArray.length * 1.1000000000000001D) + 1];
            System.arraycopy(nodeArray, 0, tmp, 0, nodeArray.length);
            Arrays.fill(nodeArray, null);
            nodeArray = tmp;
        }
        nodeArray[nodeCount] = node;
        node.setIndex(nodeCount++);
    }

    protected void removeEdgeCallback(AbstractEdge edge)
    {
        edgeMap.remove(edge.getId());
        int i = edge.getIndex();
        edgeArray[i] = edgeArray[--edgeCount];
        edgeArray[i].setIndex(i);
        edgeArray[edgeCount] = null;
    }

    protected void removeNodeCallback(AbstractNode node)
    {
        nodeMap.remove(node.getId());
        int i = node.getIndex();
        nodeArray[i] = nodeArray[--nodeCount];
        nodeArray[i].setIndex(i);
        nodeArray[nodeCount] = null;
    }

    protected void clearCallback()
    {
        nodeMap.clear();
        edgeMap.clear();
        Arrays.fill(nodeArray, 0, nodeCount, null);
        Arrays.fill(edgeArray, 0, edgeCount, null);
        nodeCount = edgeCount = 0;
    }

    public Edge getEdge(String id)
    {
        return (Edge)edgeMap.get(id);
    }

    public Edge getEdge(int index)
    {
        if(index < 0 || index >= edgeCount)
            throw new IndexOutOfBoundsException((new StringBuilder()).append("Edge ").append(index).append(" does not exist").toString());
        else
            return edgeArray[index];
    }

    public int getEdgeCount()
    {
        return edgeCount;
    }

    public Node getNode(String id)
    {
        return (Node)nodeMap.get(id);
    }

    public Node getNode(int index)
    {
        if(index < 0 || index > nodeCount)
            throw new IndexOutOfBoundsException((new StringBuilder()).append("Node ").append(index).append(" does not exist").toString());
        else
            return nodeArray[index];
    }

    public int getNodeCount()
    {
        return nodeCount;
    }

    public Iterator getEdgeIterator()
    {
        return new EdgeIterator();
    }

    public Iterator getNodeIterator()
    {
        return new NodeIterator();
    }

    public static final double GROW_FACTOR = 1.1000000000000001D;
    public static final int DEFAULT_NODE_CAPACITY = 128;
    public static final int DEFAULT_EDGE_CAPACITY = 1024;
    protected HashMap nodeMap;
    protected HashMap edgeMap;
    protected AbstractNode nodeArray[];
    protected AbstractEdge edgeArray[];
    protected int nodeCount;
    protected int edgeCount;
}
