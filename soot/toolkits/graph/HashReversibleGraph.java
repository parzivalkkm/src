// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   HashReversibleGraph.java

package soot.toolkits.graph;

import java.util.*;

// Referenced classes of package soot.toolkits.graph:
//            HashMutableDirectedGraph, ReversibleGraph, DirectedGraph

public class HashReversibleGraph extends HashMutableDirectedGraph
    implements ReversibleGraph
{

    public HashReversibleGraph(DirectedGraph dg)
    {
        this();
        Object s;
        for(Iterator iterator = dg.iterator(); iterator.hasNext(); addNode(s))
            s = iterator.next();

        for(Iterator iterator1 = dg.iterator(); iterator1.hasNext();)
        {
            Object s = iterator1.next();
            Iterator iterator2 = dg.getSuccsOf(s).iterator();
            while(iterator2.hasNext()) 
            {
                Object t = iterator2.next();
                addEdge(s, t);
            }
        }

        heads.clear();
        heads.addAll(dg.getHeads());
        tails.clear();
        tails.addAll(dg.getTails());
    }

    public HashReversibleGraph()
    {
        reversed = false;
    }

    public boolean isReversed()
    {
        return reversed;
    }

    public ReversibleGraph reverse()
    {
        reversed = !reversed;
        return this;
    }

    public void addEdge(Object from, Object to)
    {
        if(reversed)
            super.addEdge(to, from);
        else
            super.addEdge(from, to);
    }

    public void removeEdge(Object from, Object to)
    {
        if(reversed)
            super.removeEdge(to, from);
        else
            super.removeEdge(from, to);
    }

    public boolean containsEdge(Object from, Object to)
    {
        return reversed ? super.containsEdge(to, from) : super.containsEdge(from, to);
    }

    public List getHeads()
    {
        return reversed ? super.getTails() : super.getHeads();
    }

    public List getTails()
    {
        return reversed ? super.getHeads() : super.getTails();
    }

    public List getPredsOf(Object s)
    {
        return reversed ? super.getSuccsOf(s) : super.getPredsOf(s);
    }

    public List getSuccsOf(Object s)
    {
        return reversed ? super.getPredsOf(s) : super.getSuccsOf(s);
    }

    protected boolean reversed;
}
