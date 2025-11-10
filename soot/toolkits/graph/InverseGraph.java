// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InverseGraph.java

package soot.toolkits.graph;

import java.util.Iterator;
import java.util.List;

// Referenced classes of package soot.toolkits.graph:
//            DirectedGraph

public class InverseGraph
    implements DirectedGraph
{

    public InverseGraph(DirectedGraph g)
    {
        this.g = g;
    }

    public List getHeads()
    {
        return g.getTails();
    }

    public List getPredsOf(Object s)
    {
        return g.getSuccsOf(s);
    }

    public List getSuccsOf(Object s)
    {
        return g.getPredsOf(s);
    }

    public List getTails()
    {
        return g.getHeads();
    }

    public Iterator iterator()
    {
        return g.iterator();
    }

    public int size()
    {
        return g.size();
    }

    protected final DirectedGraph g;
}
