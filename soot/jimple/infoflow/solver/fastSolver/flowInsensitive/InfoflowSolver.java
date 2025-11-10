// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InfoflowSolver.java

package soot.jimple.infoflow.solver.fastSolver.flowInsensitive;

import heros.FlowFunction;
import heros.solver.PathEdge;
import java.util.*;
import soot.SootMethod;
import soot.Unit;
import soot.jimple.infoflow.collect.MyConcurrentHashMap;
import soot.jimple.infoflow.data.Abstraction;
import soot.jimple.infoflow.problems.AbstractInfoflowProblem;
import soot.jimple.infoflow.solver.*;
import soot.jimple.infoflow.solver.executors.InterruptableExecutor;
import soot.jimple.infoflow.solver.fastSolver.FastSolverLinkedNode;
import soot.jimple.infoflow.solver.functions.*;
import soot.jimple.toolkits.ide.icfg.BiDiInterproceduralCFG;

// Referenced classes of package soot.jimple.infoflow.solver.fastSolver.flowInsensitive:
//            FlowInsensitiveSolver

public class InfoflowSolver extends FlowInsensitiveSolver
    implements IInfoflowSolver
{

    public InfoflowSolver(AbstractInfoflowProblem problem, InterruptableExecutor executor)
    {
        super(problem);
        followReturnsPastSeedsHandler = null;
        this.problem = problem;
        this.executor = executor;
        problem.setSolver(this);
    }

    protected InterruptableExecutor getExecutor()
    {
        return executor;
    }

    public boolean processEdge(PathEdge edge)
    {
        propagate((FastSolverLinkedNode)edge.factAtSource(), (SootMethod)icfg.getMethodOf(edge.getTarget()), (FastSolverLinkedNode)edge.factAtTarget(), null, false);
        return true;
    }

    public void injectContext(IInfoflowSolver otherSolver, SootMethod callee, Abstraction d3, Unit callSite, Abstraction d2, Abstraction d1)
    {
        if(!addIncoming(callee, d3, callSite, d1, d2))
        {
            return;
        } else
        {
            Collection returnSiteNs = icfg.getReturnSitesOfCallAt(callSite);
            applyEndSummaryOnCall(d1, callSite, d2, returnSiteNs, callee, d3);
            return;
        }
    }

    protected Set computeReturnFlowFunction(FlowFunction retFunction, Abstraction d1, Abstraction d2, Unit callSite, Collection callerSideDs)
    {
        if(retFunction instanceof SolverReturnFlowFunction)
            return ((SolverReturnFlowFunction)retFunction).computeTargets(d2, d1, callerSideDs);
        else
            return retFunction.computeTargets(d2);
    }

    protected Set computeNormalFlowFunction(FlowFunction flowFunction, Abstraction d1, Abstraction d2)
    {
        if(flowFunction instanceof SolverNormalFlowFunction)
            return ((SolverNormalFlowFunction)flowFunction).computeTargets(d1, d2);
        else
            return flowFunction.computeTargets(d2);
    }

    protected Set computeCallToReturnFlowFunction(FlowFunction flowFunction, Abstraction d1, Abstraction d2)
    {
        if(flowFunction instanceof SolverCallToReturnFlowFunction)
            return ((SolverCallToReturnFlowFunction)flowFunction).computeTargets(d1, d2);
        else
            return flowFunction.computeTargets(d2);
    }

    protected Set computeCallFlowFunction(FlowFunction flowFunction, Abstraction d1, Abstraction d2)
    {
        if(flowFunction instanceof SolverCallFlowFunction)
            return ((SolverCallFlowFunction)flowFunction).computeTargets(d1, d2);
        else
            return flowFunction.computeTargets(d2);
    }

    public void cleanup()
    {
        jumpFunctions = new MyConcurrentHashMap();
        incoming.clear();
        endSummary.clear();
    }

    public Set endSummary(SootMethod m, Abstraction d3)
    {
        return super.endSummary(m, d3);
    }

    protected void processExit(Abstraction d1, Unit n, Abstraction d2)
    {
        super.processExit(d1, n, d2);
        if(followReturnsPastSeeds && followReturnsPastSeedsHandler != null)
        {
            SootMethod methodThatNeedsSummary = (SootMethod)icfg.getMethodOf(n);
            Map inc = incoming(d1, methodThatNeedsSummary);
            if(inc == null || inc.isEmpty())
                followReturnsPastSeedsHandler.handleFollowReturnsPastSeeds(d1, n, d2);
        }
    }

    public void setFollowReturnsPastSeedsHandler(IFollowReturnsPastSeedsHandler handler)
    {
        followReturnsPastSeedsHandler = handler;
    }

    public long getPropagationCount()
    {
        return propagationCount;
    }

    public void setSolverId(boolean solverId)
    {
        super.setSolverId(solverId);
    }

    public AbstractInfoflowProblem getTabulationProblem()
    {
        return problem;
    }

    public void setPeerGroup(SolverPeerGroup solverpeergroup)
    {
    }

    public void terminate()
    {
    }

    public volatile Set endSummary(SootMethod sootmethod, FastSolverLinkedNode fastsolverlinkednode)
    {
        return endSummary(sootmethod, (Abstraction)fastsolverlinkednode);
    }

    protected volatile Set computeNormalFlowFunction(FlowFunction flowfunction, FastSolverLinkedNode fastsolverlinkednode, FastSolverLinkedNode fastsolverlinkednode1)
    {
        return computeNormalFlowFunction(flowfunction, (Abstraction)fastsolverlinkednode, (Abstraction)fastsolverlinkednode1);
    }

    protected volatile Set computeReturnFlowFunction(FlowFunction flowfunction, FastSolverLinkedNode fastsolverlinkednode, FastSolverLinkedNode fastsolverlinkednode1, Unit unit, Collection collection)
    {
        return computeReturnFlowFunction(flowfunction, (Abstraction)fastsolverlinkednode, (Abstraction)fastsolverlinkednode1, unit, collection);
    }

    protected volatile void processExit(FastSolverLinkedNode fastsolverlinkednode, Unit unit, FastSolverLinkedNode fastsolverlinkednode1)
    {
        processExit((Abstraction)fastsolverlinkednode, unit, (Abstraction)fastsolverlinkednode1);
    }

    protected volatile Set computeCallToReturnFlowFunction(FlowFunction flowfunction, FastSolverLinkedNode fastsolverlinkednode, FastSolverLinkedNode fastsolverlinkednode1)
    {
        return computeCallToReturnFlowFunction(flowfunction, (Abstraction)fastsolverlinkednode, (Abstraction)fastsolverlinkednode1);
    }

    protected volatile Set computeCallFlowFunction(FlowFunction flowfunction, FastSolverLinkedNode fastsolverlinkednode, FastSolverLinkedNode fastsolverlinkednode1)
    {
        return computeCallFlowFunction(flowfunction, (Abstraction)fastsolverlinkednode, (Abstraction)fastsolverlinkednode1);
    }

    private IFollowReturnsPastSeedsHandler followReturnsPastSeedsHandler;
    private final AbstractInfoflowProblem problem;
}
