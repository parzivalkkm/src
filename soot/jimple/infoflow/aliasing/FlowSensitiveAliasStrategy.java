// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FlowSensitiveAliasStrategy.java

package soot.jimple.infoflow.aliasing;

import heros.solver.PathEdge;
import java.util.*;
import soot.*;
import soot.jimple.Stmt;
import soot.jimple.infoflow.InfoflowManager;
import soot.jimple.infoflow.data.Abstraction;
import soot.jimple.infoflow.solver.IInfoflowSolver;
import soot.jimple.infoflow.solver.cfg.IInfoflowCFG;

// Referenced classes of package soot.jimple.infoflow.aliasing:
//            AbstractBulkAliasStrategy

public class FlowSensitiveAliasStrategy extends AbstractBulkAliasStrategy
{

    public FlowSensitiveAliasStrategy(InfoflowManager manager, IInfoflowSolver backwardsSolver)
    {
        super(manager);
        bSolver = backwardsSolver;
    }

    public void computeAliasTaints(Abstraction d1, Stmt src, Value targetValue, Set taintSet, SootMethod method, Abstraction newAbs)
    {
        Abstraction bwAbs = newAbs.deriveInactiveAbstraction(src);
        Unit predUnit;
        for(Iterator iterator = manager.getICFG().getPredsOf(src).iterator(); iterator.hasNext(); bSolver.processEdge(new PathEdge(d1, predUnit, bwAbs)))
            predUnit = (Unit)iterator.next();

    }

    public void injectCallingContext(Abstraction d3, IInfoflowSolver fSolver, SootMethod callee, Unit callSite, Abstraction source, Abstraction d1)
    {
        bSolver.injectContext(fSolver, callee, d3, callSite, source, d1);
    }

    public boolean isFlowSensitive()
    {
        return true;
    }

    public boolean requiresAnalysisOnReturn()
    {
        return false;
    }

    public IInfoflowSolver getSolver()
    {
        return bSolver;
    }

    public void cleanup()
    {
        bSolver.cleanup();
    }

    private final IInfoflowSolver bSolver;
}
