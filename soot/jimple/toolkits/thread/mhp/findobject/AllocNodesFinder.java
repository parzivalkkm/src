// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AllocNodesFinder.java

package soot.jimple.toolkits.thread.mhp.findobject;

import java.util.*;
import soot.*;
import soot.jimple.*;
import soot.jimple.spark.pag.PAG;
import soot.jimple.toolkits.callgraph.CallGraph;
import soot.jimple.toolkits.thread.mhp.pegcallgraph.PegCallGraph;
import soot.toolkits.graph.CompleteUnitGraph;
import soot.toolkits.graph.UnitGraph;
import soot.toolkits.scalar.FlowSet;

// Referenced classes of package soot.jimple.toolkits.thread.mhp.findobject:
//            MultiCalledMethods, MultiRunStatementsFinder

public class AllocNodesFinder
{

    public AllocNodesFinder(PegCallGraph pcg, CallGraph cg, PAG pag)
    {
        this.pag = pag;
        MultiCalledMethods mcm = new MultiCalledMethods(pcg, multiCalledMethods);
        find(mcm.getMultiCalledMethods(), pcg, cg);
    }

    private void find(Set multiCalledMethods, PegCallGraph pcg, CallGraph callGraph)
    {
        Set clinitMethods = pcg.getClinitMethods();
        for(Iterator it = pcg.iterator(); it.hasNext();)
        {
            SootMethod sm = (SootMethod)it.next();
            UnitGraph graph = new CompleteUnitGraph(sm.getActiveBody());
            Iterator iterator = graph.iterator();
            if(multiCalledMethods.contains(sm))
            {
                while(iterator.hasNext()) 
                {
                    Unit unit = (Unit)iterator.next();
                    if(clinitMethods.contains(sm) && (unit instanceof AssignStmt))
                    {
                        soot.jimple.spark.pag.AllocNode allocNode = pag.makeAllocNode("STRING_NODE", RefType.v("java.lang.String"), null);
                        allocNodes.add(allocNode);
                        multiRunAllocNodes.add(allocNode);
                    } else
                    if(unit instanceof DefinitionStmt)
                    {
                        soot.Value rightOp = ((DefinitionStmt)unit).getRightOp();
                        if(rightOp instanceof NewExpr)
                        {
                            soot.Type type = ((NewExpr)rightOp).getType();
                            soot.jimple.spark.pag.AllocNode allocNode = pag.makeAllocNode(rightOp, type, sm);
                            allocNodes.add(allocNode);
                            multiRunAllocNodes.add(allocNode);
                        }
                    }
                }
            } else
            {
                MultiRunStatementsFinder finder = new MultiRunStatementsFinder(graph, sm, multiCalledMethods, callGraph);
                FlowSet fs = finder.getMultiRunStatements();
                while(iterator.hasNext()) 
                {
                    Unit unit = (Unit)iterator.next();
                    if(clinitMethods.contains(sm) && (unit instanceof AssignStmt))
                    {
                        soot.jimple.spark.pag.AllocNode allocNode = pag.makeAllocNode("STRING_NODE", RefType.v("java.lang.String"), null);
                        allocNodes.add(allocNode);
                    } else
                    if(unit instanceof DefinitionStmt)
                    {
                        soot.Value rightOp = ((DefinitionStmt)unit).getRightOp();
                        if(rightOp instanceof NewExpr)
                        {
                            soot.Type type = ((NewExpr)rightOp).getType();
                            soot.jimple.spark.pag.AllocNode allocNode = pag.makeAllocNode(rightOp, type, sm);
                            allocNodes.add(allocNode);
                            if(fs.contains(unit))
                                multiRunAllocNodes.add(allocNode);
                        }
                    }
                }
            }
        }

    }

    public Set getAllocNodes()
    {
        return allocNodes;
    }

    public Set getMultiRunAllocNodes()
    {
        return multiRunAllocNodes;
    }

    public Set getMultiCalledMethods()
    {
        return multiCalledMethods;
    }

    private final Set allocNodes = new HashSet();
    private final Set multiRunAllocNodes = new HashSet();
    private final Set multiCalledMethods = new HashSet();
    PAG pag;
}
