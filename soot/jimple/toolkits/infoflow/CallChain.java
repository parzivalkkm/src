// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CallChain.java

package soot.jimple.toolkits.infoflow;

import java.util.*;
import soot.SootMethod;
import soot.jimple.toolkits.callgraph.Edge;

public class CallChain
{

    public CallChain(Edge edge, CallChain next)
    {
        this.edge = edge;
        if(next != null && next.edge == null && next.next == null)
            this.next = null;
        else
            this.next = next;
    }

    public List getEdges()
    {
        List ret = new LinkedList();
        if(edge != null)
            ret.add(edge);
        for(CallChain current = next; current != null; current = current.next)
            ret.add(current.edge);

        return ret;
    }

    public int size()
    {
        return 1 + (next != null ? next.size() : 0);
    }

    public Iterator iterator()
    {
        return getEdges().iterator();
    }

    public boolean contains(Edge e)
    {
        return edge == e || next != null && next.contains(e);
    }

    public boolean containsMethod(SootMethod sm)
    {
        return edge != null && edge.tgt() == sm || next != null && next.containsMethod(sm);
    }

    public CallChain cloneAndExtend(CallChain extension)
    {
        if(next == null)
            return new CallChain(edge, extension);
        else
            return new CallChain(edge, next.cloneAndExtend(extension));
    }

    public Object clone()
    {
        if(next == null)
            return new CallChain(edge, null);
        else
            return new CallChain(edge, (CallChain)next.clone());
    }

    public boolean equals(Object o)
    {
        if(o instanceof CallChain)
        {
            CallChain other = (CallChain)o;
            if(edge == other.edge && (next == null && other.next == null || next != null && other.next != null && next.equals(other.next)))
                return true;
        }
        return false;
    }

    Edge edge;
    CallChain next;
}
