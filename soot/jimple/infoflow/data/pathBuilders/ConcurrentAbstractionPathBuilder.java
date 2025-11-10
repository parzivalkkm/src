// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ConcurrentAbstractionPathBuilder.java

package soot.jimple.infoflow.data.pathBuilders;

import java.util.*;
import org.slf4j.Logger;
import soot.jimple.infoflow.InfoflowConfiguration;
import soot.jimple.infoflow.InfoflowManager;
import soot.jimple.infoflow.data.Abstraction;
import soot.jimple.infoflow.data.AbstractionAtSink;
import soot.jimple.infoflow.memory.IMemoryBoundedSolver;
import soot.jimple.infoflow.memory.ISolverTerminationReason;
import soot.jimple.infoflow.results.InfoflowResults;
import soot.jimple.infoflow.solver.executors.InterruptableExecutor;

// Referenced classes of package soot.jimple.infoflow.data.pathBuilders:
//            AbstractAbstractionPathBuilder

public abstract class ConcurrentAbstractionPathBuilder extends AbstractAbstractionPathBuilder
{

    public ConcurrentAbstractionPathBuilder(InfoflowManager manager, InterruptableExecutor executor)
    {
        super(manager);
        notificationListeners = new HashSet();
        killFlag = null;
        this.executor = executor;
    }

    protected abstract Runnable getTaintPathTask(AbstractionAtSink abstractionatsink);

    public void computeTaintPaths(Set res)
    {
        if(res == null || res.isEmpty())
            return;
        logger.info("Obtainted {} connections between sources and sinks", Integer.valueOf(res.size()));
        soot.jimple.infoflow.memory.IMemoryBoundedSolver.IMemoryBoundedSolverStatusNotification listener;
        for(Iterator iterator = notificationListeners.iterator(); iterator.hasNext(); listener.notifySolverStarted(this))
            listener = (soot.jimple.infoflow.memory.IMemoryBoundedSolver.IMemoryBoundedSolverStatusNotification)iterator.next();

        int curResIdx = 0;
        Iterator iterator1 = res.iterator();
        do
        {
            if(!iterator1.hasNext())
                break;
            AbstractionAtSink abs = (AbstractionAtSink)iterator1.next();
            executor.reset();
            if(killFlag != null)
            {
                res.clear();
                break;
            }
            logger.info(String.format("Building path %d...", new Object[] {
                Integer.valueOf(++curResIdx)
            }));
            Runnable task = getTaintPathTask(abs);
            if(task != null)
                executor.execute(task);
            if(triggerComputationForNeighbors() && abs.getAbstraction().getNeighbors() != null)
            {
                Iterator iterator3 = abs.getAbstraction().getNeighbors().iterator();
                do
                {
                    if(!iterator3.hasNext())
                        break;
                    Abstraction neighbor = (Abstraction)iterator3.next();
                    AbstractionAtSink neighborAtSink = new AbstractionAtSink(abs.getSinkDefinition(), neighbor, abs.getSinkStmt());
                    task = getTaintPathTask(neighborAtSink);
                    if(task != null)
                        executor.execute(task);
                } while(true);
            }
            if(pathConfig.getSequentialPathProcessing())
                try
                {
                    executor.awaitCompletion();
                    executor.reset();
                }
                catch(InterruptedException ex)
                {
                    logger.error("Could not wait for path executor completion", ex);
                }
        } while(true);
        soot.jimple.infoflow.memory.IMemoryBoundedSolver.IMemoryBoundedSolverStatusNotification listener;
        for(Iterator iterator2 = notificationListeners.iterator(); iterator2.hasNext(); listener.notifySolverTerminated(this))
            listener = (soot.jimple.infoflow.memory.IMemoryBoundedSolver.IMemoryBoundedSolverStatusNotification)iterator2.next();

    }

    protected abstract boolean triggerComputationForNeighbors();

    public InfoflowResults getResults()
    {
        return results;
    }

    public void forceTerminate(ISolverTerminationReason reason)
    {
        killFlag = reason;
        executor.interrupt();
        logger.warn("Path reconstruction terminated due to low memory");
    }

    protected void scheduleDependentTask(Runnable task)
    {
        if(!isKilled())
            executor.execute(task);
    }

    public boolean isTerminated()
    {
        return killFlag != null || executor.isFinished();
    }

    public boolean isKilled()
    {
        return killFlag != null;
    }

    public void reset()
    {
        killFlag = null;
    }

    public ISolverTerminationReason getTerminationReason()
    {
        return killFlag;
    }

    public void addStatusListener(soot.jimple.infoflow.memory.IMemoryBoundedSolver.IMemoryBoundedSolverStatusNotification listener)
    {
        notificationListeners.add(listener);
    }

    InterruptableExecutor getExecutor()
    {
        return executor;
    }

    protected final InfoflowResults results = new InfoflowResults();
    protected final InterruptableExecutor executor;
    private Set notificationListeners;
    private ISolverTerminationReason killFlag;
}
