// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DisjointSets.java

package org.graphstream.algorithm.util;

import java.util.*;

public class DisjointSets
{
    protected static class Node
    {

        protected Node root()
        {
            if(this != parent)
                parent = parent.root();
            return parent;
        }

        protected boolean join(Node node)
        {
            Node x = root();
            Node y = node.root();
            if(x == y)
                return false;
            if(x.rank > y.rank)
            {
                y.parent = x;
            } else
            {
                x.parent = y;
                if(x.rank == y.rank)
                    y.rank++;
            }
            return true;
        }

        Node parent;
        int rank;

        protected Node()
        {
            parent = this;
            rank = 0;
        }
    }


    public DisjointSets()
    {
        map = new HashMap();
    }

    public DisjointSets(int initialCapacity)
    {
        map = new HashMap((4 * initialCapacity) / 3 + 1);
    }

    public boolean add(Object e)
    {
        Node x = (Node)map.get(e);
        if(x != null)
        {
            return false;
        } else
        {
            map.put(e, new Node());
            return true;
        }
    }

    public boolean inSameSet(Object e1, Object e2)
    {
        Node x1 = (Node)map.get(e1);
        if(x1 == null)
            return false;
        Node x2 = (Node)map.get(e2);
        if(x2 == null)
            return false;
        else
            return x1.root() == x2.root();
    }

    public boolean union(Object e1, Object e2)
    {
        Node x1 = (Node)map.get(e1);
        if(x1 == null)
            return false;
        Node x2 = (Node)map.get(e2);
        if(x2 == null)
            return false;
        else
            return x1.join(x2);
    }

    public boolean contains(Object e)
    {
        return map.get(e) != null;
    }

    public void clear()
    {
        for(Iterator i$ = map.values().iterator(); i$.hasNext();)
        {
            Node node = (Node)i$.next();
            node.parent = null;
        }

        map.clear();
    }

    protected Map map;
}
