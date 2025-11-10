// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EBBCollapser.java

package soot.jimple.spark.solver;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.Type;
import soot.jimple.spark.internal.TypeManager;
import soot.jimple.spark.pag.*;
import soot.options.SparkOptions;
import soot.util.ArrayNumberer;

public class EBBCollapser
{

    public void collapse()
    {
        boolean verbose = pag.getOpts().verbose();
        if(verbose)
            logger.debug((new StringBuilder()).append("Total VarNodes: ").append(pag.getVarNodeNumberer().size()).append(". Collapsing EBBs...").toString());
        collapseAlloc();
        collapseLoad();
        collapseSimple();
        if(verbose)
            logger.debug((new StringBuilder()).append("").append(numCollapsed).append(" nodes were collapsed.").toString());
    }

    public EBBCollapser(PAG pag)
    {
        numCollapsed = 0;
        this.pag = pag;
    }

    protected void collapseAlloc()
    {
        boolean ofcg = pag.getOnFlyCallGraph() != null;
        for(Iterator iterator = pag.allocSources().iterator(); iterator.hasNext();)
        {
            Object object = iterator.next();
            AllocNode n = (AllocNode)object;
            Node succs[] = pag.allocLookup(n);
            VarNode firstSucc = null;
            Node anode[] = succs;
            int i = anode.length;
            int j = 0;
            while(j < i) 
            {
                Node element0 = anode[j];
                VarNode succ = (VarNode)element0;
                if(pag.allocInvLookup(succ).length <= 1 && pag.loadInvLookup(succ).length <= 0 && pag.simpleInvLookup(succ).length <= 0 && (!ofcg || !succ.isInterProcTarget()))
                    if(firstSucc == null)
                        firstSucc = succ;
                    else
                    if(firstSucc.getType().equals(succ.getType()))
                    {
                        firstSucc.mergeWith(succ);
                        numCollapsed++;
                    }
                j++;
            }
        }

    }

    protected void collapseSimple()
    {
        boolean ofcg = pag.getOnFlyCallGraph() != null;
        TypeManager typeManager = pag.getTypeManager();
        boolean change;
        do
        {
            change = false;
            for(Iterator nIt = (new ArrayList(pag.simpleSources())).iterator(); nIt.hasNext();)
            {
                VarNode n = (VarNode)nIt.next();
                Type nType = n.getType();
                Node succs[] = pag.simpleLookup(n);
                Node anode[] = succs;
                int i = anode.length;
                int j = 0;
                while(j < i) 
                {
                    Node element = anode[j];
                    VarNode succ = (VarNode)element;
                    Type sType = succ.getType();
                    if(typeManager.castNeverFails(nType, sType) && pag.allocInvLookup(succ).length <= 0 && pag.loadInvLookup(succ).length <= 0 && pag.simpleInvLookup(succ).length <= 1 && (!ofcg || !succ.isInterProcTarget() && !n.isInterProcSource()))
                    {
                        n.mergeWith(succ);
                        change = true;
                        numCollapsed++;
                    }
                    j++;
                }
            }

        } while(change);
    }

    protected void collapseLoad()
    {
        boolean ofcg = pag.getOnFlyCallGraph() != null;
        TypeManager typeManager = pag.getTypeManager();
        for(Iterator nIt = (new ArrayList(pag.loadSources())).iterator(); nIt.hasNext();)
        {
            FieldRefNode n = (FieldRefNode)nIt.next();
            Type nType = n.getType();
            Node succs[] = pag.loadLookup(n);
            Node firstSucc = null;
            HashMap typeToSucc = new HashMap();
            Node anode[] = succs;
            int i = anode.length;
            int j = 0;
            while(j < i) 
            {
                Node element = anode[j];
                VarNode succ = (VarNode)element;
                Type sType = succ.getType();
                if(pag.allocInvLookup(succ).length <= 0 && pag.loadInvLookup(succ).length <= 1 && pag.simpleInvLookup(succ).length <= 0 && (!ofcg || !succ.isInterProcTarget()))
                    if(typeManager.castNeverFails(nType, sType))
                    {
                        if(firstSucc == null)
                        {
                            firstSucc = succ;
                        } else
                        {
                            firstSucc.mergeWith(succ);
                            numCollapsed++;
                        }
                    } else
                    {
                        VarNode rep = (VarNode)typeToSucc.get(succ.getType());
                        if(rep == null)
                        {
                            typeToSucc.put(succ.getType(), succ);
                        } else
                        {
                            rep.mergeWith(succ);
                            numCollapsed++;
                        }
                    }
                j++;
            }
        }

    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/spark/solver/EBBCollapser);
    protected int numCollapsed;
    protected PAG pag;

}
