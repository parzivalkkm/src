// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IDESolver.java

package heros.solver;

import com.google.common.base.Predicate;
import com.google.common.cache.CacheBuilder;
import com.google.common.collect.*;
import heros.*;
import heros.edgefunc.EdgeIdentity;
import java.util.*;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

// Referenced classes of package heros.solver:
//            JumpFunctions, LinkedNode, JoinHandlingNode, PathEdge, 
//            Pair, CountingThreadPoolExecutor

public class IDESolver
{
    private class ValueComputationTask
        implements Runnable
    {

        public void run()
        {
            int sectionSize = (int)Math.floor(values.length / numThreads) + numThreads;
            for(int i = sectionSize * num; i < Math.min(sectionSize * (num + 1), values.length); i++)
            {
                Object n = values[i];
                for(Iterator iterator = icfg.getStartPointsOf(icfg.getMethodOf(n)).iterator(); iterator.hasNext();)
                {
                    Object sP = iterator.next();
                    Set lookupByTarget = jumpFn.lookupByTarget(n);
                    Iterator iterator1 = lookupByTarget.iterator();
                    while(iterator1.hasNext()) 
                    {
                        com.google.common.collect.Table.Cell sourceValTargetValAndFunction = (com.google.common.collect.Table.Cell)iterator1.next();
                        Object dPrime = sourceValTargetValAndFunction.getRowKey();
                        Object d = sourceValTargetValAndFunction.getColumnKey();
                        EdgeFunction fPrime = (EdgeFunction)sourceValTargetValAndFunction.getValue();
                        synchronized(val)
                        {
                            setVal(n, d, valueLattice.meet(val(n, d), fPrime.computeTarget(val(sP, dPrime))));
                        }
                        flowFunctionApplicationCount++;
                    }
                }

            }

        }

        private final Object values[];
        final int num;
        final IDESolver this$0;

        public ValueComputationTask(Object values[], int num)
        {
            this$0 = IDESolver.this;
            super();
            this.values = values;
            this.num = num;
        }
    }

    private class ValuePropagationTask
        implements Runnable
    {

        public void run()
        {
            Object n = nAndD.getO1();
            if(icfg.isStartPoint(n) || initialSeeds.containsKey(n) || unbalancedRetSites.contains(n))
                propagateValueAtStart(nAndD, n);
            if(icfg.isCallStmt(n))
                propagateValueAtCall(nAndD, n);
        }

        private final Pair nAndD;
        final IDESolver this$0;

        public ValuePropagationTask(Pair nAndD)
        {
            this$0 = IDESolver.this;
            super();
            this.nAndD = nAndD;
        }
    }

    private class PathEdgeProcessingTask
        implements Runnable
    {

        public void run()
        {
            if(icfg.isCallStmt(edge.getTarget()))
            {
                processCall(edge);
            } else
            {
                if(icfg.isExitStmt(edge.getTarget()))
                    processExit(edge);
                if(!icfg.getSuccsOf(edge.getTarget()).isEmpty())
                    processNormalFlow(edge);
            }
        }

        private final PathEdge edge;
        final IDESolver this$0;

        public PathEdgeProcessingTask(PathEdge edge)
        {
            this$0 = IDESolver.this;
            super();
            this.edge = edge;
        }
    }


    public IDESolver(IDETabulationProblem tabulationProblem)
    {
        this(tabulationProblem, DEFAULT_CACHE_BUILDER, DEFAULT_CACHE_BUILDER);
    }

    public IDESolver(IDETabulationProblem tabulationProblem, CacheBuilder flowFunctionCacheBuilder, CacheBuilder edgeFunctionCacheBuilder)
    {
        computedIntraPEdges = HashBasedTable.create();
        computedInterPEdges = HashBasedTable.create();
        endSummary = HashBasedTable.create();
        incoming = HashBasedTable.create();
        val = HashBasedTable.create();
        if(logger.isDebugEnabled())
        {
            if(flowFunctionCacheBuilder != null)
                flowFunctionCacheBuilder = flowFunctionCacheBuilder.recordStats();
            if(edgeFunctionCacheBuilder != null)
                edgeFunctionCacheBuilder = edgeFunctionCacheBuilder.recordStats();
        }
        zeroValue = tabulationProblem.zeroValue();
        icfg = tabulationProblem.interproceduralCFG();
        FlowFunctions flowFunctions = ((FlowFunctions) (tabulationProblem.autoAddZero() ? ((FlowFunctions) (new ZeroedFlowFunctions(tabulationProblem.flowFunctions(), tabulationProblem.zeroValue()))) : tabulationProblem.flowFunctions()));
        EdgeFunctions edgeFunctions = tabulationProblem.edgeFunctions();
        if(flowFunctionCacheBuilder != null)
        {
            ffCache = new FlowFunctionCache(flowFunctions, flowFunctionCacheBuilder);
            flowFunctions = ffCache;
        } else
        {
            ffCache = null;
        }
        if(edgeFunctionCacheBuilder != null)
        {
            efCache = new EdgeFunctionCache(edgeFunctions, edgeFunctionCacheBuilder);
            edgeFunctions = efCache;
        } else
        {
            efCache = null;
        }
        this.flowFunctions = flowFunctions;
        this.edgeFunctions = edgeFunctions;
        initialSeeds = tabulationProblem.initialSeeds();
        unbalancedRetSites = Collections.synchronizedSet(new LinkedHashSet());
        valueLattice = tabulationProblem.meetLattice();
        allTop = tabulationProblem.allTopFunction();
        jumpFn = new JumpFunctions(allTop);
        followReturnsPastSeeds = tabulationProblem.followReturnsPastSeeds();
        numThreads = Math.max(1, tabulationProblem.numThreads());
        computeValues = tabulationProblem.computeValues();
        executor = getExecutor();
        recordEdges = tabulationProblem.recordEdges();
    }

    public void solve()
    {
        submitInitialSeeds();
        awaitCompletionComputeValuesAndShutdown();
    }

    protected void submitInitialSeeds()
    {
        Object startPoint;
        for(Iterator iterator = initialSeeds.entrySet().iterator(); iterator.hasNext(); jumpFn.addFunction(zeroValue, startPoint, zeroValue, EdgeIdentity.v()))
        {
            java.util.Map.Entry seed = (java.util.Map.Entry)iterator.next();
            startPoint = seed.getKey();
            Object val;
            for(Iterator iterator1 = ((Set)seed.getValue()).iterator(); iterator1.hasNext(); propagate(zeroValue, startPoint, val, EdgeIdentity.v(), null, false))
                val = iterator1.next();

        }

    }

    protected void awaitCompletionComputeValuesAndShutdown()
    {
        long before = System.currentTimeMillis();
        runExecutorAndAwaitCompletion();
        durationFlowFunctionConstruction = System.currentTimeMillis() - before;
        if(computeValues)
        {
            before = System.currentTimeMillis();
            computeValues();
            durationFlowFunctionApplication = System.currentTimeMillis() - before;
        }
        if(logger.isDebugEnabled())
            printStats();
        executor.shutdown();
        runExecutorAndAwaitCompletion();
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
            throw new RuntimeException("There were exceptions during IDE analysis. Exiting.", exception);
        else
            return;
    }

    protected void scheduleEdgeProcessing(PathEdge edge)
    {
        if(executor.isTerminating())
        {
            return;
        } else
        {
            executor.execute(new PathEdgeProcessingTask(edge));
            propagationCount++;
            return;
        }
    }

    private void scheduleValueProcessing(ValuePropagationTask vpt)
    {
        if(executor.isTerminating())
        {
            return;
        } else
        {
            executor.execute(vpt);
            return;
        }
    }

    private void scheduleValueComputationTask(ValueComputationTask task)
    {
        if(executor.isTerminating())
        {
            return;
        } else
        {
            executor.execute(task);
            return;
        }
    }

    private void saveEdges(Object sourceNode, Object sinkStmt, Object sourceVal, Set destVals, boolean interP)
    {
        if(!recordEdges)
            return;
        Table tgtMap = interP ? computedInterPEdges : computedIntraPEdges;
        synchronized(tgtMap)
        {
            Map map = (Map)tgtMap.get(sourceNode, sinkStmt);
            if(map == null)
            {
                map = new LinkedHashMap();
                tgtMap.put(sourceNode, sinkStmt, map);
            }
            map.put(sourceVal, new LinkedHashSet(destVals));
        }
    }

    private void processCall(PathEdge edge)
    {
        Object d1 = edge.factAtSource();
        Object n = edge.getTarget();
        logger.trace("Processing call to {}", n);
        Object d2 = edge.factAtTarget();
        EdgeFunction f = jumpFunction(edge);
        Collection returnSiteNs = icfg.getReturnSitesOfCallAt(n);
        Collection callees = icfg.getCalleesOfCallAt(n);
        for(Iterator iterator = callees.iterator(); iterator.hasNext();)
        {
            Object sCalledProcN = iterator.next();
            FlowFunction function = flowFunctions.getCallFlowFunction(n, sCalledProcN);
            flowFunctionConstructionCount++;
            Set res = computeCallFlowFunction(function, d1, d2);
            Collection startPointsOf = icfg.getStartPointsOf(sCalledProcN);
            Iterator iterator3 = startPointsOf.iterator();
            while(iterator3.hasNext()) 
            {
                Object sP = iterator3.next();
                saveEdges(n, sP, d2, res, true);
                Iterator iterator4 = res.iterator();
                while(iterator4.hasNext()) 
                {
                    Object d3 = iterator4.next();
                    propagate(d3, sP, d3, EdgeIdentity.v(), n, false);
                    Set endSumm;
                    synchronized(incoming)
                    {
                        addIncoming(sP, d3, n, d2);
                        endSumm = new LinkedHashSet(endSummary(sP, d3));
                    }
                    Iterator iterator5 = endSumm.iterator();
                    while(iterator5.hasNext()) 
                    {
                        com.google.common.collect.Table.Cell entry = (com.google.common.collect.Table.Cell)iterator5.next();
                        Object eP = entry.getRowKey();
                        Object d4 = entry.getColumnKey();
                        EdgeFunction fCalleeSummary = (EdgeFunction)entry.getValue();
                        Iterator iterator6 = returnSiteNs.iterator();
                        while(iterator6.hasNext()) 
                        {
                            Object retSiteN = iterator6.next();
                            FlowFunction retFunction = flowFunctions.getReturnFlowFunction(n, sCalledProcN, eP, retSiteN);
                            flowFunctionConstructionCount++;
                            Set returnedFacts = computeReturnFlowFunction(retFunction, d3, d4, n, Collections.singleton(d2));
                            saveEdges(eP, retSiteN, d4, returnedFacts, true);
                            Iterator iterator7 = returnedFacts.iterator();
                            while(iterator7.hasNext()) 
                            {
                                Object d5 = iterator7.next();
                                EdgeFunction f4 = edgeFunctions.getCallEdgeFunction(n, d2, sCalledProcN, d3);
                                EdgeFunction f5 = edgeFunctions.getReturnEdgeFunction(n, sCalledProcN, eP, d4, retSiteN, d5);
                                EdgeFunction fPrime = f4.composeWith(fCalleeSummary).composeWith(f5);
                                Object d5_restoredCtx = restoreContextOnReturnedFact(n, d2, d5);
                                propagate(d1, retSiteN, d5_restoredCtx, f.composeWith(fPrime), n, false);
                            }
                        }
                    }
                }
            }
        }

        for(Iterator iterator1 = returnSiteNs.iterator(); iterator1.hasNext();)
        {
            Object returnSiteN = iterator1.next();
            FlowFunction callToReturnFlowFunction = flowFunctions.getCallToReturnFlowFunction(n, returnSiteN);
            flowFunctionConstructionCount++;
            Set returnFacts = computeCallToReturnFlowFunction(callToReturnFlowFunction, d1, d2);
            saveEdges(n, returnSiteN, d2, returnFacts, false);
            Iterator iterator2 = returnFacts.iterator();
            while(iterator2.hasNext()) 
            {
                Object d3 = iterator2.next();
                EdgeFunction edgeFnE = edgeFunctions.getCallToReturnEdgeFunction(n, d2, returnSiteN, d3);
                propagate(d1, returnSiteN, d3, f.composeWith(edgeFnE), n, false);
            }
        }

    }

    protected Set computeCallFlowFunction(FlowFunction callFlowFunction, Object d1, Object d2)
    {
        return callFlowFunction.computeTargets(d2);
    }

    protected Set computeCallToReturnFlowFunction(FlowFunction callToReturnFlowFunction, Object d1, Object d2)
    {
        return callToReturnFlowFunction.computeTargets(d2);
    }

    protected void processExit(PathEdge edge)
    {
        Object n = edge.getTarget();
        EdgeFunction f = jumpFunction(edge);
        Object methodThatNeedsSummary = icfg.getMethodOf(n);
        Object d1 = edge.factAtSource();
        Object d2 = edge.factAtTarget();
        Collection startPointsOf = icfg.getStartPointsOf(methodThatNeedsSummary);
        Map inc = new LinkedHashMap();
        Iterator iterator = startPointsOf.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Object sP = iterator.next();
            synchronized(incoming)
            {
                addEndSummary(sP, d1, n, d2, f);
                java.util.Map.Entry entry;
                for(Iterator iterator3 = incoming(d1, sP).entrySet().iterator(); iterator3.hasNext(); inc.put(entry.getKey(), new LinkedHashSet((Collection)entry.getValue())))
                    entry = (java.util.Map.Entry)iterator3.next();

            }
        } while(true);
        for(Iterator iterator1 = inc.entrySet().iterator(); iterator1.hasNext();)
        {
            java.util.Map.Entry entry = (java.util.Map.Entry)iterator1.next();
            Object c = entry.getKey();
            Iterator iterator4 = icfg.getReturnSitesOfCallAt(c).iterator();
            while(iterator4.hasNext()) 
            {
                Object retSiteC = iterator4.next();
                FlowFunction retFunction = flowFunctions.getReturnFlowFunction(c, methodThatNeedsSummary, n, retSiteC);
                flowFunctionConstructionCount++;
                Iterator iterator6 = ((Set)entry.getValue()).iterator();
                while(iterator6.hasNext()) 
                {
                    Object d4 = iterator6.next();
                    Set targets = computeReturnFlowFunction(retFunction, d1, d2, c, (Set)entry.getValue());
                    saveEdges(n, retSiteC, d2, targets, true);
                    Iterator iterator8 = targets.iterator();
                    while(iterator8.hasNext()) 
                    {
                        Object d5 = iterator8.next();
                        EdgeFunction f4 = edgeFunctions.getCallEdgeFunction(c, d4, icfg.getMethodOf(n), d1);
                        EdgeFunction f5 = edgeFunctions.getReturnEdgeFunction(c, icfg.getMethodOf(n), n, d2, retSiteC, d5);
                        EdgeFunction fPrime = f4.composeWith(f).composeWith(f5);
                        synchronized(jumpFn)
                        {
                            Iterator iterator9 = jumpFn.reverseLookup(c, d4).entrySet().iterator();
                            do
                            {
                                if(!iterator9.hasNext())
                                    break;
                                java.util.Map.Entry valAndFunc = (java.util.Map.Entry)iterator9.next();
                                EdgeFunction f3 = (EdgeFunction)valAndFunc.getValue();
                                if(!f3.equalTo(allTop))
                                {
                                    Object d3 = valAndFunc.getKey();
                                    Object d5_restoredCtx = restoreContextOnReturnedFact(c, d4, d5);
                                    propagate(d3, retSiteC, d5_restoredCtx, f3.composeWith(fPrime), c, false);
                                }
                            } while(true);
                        }
                    }
                }
            }
        }

        if(followReturnsPastSeeds && inc.isEmpty() && d1.equals(zeroValue))
        {
            Collection callers = icfg.getCallersOf(methodThatNeedsSummary);
            for(Iterator iterator2 = callers.iterator(); iterator2.hasNext();)
            {
                Object c = iterator2.next();
                Iterator iterator5 = icfg.getReturnSitesOfCallAt(c).iterator();
                while(iterator5.hasNext()) 
                {
                    Object retSiteC = iterator5.next();
                    FlowFunction retFunction = flowFunctions.getReturnFlowFunction(c, methodThatNeedsSummary, n, retSiteC);
                    flowFunctionConstructionCount++;
                    Set targets = computeReturnFlowFunction(retFunction, d1, d2, c, Collections.singleton(zeroValue));
                    saveEdges(n, retSiteC, d2, targets, true);
                    Iterator iterator7 = targets.iterator();
                    while(iterator7.hasNext()) 
                    {
                        Object d5 = iterator7.next();
                        EdgeFunction f5 = edgeFunctions.getReturnEdgeFunction(c, icfg.getMethodOf(n), n, d2, retSiteC, d5);
                        propagateUnbalancedReturnFlow(retSiteC, d5, f.composeWith(f5), c);
                        unbalancedRetSites.add(retSiteC);
                    }
                }
            }

            if(callers.isEmpty())
            {
                FlowFunction retFunction = flowFunctions.getReturnFlowFunction(null, methodThatNeedsSummary, n, null);
                flowFunctionConstructionCount++;
                retFunction.computeTargets(d2);
            }
        }
    }

    protected void propagateUnbalancedReturnFlow(Object retSiteC, Object targetVal, EdgeFunction edgeFunction, Object relatedCallSite)
    {
        propagate(zeroValue, retSiteC, targetVal, edgeFunction, relatedCallSite, true);
    }

    protected Object restoreContextOnReturnedFact(Object callSite, Object d4, Object d5)
    {
        if(d5 instanceof LinkedNode)
            ((LinkedNode)d5).setCallingContext(d4);
        if(d5 instanceof JoinHandlingNode)
            ((JoinHandlingNode)d5).setCallingContext(d4);
        return d5;
    }

    protected Set computeReturnFlowFunction(FlowFunction retFunction, Object d1, Object d2, Object callSite, Set callerSideDs)
    {
        return retFunction.computeTargets(d2);
    }

    private void processNormalFlow(PathEdge edge)
    {
        Object d1 = edge.factAtSource();
        Object n = edge.getTarget();
        Object d2 = edge.factAtTarget();
        EdgeFunction f = jumpFunction(edge);
        for(Iterator iterator = icfg.getSuccsOf(n).iterator(); iterator.hasNext();)
        {
            Object m = iterator.next();
            FlowFunction flowFunction = flowFunctions.getNormalFlowFunction(n, m);
            flowFunctionConstructionCount++;
            Set res = computeNormalFlowFunction(flowFunction, d1, d2);
            saveEdges(n, m, d2, res, false);
            Iterator iterator1 = res.iterator();
            while(iterator1.hasNext()) 
            {
                Object d3 = iterator1.next();
                EdgeFunction fprime = f.composeWith(edgeFunctions.getNormalEdgeFunction(n, d2, m, d3));
                propagate(d1, m, d3, fprime, null, false);
            }
        }

    }

    protected Set computeNormalFlowFunction(FlowFunction flowFunction, Object d1, Object d2)
    {
        return flowFunction.computeTargets(d2);
    }

    protected void propagate(Object sourceVal, Object target, Object targetVal, EdgeFunction f, Object relatedCallSite, boolean isUnbalancedReturn)
    {
        EdgeFunction fPrime;
        boolean newFunction;
        synchronized(jumpFn)
        {
            EdgeFunction jumpFnE = (EdgeFunction)jumpFn.reverseLookup(target, targetVal).get(sourceVal);
            if(jumpFnE == null)
                jumpFnE = allTop;
            fPrime = jumpFnE.meetWith(f);
            newFunction = !fPrime.equalTo(jumpFnE);
            if(newFunction)
                jumpFn.addFunction(sourceVal, target, targetVal, fPrime);
        }
        if(newFunction)
        {
            PathEdge edge = new PathEdge(sourceVal, target, targetVal);
            scheduleEdgeProcessing(edge);
            if(targetVal != zeroValue)
                logger.trace("{} - EDGE: <{},{}> -> <{},{}> - {}", new Object[] {
                    getDebugName(), icfg.getMethodOf(target), sourceVal, target, targetVal, fPrime
                });
        }
    }

    private void computeValues()
    {
        logger.debug("Computing the final values for the edge functions");
        Map allSeeds = new LinkedHashMap(initialSeeds);
        Set seeds;
        for(Iterator iterator = unbalancedRetSites.iterator(); iterator.hasNext(); seeds.add(zeroValue))
        {
            Object unbalancedRetSite = iterator.next();
            seeds = (Set)allSeeds.get(unbalancedRetSite);
            if(seeds == null)
            {
                seeds = new LinkedHashSet();
                allSeeds.put(unbalancedRetSite, seeds);
            }
        }

        for(Iterator iterator1 = allSeeds.entrySet().iterator(); iterator1.hasNext();)
        {
            java.util.Map.Entry seed = (java.util.Map.Entry)iterator1.next();
            Object startPoint = seed.getKey();
            Iterator iterator2 = ((Set)seed.getValue()).iterator();
            while(iterator2.hasNext()) 
            {
                Object val = iterator2.next();
                setVal(startPoint, val, valueLattice.bottomElement());
                Pair superGraphNode = new Pair(startPoint, val);
                scheduleValueProcessing(new ValuePropagationTask(superGraphNode));
            }
        }

        logger.debug("Computed the final values of the edge functions");
        try
        {
            executor.awaitCompletion();
        }
        catch(InterruptedException e)
        {
            e.printStackTrace();
        }
        Set allNonCallStartNodes = icfg.allNonCallStartNodes();
        Object nonCallStartNodesArray[] = (Object[])new Object[allNonCallStartNodes.size()];
        int i = 0;
        for(Iterator iterator3 = allNonCallStartNodes.iterator(); iterator3.hasNext();)
        {
            Object n = iterator3.next();
            nonCallStartNodesArray[i] = n;
            i++;
        }

        for(int t = 0; t < numThreads; t++)
        {
            ValueComputationTask task = new ValueComputationTask(nonCallStartNodesArray, t);
            scheduleValueComputationTask(task);
        }

        try
        {
            executor.awaitCompletion();
        }
        catch(InterruptedException e)
        {
            e.printStackTrace();
        }
    }

    private void propagateValueAtStart(Pair nAndD, Object n)
    {
        Object d = nAndD.getO2();
        Object p = icfg.getMethodOf(n);
        Iterator iterator = icfg.getCallsFromWithin(p).iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Object c = iterator.next();
            synchronized(jumpFn)
            {
                Set entries = jumpFn.forwardLookup(d, c).entrySet();
                for(Iterator iterator1 = entries.iterator(); iterator1.hasNext();)
                {
                    java.util.Map.Entry dPAndFP = (java.util.Map.Entry)iterator1.next();
                    Object dPrime = dPAndFP.getKey();
                    EdgeFunction fPrime = (EdgeFunction)dPAndFP.getValue();
                    Object sP = n;
                    propagateValue(c, dPrime, fPrime.computeTarget(val(sP, d)));
                    flowFunctionApplicationCount++;
                }

            }
        } while(true);
    }

    private void propagateValueAtCall(Pair nAndD, Object n)
    {
        Object d = nAndD.getO2();
        for(Iterator iterator = icfg.getCalleesOfCallAt(n).iterator(); iterator.hasNext();)
        {
            Object q = iterator.next();
            FlowFunction callFlowFunction = flowFunctions.getCallFlowFunction(n, q);
            flowFunctionConstructionCount++;
            Iterator iterator1 = callFlowFunction.computeTargets(d).iterator();
            while(iterator1.hasNext()) 
            {
                Object dPrime = iterator1.next();
                EdgeFunction edgeFn = edgeFunctions.getCallEdgeFunction(n, d, q, dPrime);
                Iterator iterator2 = icfg.getStartPointsOf(q).iterator();
                while(iterator2.hasNext()) 
                {
                    Object startPoint = iterator2.next();
                    propagateValue(startPoint, dPrime, edgeFn.computeTarget(val(n, d)));
                    flowFunctionApplicationCount++;
                }
            }
        }

    }

    protected Object meetValueAt(Object unit, Object fact, Object curr, Object newVal)
    {
        return valueLattice.meet(curr, newVal);
    }

    private void propagateValue(Object nHashN, Object nHashD, Object v)
    {
        synchronized(val)
        {
            Object valNHash = val(nHashN, nHashD);
            Object vPrime = meetValueAt(nHashN, nHashD, valNHash, v);
            if(!vPrime.equals(valNHash))
            {
                setVal(nHashN, nHashD, vPrime);
                scheduleValueProcessing(new ValuePropagationTask(new Pair(nHashN, nHashD)));
            }
        }
    }

    private Object val(Object nHashN, Object nHashD)
    {
        Object l;
        synchronized(val)
        {
            l = val.get(nHashN, nHashD);
        }
        if(l == null)
            return valueLattice.topElement();
        else
            return l;
    }

    private void setVal(Object nHashN, Object nHashD, Object l)
    {
        synchronized(val)
        {
            if(l == valueLattice.topElement())
                val.remove(nHashN, nHashD);
            else
                val.put(nHashN, nHashD, l);
        }
        logger.debug("VALUE: {} {} {} {}", new Object[] {
            icfg.getMethodOf(nHashN), nHashN, nHashD, l
        });
    }

    private EdgeFunction jumpFunction(PathEdge edge)
    {
        JumpFunctions jumpfunctions = jumpFn;
        JVM INSTR monitorenter ;
        EdgeFunction function;
        function = (EdgeFunction)jumpFn.forwardLookup(edge.factAtSource(), edge.getTarget()).get(edge.factAtTarget());
        if(function == null)
            return allTop;
        function;
        jumpfunctions;
        JVM INSTR monitorexit ;
        return;
        Exception exception;
        exception;
        throw exception;
    }

    protected Set endSummary(Object sP, Object d3)
    {
        Table map = (Table)endSummary.get(sP, d3);
        if(map == null)
            return Collections.emptySet();
        else
            return map.cellSet();
    }

    private void addEndSummary(Object sP, Object d1, Object eP, Object d2, EdgeFunction f)
    {
        Table summaries = (Table)endSummary.get(sP, d1);
        if(summaries == null)
        {
            summaries = HashBasedTable.create();
            endSummary.put(sP, d1, summaries);
        }
        summaries.put(eP, d2, f);
    }

    protected Map incoming(Object d1, Object sP)
    {
        Table table = incoming;
        JVM INSTR monitorenter ;
        Map map;
        map = (Map)incoming.get(sP, d1);
        if(map == null)
            return Collections.emptyMap();
        map;
        table;
        JVM INSTR monitorexit ;
        return;
        Exception exception;
        exception;
        throw exception;
    }

    protected void addIncoming(Object sP, Object d3, Object n, Object d2)
    {
        synchronized(incoming)
        {
            Map summaries = (Map)incoming.get(sP, d3);
            if(summaries == null)
            {
                summaries = new LinkedHashMap();
                incoming.put(sP, d3, summaries);
            }
            Set set = (Set)summaries.get(n);
            if(set == null)
            {
                set = new LinkedHashSet();
                summaries.put(n, set);
            }
            set.add(d2);
        }
    }

    public Object resultAt(Object stmt, Object value)
    {
        return val.get(stmt, value);
    }

    public Map resultsAt(Object stmt)
    {
        return Maps.filterKeys(val.row(stmt), new Predicate() {

            public boolean apply(Object val)
            {
                return val != zeroValue;
            }

            final IDESolver this$0;

            
            {
                this.this$0 = IDESolver.this;
                super();
            }
        }
);
    }

    protected CountingThreadPoolExecutor getExecutor()
    {
        return new CountingThreadPoolExecutor(numThreads, 0x7fffffff, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue());
    }

    protected String getDebugName()
    {
        return "";
    }

    public void printStats()
    {
        if(logger.isDebugEnabled())
        {
            if(ffCache != null)
                ffCache.printStats();
            if(efCache != null)
                efCache.printStats();
        } else
        {
            logger.info("No statistics were collected, as DEBUG is disabled.");
        }
    }

    public static CacheBuilder DEFAULT_CACHE_BUILDER = CacheBuilder.newBuilder().concurrencyLevel(Runtime.getRuntime().availableProcessors()).initialCapacity(10000).softValues();
    protected static final Logger logger;
    protected Table computedIntraPEdges;
    protected Table computedInterPEdges;
    public static boolean DEBUG;
    protected CountingThreadPoolExecutor executor;
    protected int numThreads;
    protected final JumpFunctions jumpFn;
    protected final InterproceduralCFG icfg;
    protected final Table endSummary;
    protected final Table incoming;
    protected final Set unbalancedRetSites;
    protected final FlowFunctions flowFunctions;
    protected final EdgeFunctions edgeFunctions;
    protected final Map initialSeeds;
    protected final MeetLattice valueLattice;
    protected final EdgeFunction allTop;
    protected final Table val;
    public long flowFunctionApplicationCount;
    public long flowFunctionConstructionCount;
    public long propagationCount;
    public long durationFlowFunctionConstruction;
    public long durationFlowFunctionApplication;
    protected final Object zeroValue;
    protected final FlowFunctionCache ffCache;
    protected final EdgeFunctionCache efCache;
    protected final boolean followReturnsPastSeeds;
    protected final boolean computeValues;
    private boolean recordEdges;

    static 
    {
        logger = LoggerFactory.getLogger(heros/solver/IDESolver);
        DEBUG = logger.isDebugEnabled();
    }






}
