// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ContextInsensitivePathBuilder.java

package soot.jimple.infoflow.data.pathBuilders;

import java.util.*;
import soot.jimple.infoflow.InfoflowConfiguration;
import soot.jimple.infoflow.InfoflowManager;
import soot.jimple.infoflow.collect.ConcurrentIdentityHashMultiMap;
import soot.jimple.infoflow.data.*;
import soot.jimple.infoflow.results.InfoflowResults;
import soot.jimple.infoflow.solver.executors.InterruptableExecutor;

// Referenced classes of package soot.jimple.infoflow.data.pathBuilders:
//            ConcurrentAbstractionPathBuilder

public class ContextInsensitivePathBuilder extends ConcurrentAbstractionPathBuilder
{
    private class SourceFindingTask
        implements Runnable
    {

        public void run()
        {
            Set paths = pathCache.get(abstraction);
            Abstraction pred = abstraction.getPredecessor();
            if(pred != null)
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
            SourceContextAndPath extendedScap = scap.extendPath(pred, pathConfig);
            if(extendedScap == null)
                return false;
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
                return false;
            SourceFindingTask other = (SourceFindingTask)obj;
            return abstraction == other.abstraction;
        }

        private final Abstraction abstraction;
        final ContextInsensitivePathBuilder this$0;

        public SourceFindingTask(Abstraction abstraction)
        {
            this$0 = ContextInsensitivePathBuilder.this;
            super();
            this.abstraction = abstraction;
        }
    }


    public ContextInsensitivePathBuilder(InfoflowManager manager, InterruptableExecutor executor)
    {
        super(manager, executor);
        pathCache = new ConcurrentIdentityHashMultiMap();
    }

    private boolean checkForSource(Abstraction abs, SourceContextAndPath scap)
    {
        if(abs.getPredecessor() != null)
            return false;
        if(!$assertionsDisabled && abs.getSourceContext() == null)
            throw new AssertionError();
        if(!$assertionsDisabled && abs.getNeighbors() != null)
        {
            throw new AssertionError();
        } else
        {
            SourceContext sourceContext = abs.getSourceContext();
            results.addResult(scap.getDefinition(), scap.getAccessPath(), scap.getStmt(), sourceContext.getDefinition(), sourceContext.getAccessPath(), sourceContext.getStmt(), sourceContext.getUserData(), scap.getAbstractionPath());
            return true;
        }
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

    protected boolean triggerComputationForNeighbors()
    {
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

    private ConcurrentIdentityHashMultiMap pathCache;
    static final boolean $assertionsDisabled = !soot/jimple/infoflow/data/pathBuilders/ContextInsensitivePathBuilder.desiredAssertionStatus();



}
