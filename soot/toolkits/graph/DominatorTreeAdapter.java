// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DominatorTreeAdapter.java

package soot.toolkits.graph;

import java.util.*;

// Referenced classes of package soot.toolkits.graph:
//            DominatorNode, DirectedGraph, DominatorTree

public class DominatorTreeAdapter
    implements DirectedGraph
{

    public DominatorTreeAdapter(DominatorTree dt)
    {
        this.dt = dt;
    }

    public List getHeads()
    {
        return dt.getHeads();
    }

    public List getTails()
    {
        return dt.getTails();
    }

    public List getPredsOf(DominatorNode node)
    {
        return Collections.singletonList(dt.getParentOf(node));
    }

    public List getSuccsOf(DominatorNode node)
    {
        return dt.getChildrenOf(node);
    }

    public Iterator iterator()
    {
        return dt.iterator();
    }

    public int size()
    {
        return dt.size();
    }

    public volatile List getSuccsOf(Object obj)
    {
        return getSuccsOf((DominatorNode)obj);
    }

    public volatile List getPredsOf(Object obj)
    {
        return getPredsOf((DominatorNode)obj);
    }

    protected DominatorTree dt;
}
