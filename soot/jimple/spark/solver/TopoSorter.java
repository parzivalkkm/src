// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TopoSorter.java

package soot.jimple.spark.solver;

import java.util.*;
import soot.jimple.spark.internal.TypeManager;
import soot.jimple.spark.pag.*;
import soot.util.ArrayNumberer;

public class TopoSorter
{

    public void sort()
    {
        VarNode v;
        for(Iterator iterator = pag.getVarNodeNumberer().iterator(); iterator.hasNext(); dfsVisit(v))
            v = (VarNode)iterator.next();

        visited = null;
    }

    public TopoSorter(PAG pag, boolean ignoreTypes)
    {
        nextFinishNumber = 1;
        this.pag = pag;
        this.ignoreTypes = ignoreTypes;
        visited = new HashSet();
    }

    protected void dfsVisit(VarNode n)
    {
        if(visited.contains(n))
            return;
        List stack = new ArrayList();
        List all = new ArrayList();
        stack.add(n);
        do
        {
            if(stack.isEmpty())
                break;
            VarNode s = (VarNode)stack.remove(stack.size() - 1);
            if(visited.add(s))
            {
                all.add(s);
                Node succs[] = pag.simpleLookup(s);
                Node anode[] = succs;
                int j = anode.length;
                int k = 0;
                while(k < j) 
                {
                    Node element = anode[k];
                    if(ignoreTypes || pag.getTypeManager().castNeverFails(n.getType(), element.getType()))
                        stack.add((VarNode)element);
                    k++;
                }
            }
        } while(true);
        for(int i = all.size() - 1; i >= 0; i--)
            ((VarNode)all.get(i)).setFinishingNumber(nextFinishNumber++);

    }

    protected boolean ignoreTypes;
    protected PAG pag;
    protected int nextFinishNumber;
    protected HashSet visited;
}
