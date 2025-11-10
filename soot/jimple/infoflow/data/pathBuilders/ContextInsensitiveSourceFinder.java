// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ContextInsensitiveSourceFinder.java

package soot.jimple.infoflow.data.pathBuilders;

import java.util.*;
import soot.jimple.infoflow.InfoflowManager;
import soot.jimple.infoflow.data.*;
import soot.jimple.infoflow.results.InfoflowResults;
import soot.jimple.infoflow.solver.executors.InterruptableExecutor;

// Referenced classes of package soot.jimple.infoflow.data.pathBuilders:
//            ConcurrentAbstractionPathBuilder

public class ContextInsensitiveSourceFinder extends ConcurrentAbstractionPathBuilder
{
    private class SourceFindingTask
        implements Runnable
    {

        public void run()
        {
            while(!abstractionQueue.isEmpty()) 
            {
                if(isKilled())
                {
                    abstractionQueue.clear();
                    return;
                }
                Abstraction abstraction = (Abstraction)abstractionQueue.remove(0);
                if(abstraction.getSourceContext() != null)
                {
                    results.addResult(flagAbs.getSinkDefinition(), flagAbs.getAbstraction().getAccessPath(), flagAbs.getSinkStmt(), abstraction.getSourceContext().getDefinition(), abstraction.getSourceContext().getAccessPath(), abstraction.getSourceContext().getStmt(), abstraction.getSourceContext().getUserData(), null);
                    if(!$assertionsDisabled && abstraction.getPredecessor() != null)
                        throw new AssertionError();
                } else
                if(abstraction.getPredecessor().registerPathFlag(taskId, numTasks))
                    abstractionQueue.add(abstraction.getPredecessor());
                if(abstraction.getNeighbors() != null)
                {
                    Iterator iterator = abstraction.getNeighbors().iterator();
                    while(iterator.hasNext()) 
                    {
                        Abstraction nb = (Abstraction)iterator.next();
                        if(nb.registerPathFlag(taskId, numTasks))
                            abstractionQueue.add(nb);
                    }
                }
            }
        }

        private final int taskId;
        private final AbstractionAtSink flagAbs;
        private final List abstractionQueue = new LinkedList();
        static final boolean $assertionsDisabled = !soot/jimple/infoflow/data/pathBuilders/ContextInsensitiveSourceFinder.desiredAssertionStatus();
        final ContextInsensitiveSourceFinder this$0;


        public SourceFindingTask(int taskId, AbstractionAtSink flagAbs, Abstraction abstraction)
        {
            this$0 = ContextInsensitiveSourceFinder.this;
            super();
            this.taskId = taskId;
            this.flagAbs = flagAbs;
            abstractionQueue.add(abstraction);
            abstraction.registerPathFlag(taskId, numTasks);
        }
    }


    public ContextInsensitiveSourceFinder(InfoflowManager manager, InterruptableExecutor executor)
    {
        this(manager, executor, -1);
    }

    public ContextInsensitiveSourceFinder(InfoflowManager manager, InterruptableExecutor executor, int numTasks)
    {
        super(manager, executor);
        lastTaskId = 0;
        this.numTasks = 0;
        this.numTasks = numTasks;
    }

    protected boolean triggerComputationForNeighbors()
    {
        return false;
    }

    protected Runnable getTaintPathTask(AbstractionAtSink abs)
    {
        return new SourceFindingTask(lastTaskId++, abs, abs.getAbstraction());
    }

    public void runIncrementalPathCompuation()
    {
    }

    public void computeTaintPaths(Set res)
    {
        if(numTasks < 0)
            numTasks = res.size();
        else
            numTasks += res.size();
        super.computeTaintPaths(res);
    }

    private int lastTaskId;
    private int numTasks;

}
