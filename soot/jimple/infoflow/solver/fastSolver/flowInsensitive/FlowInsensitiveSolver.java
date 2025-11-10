// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FlowInsensitiveSolver.java

package soot.jimple.infoflow.solver.fastSolver.flowInsensitive;

import com.google.common.cache.CacheBuilder;
import heros.*;
import heros.solver.Pair;
import heros.solver.PathEdge;
import java.util.*;
import java.util.concurrent.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.jimple.infoflow.collect.ConcurrentHashSet;
import soot.jimple.infoflow.collect.MyConcurrentHashMap;
import soot.jimple.infoflow.memory.IMemoryBoundedSolver;
import soot.jimple.infoflow.memory.ISolverTerminationReason;
import soot.jimple.infoflow.solver.PredecessorShorteningMode;
import soot.jimple.infoflow.solver.executors.InterruptableExecutor;
import soot.jimple.infoflow.solver.executors.SetPoolExecutor;
import soot.jimple.infoflow.solver.fastSolver.FastSolverLinkedNode;
import soot.jimple.infoflow.solver.memory.IMemoryManager;
import soot.jimple.toolkits.ide.icfg.BiDiInterproceduralCFG;

public class FlowInsensitiveSolver
    implements IMemoryBoundedSolver
{
    private class PathEdgeProcessingTask
        implements Runnable
    {

        public void run()
        {
            processMethod(edge);
        }

        public int hashCode()
        {
            int prime = 31;
            int result = 1;
            result = 31 * result + (edge != null ? edge.hashCode() : 0);
            result += solverId ? 1337 : 13;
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
            PathEdgeProcessingTask other = (PathEdgeProcessingTask)obj;
            if(edge == null)
            {
                if(other.edge != null)
                    return false;
            } else
            if(!edge.equals(other.edge))
                return false;
            return solverId == other.solverId;
        }

        public String toString()
        {
            return edge.toString();
        }

        private final PathEdge edge;
        private final boolean solverId;
        final FlowInsensitiveSolver this$0;

        public PathEdgeProcessingTask(PathEdge edge, boolean solverId)
        {
            this$0 = FlowInsensitiveSolver.this;
            super();
            this.edge = edge;
            this.solverId = solverId;
        }
    }


    public FlowInsensitiveSolver(IFDSTabulationProblem tabulationProblem)
    {
        this(tabulationProblem, DEFAULT_CACHE_BUILDER);
    }

    public FlowInsensitiveSolver(IFDSTabulationProblem tabulationProblem, CacheBuilder flowFunctionCacheBuilder)
    {
        jumpFunctions = new MyConcurrentHashMap();
        endSummary = new MyConcurrentHashMap();
        incoming = new MyConcurrentHashMap();
        shorteningMode = PredecessorShorteningMode.NeverShorten;
        maxJoinPointAbstractions = -1;
        memoryManager = null;
        solverId = true;
        notificationListeners = new HashSet();
        killFlag = null;
        maxCalleesPerCallSite = 10;
        maxAbstractionPathLength = 100;
        if(logger.isDebugEnabled())
            flowFunctionCacheBuilder = flowFunctionCacheBuilder.recordStats();
        zeroValue = (FastSolverLinkedNode)tabulationProblem.zeroValue();
        icfg = (BiDiInterproceduralCFG)tabulationProblem.interproceduralCFG();
        FlowFunctions flowFunctions = ((FlowFunctions) (tabulationProblem.autoAddZero() ? ((FlowFunctions) (new ZeroedFlowFunctions(tabulationProblem.flowFunctions(), zeroValue))) : tabulationProblem.flowFunctions()));
        if(flowFunctionCacheBuilder != null)
        {
            ffCache = new FlowFunctionCache(flowFunctions, flowFunctionCacheBuilder);
            flowFunctions = ffCache;
        } else
        {
            ffCache = null;
        }
        this.flowFunctions = flowFunctions;
        initialSeeds = tabulationProblem.initialSeeds();
        followReturnsPastSeeds = tabulationProblem.followReturnsPastSeeds();
        numThreads = Math.max(1, tabulationProblem.numThreads());
        executor = getExecutor();
    }

    public void solve()
    {
        reset();
        soot.jimple.infoflow.memory.IMemoryBoundedSolver.IMemoryBoundedSolverStatusNotification listener;
        for(Iterator iterator = notificationListeners.iterator(); iterator.hasNext(); listener.notifySolverStarted(this))
            listener = (soot.jimple.infoflow.memory.IMemoryBoundedSolver.IMemoryBoundedSolverStatusNotification)iterator.next();

        submitInitialSeeds();
        awaitCompletionComputeValuesAndShutdown();
        soot.jimple.infoflow.memory.IMemoryBoundedSolver.IMemoryBoundedSolverStatusNotification listener;
        for(Iterator iterator1 = notificationListeners.iterator(); iterator1.hasNext(); listener.notifySolverTerminated(this))
            listener = (soot.jimple.infoflow.memory.IMemoryBoundedSolver.IMemoryBoundedSolverStatusNotification)iterator1.next();

    }

    protected void submitInitialSeeds()
    {
        SootMethod mp;
        for(Iterator iterator = initialSeeds.entrySet().iterator(); iterator.hasNext(); addFunction(new PathEdge(zeroValue, mp, zeroValue)))
        {
            java.util.Map.Entry seed = (java.util.Map.Entry)iterator.next();
            Unit startPoint = (Unit)seed.getKey();
            mp = (SootMethod)icfg.getMethodOf(startPoint);
            for(Iterator iterator1 = ((Set)seed.getValue()).iterator(); iterator1.hasNext();)
            {
                FastSolverLinkedNode val = (FastSolverLinkedNode)iterator1.next();
                if(icfg.isCallStmt(startPoint))
                    processCall(zeroValue, startPoint, val);
                else
                if(icfg.isExitStmt(startPoint))
                    processExit(zeroValue, startPoint, val);
                else
                    processNormalFlow(zeroValue, startPoint, val, mp);
            }

        }

    }

    protected void awaitCompletionComputeValuesAndShutdown()
    {
        runExecutorAndAwaitCompletion();
        if(logger.isDebugEnabled())
            printStats();
        executor.shutdown();
        while(!executor.isTerminated()) 
            try
            {
                Thread.sleep(100L);
            }
            catch(InterruptedException e)
            {
                e.printStackTrace();
            }
    }

    private void runExecutorAndAwaitCompletion()
    {
        try
        {
            executor.awaitCompletion();
        }
        catch(InterruptedException e)
        {
            e.printStackTrace();
        }
        Throwable exception = executor.getException();
        if(exception != null)
            throw new RuntimeException("There were exceptions during IFDS analysis. Exiting.", exception);
        else
            return;
    }

    protected boolean getSolverId()
    {
        return solverId;
    }

    protected void setSolverId(boolean solverId)
    {
        this.solverId = solverId;
    }

    protected void scheduleEdgeProcessing(PathEdge edge)
    {
        if(killFlag != null || executor.isTerminating())
        {
            return;
        } else
        {
            executor.execute(new PathEdgeProcessingTask(edge, getSolverId()));
            propagationCount++;
            return;
        }
    }

    private void processCall(FastSolverLinkedNode d1, Unit n, FastSolverLinkedNode d2)
    {
        Collection returnSiteNs = icfg.getReturnSitesOfCallAt(n);
        Collection callees = icfg.getCalleesOfCallAt(n);
        if(maxCalleesPerCallSite < 0 || callees.size() <= maxCalleesPerCallSite)
        {
            for(Iterator iterator = callees.iterator(); iterator.hasNext();)
            {
                SootMethod sCalledProcN = (SootMethod)iterator.next();
                if(killFlag != null)
                    return;
                if(sCalledProcN.isConcrete())
                {
                    FlowFunction function = flowFunctions.getCallFlowFunction(n, sCalledProcN);
                    Set res = computeCallFlowFunction(function, d1, d2);
                    if(res != null && !res.isEmpty())
                    {
                        Iterator iterator2 = res.iterator();
                        while(iterator2.hasNext()) 
                        {
                            FastSolverLinkedNode d3 = (FastSolverLinkedNode)iterator2.next();
                            if(memoryManager != null)
                                d3 = (FastSolverLinkedNode)memoryManager.handleGeneratedMemoryObject(d2, d3);
                            if(d3 != null)
                            {
                                propagate(d3, sCalledProcN, d3, n, false);
                                if(addIncoming(sCalledProcN, d3, n, d1, d2))
                                    applyEndSummaryOnCall(d1, n, d2, returnSiteNs, sCalledProcN, d3);
                            }
                        }
                    }
                }
            }

        }
        for(Iterator iterator1 = returnSiteNs.iterator(); iterator1.hasNext();)
        {
            Unit returnSiteN = (Unit)iterator1.next();
            SootMethod retMeth = (SootMethod)icfg.getMethodOf(returnSiteN);
            FlowFunction callToReturnFlowFunction = flowFunctions.getCallToReturnFlowFunction(n, returnSiteN);
            Set res = computeCallToReturnFlowFunction(callToReturnFlowFunction, d1, d2);
            if(res != null && !res.isEmpty())
            {
                Iterator iterator3 = res.iterator();
                while(iterator3.hasNext()) 
                {
                    FastSolverLinkedNode d3 = (FastSolverLinkedNode)iterator3.next();
                    if(memoryManager != null)
                        d3 = (FastSolverLinkedNode)memoryManager.handleGeneratedMemoryObject(d2, d3);
                    if(d3 != null)
                        propagate(d1, retMeth, d3, n, false);
                }
            }
        }

    }

    protected void applyEndSummaryOnCall(FastSolverLinkedNode d1, Unit n, FastSolverLinkedNode d2, Collection returnSiteNs, SootMethod sCalledProcN, FastSolverLinkedNode d3)
    {
        Set endSumm = endSummary(sCalledProcN, d3);
        if(endSumm != null && !endSumm.isEmpty())
        {
            for(Iterator iterator = endSumm.iterator(); iterator.hasNext();)
            {
                Pair entry = (Pair)iterator.next();
                Unit eP = (Unit)entry.getO1();
                FastSolverLinkedNode d4 = (FastSolverLinkedNode)entry.getO2();
                Iterator iterator1 = returnSiteNs.iterator();
                while(iterator1.hasNext()) 
                {
                    Unit retSiteN = (Unit)iterator1.next();
                    SootMethod retMeth = (SootMethod)icfg.getMethodOf(retSiteN);
                    FlowFunction retFunction = flowFunctions.getReturnFlowFunction(n, sCalledProcN, eP, retSiteN);
                    Set retFlowRes = computeReturnFlowFunction(retFunction, d3, d4, n, Collections.singleton(d1));
                    if(retFlowRes != null && !retFlowRes.isEmpty())
                    {
                        Iterator iterator2 = retFlowRes.iterator();
                        while(iterator2.hasNext()) 
                        {
                            FastSolverLinkedNode d5 = (FastSolverLinkedNode)iterator2.next();
                            if(memoryManager != null)
                                d5 = (FastSolverLinkedNode)memoryManager.handleGeneratedMemoryObject(d4, d5);
                            FastSolverLinkedNode d5p = d5;
                            static class _cls1
                            {

                                static final int $SwitchMap$soot$jimple$infoflow$solver$PredecessorShorteningMode[];

                                static 
                                {
                                    $SwitchMap$soot$jimple$infoflow$solver$PredecessorShorteningMode = new int[PredecessorShorteningMode.values().length];
                                    try
                                    {
                                        $SwitchMap$soot$jimple$infoflow$solver$PredecessorShorteningMode[PredecessorShorteningMode.AlwaysShorten.ordinal()] = 1;
                                    }
                                    catch(NoSuchFieldError nosuchfielderror) { }
                                    try
                                    {
                                        $SwitchMap$soot$jimple$infoflow$solver$PredecessorShorteningMode[PredecessorShorteningMode.ShortenIfEqual.ordinal()] = 2;
                                    }
                                    catch(NoSuchFieldError nosuchfielderror1) { }
                                }
                            }

                            switch(_cls1..SwitchMap.soot.jimple.infoflow.solver.PredecessorShorteningMode[shorteningMode.ordinal()])
                            {
                            default:
                                break;

                            case 1: // '\001'
                                if(d5p != d2)
                                {
                                    d5p = (FastSolverLinkedNode)d5p.clone();
                                    d5p.setPredecessor(d2);
                                }
                                break;

                            case 2: // '\002'
                                if(d5.equals(d2))
                                    d5p = d2;
                                break;
                            }
                            propagate(d1, retMeth, d5p, n, false, true);
                        }
                    }
                }
            }

        }
    }

    protected Set computeCallFlowFunction(FlowFunction callFlowFunction, FastSolverLinkedNode d1, FastSolverLinkedNode d2)
    {
        return callFlowFunction.computeTargets(d2);
    }

    protected Set computeCallToReturnFlowFunction(FlowFunction callToReturnFlowFunction, FastSolverLinkedNode d1, FastSolverLinkedNode d2)
    {
        return callToReturnFlowFunction.computeTargets(d2);
    }

    protected void processExit(FastSolverLinkedNode d1, Unit n, FastSolverLinkedNode d2)
    {
        SootMethod methodThatNeedsSummary = (SootMethod)icfg.getMethodOf(n);
        if(!addEndSummary(methodThatNeedsSummary, d1, n, d2))
            return;
        Map inc = incoming(d1, methodThatNeedsSummary);
        if(inc != null && !inc.isEmpty())
        {
            for(Iterator iterator = inc.entrySet().iterator(); iterator.hasNext();)
            {
                java.util.Map.Entry entry = (java.util.Map.Entry)iterator.next();
                Unit c = (Unit)entry.getKey();
                Set callerSideDs = ((Map)entry.getValue()).keySet();
                Iterator iterator2 = icfg.getReturnSitesOfCallAt(c).iterator();
                while(iterator2.hasNext()) 
                {
                    Unit retSiteC = (Unit)iterator2.next();
                    SootMethod returnMeth = (SootMethod)icfg.getMethodOf(retSiteC);
                    FlowFunction retFunction = flowFunctions.getReturnFlowFunction(c, methodThatNeedsSummary, n, retSiteC);
                    Set targets = computeReturnFlowFunction(retFunction, d1, d2, c, callerSideDs);
                    Iterator iterator5 = ((Map)entry.getValue()).entrySet().iterator();
                    while(iterator5.hasNext()) 
                    {
                        java.util.Map.Entry d1d2entry = (java.util.Map.Entry)iterator5.next();
                        FastSolverLinkedNode d4 = (FastSolverLinkedNode)d1d2entry.getKey();
                        FastSolverLinkedNode predVal = (FastSolverLinkedNode)d1d2entry.getValue();
                        Iterator iterator6 = targets.iterator();
                        while(iterator6.hasNext()) 
                        {
                            FastSolverLinkedNode d5 = (FastSolverLinkedNode)iterator6.next();
                            if(memoryManager != null)
                                d5 = (FastSolverLinkedNode)memoryManager.handleGeneratedMemoryObject(d2, d5);
                            if(d5 != null)
                            {
                                FastSolverLinkedNode d5p = d5;
                                switch(_cls1..SwitchMap.soot.jimple.infoflow.solver.PredecessorShorteningMode[shorteningMode.ordinal()])
                                {
                                default:
                                    break;

                                case 1: // '\001'
                                    if(d5p != predVal)
                                    {
                                        d5p = (FastSolverLinkedNode)d5p.clone();
                                        d5p.setPredecessor(predVal);
                                    }
                                    break;

                                case 2: // '\002'
                                    if(d5.equals(predVal))
                                        d5p = predVal;
                                    break;
                                }
                                propagate(d4, returnMeth, d5p, c, false);
                            }
                        }
                    }
                }
            }

        }
        if(followReturnsPastSeeds && d1 == zeroValue && (inc == null || inc.isEmpty()))
        {
            Collection callers = icfg.getCallersOf(methodThatNeedsSummary);
            for(Iterator iterator1 = callers.iterator(); iterator1.hasNext();)
            {
                Unit c = (Unit)iterator1.next();
                SootMethod callerMethod = (SootMethod)icfg.getMethodOf(c);
                Iterator iterator3 = icfg.getReturnSitesOfCallAt(c).iterator();
                while(iterator3.hasNext()) 
                {
                    Unit retSiteC = (Unit)iterator3.next();
                    FlowFunction retFunction = flowFunctions.getReturnFlowFunction(c, methodThatNeedsSummary, n, retSiteC);
                    Set targets = computeReturnFlowFunction(retFunction, d1, d2, c, Collections.singleton(zeroValue));
                    if(targets != null && !targets.isEmpty())
                    {
                        Iterator iterator4 = targets.iterator();
                        while(iterator4.hasNext()) 
                        {
                            FastSolverLinkedNode d5 = (FastSolverLinkedNode)iterator4.next();
                            if(memoryManager != null)
                                d5 = (FastSolverLinkedNode)memoryManager.handleGeneratedMemoryObject(d2, d5);
                            if(d5 != null)
                                propagate(zeroValue, callerMethod, d5, c, true);
                        }
                    }
                }
            }

            if(callers.isEmpty())
            {
                FlowFunction retFunction = flowFunctions.getReturnFlowFunction(null, methodThatNeedsSummary, n, null);
                retFunction.computeTargets(d2);
            }
        }
    }

    protected Set computeReturnFlowFunction(FlowFunction retFunction, FastSolverLinkedNode d1, FastSolverLinkedNode d2, Unit callSite, Collection callerSideDs)
    {
        return retFunction.computeTargets(d2);
    }

    private void processNormalFlow(FastSolverLinkedNode d1, Unit n, FastSolverLinkedNode d2, SootMethod method)
    {
        for(Iterator iterator = icfg.getSuccsOf(n).iterator(); iterator.hasNext();)
        {
            Unit m = (Unit)iterator.next();
            FlowFunction flowFunction = flowFunctions.getNormalFlowFunction(n, m);
            Set res = computeNormalFlowFunction(flowFunction, d1, d2);
            if(res != null && !res.isEmpty())
            {
                Iterator iterator1 = res.iterator();
                while(iterator1.hasNext()) 
                {
                    FastSolverLinkedNode d3 = (FastSolverLinkedNode)iterator1.next();
                    if(memoryManager != null && d2 != d3)
                        d3 = (FastSolverLinkedNode)memoryManager.handleGeneratedMemoryObject(d2, d3);
                    if(d3 != null && d3 != d2)
                        propagate(d1, method, d3, null, false);
                }
            }
        }

    }

    private void processMethod(PathEdge edge)
    {
        FastSolverLinkedNode d1 = (FastSolverLinkedNode)edge.factAtSource();
        SootMethod target = (SootMethod)edge.getTarget();
        FastSolverLinkedNode d2 = (FastSolverLinkedNode)edge.factAtTarget();
        Iterator iterator = target.getActiveBody().getUnits().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Unit u = (Unit)iterator.next();
            if(icfg.isCallStmt(u))
            {
                processCall(d1, u, d2);
            } else
            {
                if(icfg.isExitStmt(u))
                    processExit(d1, u, d2);
                if(!icfg.getSuccsOf(u).isEmpty())
                    processNormalFlow(d1, u, d2, target);
            }
        } while(true);
    }

    protected Set computeNormalFlowFunction(FlowFunction flowFunction, FastSolverLinkedNode d1, FastSolverLinkedNode d2)
    {
        return flowFunction.computeTargets(d2);
    }

    protected void propagate(FastSolverLinkedNode sourceVal, SootMethod target, FastSolverLinkedNode targetVal, Unit relatedCallSite, boolean isUnbalancedReturn)
    {
        propagate(sourceVal, target, targetVal, relatedCallSite, isUnbalancedReturn, true);
    }

    protected void propagate(FastSolverLinkedNode sourceVal, SootMethod target, FastSolverLinkedNode targetVal, Unit relatedCallSite, boolean isUnbalancedReturn, boolean schedule)
    {
        if(memoryManager != null)
        {
            sourceVal = (FastSolverLinkedNode)memoryManager.handleMemoryObject(sourceVal);
            targetVal = (FastSolverLinkedNode)memoryManager.handleMemoryObject(targetVal);
            if(sourceVal == null || targetVal == null)
                return;
        }
        if(maxAbstractionPathLength >= 0 && targetVal.getPathLength() > maxAbstractionPathLength)
            return;
        PathEdge edge = new PathEdge(sourceVal, target, targetVal);
        FastSolverLinkedNode existingVal = addFunction(edge);
        if(existingVal != null)
        {
            boolean isEssential;
            if(memoryManager == null)
                isEssential = relatedCallSite != null && icfg.isCallStmt(relatedCallSite);
            else
                isEssential = memoryManager.isEssentialJoinPoint(targetVal, relatedCallSite);
            if(maxJoinPointAbstractions < 0 || existingVal.getNeighborCount() < maxJoinPointAbstractions || isEssential)
                existingVal.addNeighbor(targetVal);
        } else
        if(schedule)
            scheduleEdgeProcessing(edge);
    }

    public FastSolverLinkedNode addFunction(PathEdge edge)
    {
        return (FastSolverLinkedNode)jumpFunctions.putIfAbsent(edge, edge.factAtTarget());
    }

    protected Set endSummary(SootMethod m, FastSolverLinkedNode d3)
    {
        return (Set)endSummary.get(new Pair(m, d3));
    }

    private boolean addEndSummary(SootMethod m, FastSolverLinkedNode d1, Unit eP, FastSolverLinkedNode d2)
    {
        if(d1 == zeroValue)
        {
            return true;
        } else
        {
            Set summaries = (Set)endSummary.putIfAbsentElseGet(new Pair(m, d1), new ConcurrentHashSet());
            return summaries.add(new Pair(eP, d2));
        }
    }

    protected Map incoming(FastSolverLinkedNode d1, SootMethod m)
    {
        return (Map)incoming.get(new Pair(m, d1));
    }

    protected boolean addIncoming(SootMethod m, FastSolverLinkedNode d3, Unit n, FastSolverLinkedNode d1, FastSolverLinkedNode d2)
    {
        MyConcurrentHashMap summaries = (MyConcurrentHashMap)incoming.putIfAbsentElseGet(new Pair(m, d3), new MyConcurrentHashMap());
        Map set = (Map)summaries.putIfAbsentElseGet(n, new ConcurrentHashMap());
        return set.put(d1, d2) == null;
    }

    protected InterruptableExecutor getExecutor()
    {
        return new SetPoolExecutor(1, numThreads, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue());
    }

    protected String getDebugName()
    {
        return "FAST IFDS SOLVER";
    }

    public void printStats()
    {
        if(logger.isDebugEnabled())
        {
            if(ffCache != null)
                ffCache.printStats();
        } else
        {
            logger.info("No statistics were collected, as DEBUG is disabled.");
        }
    }

    public void setPredecessorShorteningMode(PredecessorShorteningMode mode)
    {
        shorteningMode = mode;
    }

    public void setMaxJoinPointAbstractions(int maxJoinPointAbstractions)
    {
        this.maxJoinPointAbstractions = maxJoinPointAbstractions;
    }

    public void setMemoryManager(IMemoryManager memoryManager)
    {
        this.memoryManager = memoryManager;
    }

    public IMemoryManager getMemoryManager()
    {
        return memoryManager;
    }

    public void forceTerminate(ISolverTerminationReason reason)
    {
        killFlag = reason;
        executor.interrupt();
        executor.shutdown();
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

    public void addStatusListener(soot.jimple.infoflow.memory.IMemoryBoundedSolver.IMemoryBoundedSolverStatusNotification listener)
    {
        notificationListeners.add(listener);
    }

    public ISolverTerminationReason getTerminationReason()
    {
        return killFlag;
    }

    public void setMaxCalleesPerCallSite(int maxCalleesPerCallSite)
    {
        this.maxCalleesPerCallSite = maxCalleesPerCallSite;
    }

    public void setMaxAbstractionPathLength(int maxAbstractionPathLength)
    {
        this.maxAbstractionPathLength = maxAbstractionPathLength;
    }

    public static CacheBuilder DEFAULT_CACHE_BUILDER = CacheBuilder.newBuilder().concurrencyLevel(Runtime.getRuntime().availableProcessors()).initialCapacity(10000).softValues();
    protected static final Logger logger;
    public static final boolean DEBUG;
    protected InterruptableExecutor executor;
    protected int numThreads;
    protected MyConcurrentHashMap jumpFunctions;
    protected final BiDiInterproceduralCFG icfg;
    protected final MyConcurrentHashMap endSummary;
    protected final MyConcurrentHashMap incoming;
    protected final FlowFunctions flowFunctions;
    protected final Map initialSeeds;
    public long propagationCount;
    protected final FastSolverLinkedNode zeroValue;
    protected final FlowFunctionCache ffCache;
    protected final boolean followReturnsPastSeeds;
    protected PredecessorShorteningMode shorteningMode;
    private int maxJoinPointAbstractions;
    protected IMemoryManager memoryManager;
    private boolean solverId;
    private Set notificationListeners;
    private ISolverTerminationReason killFlag;
    private int maxCalleesPerCallSite;
    private int maxAbstractionPathLength;

    static 
    {
        logger = LoggerFactory.getLogger(soot/jimple/infoflow/solver/fastSolver/flowInsensitive/FlowInsensitiveSolver);
        DEBUG = logger.isDebugEnabled();
    }

}
