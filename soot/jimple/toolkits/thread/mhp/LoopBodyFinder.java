// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LoopBodyFinder.java

package soot.jimple.toolkits.thread.mhp;

import java.util.*;
import soot.toolkits.graph.DirectedGraph;
import soot.util.FastStack;

public class LoopBodyFinder
{

    LoopBodyFinder(Map backEdges, DirectedGraph g)
    {
        findLoopBody(backEdges, g);
    }

    private void findLoopBody(Map backEdges, DirectedGraph g)
    {
        Set maps = backEdges.entrySet();
        Set loopBody;
        for(Iterator iter = maps.iterator(); iter.hasNext(); loops.add(loopBody))
        {
            java.util.Map.Entry entry = (java.util.Map.Entry)iter.next();
            Object tail = entry.getKey();
            Object head = entry.getValue();
            loopBody = finder(tail, head, g);
        }

    }

    private Set finder(Object tail, Object head, DirectedGraph g)
    {
        Set loop = new HashSet();
        loop.add(head);
        insert(tail, loop);
        while(!stack.empty()) 
        {
            Object p = stack.pop();
            Iterator predsListIt = g.getPredsOf(p).iterator();
            while(predsListIt.hasNext()) 
            {
                Object pred = predsListIt.next();
                insert(pred, loop);
            }
        }
        return loop;
    }

    private void insert(Object m, Set loop)
    {
        if(!loop.contains(m))
        {
            loop.add(m);
            stack.push(m);
        }
    }

    public Set getLoopBody()
    {
        return loops;
    }

    private final FastStack stack = new FastStack();
    private final Set loops = new HashSet();
}
