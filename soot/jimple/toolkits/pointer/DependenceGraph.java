// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DependenceGraph.java

package soot.jimple.toolkits.pointer;

import java.util.HashSet;
import java.util.Iterator;
import soot.tagkit.Attribute;

public class DependenceGraph
    implements Attribute
{
    protected class Edge
    {

        public int hashCode()
        {
            return (from << 16) + to;
        }

        public boolean equals(Object other)
        {
            Edge o = (Edge)other;
            return from == o.from && to == o.to;
        }

        final short from;
        final short to;
        final DependenceGraph this$0;

        public Edge(short from, short to)
        {
            this.this$0 = DependenceGraph.this;
            super();
            this.from = from;
            this.to = to;
        }
    }


    public DependenceGraph()
    {
    }

    public boolean areAdjacent(short from, short to)
    {
        if(from > to)
            return areAdjacent(to, from);
        if(from < 0 || to < 0)
            return false;
        if(from == to)
            return true;
        else
            return edges.contains(new Edge(from, to));
    }

    public void addEdge(short from, short to)
    {
        if(from < 0)
            throw new RuntimeException("from < 0");
        if(to < 0)
            throw new RuntimeException("to < 0");
        if(from > to)
        {
            addEdge(to, from);
            return;
        } else
        {
            edges.add(new Edge(from, to));
            return;
        }
    }

    public String getName()
    {
        return "DependenceGraph";
    }

    public void setValue(byte v[])
    {
        throw new RuntimeException("Not Supported");
    }

    public byte[] getValue()
    {
        byte ret[] = new byte[4 * edges.size()];
        int i = 0;
        for(Iterator iterator = edges.iterator(); iterator.hasNext();)
        {
            Edge e = (Edge)iterator.next();
            ret[i++] = (byte)(e.from >> 8 & 0xff);
            ret[i++] = (byte)(e.from & 0xff);
            ret[i++] = (byte)(e.to >> 8 & 0xff);
            ret[i++] = (byte)(e.to & 0xff);
        }

        return ret;
    }

    public String toString()
    {
        StringBuilder buf = new StringBuilder("Dependences");
        Edge e;
        for(Iterator iterator = edges.iterator(); iterator.hasNext(); buf.append("( ").append(e.from).append(", ").append(e.to).append(" ) "))
            e = (Edge)iterator.next();

        return buf.toString();
    }

    public static final String NAME = "DependenceGraph";
    final HashSet edges = new HashSet();
}
