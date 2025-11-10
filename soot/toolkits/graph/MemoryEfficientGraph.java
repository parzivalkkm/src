// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MemoryEfficientGraph.java

package soot.toolkits.graph;

import java.util.HashMap;

// Referenced classes of package soot.toolkits.graph:
//            HashMutableDirectedGraph

public class MemoryEfficientGraph extends HashMutableDirectedGraph
{

    public MemoryEfficientGraph()
    {
        self = new HashMap();
    }

    public void addNode(Object o)
    {
        super.addNode(o);
        self.put(o, o);
    }

    public void removeNode(Object o)
    {
        super.removeNode(o);
        self.remove(o);
    }

    public void addEdge(Object from, Object to)
    {
        if(containsNode(from) && containsNode(to))
            super.addEdge(self.get(from), self.get(to));
        else
        if(!containsNode(from))
            throw new RuntimeException((new StringBuilder()).append(from.toString()).append(" not in graph!").toString());
        else
            throw new RuntimeException((new StringBuilder()).append(to.toString()).append(" not in graph!").toString());
    }

    public void removeEdge(Object from, Object to)
    {
        if(containsNode(from) && containsNode(to))
            super.removeEdge(self.get(from), self.get(to));
        else
        if(!containsNode(from))
            throw new RuntimeException((new StringBuilder()).append(from.toString()).append(" not in graph!").toString());
        else
            throw new RuntimeException((new StringBuilder()).append(to.toString()).append(" not in graph!").toString());
    }

    HashMap self;
}
