// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SCC.java

package soot.jimple.toolkits.thread.mhp;

import heros.solver.Pair;
import java.util.*;
import soot.toolkits.graph.DirectedGraph;
import soot.util.FastStack;

public class SCC
{

    public SCC(Iterator it, DirectedGraph g)
    {
        gray = new HashSet();
        do
        {
            if(!it.hasNext())
                break;
            Object s = it.next();
            if(!gray.contains(s))
                visitNode(g, s);
        } while(true);
        gray = new HashSet();
        Iterator revNodeIt = finishedOrder.iterator();
        do
        {
            if(!revNodeIt.hasNext())
                break;
            Object s = revNodeIt.next();
            if(!gray.contains(s))
            {
                List scc = new ArrayList();
                visitRevNode(g, s, scc);
                sccList.add(scc);
            }
        } while(true);
    }

    private void visitNode(DirectedGraph g, Object s)
    {
        gray.add(s);
        FastStack stack = new FastStack();
        stack.push(new Pair(s, g.getSuccsOf(s).iterator()));
label0:
        do
        {
            if(stack.isEmpty())
                break;
            Pair p = (Pair)stack.peek();
            for(Iterator it = (Iterator)p.getO2(); it.hasNext();)
            {
                Object succ = it.next();
                if(!gray.contains(succ))
                {
                    gray.add(succ);
                    stack.push(new Pair(succ, g.getSuccsOf(succ).iterator()));
                    continue label0;
                }
            }

            stack.pop();
            finishedOrder.addFirst(p.getO1());
        } while(true);
    }

    private void visitRevNode(DirectedGraph g, Object s, List scc)
    {
        scc.add(s);
        gray.add(s);
        FastStack stack = new FastStack();
        stack.push(g.getPredsOf(s).iterator());
label0:
        do
        {
            if(stack.isEmpty())
                break;
            for(Iterator predsIt = (Iterator)stack.peek(); predsIt.hasNext();)
            {
                Object pred = predsIt.next();
                if(!gray.contains(pred))
                {
                    scc.add(pred);
                    gray.add(pred);
                    stack.push(g.getPredsOf(pred).iterator());
                    continue label0;
                }
            }

            stack.pop();
        } while(true);
    }

    public List getSccList()
    {
        return sccList;
    }

    public LinkedList getFinishedOrder()
    {
        return finishedOrder;
    }

    private Set gray;
    private final LinkedList finishedOrder = new LinkedList();
    private final List sccList = new ArrayList();
}
