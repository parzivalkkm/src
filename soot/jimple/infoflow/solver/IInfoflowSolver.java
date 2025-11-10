// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IInfoflowSolver.java

package soot.jimple.infoflow.solver;

import heros.solver.PathEdge;
import java.util.Set;
import soot.SootMethod;
import soot.Unit;
import soot.jimple.infoflow.data.Abstraction;
import soot.jimple.infoflow.problems.AbstractInfoflowProblem;
import soot.jimple.infoflow.solver.memory.IMemoryManager;

// Referenced classes of package soot.jimple.infoflow.solver:
//            IFollowReturnsPastSeedsHandler, PredecessorShorteningMode, SolverPeerGroup

public interface IInfoflowSolver
{

    public abstract boolean processEdge(PathEdge pathedge);

    public abstract Set endSummary(SootMethod sootmethod, Abstraction abstraction);

    public abstract void injectContext(IInfoflowSolver iinfoflowsolver, SootMethod sootmethod, Abstraction abstraction, Unit unit, Abstraction abstraction1, Abstraction abstraction2);

    public abstract void cleanup();

    public abstract void setFollowReturnsPastSeedsHandler(IFollowReturnsPastSeedsHandler ifollowreturnspastseedshandler);

    public abstract void setMemoryManager(IMemoryManager imemorymanager);

    public abstract IMemoryManager getMemoryManager();

    public abstract void setPredecessorShorteningMode(PredecessorShorteningMode predecessorshorteningmode);

    public abstract long getPropagationCount();

    public abstract void solve();

    public abstract void setSolverId(boolean flag);

    public abstract AbstractInfoflowProblem getTabulationProblem();

    public abstract void setMaxJoinPointAbstractions(int i);

    public abstract void setMaxCalleesPerCallSite(int i);

    public abstract void setMaxAbstractionPathLength(int i);

    public abstract void setPeerGroup(SolverPeerGroup solverpeergroup);

    public abstract void terminate();
}
