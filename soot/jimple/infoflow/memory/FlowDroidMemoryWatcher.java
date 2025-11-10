// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FlowDroidMemoryWatcher.java

package soot.jimple.infoflow.memory;

import java.util.Iterator;
import java.util.Set;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.jimple.infoflow.collect.ConcurrentHashSet;
import soot.jimple.infoflow.memory.reasons.OutOfMemoryReason;
import soot.jimple.infoflow.results.InfoflowResults;

// Referenced classes of package soot.jimple.infoflow.memory:
//            MemoryWarningSystem, IMemoryBoundedSolver, ISolversTerminatedCallback, ISolverTerminationReason

public class FlowDroidMemoryWatcher
{

    public FlowDroidMemoryWatcher()
    {
        this(((InfoflowResults) (null)));
    }

    public FlowDroidMemoryWatcher(double threshold)
    {
        this(null, threshold);
    }

    public FlowDroidMemoryWatcher(InfoflowResults res)
    {
        this(res, 0.90000000000000002D);
    }

    public FlowDroidMemoryWatcher(InfoflowResults res, double threshold)
    {
        logger = LoggerFactory.getLogger(getClass());
        warningSystem = new MemoryWarningSystem();
        solvers = new ConcurrentHashSet();
        terminationCallback = null;
        warningSystem.addListener(new MemoryWarningSystem.OnMemoryThresholdReached() {

            public void onThresholdReached(long usedMemory, long maxMemory)
            {
                if(results != null)
                    results.addException("Memory threshold reached");
                forceTerminate();
                logger.warn("Running out of memory, solvers terminated");
                if(terminationCallback != null)
                    terminationCallback.onSolversTerminated();
            }

            final FlowDroidMemoryWatcher this$0;

            
            {
                this.this$0 = FlowDroidMemoryWatcher.this;
                super();
            }
        }
);
        warningSystem.setWarningThreshold(threshold);
        results = res;
    }

    public void addSolver(IMemoryBoundedSolver solver)
    {
        solvers.add(solver);
    }

    public boolean removeSolver(IMemoryBoundedSolver solver)
    {
        return solvers.remove(solver);
    }

    public void clearSolvers()
    {
        solvers.clear();
    }

    public void close()
    {
        clearSolvers();
        warningSystem.close();
    }

    public void forceTerminate()
    {
        Runtime runtime = Runtime.getRuntime();
        long usedMem = runtime.totalMemory() - runtime.freeMemory();
        forceTerminate(((ISolverTerminationReason) (new OutOfMemoryReason(usedMem))));
    }

    public void forceTerminate(ISolverTerminationReason reason)
    {
        IMemoryBoundedSolver solver;
        for(Iterator iterator = solvers.iterator(); iterator.hasNext(); solver.forceTerminate(reason))
            solver = (IMemoryBoundedSolver)iterator.next();

    }

    public void setTerminationCallback(ISolversTerminatedCallback terminationCallback)
    {
        this.terminationCallback = terminationCallback;
    }

    private final Logger logger;
    private final MemoryWarningSystem warningSystem;
    private final Set solvers;
    private final InfoflowResults results;
    private ISolversTerminatedCallback terminationCallback;



}
