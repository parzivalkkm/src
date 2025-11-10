// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Path.java

package org.graphstream.graph;

import java.util.*;
import java.util.logging.Logger;

// Referenced classes of package org.graphstream.graph:
//            Edge, Node, Structure

public class Path
    implements Structure
{

    public Path()
    {
        root = null;
        edgePath = new Stack();
        nodePath = new Stack();
    }

    public Node getRoot()
    {
        return root;
    }

    public void setRoot(Node root)
    {
        if(this.root == null)
        {
            this.root = root;
            nodePath.push(root);
        } else
        {
            logger.warning("Root node is not null - first use the clear method.");
        }
    }

    public boolean contains(Node node)
    {
        return nodePath.contains(node);
    }

    public boolean contains(Edge edge)
    {
        return edgePath.contains(edge);
    }

    public boolean empty()
    {
        return nodePath.empty();
    }

    public int size()
    {
        return nodePath.size();
    }

    public Double getPathWeight(String characteristic)
    {
        double d = 0.0D;
        for(Iterator i$ = edgePath.iterator(); i$.hasNext();)
        {
            Edge l = (Edge)i$.next();
            d += ((Double)l.getAttribute(characteristic, java/lang/Number)).doubleValue();
        }

        return Double.valueOf(d);
    }

    public List getEdgePath()
    {
        return edgePath;
    }

    public List getNodePath()
    {
        return nodePath;
    }

    public void add(Node from, Edge edge)
    {
        if(root == null)
        {
            if(from == null)
                throw new IllegalArgumentException("From node cannot be null.");
            setRoot(from);
        }
        if(from == null)
            from = (Node)nodePath.peek();
        if(nodePath.size() == 1 || nodePath.peek() == from && (from == ((Edge)edgePath.peek()).getSourceNode() || from == ((Edge)edgePath.peek()).getTargetNode()))
        {
            nodePath.push(edge.getOpposite(from));
            edgePath.push(edge);
        } else
        {
            logger.warning("Cannot add the specified edge, it cannot be part of the path! %n");
        }
    }

    public void add(Edge edge)
    {
        if(nodePath.isEmpty())
            add(null, edge);
        else
            add((Node)nodePath.peek(), edge);
    }

    public void push(Node from, Edge edge)
    {
        add(from, edge);
    }

    public void push(Edge edge)
    {
        add(edge);
    }

    public Edge popEdge()
    {
        nodePath.pop();
        return (Edge)edgePath.pop();
    }

    public Node popNode()
    {
        edgePath.pop();
        return (Node)nodePath.pop();
    }

    public Node peekNode()
    {
        return (Node)nodePath.peek();
    }

    public Edge peekEdge()
    {
        return (Edge)edgePath.peek();
    }

    public void clear()
    {
        nodePath.clear();
        edgePath.clear();
        root = null;
    }

    public Path getACopy()
    {
        Path newPath = new Path();
        newPath.root = root;
        newPath.edgePath = (Stack)edgePath.clone();
        newPath.nodePath = (Stack)nodePath.clone();
        return newPath;
    }

    public void removeLoops()
    {
        int n = nodePath.size();
        for(int i = 0; i < n; i++)
        {
            for(int j = n - 1; j > i; j--)
            {
                if(nodePath.get(i) != nodePath.get(j))
                    continue;
                for(int k = i + 1; k <= j; k++)
                {
                    nodePath.remove(i + 1);
                    edgePath.remove(i);
                }

                n -= j - i;
                j = i;
            }

        }

    }

    public boolean equals(Path p)
    {
        if(nodePath.size() != p.nodePath.size())
            return false;
        for(int i = 0; i < nodePath.size(); i++)
            if(nodePath.get(i) != p.nodePath.get(i))
                return false;

        return true;
    }

    public String toString()
    {
        return nodePath.toString();
    }

    public int getNodeCount()
    {
        return nodePath.size();
    }

    public int getEdgeCount()
    {
        return edgePath.size();
    }

    public Iterator getNodeIterator()
    {
        return nodePath.iterator();
    }

    public Iterator getEdgeIterator()
    {
        return edgePath.iterator();
    }

    public Iterable getEachNode()
    {
        return nodePath;
    }

    public Iterable getEachEdge()
    {
        return edgePath;
    }

    public Collection getNodeSet()
    {
        return nodePath;
    }

    public Collection getEdgeSet()
    {
        return edgePath;
    }

    private static final Logger logger = Logger.getLogger(org/graphstream/graph/Path.getSimpleName());
    private Node root;
    Stack edgePath;
    Stack nodePath;

}
