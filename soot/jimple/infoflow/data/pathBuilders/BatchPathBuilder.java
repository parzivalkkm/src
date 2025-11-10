// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BatchPathBuilder.java

package soot.jimple.infoflow.data.pathBuilders;

import java.util.*;
import java.util.concurrent.TimeUnit;
import org.slf4j.Logger;
import soot.jimple.infoflow.InfoflowConfiguration;
import soot.jimple.infoflow.InfoflowManager;
import soot.jimple.infoflow.memory.IMemoryBoundedSolver;
import soot.jimple.infoflow.memory.ISolverTerminationReason;
import soot.jimple.infoflow.results.InfoflowResults;
import soot.jimple.infoflow.solver.executors.InterruptableExecutor;

// Referenced classes of package soot.jimple.infoflow.data.pathBuilders:
//            AbstractAbstractionPathBuilder, ConcurrentAbstractionPathBuilder, IAbstractionPathBuilder

public class BatchPathBuilder extends AbstractAbstractionPathBuilder
{

    public BatchPathBuilder(InfoflowManager manager, IAbstractionPathBuilder innerBuilder)
    {
        super(manager);
        batchSize = 5;
        terminationReason = null;
        this.innerBuilder = innerBuilder;
    }

    public void computeTaintPaths(Set res)
    {
        Set batch = new HashSet();
        Iterator resIt = res.iterator();
        int batchId = 1;
        for(; resIt.hasNext(); batch.clear())
        {
            for(; batch.size() < batchSize && resIt.hasNext(); batch.add(resIt.next()));
            logger.info("Running path reconstruction batch {} with {} elements", Integer.valueOf(batchId++), Integer.valueOf(batch.size()));
            innerBuilder.reset();
            innerBuilder.computeTaintPaths(batch);
            if(terminationReason == null)
                terminationReason = innerBuilder.getTerminationReason();
            else
                terminationReason = terminationReason.combine(innerBuilder.getTerminationReason());
            if(!(innerBuilder instanceof ConcurrentAbstractionPathBuilder))
                continue;
            ConcurrentAbstractionPathBuilder concurrentBuilder = (ConcurrentAbstractionPathBuilder)innerBuilder;
            InterruptableExecutor resultExecutor = concurrentBuilder.getExecutor();
            try
            {
                long pathTimeout = manager.getConfig().getPathConfiguration().getPathReconstructionTimeout();
                if(pathTimeout > 0L)
                    resultExecutor.awaitCompletion(pathTimeout + 20L, TimeUnit.SECONDS);
                else
                    resultExecutor.awaitCompletion();
            }
            catch(InterruptedException e)
            {
                logger.error("Could not wait for executor termination", e);
            }
            resultExecutor.reset();
        }

    }

    public InfoflowResults getResults()
    {
        return innerBuilder.getResults();
    }

    public void runIncrementalPathCompuation()
    {
        innerBuilder.runIncrementalPathCompuation();
    }

    public void forceTerminate(ISolverTerminationReason reason)
    {
        innerBuilder.forceTerminate(reason);
    }

    public boolean isTerminated()
    {
        return innerBuilder.isTerminated();
    }

    public boolean isKilled()
    {
        return innerBuilder.isKilled();
    }

    public ISolverTerminationReason getTerminationReason()
    {
        return terminationReason;
    }

    public void reset()
    {
        innerBuilder.reset();
    }

    public void addStatusListener(soot.jimple.infoflow.memory.IMemoryBoundedSolver.IMemoryBoundedSolverStatusNotification listener)
    {
        innerBuilder.addStatusListener(listener);
    }

    public void setBatchSize(int batchSize)
    {
        this.batchSize = batchSize;
    }

    protected final IAbstractionPathBuilder innerBuilder;
    protected int batchSize;
    protected ISolverTerminationReason terminationReason;
}
