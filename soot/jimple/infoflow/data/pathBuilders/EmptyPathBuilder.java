// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EmptyPathBuilder.java

package soot.jimple.infoflow.data.pathBuilders;

import java.util.Set;
import soot.jimple.infoflow.memory.IMemoryBoundedSolver;
import soot.jimple.infoflow.memory.ISolverTerminationReason;
import soot.jimple.infoflow.results.InfoflowResults;

// Referenced classes of package soot.jimple.infoflow.data.pathBuilders:
//            IAbstractionPathBuilder

public class EmptyPathBuilder
    implements IAbstractionPathBuilder
{

    public EmptyPathBuilder()
    {
    }

    public void computeTaintPaths(Set set)
    {
    }

    public InfoflowResults getResults()
    {
        return new InfoflowResults();
    }

    public void addResultAvailableHandler(IAbstractionPathBuilder.OnPathBuilderResultAvailable onpathbuilderresultavailable)
    {
    }

    public void runIncrementalPathCompuation()
    {
    }

    public boolean isTerminated()
    {
        return false;
    }

    public boolean isKilled()
    {
        return false;
    }

    public void reset()
    {
    }

    public void addStatusListener(soot.jimple.infoflow.memory.IMemoryBoundedSolver.IMemoryBoundedSolverStatusNotification imemoryboundedsolverstatusnotification)
    {
    }

    public void forceTerminate(ISolverTerminationReason isolverterminationreason)
    {
    }

    public ISolverTerminationReason getTerminationReason()
    {
        return null;
    }
}
