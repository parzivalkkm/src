// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ContextSensitivePathBuilder.java

package soot.jimple.infoflow.data.pathBuilders;

import heros.solver.Pair;
import java.util.*;
import java.util.concurrent.*;
import org.slf4j.Logger;
import soot.jimple.Stmt;
import soot.jimple.infoflow.InfoflowConfiguration;
import soot.jimple.infoflow.InfoflowManager;
import soot.jimple.infoflow.collect.ConcurrentIdentityHashMultiMap;
import soot.jimple.infoflow.data.*;
import soot.jimple.infoflow.results.*;
import soot.jimple.infoflow.solver.executors.InterruptableExecutor;

// Referenced classes of package soot.jimple.infoflow.data.pathBuilders:
//            ConcurrentAbstractionPathBuilder, IAbstractionPathBuilder

public class ContextSensitivePathBuilder extends ConcurrentAbstractionPathBuilder
{
    protected class SourceFindingTask
        implements Runnable, Comparable
    {

        public void run()
        {
            Set paths = pathCache.get(abstraction);
            Abstraction pred = abstraction.getPredecessor();
            if(pred != null && paths != null)
            {
                for(Iterator iterator = paths.iterator(); iterator.hasNext();)
                {
                    SourceContextAndPath scap = (SourceContextAndPath)iterator.next();
                    if(processPredecessor(scap, pred))
                        scheduleDependentTask(new SourceFindingTask(pred));
                    if(pred.getNeighbors() != null)
                    {
                        Iterator iterator1 = pred.getNeighbors().iterator();
                        while(iterator1.hasNext()) 
                        {
                            Abstraction neighbor = (Abstraction)iterator1.next();
                            if(processPredecessor(scap, neighbor))
                                scheduleDependentTask(new SourceFindingTask(neighbor));
                        }
                    }
                }

            }
        }

        private boolean processPredecessor(SourceContextAndPath scap, Abstraction pred)
        {
            SourceContextAndPath extendedScap;
            if(pred.getCurrentStmt() != null && pred.getCurrentStmt() == pred.getCorrespondingCallSite())
            {
                extendedScap = scap.extendPath(pred, pathConfig);
                if(extendedScap == null)
                {
                    return false;
                } else
                {
                    checkForSource(pred, extendedScap);
                    return pathCache.put(pred, extendedScap);
                }
            }
            extendedScap = scap.extendPath(pred, pathConfig);
            if(extendedScap == null)
                return false;
            if(pred.getCurrentStmt() != null && pred.getCurrentStmt().containsInvokeExpr())
            {
                Pair pathAndItem = extendedScap.popTopCallStackItem();
                if(pathAndItem != null)
                {
                    Stmt topCallStackItem = (Stmt)pathAndItem.getO2();
                    if(topCallStackItem != pred.getCurrentStmt())
                        return false;
                    extendedScap = (SourceContextAndPath)pathAndItem.getO1();
                }
            }
            checkForSource(pred, extendedScap);
            int maxPaths = pathConfig.getMaxPathsPerAbstraction();
            if(maxPaths > 0)
            {
                Set existingPaths = pathCache.get(pred);
                if(existingPaths != null && existingPaths.size() > maxPaths)
                    return false;
            }
            return pathCache.put(pred, extendedScap);
        }

        public int hashCode()
        {
            int prime = 31;
            int result = 1;
            result = 31 * result + (abstraction != null ? abstraction.hashCode() : 0);
            return result;
        }

        public boolean equals(Object obj)
        {
            if(this == obj)
                return true;
            if(obj == null)
                return false;
            if(getClass() != obj.getClass())
            {
                return false;
            } else
            {
                SourceFindingTask other = (SourceFindingTask)obj;
                return abstraction == other.abstraction;
            }
        }

        public int compareTo(SourceFindingTask arg0)
        {
            return Integer.compare(abstraction.getPathLength(), arg0.abstraction.getPathLength());
        }

        public volatile int compareTo(Object obj)
        {
            return compareTo((SourceFindingTask)obj);
        }

        private final Abstraction abstraction;
        final ContextSensitivePathBuilder this$0;

        public SourceFindingTask(Abstraction abstraction)
        {
            this.this$0 = ContextSensitivePathBuilder.this;
            super();
            this.abstraction = abstraction;
        }
    }


    public ContextSensitivePathBuilder(InfoflowManager manager)
    {
        super(manager, createExecutor(manager));
        pathCache = new ConcurrentIdentityHashMultiMap();
    }

    private static InterruptableExecutor createExecutor(InfoflowManager manager)
    {
        int numThreads = Runtime.getRuntime().availableProcessors();
        int mtn = manager.getConfig().getMaxThreadNum();
        InterruptableExecutor executor = new InterruptableExecutor(mtn != -1 ? Math.min(mtn, numThreads) : numThreads, 0x7fffffff, 30L, TimeUnit.SECONDS, new PriorityBlockingQueue());
        executor.setThreadFactory(new ThreadFactory() {

            public Thread newThread(Runnable r)
            {
                return new Thread(r, "Path reconstruction");
            }

        }
);
        return executor;
    }

    protected boolean checkForSource(Abstraction abs, SourceContextAndPath scap)
    {
        if(abs.getPredecessor() != null)
            return false;
        if(!$assertionsDisabled && abs.getSourceContext() == null)
            throw new AssertionError();
        if(abs.getNeighbors() == null);
        SourceContext sourceContext = abs.getSourceContext();
        Pair newResult = results.addResult(scap.getDefinition(), scap.getAccessPath(), scap.getStmt(), sourceContext.getDefinition(), sourceContext.getAccessPath(), sourceContext.getStmt(), sourceContext.getUserData(), scap.getAbstractionPath());
        if(resultAvailableHandlers != null)
        {
            IAbstractionPathBuilder.OnPathBuilderResultAvailable handler;
            for(Iterator iterator = resultAvailableHandlers.iterator(); iterator.hasNext(); handler.onResultAvailable((ResultSourceInfo)newResult.getO1(), (ResultSinkInfo)newResult.getO2()))
                handler = (IAbstractionPathBuilder.OnPathBuilderResultAvailable)iterator.next();

        }
        return true;
    }

    public void runIncrementalPathCompuation()
    {
        Set incrementalAbs = new HashSet();
        for(Iterator iterator = pathCache.keySet().iterator(); iterator.hasNext();)
        {
            Abstraction abs = (Abstraction)iterator.next();
            Iterator iterator1 = pathCache.get(abs).iterator();
            while(iterator1.hasNext()) 
            {
                SourceContextAndPath scap = (SourceContextAndPath)iterator1.next();
                if(abs.getNeighbors() != null && abs.getNeighbors().size() != scap.getNeighborCounter())
                {
                    scap.setNeighborCounter(abs.getNeighbors().size());
                    Iterator iterator2 = abs.getNeighbors().iterator();
                    while(iterator2.hasNext()) 
                    {
                        Abstraction neighbor = (Abstraction)iterator2.next();
                        incrementalAbs.add(new AbstractionAtSink(scap.getDefinition(), neighbor, scap.getStmt()));
                    }
                }
            }
        }

        if(!incrementalAbs.isEmpty())
            computeTaintPaths(incrementalAbs);
    }

    public void computeTaintPaths(Set res)
    {
        super.computeTaintPaths(res);
        long pathTimeout = manager.getConfig().getPathConfiguration().getPathReconstructionTimeout();
        if(pathTimeout > 0L)
            executor.awaitCompletion(pathTimeout + 20L, TimeUnit.SECONDS);
        else
            executor.awaitCompletion();
        onTaintPathsComputed();
        break MISSING_BLOCK_LABEL_86;
        InterruptedException e;
        e;
        logger.error("Could not wait for executor termination", e);
        onTaintPathsComputed();
        break MISSING_BLOCK_LABEL_86;
        Exception exception;
        exception;
        onTaintPathsComputed();
        throw exception;
    }

    protected void onTaintPathsComputed()
    {
        shutdown();
    }

    public void shutdown()
    {
        executor.shutdown();
    }

    protected Runnable getTaintPathTask(AbstractionAtSink abs)
    {
        SourceContextAndPath scap = new SourceContextAndPath(abs.getSinkDefinition(), abs.getAbstraction().getAccessPath(), abs.getSinkStmt());
        scap = scap.extendPath(abs.getAbstraction(), pathConfig);
        if(pathCache.put(abs.getAbstraction(), scap) && !checkForSource(abs.getAbstraction(), scap))
            return new SourceFindingTask(abs.getAbstraction());
        else
            return null;
    }

    public InfoflowResults getResults()
    {
        return results;
    }

    protected boolean triggerComputationForNeighbors()
    {
        return true;
    }

    protected ConcurrentIdentityHashMultiMap pathCache;
    static final boolean $assertionsDisabled = !soot/jimple/infoflow/data/pathBuilders/ContextSensitivePathBuilder.desiredAssertionStatus();

}
