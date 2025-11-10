// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DominatorsFinder.java

package soot.jimple.toolkits.thread.mhp;

import java.io.PrintStream;
import java.util.*;
import soot.toolkits.graph.DirectedGraph;
import soot.toolkits.scalar.ArraySparseSet;
import soot.toolkits.scalar.FlowSet;
import soot.util.Chain;

public class DominatorsFinder
{

    DominatorsFinder(Chain chain, DirectedGraph pegGraph)
    {
        peg = pegGraph;
        find(chain);
    }

    private void find(Chain chain)
    {
        boolean change = true;
        FlowSet fullSet = new ArraySparseSet();
        FlowSet temp = new ArraySparseSet();
        Iterator chainIt;
        for(chainIt = chain.iterator(); chainIt.hasNext(); fullSet.add(chainIt.next()));
        List heads = peg.getHeads();
        if(heads.size() != 1)
            throw new RuntimeException("The size of heads of peg is not equal to 1!");
        FlowSet dominators = new ArraySparseSet();
        Object head = heads.get(0);
        dominators.add(head);
        unitToDominators.put(head, dominators);
        chainIt = chain.iterator();
        do
        {
            if(!chainIt.hasNext())
                break;
            Object n = chainIt.next();
            if(!heads.contains(n))
            {
                FlowSet domin = new ArraySparseSet();
                fullSet.copy(domin);
                unitToDominators.put(n, domin);
            }
        } while(true);
        System.out.println("===finish init unitToDominators===");
        System.err.println("===finish init unitToDominators===");
        do
        {
            change = false;
            Iterator it = chain.iterator();
            do
            {
                if(!it.hasNext())
                    break;
                Object n = it.next();
                if(!heads.contains(n))
                {
                    fullSet.copy(temp);
                    FlowSet dom;
                    for(Iterator predsIt = peg.getPredsOf(n).iterator(); predsIt.hasNext(); temp.intersection(dom))
                    {
                        Object p = predsIt.next();
                        dom = getDominatorsOf(p);
                    }

                    FlowSet d = new ArraySparseSet();
                    FlowSet nSet = new ArraySparseSet();
                    nSet.add(n);
                    nSet.union(temp, d);
                    FlowSet dominN = getDominatorsOf(n);
                    if(!d.equals(dominN))
                    {
                        change = true;
                        FlowSet flowset = d;
                    }
                }
            } while(true);
        } while(!change);
    }

    public FlowSet getDominatorsOf(Object s)
    {
        if(!unitToDominators.containsKey(s))
            throw new RuntimeException((new StringBuilder()).append("Invalid stmt").append(s).toString());
        else
            return (FlowSet)unitToDominators.get(s);
    }

    private final Map unitToDominators = new HashMap();
    private final DirectedGraph peg;
}
