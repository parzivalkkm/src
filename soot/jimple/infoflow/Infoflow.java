// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Infoflow.java

package soot.jimple.infoflow;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.Body;
import soot.G;
import soot.MethodOrMethodContext;
import soot.PackManager;
import soot.PatchingChain;
import soot.PointsToAnalysis;
import soot.Scene;
import soot.SootClass;
import soot.SootMethod;
import soot.Unit;
import soot.UnitPatchingChain;
import soot.jimple.Stmt;
import soot.jimple.infoflow.aliasing.Aliasing;
import soot.jimple.infoflow.aliasing.FlowSensitiveAliasStrategy;
import soot.jimple.infoflow.aliasing.IAliasingStrategy;
import soot.jimple.infoflow.aliasing.LazyAliasingStrategy;
import soot.jimple.infoflow.aliasing.NullAliasStrategy;
import soot.jimple.infoflow.aliasing.PtsBasedAliasStrategy;
import soot.jimple.infoflow.cfg.BiDirICFGFactory;
import soot.jimple.infoflow.codeOptimization.DeadCodeEliminator;
import soot.jimple.infoflow.codeOptimization.ICodeOptimizer;
import soot.jimple.infoflow.data.Abstraction;
import soot.jimple.infoflow.data.AbstractionAtSink;
import soot.jimple.infoflow.data.AccessPath;
import soot.jimple.infoflow.data.AccessPathFactory;
import soot.jimple.infoflow.data.FlowDroidMemoryManager;
import soot.jimple.infoflow.data.pathBuilders.DefaultPathBuilderFactory;
import soot.jimple.infoflow.data.pathBuilders.IAbstractionPathBuilder;
import soot.jimple.infoflow.data.pathBuilders.IPathBuilderFactory;
import soot.jimple.infoflow.entryPointCreators.IEntryPointCreator;
import soot.jimple.infoflow.globalTaints.GlobalTaintManager;
import soot.jimple.infoflow.handlers.PostAnalysisHandler;
import soot.jimple.infoflow.handlers.ResultsAvailableHandler;
import soot.jimple.infoflow.handlers.ResultsAvailableHandler2;
import soot.jimple.infoflow.handlers.TaintPropagationHandler;
import soot.jimple.infoflow.ipc.IIPCManager;
import soot.jimple.infoflow.memory.FlowDroidMemoryWatcher;
import soot.jimple.infoflow.memory.FlowDroidTimeoutWatcher;
import soot.jimple.infoflow.memory.IMemoryBoundedSolver;
import soot.jimple.infoflow.memory.ISolverTerminationReason;
import soot.jimple.infoflow.memory.reasons.AbortRequestedReason;
import soot.jimple.infoflow.memory.reasons.OutOfMemoryReason;
import soot.jimple.infoflow.memory.reasons.TimeoutReason;
import soot.jimple.infoflow.nativeCallHandler.INativeCallHandler;
import soot.jimple.infoflow.problems.AbstractInfoflowProblem;
import soot.jimple.infoflow.problems.BackwardsInfoflowProblem;
import soot.jimple.infoflow.problems.InfoflowProblem;
import soot.jimple.infoflow.problems.TaintPropagationResults;
import soot.jimple.infoflow.problems.rules.DefaultPropagationRuleManagerFactory;
import soot.jimple.infoflow.problems.rules.IPropagationRuleManagerFactory;
import soot.jimple.infoflow.results.InfoflowPerformanceData;
import soot.jimple.infoflow.results.InfoflowResults;
import soot.jimple.infoflow.results.ResultSinkInfo;
import soot.jimple.infoflow.results.ResultSourceInfo;
import soot.jimple.infoflow.solver.IInfoflowSolver;
import soot.jimple.infoflow.solver.PredecessorShorteningMode;
import soot.jimple.infoflow.solver.SolverPeerGroup;
import soot.jimple.infoflow.solver.cfg.BackwardsInfoflowCFG;
import soot.jimple.infoflow.solver.cfg.IInfoflowCFG;
import soot.jimple.infoflow.solver.executors.InterruptableExecutor;
import soot.jimple.infoflow.solver.fastSolver.InfoflowSolver;
import soot.jimple.infoflow.solver.gcSolver.GCSolverPeerGroup;
import soot.jimple.infoflow.solver.memory.DefaultMemoryManagerFactory;
import soot.jimple.infoflow.solver.memory.IMemoryManager;
import soot.jimple.infoflow.solver.memory.IMemoryManagerFactory;
import soot.jimple.infoflow.sourcesSinks.manager.IOneSourceAtATimeManager;
import soot.jimple.infoflow.sourcesSinks.manager.ISourceSinkManager;
import soot.jimple.infoflow.taintWrappers.ITaintPropagationWrapper;
import soot.jimple.infoflow.threading.DefaultExecutorFactory;
import soot.jimple.infoflow.threading.IExecutorFactory;
import soot.jimple.infoflow.util.SootMethodRepresentationParser;
import soot.jimple.infoflow.util.SystemClassHandler;
import soot.jimple.toolkits.callgraph.CallGraph;
import soot.jimple.toolkits.callgraph.ReachableMethods;
import soot.jimple.toolkits.pointer.DumbPointerAnalysis;
import soot.options.Options;
import soot.util.MultiMap;

// Referenced classes of package soot.jimple.infoflow:
//            AbstractInfoflow, InfoflowManager, InfoflowConfiguration

public class Infoflow extends AbstractInfoflow
{

    public Infoflow()
    {
        logger = LoggerFactory.getLogger(getClass());
        results = null;
        onResultsAvailable = new HashSet();
        taintPropagationHandler = null;
        backwardsPropagationHandler = null;
        memoryManagerFactory = new DefaultMemoryManagerFactory();
        executorFactory = new DefaultExecutorFactory();
        ruleManagerFactory = new DefaultPropagationRuleManagerFactory();
        memoryWatcher = null;
        collectedSources = null;
        collectedSinks = null;
        dummyMainMethod = null;
        additionalEntryPointMethods = null;
    }

    public Infoflow(String androidPath, boolean forceAndroidJar)
    {
        super(null, androidPath, forceAndroidJar);
        logger = LoggerFactory.getLogger(getClass());
        results = null;
        onResultsAvailable = new HashSet();
        taintPropagationHandler = null;
        backwardsPropagationHandler = null;
        memoryManagerFactory = new DefaultMemoryManagerFactory();
        executorFactory = new DefaultExecutorFactory();
        ruleManagerFactory = new DefaultPropagationRuleManagerFactory();
        memoryWatcher = null;
        collectedSources = null;
        collectedSinks = null;
        dummyMainMethod = null;
        additionalEntryPointMethods = null;
    }

    public Infoflow(String androidPath, boolean forceAndroidJar, BiDirICFGFactory icfgFactory)
    {
        super(icfgFactory, androidPath, forceAndroidJar);
        logger = LoggerFactory.getLogger(getClass());
        results = null;
        onResultsAvailable = new HashSet();
        taintPropagationHandler = null;
        backwardsPropagationHandler = null;
        memoryManagerFactory = new DefaultMemoryManagerFactory();
        executorFactory = new DefaultExecutorFactory();
        ruleManagerFactory = new DefaultPropagationRuleManagerFactory();
        memoryWatcher = null;
        collectedSources = null;
        collectedSinks = null;
        dummyMainMethod = null;
        additionalEntryPointMethods = null;
    }

    public void computeInfoflow(String appPath, String libPath, IEntryPointCreator entryPointCreator, ISourceSinkManager sourcesSinks)
    {
        if(sourcesSinks == null)
        {
            logger.error("Sources are empty!");
            return;
        }
        if(config.getSootIntegrationMode() != InfoflowConfiguration.SootIntegrationMode.UseExistingInstance)
            initializeSoot(appPath, libPath, entryPointCreator.getRequiredClasses());
        dummyMainMethod = entryPointCreator.createDummyMain();
        additionalEntryPointMethods = entryPointCreator.getAdditionalMethods();
        Scene.v().setEntryPoints(Collections.singletonList(dummyMainMethod));
        runAnalysis(sourcesSinks, null);
    }

    public void computeInfoflow(String appPath, String libPath, String entryPoint, ISourceSinkManager sourcesSinks)
    {
        if(sourcesSinks == null)
        {
            logger.error("Sources are empty!");
            return;
        }
        initializeSoot(appPath, libPath, SootMethodRepresentationParser.v().parseClassNames(Collections.singletonList(entryPoint), false).keySet(), entryPoint);
        if(!Scene.v().containsMethod(entryPoint))
        {
            logger.error((new StringBuilder()).append("Entry point not found: ").append(entryPoint).toString());
            return;
        }
        SootMethod ep = Scene.v().getMethod(entryPoint);
        if(ep.isConcrete())
        {
            ep.retrieveActiveBody();
        } else
        {
            logger.debug((new StringBuilder()).append("Skipping non-concrete method ").append(ep).toString());
            return;
        }
        dummyMainMethod = null;
        Scene.v().setEntryPoints(Collections.singletonList(ep));
        Options.v().set_main_class(ep.getDeclaringClass().getName());
        Set seeds = Collections.emptySet();
        if(entryPoint != null && !entryPoint.isEmpty())
            seeds = Collections.singleton(entryPoint);
        ipcManager.updateJimpleForICC();
        runAnalysis(sourcesSinks, seeds);
    }

    private void releaseCallgraph()
    {
        Scene.v().releaseCallGraph();
        Scene.v().releasePointsToAnalysis();
        Scene.v().releaseReachableMethods();
        G.v().resetSpark();
    }

    protected void runAnalysis(ISourceSinkManager sourcesSinks)
    {
        runAnalysis(sourcesSinks, null);
    }

    private void runAnalysis(ISourceSinkManager sourcesSinks, Set additionalSeeds)
    {
        InfoflowPerformanceData performanceData = createPerformanceDataClass();
        try
        {
            results = new InfoflowResults();
            results.setPerformanceData(performanceData);
            checkAndFixConfiguration();
            config.printSummary();
            if(memoryWatcher != null)
            {
                memoryWatcher.clearSolvers();
                memoryWatcher = null;
            }
            memoryWatcher = new FlowDroidMemoryWatcher(results, config.getMemoryThreshold());
            Abstraction.initialize(config);
            long beforeCallgraph = System.nanoTime();
            constructCallgraph();
            performanceData.setCallgraphConstructionSeconds((int)Math.round((double)(System.nanoTime() - beforeCallgraph) / 1000000000D));
            logger.info(String.format("Callgraph construction took %d seconds", new Object[] {
                Integer.valueOf(performanceData.getCallgraphConstructionSeconds())
            }));
            if(sourcesSinks != null)
                sourcesSinks.initialize();
            if(config.getCodeEliminationMode() != InfoflowConfiguration.CodeEliminationMode.NoCodeElimination)
            {
                long currentMillis = System.nanoTime();
                eliminateDeadCode(sourcesSinks);
                logger.info((new StringBuilder()).append("Dead code elimination took ").append((double)(System.nanoTime() - currentMillis) / 1000000000D).append(" seconds").toString());
            }
            if(config.getEnableReflection())
            {
                releaseCallgraph();
                constructCallgraph();
            }
            if(config.getCallgraphAlgorithm() != InfoflowConfiguration.CallgraphAlgorithm.OnDemand)
                logger.info("Callgraph has {} edges", Integer.valueOf(Scene.v().getCallGraph().size()));
            IInfoflowCFG iCfg = icfgFactory.buildBiDirICFG(config.getCallgraphAlgorithm(), config.getEnableExceptionTracking());
            if(config.isTaintAnalysisEnabled())
                runTaintAnalysis(sourcesSinks, additionalSeeds, iCfg, performanceData);
            performanceData.setTotalRuntimeSeconds((int)Math.round((double)(System.nanoTime() - beforeCallgraph) / 1000000000D));
            performanceData.updateMaxMemoryConsumption(getUsedMemory());
            logger.info(String.format("Data flow solver took %d seconds. Maximum memory consumption: %d MB", new Object[] {
                Integer.valueOf(performanceData.getTotalRuntimeSeconds()), Integer.valueOf(performanceData.getMaxMemoryConsumption())
            }));
            ResultsAvailableHandler handler;
            for(Iterator iterator = onResultsAvailable.iterator(); iterator.hasNext(); handler.onResultsAvailable(iCfg, results))
                handler = (ResultsAvailableHandler)iterator.next();

            if(config.getWriteOutputFiles())
                PackManager.v().writeOutput();
        }
        catch(Exception ex)
        {
            StringWriter stacktrace = new StringWriter();
            PrintWriter pw = new PrintWriter(stacktrace);
            ex.printStackTrace(pw);
            results.addException((new StringBuilder()).append(ex.getClass().getName()).append(": ").append(ex.getMessage()).append("\n").append(stacktrace.toString()).toString());
            logger.error("Exception during data flow analysis", ex);
            if(throwExceptions)
                throw ex;
        }
    }

    private void runTaintAnalysis(ISourceSinkManager sourcesSinks, Set additionalSeeds, IInfoflowCFG iCfg, InfoflowPerformanceData performanceData)
    {
        IOneSourceAtATimeManager oneSourceAtATime;
        boolean hasMoreSources;
        logger.info("Starting Taint Analysis");
        if(pathBuilderFactory == null)
            pathBuilderFactory = new DefaultPathBuilderFactory(config.getPathConfiguration());
        oneSourceAtATime = !config.getOneSourceAtATime() || sourcesSinks == null || !(sourcesSinks instanceof IOneSourceAtATimeManager) ? null : (IOneSourceAtATimeManager)sourcesSinks;
        if(oneSourceAtATime != null)
            oneSourceAtATime.resetCurrentSource();
        hasMoreSources = oneSourceAtATime == null || oneSourceAtATime.hasNextSource();
_L2:
        int numThreads;
        InterruptableExecutor executor;
        IAliasingStrategy aliasingStrategy;
        IInfoflowSolver backwardSolver;
        InfoflowProblem forwardProblem;
        IInfoflowSolver forwardSolver;
        FlowDroidTimeoutWatcher timeoutWatcher;
        FlowDroidTimeoutWatcher pathTimeoutWatcher;
        InterruptableExecutor resultExecutor;
        long beforePathReconstruction;
        if(!hasMoreSources)
            break; /* Loop/switch isn't completed */
        if(oneSourceAtATime != null)
            oneSourceAtATime.nextSource();
        numThreads = Runtime.getRuntime().availableProcessors();
        executor = executorFactory.createExecutor(numThreads, true, config);
        executor.setThreadFactory(new ThreadFactory() {

            public Thread newThread(Runnable r)
            {
                Thread thrIFDS = new Thread(r);
                thrIFDS.setDaemon(true);
                thrIFDS.setName("FlowDroid");
                return thrIFDS;
            }

            final Infoflow this$0;

            
            {
                this.this$0 = Infoflow.this;
                super();
            }
        }
);
        IMemoryManager memoryManager = createMemoryManager();
        Set solvers = new HashSet();
        GlobalTaintManager globalTaintManager = new GlobalTaintManager(solvers);
        manager = initializeInfoflowManager(sourcesSinks, iCfg, globalTaintManager);
        solverPeerGroup = new GCSolverPeerGroup();
        Abstraction zeroValue = null;
        aliasingStrategy = createAliasAnalysis(sourcesSinks, iCfg, executor, memoryManager);
        backwardSolver = aliasingStrategy.getSolver();
        if(backwardSolver != null)
        {
            zeroValue = backwardSolver.getTabulationProblem().createZeroValue();
            solvers.add(backwardSolver);
        }
        Aliasing aliasing = createAliasController(aliasingStrategy);
        if(dummyMainMethod != null)
            aliasing.excludeMethodFromMustAlias(dummyMainMethod);
        manager.setAliasing(aliasing);
        forwardProblem = new InfoflowProblem(manager, zeroValue, ruleManagerFactory);
        forwardSolver = createForwardSolver(executor, forwardProblem);
        manager.setForwardSolver(forwardSolver);
        if(aliasingStrategy.getSolver() != null)
            aliasingStrategy.getSolver().getTabulationProblem().getManager().setForwardSolver(forwardSolver);
        solvers.add(forwardSolver);
        memoryWatcher.addSolver((IMemoryBoundedSolver)forwardSolver);
        forwardSolver.setMemoryManager(memoryManager);
        forwardProblem.setTaintPropagationHandler(taintPropagationHandler);
        forwardProblem.setTaintWrapper(taintWrapper);
        if(nativeCallHandler != null)
            forwardProblem.setNativeCallHandler(nativeCallHandler);
        if(aliasingStrategy.getSolver() != null)
            aliasingStrategy.getSolver().getTabulationProblem().setActivationUnitsToCallSites(forwardProblem);
        timeoutWatcher = null;
        pathTimeoutWatcher = null;
        if(config.getDataFlowTimeout() > 0L)
        {
            timeoutWatcher = new FlowDroidTimeoutWatcher(config.getDataFlowTimeout(), results);
            timeoutWatcher.addSolver((IMemoryBoundedSolver)forwardSolver);
            if(aliasingStrategy.getSolver() != null)
                timeoutWatcher.addSolver((IMemoryBoundedSolver)aliasingStrategy.getSolver());
            timeoutWatcher.start();
        }
        resultExecutor = null;
        beforePathReconstruction = 0L;
        int sinkCount;
        if(config.getFlowSensitiveAliasing() && !aliasingStrategy.isFlowSensitive())
            logger.warn("Trying to use a flow-sensitive aliasing with an aliasing strategy that does not support this feature");
        if(config.getFlowSensitiveAliasing() && config.getSolverConfiguration().getMaxJoinPointAbstractions() > 0)
            logger.warn("Running with limited join point abstractions can break context-sensitive path builders");
        sinkCount = 0;
        logger.info("Looking for sources and sinks...");
        for(Iterator iterator3 = getMethodsForSeeds(iCfg).iterator(); iterator3.hasNext();)
        {
            SootMethod sm = (SootMethod)iterator3.next();
            sinkCount += scanMethodForSourcesSinks(sourcesSinks, forwardProblem, sm);
        }

        if(additionalSeeds != null)
        {
            for(Iterator iterator4 = additionalSeeds.iterator(); iterator4.hasNext();)
            {
                String meth = (String)iterator4.next();
                SootMethod m = Scene.v().getMethod(meth);
                if(!m.hasActiveBody())
                    logger.warn("Seed method {} has no active body", m);
                else
                    forwardProblem.addInitialSeeds(m.getActiveBody().getUnits().getFirst(), Collections.singleton(forwardProblem.zeroValue()));
            }

        }
        if(forwardProblem.hasInitialSeeds())
            break MISSING_BLOCK_LABEL_891;
        logger.error("No sources found, aborting analysis");
        if(resultExecutor != null)
            resultExecutor.shutdown();
        if(timeoutWatcher != null)
            timeoutWatcher.stop();
        if(pathTimeoutWatcher != null)
            pathTimeoutWatcher.stop();
        if(aliasingStrategy != null)
        {
            IInfoflowSolver solver = aliasingStrategy.getSolver();
            if(solver != null)
                solver.terminate();
        }
        hasMoreSources = oneSourceAtATime != null && oneSourceAtATime.hasNextSource();
        memoryWatcher.close();
        forwardProblem = null;
        forwardSolver = null;
        if(manager != null)
            manager.cleanup();
        manager = null;
        continue; /* Loop/switch isn't completed */
        if(sinkCount != 0)
            break MISSING_BLOCK_LABEL_1020;
        logger.error("No sinks found, aborting analysis");
        if(resultExecutor != null)
            resultExecutor.shutdown();
        if(timeoutWatcher != null)
            timeoutWatcher.stop();
        if(pathTimeoutWatcher != null)
            pathTimeoutWatcher.stop();
        if(aliasingStrategy != null)
        {
            IInfoflowSolver solver = aliasingStrategy.getSolver();
            if(solver != null)
                solver.terminate();
        }
        hasMoreSources = oneSourceAtATime != null && oneSourceAtATime.hasNextSource();
        memoryWatcher.close();
        forwardProblem = null;
        forwardSolver = null;
        if(manager != null)
            manager.cleanup();
        manager = null;
        continue; /* Loop/switch isn't completed */
        logger.info("Source lookup done, found {} sources and {} sinks.", Integer.valueOf(forwardProblem.getInitialSeeds().size()), Integer.valueOf(sinkCount));
        performanceData.setSourceCount(forwardProblem.getInitialSeeds().size());
        performanceData.setSinkCount(sinkCount);
        if(taintWrapper != null)
            taintWrapper.initialize(manager);
        if(nativeCallHandler != null)
            nativeCallHandler.initialize(manager);
        TaintPropagationResults propagationResults = forwardProblem.getResults();
        resultExecutor = executorFactory.createExecutor(numThreads, false, config);
        resultExecutor.setThreadFactory(new ThreadFactory() {

            public Thread newThread(Runnable r)
            {
                Thread thrPath = new Thread(r);
                thrPath.setDaemon(true);
                thrPath.setName("FlowDroid Path Reconstruction");
                return thrPath;
            }

            final Infoflow this$0;

            
            {
                this.this$0 = Infoflow.this;
                super();
            }
        }
);
        IAbstractionPathBuilder builder = createPathBuilder(resultExecutor);
        if(config.getIncrementalResultReporting())
            initializeIncrementalResultReporting(propagationResults, builder);
        if(performanceData.getTaintPropagationSeconds() < 0)
            performanceData.setTaintPropagationSeconds(0);
        long beforeTaintPropagation = System.nanoTime();
        onBeforeTaintPropagation(forwardSolver, backwardSolver);
        forwardSolver.solve();
        for(int terminateTries = 0; terminateTries < 10 && (executor.getActiveCount() != 0 || !executor.isTerminated());)
        {
            terminateTries++;
            try
            {
                Thread.sleep(500L);
            }
            catch(InterruptedException e)
            {
                logger.error("Could not wait for executor termination", e);
            }
        }

        if(executor.getActiveCount() != 0 || !executor.isTerminated())
            logger.error("Executor did not terminate gracefully");
        if(executor.getException() != null)
            throw new RuntimeException("An exception has occurred in an executor", executor.getException());
        performanceData.updateMaxMemoryConsumption(getUsedMemory());
        int taintPropagationSeconds = (int)Math.round((double)(System.nanoTime() - beforeTaintPropagation) / 1000000000D);
        performanceData.addTaintPropagationSeconds(taintPropagationSeconds);
        performanceData.addEdgePropagationCount(forwardSolver.getPropagationCount());
        if(backwardSolver != null)
            performanceData.addEdgePropagationCount(backwardSolver.getPropagationCount());
        if(taintWrapper != null)
        {
            logger.info((new StringBuilder()).append("Taint wrapper hits: ").append(taintWrapper.getWrapperHits()).toString());
            logger.info((new StringBuilder()).append("Taint wrapper misses: ").append(taintWrapper.getWrapperMisses()).toString());
        }
        onTaintPropagationCompleted(forwardSolver, backwardSolver);
        Set res = propagationResults.getResults();
        propagationResults = null;
        removeEntailedAbstractions(res);
        if(nativeCallHandler != null)
            nativeCallHandler.shutdown();
        logger.info("IFDS problem with {} forward and {} backward edges solved in {} seconds, processing {} results...", new Object[] {
            Long.valueOf(forwardSolver.getPropagationCount()), Long.valueOf(aliasingStrategy.getSolver() != null ? aliasingStrategy.getSolver().getPropagationCount() : 0L), Integer.valueOf(taintPropagationSeconds), Integer.valueOf(res != null ? res.size() : 0)
        });
        ISolverTerminationReason reason = ((IMemoryBoundedSolver)forwardSolver).getTerminationReason();
        if(reason != null)
            if(reason instanceof OutOfMemoryReason)
                results.setTerminationState(results.getTerminationState() | 2);
            else
            if(reason instanceof TimeoutReason)
                results.setTerminationState(results.getTerminationState() | 1);
        performanceData.updateMaxMemoryConsumption(getUsedMemory());
        logger.info(String.format("Current memory consumption: %d MB", new Object[] {
            Integer.valueOf(getUsedMemory())
        }));
        if(timeoutWatcher != null)
            timeoutWatcher.stop();
        memoryWatcher.removeSolver((IMemoryBoundedSolver)forwardSolver);
        forwardSolver.cleanup();
        forwardSolver = null;
        forwardProblem = null;
        solverPeerGroup = null;
        Aliasing aliasing = null;
        if(aliasingStrategy.getSolver() != null)
        {
            aliasingStrategy.getSolver().terminate();
            memoryWatcher.removeSolver((IMemoryBoundedSolver)aliasingStrategy.getSolver());
        }
        aliasingStrategy.cleanup();
        aliasingStrategy = null;
        if(config.getIncrementalResultReporting())
            res = null;
        iCfg.purge();
        if(manager != null)
            manager.cleanup();
        manager = null;
        Runtime.getRuntime().gc();
        performanceData.updateMaxMemoryConsumption(getUsedMemory());
        logger.info(String.format("Memory consumption after cleanup: %d MB", new Object[] {
            Integer.valueOf(getUsedMemory())
        }));
        if(config.getPathConfiguration().getPathReconstructionTimeout() > 0L)
        {
            pathTimeoutWatcher = new FlowDroidTimeoutWatcher(config.getPathConfiguration().getPathReconstructionTimeout(), results);
            pathTimeoutWatcher.addSolver(builder);
            pathTimeoutWatcher.start();
        }
        beforePathReconstruction = System.nanoTime();
        if(config.getIncrementalResultReporting())
        {
            builder.runIncrementalPathCompuation();
            try
            {
                resultExecutor.awaitCompletion();
            }
            catch(InterruptedException e)
            {
                logger.error("Could not wait for executor termination", e);
            }
        } else
        {
            memoryWatcher.addSolver(builder);
            builder.computeTaintPaths(res);
            res = null;
            try
            {
                long pathTimeout = config.getPathConfiguration().getPathReconstructionTimeout();
                if(pathTimeout > 0L)
                    resultExecutor.awaitCompletion(pathTimeout + 20L, TimeUnit.SECONDS);
                else
                    resultExecutor.awaitCompletion();
            }
            catch(InterruptedException e)
            {
                logger.error("Could not wait for executor termination", e);
            }
            e = builder.getTerminationReason();
            if(e != null)
                if(e instanceof OutOfMemoryReason)
                    results.setTerminationState(results.getTerminationState() | 8);
                else
                if(e instanceof TimeoutReason)
                    results.setTerminationState(results.getTerminationState() | 4);
            results.addAll(builder.getResults());
        }
        resultExecutor.shutdown();
        if(builder.isKilled())
            logger.warn("Path reconstruction aborted. The reported results may be incomplete. You might want to try again with sequential path processing enabled.");
        if(resultExecutor != null)
            resultExecutor.shutdown();
        if(timeoutWatcher != null)
            timeoutWatcher.stop();
        if(pathTimeoutWatcher != null)
            pathTimeoutWatcher.stop();
        if(aliasingStrategy != null)
        {
            IInfoflowSolver solver = aliasingStrategy.getSolver();
            if(solver != null)
                solver.terminate();
        }
        hasMoreSources = oneSourceAtATime != null && oneSourceAtATime.hasNextSource();
        memoryWatcher.close();
        forwardProblem = null;
        forwardSolver = null;
        if(manager != null)
            manager.cleanup();
        manager = null;
        break MISSING_BLOCK_LABEL_2383;
        Exception exception;
        exception;
        if(resultExecutor != null)
            resultExecutor.shutdown();
        if(timeoutWatcher != null)
            timeoutWatcher.stop();
        if(pathTimeoutWatcher != null)
            pathTimeoutWatcher.stop();
        if(aliasingStrategy != null)
        {
            IInfoflowSolver solver = aliasingStrategy.getSolver();
            if(solver != null)
                solver.terminate();
        }
        hasMoreSources = oneSourceAtATime != null && oneSourceAtATime.hasNextSource();
        memoryWatcher.close();
        forwardProblem = null;
        forwardSolver = null;
        if(manager != null)
            manager.cleanup();
        manager = null;
        throw exception;
        Runtime.getRuntime().gc();
        performanceData.updateMaxMemoryConsumption(getUsedMemory());
        performanceData.setPathReconstructionSeconds((int)Math.round((double)(System.nanoTime() - beforePathReconstruction) / 1000000000D));
        logger.info(String.format("Memory consumption after path building: %d MB", new Object[] {
            Integer.valueOf(getUsedMemory())
        }));
        logger.info(String.format("Path reconstruction took %d seconds", new Object[] {
            Integer.valueOf(performanceData.getPathReconstructionSeconds())
        }));
        if(true) goto _L2; else goto _L1
_L1:
        for(Iterator iterator = postProcessors.iterator(); iterator.hasNext();)
        {
            PostAnalysisHandler handler = (PostAnalysisHandler)iterator.next();
            results = handler.onResultsAvailable(results, iCfg);
        }

        if(results == null || results.isEmpty())
            logger.warn("No results found.");
        else
        if(logger.isInfoEnabled())
        {
            for(Iterator iterator1 = results.getResults().keySet().iterator(); iterator1.hasNext();)
            {
                ResultSinkInfo sink = (ResultSinkInfo)iterator1.next();
                logger.info("The sink {} in method {} was called with values from the following sources:", sink, ((SootMethod)iCfg.getMethodOf(sink.getStmt())).getSignature());
                Iterator iterator2 = results.getResults().get(sink).iterator();
                while(iterator2.hasNext()) 
                {
                    ResultSourceInfo source = (ResultSourceInfo)iterator2.next();
                    logger.info("- {} in method {}", source, ((SootMethod)iCfg.getMethodOf(source.getStmt())).getSignature());
                    if(source.getPath() != null)
                    {
                        logger.info("\ton Path: ");
                        Stmt astmt[] = source.getPath();
                        int i = astmt.length;
                        int j = 0;
                        while(j < i) 
                        {
                            Unit p = astmt[j];
                            logger.info((new StringBuilder()).append("\t -> ").append(iCfg.getMethodOf(p)).toString());
                            logger.info((new StringBuilder()).append("\t\t -> ").append(p).toString());
                            j++;
                        }
                    }
                }
            }

        }
        return;
    }

    protected IAbstractionPathBuilder createPathBuilder(InterruptableExecutor executor)
    {
        return pathBuilderFactory.createPathBuilder(manager, executor);
    }

    protected InfoflowPerformanceData createPerformanceDataClass()
    {
        return new InfoflowPerformanceData();
    }

    protected Aliasing createAliasController(IAliasingStrategy aliasingStrategy)
    {
        return new Aliasing(aliasingStrategy, manager);
    }

    protected void onBeforeTaintPropagation(IInfoflowSolver iinfoflowsolver, IInfoflowSolver iinfoflowsolver1)
    {
    }

    protected void onTaintPropagationCompleted(IInfoflowSolver iinfoflowsolver, IInfoflowSolver iinfoflowsolver1)
    {
    }

    protected InfoflowManager initializeInfoflowManager(ISourceSinkManager sourcesSinks, IInfoflowCFG iCfg, GlobalTaintManager globalTaintManager)
    {
        return new InfoflowManager(config, null, iCfg, sourcesSinks, taintWrapper, hierarchy, new AccessPathFactory(config), globalTaintManager);
    }

    private void initializeIncrementalResultReporting(TaintPropagationResults propagationResults, final IAbstractionPathBuilder builder)
    {
        memoryWatcher.addSolver(builder);
        results = new InfoflowResults();
        propagationResults.addResultAvailableHandler(new soot.jimple.infoflow.problems.TaintPropagationResults.OnTaintPropagationResultAdded() {

            public boolean onResultAvailable(AbstractionAtSink abs)
            {
                builder.addResultAvailableHandler(new soot.jimple.infoflow.data.pathBuilders.IAbstractionPathBuilder.OnPathBuilderResultAvailable() {

                    public void onResultAvailable(ResultSourceInfo source, ResultSinkInfo sink)
                    {
                        Iterator iterator = onResultsAvailable.iterator();
                        do
                        {
                            if(!iterator.hasNext())
                                break;
                            ResultsAvailableHandler handler = (ResultsAvailableHandler)iterator.next();
                            if(handler instanceof ResultsAvailableHandler2)
                            {
                                ResultsAvailableHandler2 handler2 = (ResultsAvailableHandler2)handler;
                                handler2.onSingleResultAvailable(source, sink);
                            }
                        } while(true);
                        results.addResult(sink, source);
                    }

                    final _cls3 this$1;

                    
                    {
                        this.this$1 = _cls3.this;
                        super();
                    }
                }
);
                builder.computeTaintPaths(Collections.singleton(abs));
                return true;
            }

            final IAbstractionPathBuilder val$builder;
            final Infoflow this$0;

            
            {
                this.this$0 = Infoflow.this;
                builder = iabstractionpathbuilder;
                super();
            }
        }
);
    }

    private void checkAndFixConfiguration()
    {
        InfoflowConfiguration.AccessPathConfiguration accessPathConfig = config.getAccessPathConfiguration();
        if(config.getStaticFieldTrackingMode() != InfoflowConfiguration.StaticFieldTrackingMode.None && accessPathConfig.getAccessPathLength() == 0)
            throw new RuntimeException("Static field tracking must be disabled if the access path length is zero");
        if(config.getSolverConfiguration().getDataFlowSolver() == InfoflowConfiguration.DataFlowSolver.FlowInsensitive)
        {
            config.setFlowSensitiveAliasing(false);
            config.setEnableTypeChecking(false);
            logger.warn("Disabled flow-sensitive aliasing because we are running with a flow-insensitive data flow solver");
        }
    }

    private void removeEntailedAbstractions(Set res)
    {
        Iterator absAtSinkIt = res.iterator();
label0:
        do
        {
            if(!absAtSinkIt.hasNext())
                break;
            AbstractionAtSink curAbs = (AbstractionAtSink)absAtSinkIt.next();
            Iterator iterator = res.iterator();
            AbstractionAtSink checkAbs;
            do
            {
                if(!iterator.hasNext())
                    continue label0;
                checkAbs = (AbstractionAtSink)iterator.next();
            } while(checkAbs == curAbs || checkAbs.getSinkStmt() != curAbs.getSinkStmt() || checkAbs.getAbstraction().isImplicit() != curAbs.getAbstraction().isImplicit() || checkAbs.getAbstraction().getSourceContext() != curAbs.getAbstraction().getSourceContext() || !checkAbs.getAbstraction().getAccessPath().entails(curAbs.getAbstraction().getAccessPath()));
            absAtSinkIt.remove();
        } while(true);
    }

    private IAliasingStrategy createAliasAnalysis(ISourceSinkManager sourcesSinks, IInfoflowCFG iCfg, InterruptableExecutor executor, IMemoryManager memoryManager)
    {
        IInfoflowSolver backSolver = null;
        BackwardsInfoflowProblem backProblem = null;
        InfoflowManager backwardsManager = null;
        static class _cls4
        {

            static final int $SwitchMap$soot$jimple$infoflow$InfoflowConfiguration$AliasingAlgorithm[];
            static final int $SwitchMap$soot$jimple$infoflow$InfoflowConfiguration$PathReconstructionMode[];
            static final int $SwitchMap$soot$jimple$infoflow$InfoflowConfiguration$DataFlowSolver[];

            static 
            {
                $SwitchMap$soot$jimple$infoflow$InfoflowConfiguration$DataFlowSolver = new int[InfoflowConfiguration.DataFlowSolver.values().length];
                try
                {
                    $SwitchMap$soot$jimple$infoflow$InfoflowConfiguration$DataFlowSolver[InfoflowConfiguration.DataFlowSolver.ContextFlowSensitive.ordinal()] = 1;
                }
                catch(NoSuchFieldError nosuchfielderror) { }
                try
                {
                    $SwitchMap$soot$jimple$infoflow$InfoflowConfiguration$DataFlowSolver[InfoflowConfiguration.DataFlowSolver.FlowInsensitive.ordinal()] = 2;
                }
                catch(NoSuchFieldError nosuchfielderror1) { }
                try
                {
                    $SwitchMap$soot$jimple$infoflow$InfoflowConfiguration$DataFlowSolver[InfoflowConfiguration.DataFlowSolver.GarbageCollecting.ordinal()] = 3;
                }
                catch(NoSuchFieldError nosuchfielderror2) { }
                $SwitchMap$soot$jimple$infoflow$InfoflowConfiguration$PathReconstructionMode = new int[InfoflowConfiguration.PathReconstructionMode.values().length];
                try
                {
                    $SwitchMap$soot$jimple$infoflow$InfoflowConfiguration$PathReconstructionMode[InfoflowConfiguration.PathReconstructionMode.Fast.ordinal()] = 1;
                }
                catch(NoSuchFieldError nosuchfielderror3) { }
                try
                {
                    $SwitchMap$soot$jimple$infoflow$InfoflowConfiguration$PathReconstructionMode[InfoflowConfiguration.PathReconstructionMode.NoPaths.ordinal()] = 2;
                }
                catch(NoSuchFieldError nosuchfielderror4) { }
                try
                {
                    $SwitchMap$soot$jimple$infoflow$InfoflowConfiguration$PathReconstructionMode[InfoflowConfiguration.PathReconstructionMode.Precise.ordinal()] = 3;
                }
                catch(NoSuchFieldError nosuchfielderror5) { }
                $SwitchMap$soot$jimple$infoflow$InfoflowConfiguration$AliasingAlgorithm = new int[InfoflowConfiguration.AliasingAlgorithm.values().length];
                try
                {
                    $SwitchMap$soot$jimple$infoflow$InfoflowConfiguration$AliasingAlgorithm[InfoflowConfiguration.AliasingAlgorithm.FlowSensitive.ordinal()] = 1;
                }
                catch(NoSuchFieldError nosuchfielderror6) { }
                try
                {
                    $SwitchMap$soot$jimple$infoflow$InfoflowConfiguration$AliasingAlgorithm[InfoflowConfiguration.AliasingAlgorithm.PtsBased.ordinal()] = 2;
                }
                catch(NoSuchFieldError nosuchfielderror7) { }
                try
                {
                    $SwitchMap$soot$jimple$infoflow$InfoflowConfiguration$AliasingAlgorithm[InfoflowConfiguration.AliasingAlgorithm.None.ordinal()] = 3;
                }
                catch(NoSuchFieldError nosuchfielderror8) { }
                try
                {
                    $SwitchMap$soot$jimple$infoflow$InfoflowConfiguration$AliasingAlgorithm[InfoflowConfiguration.AliasingAlgorithm.Lazy.ordinal()] = 4;
                }
                catch(NoSuchFieldError nosuchfielderror9) { }
            }
        }

        IAliasingStrategy aliasingStrategy;
        switch(_cls4..SwitchMap.soot.jimple.infoflow.InfoflowConfiguration.AliasingAlgorithm[getConfig().getAliasingAlgorithm().ordinal()])
        {
        case 1: // '\001'
            backwardsManager = new InfoflowManager(config, null, new BackwardsInfoflowCFG(iCfg), sourcesSinks, taintWrapper, hierarchy, manager.getAccessPathFactory(), manager.getGlobalTaintManager());
            backProblem = new BackwardsInfoflowProblem(backwardsManager);
            InfoflowConfiguration.SolverConfiguration solverConfig = config.getSolverConfiguration();
            backSolver = createDataFlowSolver(executor, backProblem, solverConfig);
            backSolver.setMemoryManager(memoryManager);
            backSolver.setPredecessorShorteningMode(pathConfigToShorteningMode(manager.getConfig().getPathConfiguration()));
            backSolver.setMaxJoinPointAbstractions(solverConfig.getMaxJoinPointAbstractions());
            backSolver.setMaxCalleesPerCallSite(solverConfig.getMaxCalleesPerCallSite());
            backSolver.setMaxAbstractionPathLength(solverConfig.getMaxAbstractionPathLength());
            backSolver.setSolverId(false);
            backProblem.setTaintPropagationHandler(backwardsPropagationHandler);
            backProblem.setTaintWrapper(taintWrapper);
            if(nativeCallHandler != null)
                backProblem.setNativeCallHandler(nativeCallHandler);
            memoryWatcher.addSolver((IMemoryBoundedSolver)backSolver);
            aliasingStrategy = new FlowSensitiveAliasStrategy(manager, backSolver);
            break;

        case 2: // '\002'
            backProblem = null;
            backSolver = null;
            aliasingStrategy = new PtsBasedAliasStrategy(manager);
            break;

        case 3: // '\003'
            backProblem = null;
            backSolver = null;
            aliasingStrategy = new NullAliasStrategy();
            break;

        case 4: // '\004'
            backProblem = null;
            backSolver = null;
            aliasingStrategy = new LazyAliasingStrategy(manager);
            break;

        default:
            throw new RuntimeException("Unsupported aliasing algorithm");
        }
        return aliasingStrategy;
    }

    private PredecessorShorteningMode pathConfigToShorteningMode(InfoflowConfiguration.PathConfiguration pathConfiguration)
    {
        if(pathBuilderFactory.supportsPathReconstruction())
        {
            switch(_cls4..SwitchMap.soot.jimple.infoflow.InfoflowConfiguration.PathReconstructionMode[pathConfiguration.getPathReconstructionMode().ordinal()])
            {
            case 1: // '\001'
                return PredecessorShorteningMode.ShortenIfEqual;

            case 2: // '\002'
                return PredecessorShorteningMode.AlwaysShorten;

            case 3: // '\003'
                return PredecessorShorteningMode.NeverShorten;
            }
            throw new RuntimeException("Unknown path reconstruction mode");
        } else
        {
            return PredecessorShorteningMode.AlwaysShorten;
        }
    }

    private IMemoryManager createMemoryManager()
    {
        if(memoryManagerFactory == null)
            return null;
        soot.jimple.infoflow.data.FlowDroidMemoryManager.PathDataErasureMode erasureMode;
        if(config.getPathConfiguration().mustKeepStatements())
            erasureMode = soot.jimple.infoflow.data.FlowDroidMemoryManager.PathDataErasureMode.EraseNothing;
        else
        if(pathBuilderFactory.supportsPathReconstruction())
            erasureMode = soot.jimple.infoflow.data.FlowDroidMemoryManager.PathDataErasureMode.EraseNothing;
        else
        if(pathBuilderFactory.isContextSensitive())
            erasureMode = soot.jimple.infoflow.data.FlowDroidMemoryManager.PathDataErasureMode.KeepOnlyContextData;
        else
            erasureMode = soot.jimple.infoflow.data.FlowDroidMemoryManager.PathDataErasureMode.EraseAll;
        IMemoryManager memoryManager = memoryManagerFactory.getMemoryManager(false, erasureMode);
        return memoryManager;
    }

    private IInfoflowSolver createForwardSolver(InterruptableExecutor executor, InfoflowProblem forwardProblem)
    {
        InfoflowConfiguration.SolverConfiguration solverConfig = config.getSolverConfiguration();
        IInfoflowSolver forwardSolver = createDataFlowSolver(executor, forwardProblem, solverConfig);
        forwardSolver.setSolverId(true);
        forwardSolver.setPredecessorShorteningMode(pathConfigToShorteningMode(manager.getConfig().getPathConfiguration()));
        forwardSolver.setMaxJoinPointAbstractions(solverConfig.getMaxJoinPointAbstractions());
        forwardSolver.setMaxCalleesPerCallSite(solverConfig.getMaxCalleesPerCallSite());
        forwardSolver.setMaxAbstractionPathLength(solverConfig.getMaxAbstractionPathLength());
        return forwardSolver;
    }

    protected IInfoflowSolver createDataFlowSolver(InterruptableExecutor executor, AbstractInfoflowProblem problem, InfoflowConfiguration.SolverConfiguration solverConfig)
    {
        switch(_cls4..SwitchMap.soot.jimple.infoflow.InfoflowConfiguration.DataFlowSolver[solverConfig.getDataFlowSolver().ordinal()])
        {
        case 1: // '\001'
            logger.info("Using context- and flow-sensitive solver");
            return new InfoflowSolver(problem, executor);

        case 2: // '\002'
            logger.info("Using context-sensitive, but flow-insensitive solver");
            return new soot.jimple.infoflow.solver.fastSolver.flowInsensitive.InfoflowSolver(problem, executor);

        case 3: // '\003'
            logger.info("Using garbage-collecting solver");
            IInfoflowSolver solver = new soot.jimple.infoflow.solver.gcSolver.InfoflowSolver(problem, executor);
            solverPeerGroup.addSolver(solver);
            solver.setPeerGroup(solverPeerGroup);
            return solver;
        }
        throw new RuntimeException("Unsupported data flow solver");
    }

    private int getUsedMemory()
    {
        Runtime runtime = Runtime.getRuntime();
        return (int)Math.round((double)(runtime.totalMemory() - runtime.freeMemory()) / 1000000D);
    }

    protected void eliminateDeadCode(ISourceSinkManager sourcesSinks)
    {
        InfoflowManager dceManager = new InfoflowManager(config, null, icfgFactory.buildBiDirICFG(config.getCallgraphAlgorithm(), config.getEnableExceptionTracking()), null, null, null, new AccessPathFactory(config), null);
        Scene scene = Scene.v();
        PointsToAnalysis pta = scene.getPointsToAnalysis();
        Set excludedMethods = new HashSet();
        if(additionalEntryPointMethods != null)
            excludedMethods.addAll(additionalEntryPointMethods);
        excludedMethods.addAll(Scene.v().getEntryPoints());
        ICodeOptimizer dce = new DeadCodeEliminator();
        dce.initialize(config);
        dce.run(dceManager, excludedMethods, sourcesSinks, taintWrapper);
        if(pta != null && !(pta instanceof DumbPointerAnalysis))
        {
            PointsToAnalysis newPta = scene.getPointsToAnalysis();
            if(newPta == null || (newPta instanceof DumbPointerAnalysis))
                scene.setPointsToAnalysis(pta);
        }
    }

    protected Collection getMethodsForSeeds(IInfoflowCFG icfg)
    {
        List seeds = new LinkedList();
        if(Scene.v().hasCallGraph())
        {
            ReachableMethods reachableMethods = Scene.v().getReachableMethods();
            reachableMethods.update();
            Iterator iter = reachableMethods.listener();
            do
            {
                if(!iter.hasNext())
                    break;
                SootMethod sm = ((MethodOrMethodContext)iter.next()).method();
                if(isValidSeedMethod(sm))
                    seeds.add(sm);
            } while(true);
        } else
        {
            long beforeSeedMethods = System.nanoTime();
            Set doneSet = new HashSet();
            SootMethod sm;
            for(Iterator iterator = Scene.v().getEntryPoints().iterator(); iterator.hasNext(); getMethodsForSeedsIncremental(sm, doneSet, seeds, icfg))
                sm = (SootMethod)iterator.next();

            logger.info("Collecting seed methods took {} seconds", Double.valueOf((double)(System.nanoTime() - beforeSeedMethods) / 1000000000D));
        }
        return seeds;
    }

    private void getMethodsForSeedsIncremental(SootMethod sm, Set doneSet, List seeds, IInfoflowCFG icfg)
    {
        if(!$assertionsDisabled && !Scene.v().hasFastHierarchy())
            throw new AssertionError();
        if(!sm.isConcrete() || !sm.getDeclaringClass().isApplicationClass() || !doneSet.add(sm))
            return;
        seeds.add(sm);
        for(Iterator iterator = sm.retrieveActiveBody().getUnits().iterator(); iterator.hasNext();)
        {
            Unit u = (Unit)iterator.next();
            Stmt stmt = (Stmt)u;
            if(stmt.containsInvokeExpr())
            {
                Iterator iterator1 = icfg.getCalleesOfCallAt(stmt).iterator();
                while(iterator1.hasNext()) 
                {
                    SootMethod callee = (SootMethod)iterator1.next();
                    if(isValidSeedMethod(callee))
                        getMethodsForSeedsIncremental(callee, doneSet, seeds, icfg);
                }
            }
        }

    }

    protected boolean isValidSeedMethod(SootMethod sm)
    {
        if(sm == dummyMainMethod)
            return false;
        if(dummyMainMethod != null && sm.getDeclaringClass() == dummyMainMethod.getDeclaringClass())
            return false;
        String className = sm.getDeclaringClass().getName();
        if(config.getIgnoreFlowsInSystemPackages() && SystemClassHandler.v().isClassInSystemPackage(className) && !isUserCodeClass(className))
            return false;
        return !config.getExcludeSootLibraryClasses() || !sm.getDeclaringClass().isLibraryClass();
    }

    protected boolean isUserCodeClass(String className)
    {
        return true;
    }

    private int scanMethodForSourcesSinks(ISourceSinkManager sourcesSinks, InfoflowProblem forwardProblem, SootMethod m)
    {
        if(getConfig().getLogSourcesAndSinks() && collectedSources == null)
        {
            collectedSources = new HashSet();
            collectedSinks = new HashSet();
        }
        int sinkCount = 0;
        if(m.hasActiveBody())
        {
            if(!isValidSeedMethod(m))
                return sinkCount;
            PatchingChain units = m.getActiveBody().getUnits();
            Iterator iterator = units.iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                Unit u = (Unit)iterator.next();
                Stmt s = (Stmt)u;
                if(sourcesSinks.getSourceInfo(s, manager) != null)
                {
                    forwardProblem.addInitialSeeds(u, Collections.singleton(forwardProblem.zeroValue()));
                    if(getConfig().getLogSourcesAndSinks())
                        collectedSources.add(s);
                    logger.debug("Source found: {} in {}", u, m.getSignature());
                }
                if(sourcesSinks.getSinkInfo(s, manager, null) != null)
                {
                    sinkCount++;
                    if(getConfig().getLogSourcesAndSinks())
                        collectedSinks.add(s);
                    logger.debug("Sink found: {} in {}", u, m.getSignature());
                }
            } while(true);
        }
        return sinkCount;
    }

    public InfoflowResults getResults()
    {
        return results;
    }

    public boolean isResultAvailable()
    {
        return results != null;
    }

    public void addResultsAvailableHandler(ResultsAvailableHandler handler)
    {
        onResultsAvailable.add(handler);
    }

    public void setTaintPropagationHandler(TaintPropagationHandler handler)
    {
        taintPropagationHandler = handler;
    }

    public void setBackwardsPropagationHandler(TaintPropagationHandler handler)
    {
        backwardsPropagationHandler = handler;
    }

    public void removeResultsAvailableHandler(ResultsAvailableHandler handler)
    {
        onResultsAvailable.remove(handler);
    }

    public Set getCollectedSources()
    {
        return collectedSources;
    }

    public Set getCollectedSinks()
    {
        return collectedSinks;
    }

    public void setMemoryManagerFactory(IMemoryManagerFactory factory)
    {
        memoryManagerFactory = factory;
    }

    public void setExecutorFactory(IExecutorFactory executorFactory)
    {
        this.executorFactory = executorFactory;
    }

    public void setPropagationRuleManagerFactory(IPropagationRuleManagerFactory ruleManagerFactory)
    {
        this.ruleManagerFactory = ruleManagerFactory;
    }

    public void abortAnalysis()
    {
        ISolverTerminationReason reason = new AbortRequestedReason();
        if(manager != null && (manager.getForwardSolver() instanceof IMemoryBoundedSolver))
        {
            IMemoryBoundedSolver boundedSolver = (IMemoryBoundedSolver)manager.getForwardSolver();
            boundedSolver.forceTerminate(reason);
        }
        if(memoryWatcher != null)
            memoryWatcher.forceTerminate(reason);
    }

    public void setThrowExceptions(boolean b)
    {
        throwExceptions = b;
    }

    private final Logger logger;
    protected InfoflowResults results;
    protected InfoflowManager manager;
    protected Set onResultsAvailable;
    protected TaintPropagationHandler taintPropagationHandler;
    protected TaintPropagationHandler backwardsPropagationHandler;
    protected IMemoryManagerFactory memoryManagerFactory;
    protected IExecutorFactory executorFactory;
    protected IPropagationRuleManagerFactory ruleManagerFactory;
    protected FlowDroidMemoryWatcher memoryWatcher;
    protected Set collectedSources;
    protected Set collectedSinks;
    protected SootMethod dummyMainMethod;
    protected Collection additionalEntryPointMethods;
    private boolean throwExceptions;
    protected SolverPeerGroup solverPeerGroup;
    static final boolean $assertionsDisabled = !soot/jimple/infoflow/Infoflow.desiredAssertionStatus();

}
