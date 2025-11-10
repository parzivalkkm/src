// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ExtendedHashMutableDirectedGraph.java

package soot.jimple.toolkits.annotation.arraycheck;

import java.util.*;
import soot.toolkits.graph.HashMutableDirectedGraph;

public class ExtendedHashMutableDirectedGraph extends HashMutableDirectedGraph
{

    public ExtendedHashMutableDirectedGraph()
    {
    }

    public void addEdge(Object from, Object to)
    {
        if(!super.containsNode(from))
            super.addNode(from);
        if(!super.containsNode(to))
            super.addNode(to);
        super.addEdge(from, to);
    }

    public void addMutualEdge(Object from, Object to)
    {
        if(!super.containsNode(from))
            super.addNode(from);
        if(!super.containsNode(to))
            super.addNode(to);
        super.addEdge(from, to);
        super.addEdge(to, from);
    }

    public void skipNode(Object node)
    {
        if(!super.containsNode(node))
            return;
        ArrayList origPreds = new ArrayList(getPredsOf(node));
        ArrayList origSuccs = new ArrayList(getSuccsOf(node));
        for(Iterator iterator = origPreds.iterator(); iterator.hasNext();)
        {
            Object p = iterator.next();
            Iterator iterator3 = origSuccs.iterator();
            while(iterator3.hasNext()) 
            {
                Object s = iterator3.next();
                if(p != s)
                    super.addEdge(p, s);
            }
        }

        Object element;
        for(Iterator iterator1 = origPreds.iterator(); iterator1.hasNext(); super.removeEdge(element, node))
            element = iterator1.next();

        Object element;
        for(Iterator iterator2 = origSuccs.iterator(); iterator2.hasNext(); super.removeEdge(node, element))
            element = iterator2.next();

        super.removeNode(node);
    }

    public void mergeWith(ExtendedHashMutableDirectedGraph other)
    {
        for(Iterator iterator = other.getNodes().iterator(); iterator.hasNext();)
        {
            Object node = iterator.next();
            Iterator iterator1 = other.getSuccsOf(node).iterator();
            while(iterator1.hasNext()) 
            {
                Object succ = iterator1.next();
                addEdge(node, succ);
            }
        }

    }

    public String toString()
    {
        StringBuilder sb = new StringBuilder();
        sb.append("Graph:\n");
        for(Iterator iterator = super.getNodes().iterator(); iterator.hasNext();)
        {
            Object node = iterator.next();
            Iterator iterator1 = super.getSuccsOf(node).iterator();
            while(iterator1.hasNext()) 
            {
                Object succ = iterator1.next();
                sb.append(node).append("\t --- \t").append(succ).append('\n');
            }
        }

        return sb.toString();
    }
}
