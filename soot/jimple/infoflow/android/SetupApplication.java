// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SetupApplication.java

package soot.jimple.infoflow.android;

import heros.solver.Pair;
import java.io.*;
import java.util.*;
import javax.xml.stream.XMLStreamException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.xml.sax.SAXException;
import org.xmlpull.v1.XmlPullParserException;
import soot.*;
import soot.jimple.infoflow.*;
import soot.jimple.infoflow.android.callbacks.AbstractCallbackAnalyzer;
import soot.jimple.infoflow.android.callbacks.AndroidCallbackDefinition;
import soot.jimple.infoflow.android.callbacks.DefaultCallbackAnalyzer;
import soot.jimple.infoflow.android.callbacks.FastCallbackAnalyzer;
import soot.jimple.infoflow.android.callbacks.filters.AlienFragmentFilter;
import soot.jimple.infoflow.android.callbacks.filters.AlienHostComponentFilter;
import soot.jimple.infoflow.android.callbacks.filters.ApplicationCallbackFilter;
import soot.jimple.infoflow.android.callbacks.filters.UnreachableConstructorFilter;
import soot.jimple.infoflow.android.callbacks.xml.CollectedCallbacks;
import soot.jimple.infoflow.android.callbacks.xml.CollectedCallbacksSerializer;
import soot.jimple.infoflow.android.config.SootConfigForAndroid;
import soot.jimple.infoflow.android.data.AndroidMemoryManager;
import soot.jimple.infoflow.android.data.AndroidMethod;
import soot.jimple.infoflow.android.data.parsers.PermissionMethodParser;
import soot.jimple.infoflow.android.entryPointCreators.AndroidEntryPointCreator;
import soot.jimple.infoflow.android.entryPointCreators.components.ComponentEntryPointCollection;
import soot.jimple.infoflow.android.iccta.IccInstrumenter;
import soot.jimple.infoflow.android.manifest.IAndroidApplication;
import soot.jimple.infoflow.android.manifest.IManifestHandler;
import soot.jimple.infoflow.android.manifest.ProcessManifest;
import soot.jimple.infoflow.android.resources.ARSCFileParser;
import soot.jimple.infoflow.android.resources.LayoutFileParser;
import soot.jimple.infoflow.android.resources.controls.AndroidLayoutControl;
import soot.jimple.infoflow.android.results.xml.InfoflowResultsSerializer;
import soot.jimple.infoflow.android.source.AccessPathBasedSourceSinkManager;
import soot.jimple.infoflow.android.source.ConfigurationBasedCategoryFilter;
import soot.jimple.infoflow.android.source.UnsupportedSourceSinkFormatException;
import soot.jimple.infoflow.android.source.parsers.xml.AbstractXMLSourceSinkParser;
import soot.jimple.infoflow.android.source.parsers.xml.XMLSourceSinkParser;
import soot.jimple.infoflow.cfg.BiDirICFGFactory;
import soot.jimple.infoflow.cfg.LibraryClassPatcher;
import soot.jimple.infoflow.config.IInfoflowConfig;
import soot.jimple.infoflow.data.FlowDroidMemoryManager;
import soot.jimple.infoflow.entryPointCreators.SimulatedCodeElementTag;
import soot.jimple.infoflow.handlers.*;
import soot.jimple.infoflow.ipc.IIPCManager;
import soot.jimple.infoflow.memory.*;
import soot.jimple.infoflow.results.InfoflowPerformanceData;
import soot.jimple.infoflow.results.InfoflowResults;
import soot.jimple.infoflow.rifl.RIFLSourceSinkDefinitionProvider;
import soot.jimple.infoflow.solver.cfg.IInfoflowCFG;
import soot.jimple.infoflow.solver.memory.IMemoryManager;
import soot.jimple.infoflow.solver.memory.IMemoryManagerFactory;
import soot.jimple.infoflow.sourcesSinks.definitions.*;
import soot.jimple.infoflow.sourcesSinks.manager.ISourceSinkManager;
import soot.jimple.infoflow.taintWrappers.ITaintPropagationWrapper;
import soot.jimple.infoflow.taintWrappers.ITaintWrapperDataFlowAnalysis;
import soot.jimple.infoflow.util.SystemClassHandler;
import soot.jimple.infoflow.values.IValueProvider;
import soot.jimple.toolkits.callgraph.CallGraph;
import soot.options.Options;
import soot.util.*;

// Referenced classes of package soot.jimple.infoflow.android:
//            InfoflowAndroidConfiguration

public class SetupApplication
    implements ITaintWrapperDataFlowAnalysis
{
    protected class InPlaceInfoflow extends Infoflow
        implements IInPlaceInfoflow
    {

        public void runAnalysis(ISourceSinkManager sourcesSinks, SootMethod entryPoint)
        {
            dummyMainMethod = entryPoint;
            super.runAnalysis(sourcesSinks);
        }

        protected boolean isUserCodeClass(String className)
        {
            String packageName = (new StringBuilder()).append(manifest.getPackageName()).append(".").toString();
            return super.isUserCodeClass(className) || className.startsWith(packageName);
        }

        final SetupApplication this$0;

        public InPlaceInfoflow(String androidPath, boolean forceAndroidJar, BiDirICFGFactory icfgFactory, Collection additionalEntryPointMethods)
        {
            this.this$0 = SetupApplication.this;
            super(androidPath, forceAndroidJar, icfgFactory);
            this.additionalEntryPointMethods = additionalEntryPointMethods;
        }
    }

    protected static interface IInPlaceInfoflow
        extends IInfoflow
    {

        public abstract void runAnalysis(ISourceSinkManager isourcesinkmanager, SootMethod sootmethod);
    }

    private static class MultiRunResultAggregator
        implements ResultsAvailableHandler
    {

        public void onResultsAvailable(IInfoflowCFG cfg, InfoflowResults results)
        {
            aggregatedResults.addAll(results);
            lastResults = results;
            lastICFG = cfg;
        }

        public InfoflowResults getAggregatedResults()
        {
            return aggregatedResults;
        }

        public InfoflowResults getLastResults()
        {
            return lastResults;
        }

        public void clearLastResults()
        {
            lastResults = null;
            lastICFG = null;
        }

        public IInfoflowCFG getLastICFG()
        {
            return lastICFG;
        }

        private final InfoflowResults aggregatedResults;
        private InfoflowResults lastResults;
        private IInfoflowCFG lastICFG;

        private MultiRunResultAggregator()
        {
            aggregatedResults = new InfoflowResults();
            lastResults = null;
            lastICFG = null;
        }

    }


    public SetupApplication(InfoflowAndroidConfiguration config)
    {
        this(config, ((IIPCManager) (null)));
    }

    public SetupApplication(String androidJar, String apkFileLocation)
    {
        this(getConfig(androidJar, apkFileLocation));
    }

    public SetupApplication(String androidJar, String apkFileLocation, IIPCManager ipcManager)
    {
        this(getConfig(androidJar, apkFileLocation), ipcManager);
    }

    private static InfoflowAndroidConfiguration getConfig(String androidJar, String apkFileLocation)
    {
        InfoflowAndroidConfiguration config = new InfoflowAndroidConfiguration();
        config.getAnalysisFileConfig().setTargetAPKFile(apkFileLocation);
        config.getAnalysisFileConfig().setAndroidPlatformDir(androidJar);
        return config;
    }

    public SetupApplication(InfoflowAndroidConfiguration config, IIPCManager ipcManager)
    {
        logger = LoggerFactory.getLogger(getClass());
        callbackMethods = new HashMultiMap();
        fragmentClasses = new HashMultiMap();
        this.config = new InfoflowAndroidConfiguration();
        entrypoints = null;
        callbackClasses = null;
        entryPointCreator = null;
        iccInstrumenter = null;
        resources = null;
        manifest = null;
        valueProvider = null;
        sourceSinkManager = null;
        sootConfig = new SootConfigForAndroid();
        cfgFactory = null;
        this.ipcManager = null;
        collectedSources = null;
        collectedSinks = null;
        callbackFile = "AndroidCallbacks.txt";
        scView = null;
        preprocessors = new HashSet();
        resultsAvailableHandlers = new HashSet();
        taintPropagationHandler = null;
        backwardsPropagationHandler = null;
        infoflow = null;
        this.config = config;
        this.ipcManager = ipcManager;
        if(config.getSootIntegrationMode() == soot.jimple.infoflow.InfoflowConfiguration.SootIntegrationMode.CreateNewInstance)
        {
            String platformDir = config.getAnalysisFileConfig().getAndroidPlatformDir();
            if(platformDir == null || platformDir.isEmpty())
                throw new RuntimeException("Android platform directory not specified");
            File f = new File(platformDir);
            forceAndroidJar = f.isFile();
        } else
        {
            forceAndroidJar = false;
        }
    }

    public Collection getSinks()
    {
        return sourceSinkProvider != null ? sourceSinkProvider.getSinks() : null;
    }

    public Set getCollectedSinks()
    {
        return collectedSinks;
    }

    public void printSinks()
    {
        if(sourceSinkProvider == null)
        {
            logger.error("Sinks not calculated yet");
            return;
        }
        logger.info("Sinks:");
        ISourceSinkDefinition am;
        for(Iterator iterator = getSinks().iterator(); iterator.hasNext(); logger.info(String.format("- %s", new Object[] {
    am.toString()
})))
            am = (ISourceSinkDefinition)iterator.next();

        logger.info("End of Sinks");
    }

    public Collection getSources()
    {
        return sourceSinkProvider != null ? sourceSinkProvider.getSources() : null;
    }

    public Set getCollectedSources()
    {
        return collectedSources;
    }

    public void printSources()
    {
        if(sourceSinkProvider == null)
        {
            logger.error("Sources not calculated yet");
            return;
        }
        logger.info("Sources:");
        ISourceSinkDefinition am;
        for(Iterator iterator = getSources().iterator(); iterator.hasNext(); logger.info(String.format("- %s", new Object[] {
    am.toString()
})))
            am = (ISourceSinkDefinition)iterator.next();

        logger.info("End of Sources");
    }

    public Set getEntrypointClasses()
    {
        return entrypoints;
    }

    public void printEntrypoints()
    {
        if(entrypoints == null)
        {
            logger.error("Entry points not initialized");
        } else
        {
            logger.info("Classes containing entry points:");
            SootClass sc;
            for(Iterator iterator = entrypoints.iterator(); iterator.hasNext(); logger.info((new StringBuilder()).append("\t").append(sc.getName()).toString()))
                sc = (SootClass)iterator.next();

            logger.info("End of Entrypoints");
        }
    }

    public void setCallbackClasses(Set callbackClasses)
    {
        this.callbackClasses = callbackClasses;
    }

    public Set getCallbackClasses()
    {
        return callbackClasses;
    }

    public void setTaintWrapper(ITaintPropagationWrapper taintWrapper)
    {
        this.taintWrapper = taintWrapper;
    }

    public ITaintPropagationWrapper getTaintWrapper()
    {
        return taintWrapper;
    }

    protected void parseAppResources()
        throws IOException, XmlPullParserException
    {
        File targetAPK = new File(config.getAnalysisFileConfig().getTargetAPKFile());
        if(!targetAPK.exists())
            throw new RuntimeException(String.format("Target APK file %s does not exist", new Object[] {
                targetAPK.getCanonicalPath()
            }));
        long beforeARSC = System.nanoTime();
        resources = new ARSCFileParser();
        resources.parse(targetAPK.getAbsolutePath());
        logger.info((new StringBuilder()).append("ARSC file parsing took ").append((double)(System.nanoTime() - beforeARSC) / 1000000000D).append(" seconds").toString());
        manifest = createManifestParser(targetAPK);
        SystemClassHandler.v().setExcludeSystemComponents(config.getIgnoreFlowsInSystemPackages());
        Set entryPoints = manifest.getEntryPointClasses();
        entrypoints = new HashSet(entryPoints.size());
        Iterator iterator = entryPoints.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            String className = (String)iterator.next();
            SootClass sc = Scene.v().getSootClassUnsafe(className);
            if(sc != null)
                entrypoints.add(sc);
        } while(true);
    }

    protected IManifestHandler createManifestParser(File targetAPK)
        throws IOException, XmlPullParserException
    {
        return new ProcessManifest(targetAPK, resources);
    }

    private void calculateCallbacks(ISourceSinkDefinitionProvider sourcesAndSinks)
        throws IOException, XmlPullParserException
    {
        calculateCallbacks(sourcesAndSinks, null);
    }

    private void calculateCallbacks(ISourceSinkDefinitionProvider sourcesAndSinks, SootClass entryPoint)
        throws IOException, XmlPullParserException
    {
        LayoutFileParser lfp = null;
        InfoflowAndroidConfiguration.CallbackConfiguration callbackConfig = config.getCallbackConfig();
        if(callbackConfig.getEnableCallbacks())
        {
            String callbackFile = callbackConfig.getCallbacksFile();
            if(callbackFile != null && !callbackFile.isEmpty())
            {
                File cbFile = new File(callbackFile);
                if(cbFile.exists())
                {
                    CollectedCallbacks callbacks = CollectedCallbacksSerializer.deserialize(callbackConfig);
                    if(callbacks != null)
                    {
                        entrypoints = callbacks.getEntryPoints();
                        fragmentClasses = callbacks.getFragmentClasses();
                        callbackMethods = callbacks.getCallbackMethods();
                        createMainMethod(entryPoint);
                        constructCallgraphInternal();
                        createSourceSinkProvider(entryPoint, lfp);
                        return;
                    }
                }
            }
            if(callbackClasses != null && callbackClasses.isEmpty())
            {
                logger.warn("Callback definition file is empty, disabling callbacks");
            } else
            {
                lfp = createLayoutFileParser();
                static class _cls4
                {

                    static final int $SwitchMap$soot$jimple$infoflow$android$InfoflowAndroidConfiguration$CallbackAnalyzer[];
                    static final int $SwitchMap$soot$jimple$infoflow$InfoflowConfiguration$CallgraphAlgorithm[];

                    static 
                    {
                        $SwitchMap$soot$jimple$infoflow$InfoflowConfiguration$CallgraphAlgorithm = new int[soot.jimple.infoflow.InfoflowConfiguration.CallgraphAlgorithm.values().length];
                        try
                        {
                            $SwitchMap$soot$jimple$infoflow$InfoflowConfiguration$CallgraphAlgorithm[soot.jimple.infoflow.InfoflowConfiguration.CallgraphAlgorithm.AutomaticSelection.ordinal()] = 1;
                        }
                        catch(NoSuchFieldError nosuchfielderror) { }
                        try
                        {
                            $SwitchMap$soot$jimple$infoflow$InfoflowConfiguration$CallgraphAlgorithm[soot.jimple.infoflow.InfoflowConfiguration.CallgraphAlgorithm.SPARK.ordinal()] = 2;
                        }
                        catch(NoSuchFieldError nosuchfielderror1) { }
                        try
                        {
                            $SwitchMap$soot$jimple$infoflow$InfoflowConfiguration$CallgraphAlgorithm[soot.jimple.infoflow.InfoflowConfiguration.CallgraphAlgorithm.GEOM.ordinal()] = 3;
                        }
                        catch(NoSuchFieldError nosuchfielderror2) { }
                        try
                        {
                            $SwitchMap$soot$jimple$infoflow$InfoflowConfiguration$CallgraphAlgorithm[soot.jimple.infoflow.InfoflowConfiguration.CallgraphAlgorithm.CHA.ordinal()] = 4;
                        }
                        catch(NoSuchFieldError nosuchfielderror3) { }
                        try
                        {
                            $SwitchMap$soot$jimple$infoflow$InfoflowConfiguration$CallgraphAlgorithm[soot.jimple.infoflow.InfoflowConfiguration.CallgraphAlgorithm.RTA.ordinal()] = 5;
                        }
                        catch(NoSuchFieldError nosuchfielderror4) { }
                        try
                        {
                            $SwitchMap$soot$jimple$infoflow$InfoflowConfiguration$CallgraphAlgorithm[soot.jimple.infoflow.InfoflowConfiguration.CallgraphAlgorithm.VTA.ordinal()] = 6;
                        }
                        catch(NoSuchFieldError nosuchfielderror5) { }
                        $SwitchMap$soot$jimple$infoflow$android$InfoflowAndroidConfiguration$CallbackAnalyzer = new int[InfoflowAndroidConfiguration.CallbackAnalyzer.values().length];
                        try
                        {
                            $SwitchMap$soot$jimple$infoflow$android$InfoflowAndroidConfiguration$CallbackAnalyzer[InfoflowAndroidConfiguration.CallbackAnalyzer.Fast.ordinal()] = 1;
                        }
                        catch(NoSuchFieldError nosuchfielderror6) { }
                        try
                        {
                            $SwitchMap$soot$jimple$infoflow$android$InfoflowAndroidConfiguration$CallbackAnalyzer[InfoflowAndroidConfiguration.CallbackAnalyzer.Default.ordinal()] = 2;
                        }
                        catch(NoSuchFieldError nosuchfielderror7) { }
                    }
                }

                switch(_cls4..SwitchMap.soot.jimple.infoflow.android.InfoflowAndroidConfiguration.CallbackAnalyzer[callbackConfig.getCallbackAnalyzer().ordinal()])
                {
                case 1: // '\001'
                    calculateCallbackMethodsFast(lfp, entryPoint);
                    break;

                case 2: // '\002'
                    calculateCallbackMethods(lfp, entryPoint);
                    break;

                default:
                    throw new RuntimeException("Unknown callback analyzer");
                }
            }
        } else
        if(config.getSootIntegrationMode().needsToBuildCallgraph())
        {
            createMainMethod(entryPoint);
            constructCallgraphInternal();
        }
        logger.info("Entry point calculation done.");
        createSourceSinkProvider(entryPoint, lfp);
    }

    protected void createSourceSinkProvider(SootClass entryPoint, LayoutFileParser lfp)
    {
        if(sourceSinkProvider != null)
        {
            Set callbacks;
            if(entryPoint == null)
                callbacks = callbackMethods.values();
            else
                callbacks = callbackMethods.get(entryPoint);
            sourceSinkManager = createSourceSinkManager(lfp, callbacks);
        }
    }

    protected LayoutFileParser createLayoutFileParser()
    {
        return new LayoutFileParser(manifest.getPackageName(), resources);
    }

    protected ISourceSinkManager createSourceSinkManager(LayoutFileParser lfp, Set callbacks)
    {
        AccessPathBasedSourceSinkManager sourceSinkManager = new AccessPathBasedSourceSinkManager(sourceSinkProvider.getSources(), sourceSinkProvider.getSinks(), callbacks, config, lfp != null ? lfp.getUserControlsByID() : null);
        sourceSinkManager.setAppPackageName(manifest.getPackageName());
        sourceSinkManager.setResourcePackages(resources.getPackages());
        return sourceSinkManager;
    }

    protected void constructCallgraphInternal()
    {
        if(config.getSootIntegrationMode() == soot.jimple.infoflow.InfoflowConfiguration.SootIntegrationMode.UseExistingCallgraph)
            if(!Scene.v().hasCallGraph())
                throw new RuntimeException("FlowDroid is configured to use an existing callgraph, but there is none");
            else
                return;
        if(config.getIccConfig().isIccEnabled())
        {
            if(iccInstrumenter == null)
                iccInstrumenter = createIccInstrumenter();
            iccInstrumenter.onBeforeCallgraphConstruction();
        }
        PreAnalysisHandler handler;
        for(Iterator iterator = preprocessors.iterator(); iterator.hasNext(); handler.onBeforeCallgraphConstruction())
            handler = (PreAnalysisHandler)iterator.next();

        releaseCallgraph();
        if(config.getSootIntegrationMode() == soot.jimple.infoflow.InfoflowConfiguration.SootIntegrationMode.UseExistingInstance)
            configureCallgraph();
        logger.info("Constructing the callgraph...");
        PackManager.v().getPack("cg").apply();
        if(iccInstrumenter != null)
            iccInstrumenter.onAfterCallgraphConstruction();
        PreAnalysisHandler handler;
        for(Iterator iterator1 = preprocessors.iterator(); iterator1.hasNext(); handler.onAfterCallgraphConstruction())
            handler = (PreAnalysisHandler)iterator1.next();

        Scene.v().getOrMakeFastHierarchy();
    }

    protected IccInstrumenter createIccInstrumenter()
    {
        IccInstrumenter iccInstrumenter = new IccInstrumenter(config.getIccConfig().getIccModel(), entryPointCreator.getGeneratedMainMethod().getDeclaringClass(), entryPointCreator.getComponentToEntryPointInfo());
        return iccInstrumenter;
    }

    private void calculateCallbackMethods(LayoutFileParser lfp, SootClass component)
        throws IOException
    {
        InfoflowAndroidConfiguration.CallbackConfiguration callbackConfig;
        Set entryPointClasses;
        AbstractCallbackAnalyzer jimpleClass;
        FlowDroidMemoryWatcher memoryWatcher;
        FlowDroidTimeoutWatcher timeoutWatcher;
        callbackConfig = config.getCallbackConfig();
        if(config.getSootIntegrationMode().needsToBuildCallgraph())
            releaseCallgraph();
        PackManager.v().getPack("wjtp").remove("wjtp.lfp");
        PackManager.v().getPack("wjtp").remove("wjtp.ajc");
        entryPointClasses = getComponentsToAnalyze(component);
        jimpleClass = callbackClasses != null ? ((AbstractCallbackAnalyzer) (new DefaultCallbackAnalyzer(config, entryPointClasses, callbackMethods, callbackClasses))) : ((AbstractCallbackAnalyzer) (new DefaultCallbackAnalyzer(config, entryPointClasses, callbackMethods, callbackFile)));
        if(valueProvider != null)
            jimpleClass.setValueProvider(valueProvider);
        jimpleClass.addCallbackFilter(new AlienHostComponentFilter(entrypoints));
        jimpleClass.addCallbackFilter(new ApplicationCallbackFilter(entrypoints));
        jimpleClass.addCallbackFilter(new UnreachableConstructorFilter());
        jimpleClass.collectCallbackMethods();
        lfp.parseLayoutFile(config.getAnalysisFileConfig().getTargetAPKFile());
        memoryWatcher = null;
        timeoutWatcher = null;
        if(jimpleClass instanceof IMemoryBoundedSolver)
        {
            memoryWatcher = createCallbackMemoryWatcher(jimpleClass);
            timeoutWatcher = createCallbackTimeoutWatcher(callbackConfig, jimpleClass);
        }
        try
        {
            int depthIdx = 0;
            boolean hasChanged = true;
            boolean isInitial = true;
            do
            {
                if(!hasChanged)
                    break;
                hasChanged = false;
                if((jimpleClass instanceof IMemoryBoundedSolver) && ((IMemoryBoundedSolver)jimpleClass).isKilled())
                    break;
                createMainMethod(component);
                int numPrevEdges = 0;
                if(Scene.v().hasCallGraph())
                    numPrevEdges = Scene.v().getCallGraph().size();
                if((jimpleClass instanceof IMemoryBoundedSolver) && ((IMemoryBoundedSolver)jimpleClass).isKilled())
                {
                    logger.warn("Callback calculation aborted due to timeout");
                    break;
                }
                if(!isInitial)
                {
                    releaseCallgraph();
                    PackManager.v().getPack("wjtp").remove("wjtp.lfp");
                }
                isInitial = false;
                constructCallgraphInternal();
                if(!Scene.v().hasCallGraph())
                    throw new RuntimeException("No callgraph in Scene even after creating one. That's very sad and should never happen.");
                lfp.parseLayoutFileDirect(config.getAnalysisFileConfig().getTargetAPKFile());
                PackManager.v().getPack("wjtp").apply();
                if((jimpleClass instanceof IMemoryBoundedSolver) && ((IMemoryBoundedSolver)jimpleClass).isKilled())
                {
                    logger.warn("Aborted callback collection because of low memory");
                    break;
                }
                if(numPrevEdges < Scene.v().getCallGraph().size())
                    hasChanged = true;
                if(callbackMethods.putAll(jimpleClass.getCallbackMethods()))
                    hasChanged = true;
                if(entrypoints.addAll(jimpleClass.getDynamicManifestComponents()))
                    hasChanged = true;
                if(collectXmlBasedCallbackMethods(lfp, jimpleClass))
                    hasChanged = true;
                if(callbackConfig.getMaxCallbacksPerComponent() > 0)
                {
                    Iterator componentIt = callbackMethods.keySet().iterator();
                    do
                    {
                        if(!componentIt.hasNext())
                            break;
                        SootClass callbackComponent = (SootClass)componentIt.next();
                        if(callbackMethods.get(callbackComponent).size() > callbackConfig.getMaxCallbacksPerComponent())
                        {
                            componentIt.remove();
                            jimpleClass.excludeEntryPoint(callbackComponent);
                        }
                    } while(true);
                }
                depthIdx++;
            } while((callbackConfig.getMaxAnalysisCallbackDepth() <= 0 || depthIdx < callbackConfig.getMaxAnalysisCallbackDepth()) && config.getSootIntegrationMode() != soot.jimple.infoflow.InfoflowConfiguration.SootIntegrationMode.UseExistingCallgraph);
        }
        catch(Exception ex)
        {
            logger.error("Could not calculate callback methods", ex);
            throw ex;
        }
        if(timeoutWatcher != null)
            timeoutWatcher.stop();
        if(memoryWatcher != null)
            memoryWatcher.close();
        break MISSING_BLOCK_LABEL_699;
        Exception exception;
        exception;
        if(timeoutWatcher != null)
            timeoutWatcher.stop();
        if(memoryWatcher != null)
            memoryWatcher.close();
        throw exception;
        AlienFragmentFilter fragmentFilter = new AlienFragmentFilter(invertMap(fragmentClasses));
        fragmentFilter.reset();
        Iterator cbIt = callbackMethods.iterator();
        do
        {
            if(!cbIt.hasNext())
                break;
            Pair pair = (Pair)cbIt.next();
            if(!fragmentFilter.accepts((SootClass)pair.getO1(), ((AndroidCallbackDefinition)pair.getO2()).getTargetMethod()))
                cbIt.remove();
            else
            if(!fragmentFilter.accepts((SootClass)pair.getO1(), ((AndroidCallbackDefinition)pair.getO2()).getTargetMethod().getDeclaringClass()))
                cbIt.remove();
        } while(true);
        if(callbackConfig.getMaxCallbacksPerComponent() > 0)
        {
            Iterator componentIt = callbackMethods.keySet().iterator();
            do
            {
                if(!componentIt.hasNext())
                    break;
                SootClass callbackComponent = (SootClass)componentIt.next();
                if(callbackMethods.get(callbackComponent).size() > callbackConfig.getMaxCallbacksPerComponent())
                    componentIt.remove();
            } while(true);
        }
        PackManager.v().getPack("wjtp").remove("wjtp.lfp");
        PackManager.v().getPack("wjtp").remove("wjtp.ajc");
        boolean abortedEarly = false;
        if((jimpleClass instanceof IMemoryBoundedSolver) && ((IMemoryBoundedSolver)jimpleClass).isKilled())
        {
            logger.warn("Callback analysis aborted early due to time or memory exhaustion");
            abortedEarly = true;
        }
        if(!abortedEarly)
            logger.info("Callback analysis terminated normally");
        if(callbackConfig.isSerializeCallbacks())
        {
            CollectedCallbacks callbacks = new CollectedCallbacks(entryPointClasses, callbackMethods, fragmentClasses);
            CollectedCallbacksSerializer.serialize(callbacks, callbackConfig);
        }
        return;
    }

    protected FlowDroidMemoryWatcher createCallbackMemoryWatcher(AbstractCallbackAnalyzer jimpleClass)
    {
        FlowDroidMemoryWatcher memoryWatcher = new FlowDroidMemoryWatcher(config.getMemoryThreshold());
        memoryWatcher.addSolver((IMemoryBoundedSolver)jimpleClass);
        return memoryWatcher;
    }

    protected FlowDroidTimeoutWatcher createCallbackTimeoutWatcher(InfoflowAndroidConfiguration.CallbackConfiguration callbackConfig, AbstractCallbackAnalyzer analyzer)
    {
        if(callbackConfig.getCallbackAnalysisTimeout() > 0)
        {
            FlowDroidTimeoutWatcher timeoutWatcher = new FlowDroidTimeoutWatcher(callbackConfig.getCallbackAnalysisTimeout());
            timeoutWatcher.addSolver((IMemoryBoundedSolver)analyzer);
            timeoutWatcher.start();
            return timeoutWatcher;
        } else
        {
            return null;
        }
    }

    private MultiMap invertMap(MultiMap original)
    {
        MultiMap newTag = new HashMultiMap();
        for(Iterator iterator = original.keySet().iterator(); iterator.hasNext();)
        {
            Object key = iterator.next();
            Iterator iterator1 = original.get(key).iterator();
            while(iterator1.hasNext()) 
            {
                Object value = iterator1.next();
                newTag.put(value, key);
            }
        }

        return newTag;
    }

    protected void releaseCallgraph()
    {
        if(config.getSootIntegrationMode() == soot.jimple.infoflow.InfoflowConfiguration.SootIntegrationMode.UseExistingCallgraph)
        {
            return;
        } else
        {
            Scene.v().releaseCallGraph();
            Scene.v().releasePointsToAnalysis();
            Scene.v().releaseReachableMethods();
            G.v().resetSpark();
            return;
        }
    }

    private boolean collectXmlBasedCallbackMethods(LayoutFileParser lfp, AbstractCallbackAnalyzer jimpleClass)
    {
        boolean hasNewCallback;
label0:
        {
            SootMethod smViewOnClick = Scene.v().grabMethod("<android.view.View$OnClickListener: void onClick(android.view.View)>");
            hasNewCallback = false;
            Iterator iterator = jimpleClass.getLayoutClasses().keySet().iterator();
            do
            {
                SootClass callbackClass;
                do
                {
                    if(!iterator.hasNext())
                        break label0;
                    callbackClass = (SootClass)iterator.next();
                } while(jimpleClass.isExcludedEntryPoint(callbackClass));
                Set classIds = jimpleClass.getLayoutClasses().get(callbackClass);
                Iterator iterator1 = classIds.iterator();
label1:
                do
                {
label2:
                    {
                        String layoutFileName;
label3:
                        {
                            if(!iterator1.hasNext())
                                break label1;
                            Integer classId = (Integer)iterator1.next();
                            soot.jimple.infoflow.android.resources.ARSCFileParser.AbstractResource resource = resources.findResource(classId.intValue());
                            if(!(resource instanceof soot.jimple.infoflow.android.resources.ARSCFileParser.StringResource))
                                break label2;
                            layoutFileName = ((soot.jimple.infoflow.android.resources.ARSCFileParser.StringResource)resource).getValue();
                            Set callbackMethods = lfp.getCallbackMethods().get(layoutFileName);
                            if(callbackMethods == null)
                                break label3;
                            Iterator iterator2 = callbackMethods.iterator();
                            do
                            {
                                if(!iterator2.hasNext())
                                    break label3;
                                String methodName = (String)iterator2.next();
                                String subSig = (new StringBuilder()).append("void ").append(methodName).append("(android.view.View)").toString();
                                SootClass currentClass = callbackClass;
                                do
                                {
                                    SootMethod callbackMethod = currentClass.getMethodUnsafe(subSig);
                                    SootClass sclass;
                                    if(callbackMethod != null)
                                    {
                                        if(this.callbackMethods.put(callbackClass, new AndroidCallbackDefinition(callbackMethod, smViewOnClick, soot.jimple.infoflow.android.callbacks.AndroidCallbackDefinition.CallbackType.Widget)))
                                            hasNewCallback = true;
                                    } else
                                    {
label4:
                                        {
                                            sclass = currentClass.getSuperclassUnsafe();
                                            if(sclass != null)
                                                break label4;
                                            logger.error(String.format("Callback method %s not found in class %s", new Object[] {
                                                methodName, callbackClass.getName()
                                            }));
                                        }
                                    }
                                    if(true)
                                        break;
                                    currentClass = sclass;
                                } while(true);
                            } while(true);
                        }
                        Set fragments = lfp.getFragments().get(layoutFileName);
                        if(fragments != null)
                        {
                            Iterator iterator3 = fragments.iterator();
                            do
                            {
                                if(!iterator3.hasNext())
                                    break;
                                SootClass fragment = (SootClass)iterator3.next();
                                if(fragmentClasses.put(callbackClass, fragment))
                                    hasNewCallback = true;
                            } while(true);
                        }
                        Set controls = lfp.getUserControls().get(layoutFileName);
                        if(controls != null)
                        {
                            Iterator iterator4 = controls.iterator();
                            while(iterator4.hasNext()) 
                            {
                                AndroidLayoutControl lc = (AndroidLayoutControl)iterator4.next();
                                if(!SystemClassHandler.v().isClassInSystemPackage(lc.getViewClass().getName()))
                                    hasNewCallback |= registerCallbackMethodsForView(callbackClass, lc);
                            }
                        }
                        continue;
                    }
                    logger.error("Unexpected resource type for layout class");
                } while(true);
            } while(true);
        }
        if(fragmentClasses.putAll(jimpleClass.getFragmentClasses()))
            hasNewCallback = true;
        return hasNewCallback;
    }

    private void calculateCallbackMethodsFast(LayoutFileParser lfp, SootClass component)
        throws IOException
    {
        releaseCallgraph();
        createMainMethod(component);
        constructCallgraphInternal();
        Set entryPointClasses = getComponentsToAnalyze(component);
        AbstractCallbackAnalyzer jimpleClass = callbackClasses != null ? ((AbstractCallbackAnalyzer) (new FastCallbackAnalyzer(config, entryPointClasses, callbackClasses))) : ((AbstractCallbackAnalyzer) (new FastCallbackAnalyzer(config, entryPointClasses, callbackFile)));
        if(valueProvider != null)
            jimpleClass.setValueProvider(valueProvider);
        jimpleClass.collectCallbackMethods();
        callbackMethods.putAll(jimpleClass.getCallbackMethods());
        entrypoints.addAll(jimpleClass.getDynamicManifestComponents());
        lfp.parseLayoutFileDirect(config.getAnalysisFileConfig().getTargetAPKFile());
        collectXmlBasedCallbackMethods(lfp, jimpleClass);
        releaseCallgraph();
        createMainMethod(component);
        constructCallgraphInternal();
    }

    private boolean registerCallbackMethodsForView(SootClass callbackClass, AndroidLayoutControl lc)
    {
        if(SystemClassHandler.v().isClassInSystemPackage(callbackClass.getName()))
            return false;
        if(scView == null)
            scView = Scene.v().getSootClass("android.view.View");
        if(!Scene.v().getOrMakeFastHierarchy().canStoreType(lc.getViewClass().getType(), scView.getType()))
            return false;
        SootClass sc = lc.getViewClass();
        Map systemMethods = new HashMap(10000);
        for(Iterator iterator = Scene.v().getActiveHierarchy().getSuperclassesOf(sc).iterator(); iterator.hasNext();)
        {
            SootClass parentClass = (SootClass)iterator.next();
            if(parentClass.getName().startsWith("android."))
            {
                Iterator iterator2 = parentClass.getMethods().iterator();
                while(iterator2.hasNext()) 
                {
                    SootMethod sm = (SootMethod)iterator2.next();
                    if(!sm.isConstructor())
                        systemMethods.put(sm.getSubSignature(), sm);
                }
            }
        }

        boolean changed = false;
        Iterator iterator1 = sc.getMethods().iterator();
        do
        {
            if(!iterator1.hasNext())
                break;
            SootMethod sm = (SootMethod)iterator1.next();
            if(!sm.isConstructor())
            {
                SootMethod parentMethod = (SootMethod)systemMethods.get(sm.getSubSignature());
                if(parentMethod != null)
                    changed |= callbackMethods.put(callbackClass, new AndroidCallbackDefinition(sm, parentMethod, soot.jimple.infoflow.android.callbacks.AndroidCallbackDefinition.CallbackType.Widget));
            }
        } while(true);
        return changed;
    }

    private void createMainMethod(SootClass component)
    {
        if(config.getSootIntegrationMode() == soot.jimple.infoflow.InfoflowConfiguration.SootIntegrationMode.UseExistingCallgraph)
            return;
        entryPointCreator = createEntryPointCreator(component);
        SootMethod dummyMainMethod = entryPointCreator.createDummyMain();
        Scene.v().setEntryPoints(Collections.singletonList(dummyMainMethod));
        if(!dummyMainMethod.getDeclaringClass().isInScene())
            Scene.v().addClass(dummyMainMethod.getDeclaringClass());
        dummyMainMethod.getDeclaringClass().setApplicationClass();
    }

    public ISourceSinkManager getSourceSinkManager()
    {
        return sourceSinkManager;
    }

    private String getClasspath()
    {
        String androidJar = config.getAnalysisFileConfig().getAndroidPlatformDir();
        String apkFileLocation = config.getAnalysisFileConfig().getTargetAPKFile();
        String additionalClasspath = config.getAnalysisFileConfig().getAdditionalClasspath();
        String classpath = forceAndroidJar ? androidJar : Scene.v().getAndroidJarPath(androidJar, apkFileLocation);
        if(additionalClasspath != null && !additionalClasspath.isEmpty())
            classpath = (new StringBuilder()).append(classpath).append(File.pathSeparator).append(additionalClasspath).toString();
        logger.debug((new StringBuilder()).append("soot classpath: ").append(classpath).toString());
        return classpath;
    }

    private void initializeSoot()
    {
        logger.info("Initializing Soot...");
        String androidJar = config.getAnalysisFileConfig().getAndroidPlatformDir();
        String apkFileLocation = config.getAnalysisFileConfig().getTargetAPKFile();
        G.reset();
        Options.v().set_no_bodies_for_excluded(true);
        Options.v().set_allow_phantom_refs(true);
        if(config.getWriteOutputFiles())
            Options.v().set_output_format(1);
        else
            Options.v().set_output_format(12);
        Options.v().set_whole_program(true);
        Options.v().set_process_dir(Collections.singletonList(apkFileLocation));
        if(forceAndroidJar)
            Options.v().set_force_android_jar(androidJar);
        else
            Options.v().set_android_jars(androidJar);
        Options.v().set_src_prec(6);
        Options.v().set_keep_offset(false);
        Options.v().set_keep_line_number(config.getEnableLineNumbers());
        Options.v().set_throw_analysis(3);
        Options.v().set_process_multiple_dex(config.getMergeDexFiles());
        Options.v().set_ignore_resolution_errors(true);
        if(config.getEnableOriginalNames())
            Options.v().setPhaseOption("jb", "use-original-names:true");
        if(sootConfig != null)
            sootConfig.setSootOptions(Options.v(), config);
        Options.v().set_soot_classpath(getClasspath());
        Main.v().autoSetOptions();
        configureCallgraph();
        logger.info("Loading dex files...");
        Scene.v().loadNecessaryClasses();
        PackManager.v().getPack("wjpp").apply();
        LibraryClassPatcher patcher = getLibraryClassPatcher();
        patcher.patchLibraries();
    }

    protected LibraryClassPatcher getLibraryClassPatcher()
    {
        return new LibraryClassPatcher();
    }

    protected void configureCallgraph()
    {
        switch(_cls4..SwitchMap.soot.jimple.infoflow.InfoflowConfiguration.CallgraphAlgorithm[config.getCallgraphAlgorithm().ordinal()])
        {
        case 1: // '\001'
        case 2: // '\002'
            Options.v().setPhaseOption("cg.spark", "on");
            break;

        case 3: // '\003'
            Options.v().setPhaseOption("cg.spark", "on");
            AbstractInfoflow.setGeomPtaSpecificOptions();
            break;

        case 4: // '\004'
            Options.v().setPhaseOption("cg.cha", "on");
            break;

        case 5: // '\005'
            Options.v().setPhaseOption("cg.spark", "on");
            Options.v().setPhaseOption("cg.spark", "rta:true");
            Options.v().setPhaseOption("cg.spark", "on-fly-cg:false");
            break;

        case 6: // '\006'
            Options.v().setPhaseOption("cg.spark", "on");
            Options.v().setPhaseOption("cg.spark", "vta:true");
            break;

        default:
            throw new RuntimeException("Invalid callgraph algorithm");
        }
        if(config.getEnableReflection())
            Options.v().setPhaseOption("cg", "types-for-invoke:true");
    }

    public void constructCallgraph()
    {
        boolean oldRunAnalysis = config.isTaintAnalysisEnabled();
        try
        {
            config.setTaintAnalysisEnabled(false);
            if(!config.getSootIntegrationMode().needsToBuildCallgraph())
                throw new RuntimeException("FlowDroid is configured to use an existing callgraph. Please change this option before trying to create a new callgraph.");
            runInfoflow((ISourceSinkDefinitionProvider)null);
        }
        catch(RuntimeException ex)
        {
            logger.error("Could not construct callgraph", ex);
            throw ex;
        }
        config.setTaintAnalysisEnabled(oldRunAnalysis);
        break MISSING_BLOCK_LABEL_87;
        Exception exception;
        exception;
        config.setTaintAnalysisEnabled(oldRunAnalysis);
        throw exception;
    }

    public InfoflowResults runInfoflow(Set sources, Set sinks)
        throws IOException, XmlPullParserException
    {
        final Set sourceDefs = new HashSet(sources.size());
        final Set sinkDefs = new HashSet(sinks.size());
        AndroidMethod am;
        for(Iterator iterator = sources.iterator(); iterator.hasNext(); sourceDefs.add(new MethodSourceSinkDefinition(am)))
            am = (AndroidMethod)iterator.next();

        AndroidMethod am;
        for(Iterator iterator1 = sinks.iterator(); iterator1.hasNext(); sinkDefs.add(new MethodSourceSinkDefinition(am)))
            am = (AndroidMethod)iterator1.next();

        ISourceSinkDefinitionProvider parser = new ISourceSinkDefinitionProvider() {

            public Set getSources()
            {
                return sourceDefs;
            }

            public Set getSinks()
            {
                return sinkDefs;
            }

            public Set getAllMethods()
            {
                Set sourcesSinks = new HashSet(sourceDefs.size() + sinkDefs.size());
                sourcesSinks.addAll(sourceDefs);
                sourcesSinks.addAll(sinkDefs);
                return sourcesSinks;
            }

            public volatile Collection getAllMethods()
            {
                return getAllMethods();
            }

            public volatile Collection getSinks()
            {
                return getSinks();
            }

            public volatile Collection getSources()
            {
                return getSources();
            }

            final Set val$sourceDefs;
            final Set val$sinkDefs;
            final SetupApplication this$0;

            
            {
                this.this$0 = SetupApplication.this;
                sourceDefs = set;
                sinkDefs = set1;
                super();
            }
        }
;
        return runInfoflow(parser);
    }

    public InfoflowResults runInfoflow(String sourceSinkFile)
        throws IOException, XmlPullParserException
    {
        if(sourceSinkFile != null && !sourceSinkFile.isEmpty())
            config.getAnalysisFileConfig().setSourceSinkFile(sourceSinkFile);
        return runInfoflow();
    }

    public InfoflowResults runInfoflow()
        throws IOException, XmlPullParserException
    {
        String sourceSinkFile = config.getAnalysisFileConfig().getSourceSinkFile();
        if(sourceSinkFile == null || sourceSinkFile.isEmpty())
            throw new RuntimeException("No source/sink file specified for the data flow analysis");
        String fileExtension = sourceSinkFile.substring(sourceSinkFile.lastIndexOf("."));
        fileExtension = fileExtension.toLowerCase();
        ISourceSinkDefinitionProvider parser = null;
        try
        {
            if(fileExtension.equals(".xml"))
                parser = XMLSourceSinkParser.fromFile(sourceSinkFile, new ConfigurationBasedCategoryFilter(config.getSourceSinkConfig()));
            else
            if(fileExtension.equals(".txt"))
                parser = PermissionMethodParser.fromFile(sourceSinkFile);
            else
            if(fileExtension.equals(".rifl"))
                parser = new RIFLSourceSinkDefinitionProvider(sourceSinkFile);
            else
                throw new UnsupportedSourceSinkFormatException("The Inputfile isn't a .txt or .xml file.");
        }
        catch(SAXException ex)
        {
            throw new IOException("Could not read XML file", ex);
        }
        return runInfoflow(parser);
    }

    public InfoflowResults runInfoflow(ISourceSinkDefinitionProvider sourcesAndSinks)
    {
        collectedSources = config.getLogSourcesAndSinks() ? ((Set) (new HashSet())) : null;
        collectedSinks = config.getLogSourcesAndSinks() ? ((Set) (new HashSet())) : null;
        sourceSinkProvider = sourcesAndSinks;
        infoflow = null;
        if(config.getSourceSinkConfig().getEnableLifecycleSources() && config.getIccConfig().isIccEnabled())
        {
            logger.warn("ICC model specified, automatically disabling lifecycle sources");
            config.getSourceSinkConfig().setEnableLifecycleSources(false);
        }
        if(config.getSootIntegrationMode() == soot.jimple.infoflow.InfoflowConfiguration.SootIntegrationMode.CreateNewInstance)
        {
            G.reset();
            initializeSoot();
        }
        try
        {
            parseAppResources();
        }
        catch(Exception e)
        {
            logger.error("Parse app resource failed", e);
            throw new RuntimeException("Parse app resource failed", e);
        }
        MultiRunResultAggregator resultAggregator = new MultiRunResultAggregator();
        if(entrypoints == null || entrypoints.isEmpty())
        {
            logger.warn("No entry points");
            return null;
        }
        if(config.getOneComponentAtATime())
        {
            SootClass entrypoint;
            for(List entrypointWorklist = new ArrayList(entrypoints); !entrypointWorklist.isEmpty(); processEntryPoint(sourcesAndSinks, resultAggregator, entrypointWorklist.size(), entrypoint))
                entrypoint = (SootClass)entrypointWorklist.remove(0);

        } else
        {
            processEntryPoint(sourcesAndSinks, resultAggregator, -1, null);
        }
        serializeResults(resultAggregator.getAggregatedResults(), resultAggregator.getLastICFG());
        infoflow = null;
        resultAggregator.clearLastResults();
        return resultAggregator.getAggregatedResults();
    }

    protected void processEntryPoint(ISourceSinkDefinitionProvider sourcesAndSinks, MultiRunResultAggregator resultAggregator, int numEntryPoints, SootClass entrypoint)
    {
        long beforeEntryPoint;
        long callbackDuration;
        beforeEntryPoint = System.nanoTime();
        resultAggregator.clearLastResults();
        callbackDuration = System.nanoTime();
        try
        {
            if(config.getOneComponentAtATime())
                calculateCallbacks(sourcesAndSinks, entrypoint);
            else
                calculateCallbacks(sourcesAndSinks);
        }
        catch(Exception e)
        {
            logger.error((new StringBuilder()).append("Callgraph construction failed: ").append(e.getMessage()).toString(), e);
            throw new RuntimeException("Callgraph construction failed", e);
        }
        callbackDuration = Math.round((double)(System.nanoTime() - callbackDuration) / 1000000000D);
        logger.info(String.format("Collecting callbacks and building a callgraph took %d seconds", new Object[] {
            Integer.valueOf((int)callbackDuration)
        }));
        Collection sources = getSources();
        Collection sinks = getSinks();
        String apkFileLocation = config.getAnalysisFileConfig().getTargetAPKFile();
        if(config.getOneComponentAtATime())
            logger.info("Running data flow analysis on {} (component {}/{}: {}) with {} sources and {} sinks...", new Object[] {
                apkFileLocation, Integer.valueOf(entrypoints.size() - numEntryPoints), Integer.valueOf(entrypoints.size()), entrypoint, Integer.valueOf(sources != null ? sources.size() : 0), Integer.valueOf(sinks != null ? sinks.size() : 0)
            });
        else
            logger.info("Running data flow analysis on {} with {} sources and {} sinks...", new Object[] {
                apkFileLocation, Integer.valueOf(sources != null ? sources.size() : 0), Integer.valueOf(sinks != null ? sinks.size() : 0)
            });
        if(config.getOneComponentAtATime() && config.getSootIntegrationMode().needsToBuildCallgraph())
        {
            createMainMethod(entrypoint);
            constructCallgraphInternal();
        }
        infoflow = createInfoflow();
        infoflow.addResultsAvailableHandler(resultAggregator);
        infoflow.runAnalysis(sourceSinkManager, entryPointCreator.getGeneratedMainMethod());
        if(config.getLogSourcesAndSinks() && infoflow.getCollectedSources() != null)
            collectedSources.addAll(infoflow.getCollectedSources());
        if(config.getLogSourcesAndSinks() && infoflow.getCollectedSinks() != null)
            collectedSinks.addAll(infoflow.getCollectedSinks());
        int resCount = resultAggregator.getLastResults() != null ? resultAggregator.getLastResults().size() : 0;
        if(config.getOneComponentAtATime())
            logger.info("Found {} leaks for component {}", Integer.valueOf(resCount), entrypoint);
        else
            logger.info("Found {} leaks", Integer.valueOf(resCount));
        InfoflowResults lastResults = resultAggregator.getLastResults();
        if(lastResults != null)
        {
            InfoflowPerformanceData perfData = lastResults.getPerformanceData();
            if(perfData == null)
                lastResults.setPerformanceData(perfData = new InfoflowPerformanceData());
            perfData.setCallgraphConstructionSeconds((int)callbackDuration);
            perfData.setTotalRuntimeSeconds((int)Math.round((double)(System.nanoTime() - beforeEntryPoint) / 1000000000D));
        }
        callbackMethods.clear();
        fragmentClasses.clear();
        ResultsAvailableHandler handler;
        for(Iterator iterator = resultsAvailableHandlers.iterator(); iterator.hasNext(); handler.onResultsAvailable(resultAggregator.getLastICFG(), resultAggregator.getLastResults()))
            handler = (ResultsAvailableHandler)iterator.next();

        return;
    }

    protected void serializeResults(InfoflowResults results, IInfoflowCFG cfg)
    {
        String resultsFile = config.getAnalysisFileConfig().getOutputFile();
        if(resultsFile != null && !resultsFile.isEmpty())
        {
            InfoflowResultsSerializer serializer = new InfoflowResultsSerializer(cfg, config);
            try
            {
                serializer.serialize(results, resultsFile);
            }
            catch(IOException ex)
            {
                System.err.println((new StringBuilder()).append("Could not write data flow results to file: ").append(ex.getMessage()).toString());
                ex.printStackTrace();
            }
            catch(XMLStreamException ex)
            {
                System.err.println((new StringBuilder()).append("Could not write data flow results to file: ").append(ex.getMessage()).toString());
                ex.printStackTrace();
            }
        }
    }

    private IInPlaceInfoflow createInfoflow()
    {
        if(config.getSootIntegrationMode().needsToBuildCallgraph())
        {
            if(entryPointCreator == null)
                throw new RuntimeException("No entry point available");
            if(entryPointCreator.getComponentToEntryPointInfo() == null)
                throw new RuntimeException("No information about component entry points available");
        }
        Collection lifecycleMethods = Collections.emptySet();
        if(entryPointCreator != null)
        {
            ComponentEntryPointCollection entryPoints = entryPointCreator.getComponentToEntryPointInfo();
            if(entryPoints != null)
                lifecycleMethods = entryPoints.getLifecycleMethods();
        }
        IInPlaceInfoflow info = createInfoflowInternal(lifecycleMethods);
        if(ipcManager != null)
            info.setIPCManager(ipcManager);
        info.setConfig(config);
        info.setSootConfig(sootConfig);
        info.setTaintWrapper(taintWrapper);
        info.setTaintPropagationHandler(taintPropagationHandler);
        info.setBackwardsPropagationHandler(backwardsPropagationHandler);
        info.setMemoryManagerFactory(new IMemoryManagerFactory() {

            public IMemoryManager getMemoryManager(boolean tracingEnabled, soot.jimple.infoflow.data.FlowDroidMemoryManager.PathDataErasureMode erasePathData)
            {
                return new AndroidMemoryManager(tracingEnabled, erasePathData, entrypoints);
            }

            final SetupApplication this$0;

            
            {
                this.this$0 = SetupApplication.this;
                super();
            }
        }
);
        info.setMemoryManagerFactory(null);
        info.setPostProcessors(Collections.singleton(new PostAnalysisHandler() {

            public InfoflowResults onResultsAvailable(InfoflowResults results, IInfoflowCFG cfg)
            {
                InfoflowAndroidConfiguration.IccConfiguration iccConfig = config.getIccConfig();
                if(!iccConfig.isIccResultsPurifyEnabled());
                return results;
            }

            final SetupApplication this$0;

            
            {
                this.this$0 = SetupApplication.this;
                super();
            }
        }
));
        return info;
    }

    protected IInPlaceInfoflow createInfoflowInternal(Collection lifecycleMethods)
    {
        String androidJar = config.getAnalysisFileConfig().getAndroidPlatformDir();
        return new InPlaceInfoflow(androidJar, forceAndroidJar, cfgFactory, lifecycleMethods);
    }

    private AndroidEntryPointCreator createEntryPointCreator(SootClass component)
    {
        Set components = getComponentsToAnalyze(component);
        if(entryPointCreator == null)
        {
            entryPointCreator = createEntryPointCreator(components);
        } else
        {
            entryPointCreator.removeGeneratedMethods(false);
            entryPointCreator.reset();
        }
        MultiMap callbackMethodSigs = new HashMultiMap();
        if(component == null)
        {
            Iterator iterator = callbackMethods.keySet().iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                SootClass sc = (SootClass)iterator.next();
                Set callbackDefs = callbackMethods.get(sc);
                if(callbackDefs != null)
                {
                    Iterator iterator2 = callbackDefs.iterator();
                    while(iterator2.hasNext()) 
                    {
                        AndroidCallbackDefinition cd = (AndroidCallbackDefinition)iterator2.next();
                        callbackMethodSigs.put(sc, cd.getTargetMethod());
                    }
                }
            } while(true);
        } else
        {
            Iterator iterator1 = components.iterator();
            do
            {
                if(!iterator1.hasNext())
                    break;
                SootClass sc = (SootClass)iterator1.next();
                Set callbackDefs = callbackMethods.get(sc);
                if(callbackDefs != null)
                {
                    Iterator iterator3 = callbackDefs.iterator();
                    while(iterator3.hasNext()) 
                    {
                        AndroidCallbackDefinition cd = (AndroidCallbackDefinition)iterator3.next();
                        callbackMethodSigs.put(sc, cd.getTargetMethod());
                    }
                }
            } while(true);
        }
        entryPointCreator.setCallbackFunctions(callbackMethodSigs);
        entryPointCreator.setFragments(fragmentClasses);
        entryPointCreator.setComponents(components);
        return entryPointCreator;
    }

    protected AndroidEntryPointCreator createEntryPointCreator(Set components)
    {
        return new AndroidEntryPointCreator(manifest, components);
    }

    private Set getComponentsToAnalyze(SootClass component)
    {
        if(component == null)
            return entrypoints;
        Set components = new HashSet(2);
        components.add(component);
        IAndroidApplication app = manifest.getApplication();
        if(app != null)
        {
            String applicationName = app.getName();
            if(applicationName != null && !applicationName.isEmpty())
                components.add(Scene.v().getSootClassUnsafe(applicationName));
        }
        return components;
    }

    public SootMethod getDummyMainMethod()
    {
        return entryPointCreator.getGeneratedMainMethod();
    }

    public IInfoflowConfig getSootConfig()
    {
        return sootConfig;
    }

    public void setSootConfig(IInfoflowConfig config)
    {
        sootConfig = config;
    }

    public void setIcfgFactory(BiDirICFGFactory factory)
    {
        cfgFactory = factory;
    }

    public InfoflowAndroidConfiguration getConfig()
    {
        return config;
    }

    public void setCallbackFile(String callbackFile)
    {
        this.callbackFile = callbackFile;
    }

    public void addPreprocessor(PreAnalysisHandler preprocessor)
    {
        preprocessors.add(preprocessor);
    }

    public void addResultsAvailableHandler(ResultsAvailableHandler handler)
    {
        resultsAvailableHandlers.add(handler);
    }

    public void clearResultsAvailableHandlers()
    {
        resultsAvailableHandlers.clear();
    }

    public void abortAnalysis()
    {
        if(infoflow != null)
            infoflow.abortAnalysis();
    }

    public void setIpcManager(IIPCManager ipcManager)
    {
        this.ipcManager = ipcManager;
    }

    public void setTaintPropagationHandler(TaintPropagationHandler taintPropagationHandler)
    {
        this.taintPropagationHandler = taintPropagationHandler;
    }

    public void setBackwardsPropagationHandler(TaintPropagationHandler backwardsPropagationHandler)
    {
        this.backwardsPropagationHandler = backwardsPropagationHandler;
    }

    public void setValueProvider(IValueProvider valueProvider)
    {
        this.valueProvider = valueProvider;
    }

    public void removeSimulatedCodeElements()
    {
        for(Iterator scIt = Scene.v().getClasses().iterator(); scIt.hasNext();)
        {
            SootClass sc = (SootClass)scIt.next();
            if(sc.hasTag("SimulatedCodeElementTag"))
            {
                scIt.remove();
            } else
            {
                Iterator smIt = sc.getMethods().iterator();
                do
                {
                    if(!smIt.hasNext())
                        break;
                    SootMethod sm = (SootMethod)smIt.next();
                    if(sm.hasTag("SimulatedCodeElementTag"))
                        smIt.remove();
                } while(true);
                Iterator sfIt = sc.getFields().iterator();
                while(sfIt.hasNext()) 
                {
                    SootField sf = (SootField)sfIt.next();
                    if(sf.hasTag("SimulatedCodeElementTag"))
                        sfIt.remove();
                }
            }
        }

    }

    private final Logger logger;
    protected ISourceSinkDefinitionProvider sourceSinkProvider;
    protected MultiMap callbackMethods;
    protected MultiMap fragmentClasses;
    protected InfoflowAndroidConfiguration config;
    protected Set entrypoints;
    protected Set callbackClasses;
    protected AndroidEntryPointCreator entryPointCreator;
    protected IccInstrumenter iccInstrumenter;
    protected ARSCFileParser resources;
    protected IManifestHandler manifest;
    protected IValueProvider valueProvider;
    protected final boolean forceAndroidJar;
    protected ITaintPropagationWrapper taintWrapper;
    protected ISourceSinkManager sourceSinkManager;
    protected IInfoflowConfig sootConfig;
    protected BiDirICFGFactory cfgFactory;
    protected IIPCManager ipcManager;
    protected Set collectedSources;
    protected Set collectedSinks;
    protected String callbackFile;
    protected SootClass scView;
    protected Set preprocessors;
    protected Set resultsAvailableHandlers;
    protected TaintPropagationHandler taintPropagationHandler;
    protected TaintPropagationHandler backwardsPropagationHandler;
    protected IInPlaceInfoflow infoflow;
}
