// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GlobalTaintManager.java

package soot.jimple.infoflow.globalTaints;

import heros.solver.PathEdge;
import java.util.*;
import soot.*;
import soot.jimple.StaticFieldRef;
import soot.jimple.Stmt;
import soot.jimple.infoflow.data.Abstraction;
import soot.jimple.infoflow.data.AccessPath;
import soot.jimple.infoflow.problems.AbstractInfoflowProblem;
import soot.jimple.infoflow.solver.IInfoflowSolver;
import soot.jimple.toolkits.callgraph.ReachableMethods;
import soot.util.queue.QueueReader;

public class GlobalTaintManager
{

    public GlobalTaintManager(Set solvers)
    {
        this.solvers = solvers;
    }

    public boolean addToGlobalTaintState(Abstraction abs)
    {
        if(globalTaintState.add(abs) && solvers != null && !solvers.isEmpty())
        {
            Set injectionPoints = new HashSet();
            MethodOrMethodContext mmoc;
            for(QueueReader methodListener = Scene.v().getReachableMethods().listener(); methodListener.hasNext() && (mmoc = (MethodOrMethodContext)methodListener.next()) != null;)
            {
                SootMethod sm = mmoc.method();
                if(sm != null && sm.isConcrete())
                {
                    Iterator iterator1 = sm.getActiveBody().getUnits().iterator();
                    while(iterator1.hasNext()) 
                    {
                        Unit u = (Unit)iterator1.next();
                        if(u instanceof Stmt)
                        {
                            Stmt stmt = (Stmt)u;
                            Iterator iterator3 = stmt.getUseBoxes().iterator();
                            while(iterator3.hasNext()) 
                            {
                                ValueBox vb = (ValueBox)iterator3.next();
                                if(vb.getValue() instanceof StaticFieldRef)
                                {
                                    StaticFieldRef fieldRef = (StaticFieldRef)vb.getValue();
                                    if(abs.getAccessPath().firstFieldMatches(fieldRef.getField()))
                                        injectionPoints.add(stmt);
                                }
                            }
                        }
                    }
                }
            }

            if(!injectionPoints.isEmpty())
            {
                for(Iterator iterator = solvers.iterator(); iterator.hasNext();)
                {
                    IInfoflowSolver solver = (IInfoflowSolver)iterator.next();
                    Iterator iterator2 = injectionPoints.iterator();
                    while(iterator2.hasNext()) 
                    {
                        Stmt stmt = (Stmt)iterator2.next();
                        solver.processEdge(new PathEdge(solver.getTabulationProblem().zeroValue(), stmt, abs));
                    }
                }

            }
            return true;
        } else
        {
            return false;
        }
    }

    private final Set globalTaintState = new HashSet();
    private final Set solvers;
}
