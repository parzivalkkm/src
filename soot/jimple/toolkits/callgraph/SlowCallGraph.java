// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SlowCallGraph.java

package soot.jimple.toolkits.callgraph;

import java.util.*;
import soot.MethodOrMethodContext;
import soot.Unit;
import soot.util.HashMultiMap;
import soot.util.MultiMap;
import soot.util.queue.ChunkedQueue;
import soot.util.queue.QueueReader;

// Referenced classes of package soot.jimple.toolkits.callgraph:
//            CallGraph, Edge

public class SlowCallGraph extends CallGraph
{

    public SlowCallGraph()
    {
        reader = stream.reader();
    }

    public boolean addEdge(Edge e)
    {
        if(edges.add(e))
        {
            stream.add(e);
            srcMap.put(e.getSrc(), e);
            tgtMap.put(e.getTgt(), e);
            unitMap.put(e.srcUnit(), e);
            return true;
        } else
        {
            return false;
        }
    }

    public boolean removeEdge(Edge e)
    {
        if(edges.remove(e))
        {
            srcMap.remove(e.getSrc(), e);
            tgtMap.remove(e.getTgt(), e);
            unitMap.remove(e.srcUnit(), e);
            return true;
        } else
        {
            return false;
        }
    }

    public Iterator sourceMethods()
    {
        return (new ArrayList(srcMap.keySet())).iterator();
    }

    public Iterator edgesOutOf(Unit u)
    {
        return (new ArrayList(unitMap.get(u))).iterator();
    }

    public Iterator edgesOutOf(MethodOrMethodContext m)
    {
        return (new ArrayList(srcMap.get(m))).iterator();
    }

    public Iterator edgesInto(MethodOrMethodContext m)
    {
        return (new ArrayList(tgtMap.get(m))).iterator();
    }

    public QueueReader listener()
    {
        return reader.clone();
    }

    public QueueReader newListener()
    {
        return stream.reader();
    }

    public String toString()
    {
        StringBuilder out = new StringBuilder();
        Edge e;
        for(QueueReader rdr = listener(); rdr.hasNext(); out.append(e.toString()).append('\n'))
            e = (Edge)rdr.next();

        return out.toString();
    }

    public int size()
    {
        return edges.size();
    }

    private final Set edges = new HashSet();
    private final MultiMap unitMap = new HashMultiMap();
    private final MultiMap srcMap = new HashMultiMap();
    private final MultiMap tgtMap = new HashMultiMap();
    private final ChunkedQueue stream = new ChunkedQueue();
    private final QueueReader reader;
}
