// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RecursivePathBuilder.java

package soot.jimple.infoflow.data.pathBuilders;

import heros.solver.CountingThreadPoolExecutor;
import heros.solver.Pair;
import java.util.*;
import org.slf4j.Logger;
import soot.jimple.Stmt;
import soot.jimple.infoflow.InfoflowConfiguration;
import soot.jimple.infoflow.InfoflowManager;
import soot.jimple.infoflow.data.*;
import soot.jimple.infoflow.memory.IMemoryBoundedSolver;
import soot.jimple.infoflow.memory.ISolverTerminationReason;
import soot.jimple.infoflow.results.InfoflowResults;
import soot.util.FastStack;

// Referenced classes of package soot.jimple.infoflow.data.pathBuilders:
//            AbstractAbstractionPathBuilder

public class RecursivePathBuilder extends AbstractAbstractionPathBuilder
{

    public RecursivePathBuilder(InfoflowManager manager, CountingThreadPoolExecutor executor)
    {
        super(manager);
        this.executor = executor;
    }

    private Set getPaths(int taskId, Abstraction curAbs, FastStack callStack)
    {
        Set cacheData = new HashSet();
        Pair stackTop = callStack.isEmpty() ? null : (Pair)callStack.peek();
        if(stackTop != null)
        {
            Set callAbs = (Set)stackTop.getO2();
            if(!callAbs.add(curAbs))
                return Collections.emptySet();
        }
        if(curAbs.getSourceContext() != null)
        {
            SourceContextAndPath sourceAndPath = (new SourceContextAndPath(curAbs.getSourceContext().getDefinition(), curAbs.getSourceContext().getAccessPath(), curAbs.getSourceContext().getStmt(), curAbs.getSourceContext().getUserData())).extendPath(curAbs);
            cacheData.add(sourceAndPath);
            if(!$assertionsDisabled && curAbs.getPredecessor() != null)
                throw new AssertionError();
        } else
        {
            FastStack newCallStack = new FastStack();
            newCallStack.addAll(callStack);
            if(curAbs.getCorrespondingCallSite() != null)
                newCallStack.push(new Pair(curAbs.getCorrespondingCallSite(), Collections.newSetFromMap(new IdentityHashMap())));
            boolean isMethodEnter = curAbs.getCurrentStmt() != null && curAbs.getCurrentStmt().containsInvokeExpr();
            boolean scanPreds = true;
            if(isMethodEnter && !newCallStack.isEmpty())
            {
                Pair newStackTop = newCallStack.isEmpty() ? null : (Pair)newCallStack.peek();
                if(newStackTop != null && newStackTop.getO1() != null)
                {
                    if(curAbs.getCurrentStmt() != newStackTop.getO1())
                        scanPreds = false;
                    newCallStack.pop();
                }
            }
            if(scanPreds)
            {
                Iterator iterator2 = getPaths(taskId, curAbs.getPredecessor(), newCallStack).iterator();
                do
                {
                    if(!iterator2.hasNext())
                        break;
                    SourceContextAndPath curScap = (SourceContextAndPath)iterator2.next();
                    SourceContextAndPath extendedPath = curScap.extendPath(curAbs, pathConfig);
                    if(extendedPath != null)
                        cacheData.add(extendedPath);
                } while(true);
            }
        }
        if(curAbs.getNeighbors() != null)
        {
            for(Iterator iterator = curAbs.getNeighbors().iterator(); iterator.hasNext();)
            {
                Abstraction nb = (Abstraction)iterator.next();
                Iterator iterator1 = getPaths(taskId, nb, callStack).iterator();
                while(iterator1.hasNext()) 
                {
                    SourceContextAndPath path = (SourceContextAndPath)iterator1.next();
                    cacheData.add(path);
                }
            }

        }
        return Collections.unmodifiableSet(cacheData);
    }

    private void computeTaintPathsInternal(Set res)
    {
        logger.debug("Running path reconstruction");
        logger.info("Obtainted {} connections between sources and sinks", Integer.valueOf(res.size()));
        int curResIdx = 0;
        final AbstractionAtSink abs;
        for(Iterator iterator = res.iterator(); iterator.hasNext(); executor.execute(new Runnable() {

        public void run()
        {
            FastStack initialStack = new FastStack();
            initialStack.push(new Pair(null, Collections.newSetFromMap(new IdentityHashMap())));
            SourceContextAndPath context;
            for(Iterator iterator1 = getPaths(RecursivePathBuilder.lastTaskId++, abs.getAbstraction(), initialStack).iterator(); iterator1.hasNext(); results.addResult(abs.getSinkDefinition(), abs.getAbstraction().getAccessPath(), abs.getSinkStmt(), context.getDefinition(), context.getAccessPath(), context.getStmt(), context.getUserData(), context.getAbstractionPath()))
                context = (SourceContextAndPath)iterator1.next();

        }

        final AbstractionAtSink val$abs;
        final RecursivePathBuilder this$0;

            
            {
                this.this$0 = RecursivePathBuilder.this;
                abs = abstractionatsink;
                super();
            }
    }
))
        {
            abs = (AbstractionAtSink)iterator.next();
            logger.info(String.format("Building path %d...", new Object[] {
                Integer.valueOf(++curResIdx)
            }));
        }

        try
        {
            executor.awaitCompletion();
        }
        catch(InterruptedException ex)
        {
            logger.error("Could not wait for path executor completion: {0}", ex.getMessage());
            ex.printStackTrace();
        }
        executor.shutdown();
        logger.debug("Path reconstruction done.");
    }

    public void computeTaintPaths(Set res)
    {
        computeTaintPathsInternal(res);
    }

    public InfoflowResults getResults()
    {
        return results;
    }

    public void runIncrementalPathCompuation()
    {
    }

    public void forceTerminate(ISolverTerminationReason isolverterminationreason)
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

    public ISolverTerminationReason getTerminationReason()
    {
        return null;
    }

    private final InfoflowResults results = new InfoflowResults();
    private final CountingThreadPoolExecutor executor;
    private static int lastTaskId = 0;
    static final boolean $assertionsDisabled = !soot/jimple/infoflow/data/pathBuilders/RecursivePathBuilder.desiredAssertionStatus();




}
