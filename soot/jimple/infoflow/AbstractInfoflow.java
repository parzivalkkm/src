// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractInfoflow.java

package soot.jimple.infoflow;

import java.io.File;
import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.jimple.infoflow.cfg.BiDirICFGFactory;
import soot.jimple.infoflow.cfg.DefaultBiDiICFGFactory;
import soot.jimple.infoflow.cfg.LibraryClassPatcher;
import soot.jimple.infoflow.config.IInfoflowConfig;
import soot.jimple.infoflow.data.pathBuilders.IPathBuilderFactory;
import soot.jimple.infoflow.entryPointCreators.DefaultEntryPointCreator;
import soot.jimple.infoflow.entryPointCreators.IEntryPointCreator;
import soot.jimple.infoflow.handlers.PreAnalysisHandler;
import soot.jimple.infoflow.ipc.DefaultIPCManager;
import soot.jimple.infoflow.ipc.IIPCManager;
import soot.jimple.infoflow.nativeCallHandler.DefaultNativeCallHandler;
import soot.jimple.infoflow.nativeCallHandler.INativeCallHandler;
import soot.jimple.infoflow.sourcesSinks.manager.DefaultSourceSinkManager;
import soot.jimple.infoflow.taintWrappers.ITaintPropagationWrapper;
import soot.options.Options;
import soot.util.Chain;

// Referenced classes of package soot.jimple.infoflow:
//            InfoflowConfiguration, IInfoflow

public abstract class AbstractInfoflow
    implements IInfoflow
{

    public AbstractInfoflow()
    {
        this(null, "", false);
    }

    public AbstractInfoflow(BiDirICFGFactory icfgFactory, String androidPath, boolean forceAndroidJar)
    {
        logger = LoggerFactory.getLogger(getClass());
        config = new InfoflowConfiguration();
        nativeCallHandler = new DefaultNativeCallHandler();
        ipcManager = new DefaultIPCManager(new ArrayList());
        preProcessors = Collections.emptyList();
        postProcessors = Collections.emptyList();
        if(icfgFactory == null)
        {
            DefaultBiDiICFGFactory factory = new DefaultBiDiICFGFactory();
            factory.setIsAndroid(androidPath != null && !androidPath.isEmpty());
            this.icfgFactory = factory;
        } else
        {
            this.icfgFactory = icfgFactory;
        }
        this.androidPath = androidPath;
        this.forceAndroidJar = forceAndroidJar;
    }

    public InfoflowConfiguration getConfig()
    {
        return config;
    }

    public void setConfig(InfoflowConfiguration config)
    {
        this.config = config;
    }

    public void setTaintWrapper(ITaintPropagationWrapper wrapper)
    {
        taintWrapper = wrapper;
    }

    public void setNativeCallHandler(INativeCallHandler handler)
    {
        nativeCallHandler = handler;
    }

    public ITaintPropagationWrapper getTaintWrapper()
    {
        return taintWrapper;
    }

    public void setPreProcessors(Collection preprocessors)
    {
        preProcessors = preprocessors;
    }

    public void setPostProcessors(Collection postprocessors)
    {
        postProcessors = postprocessors;
    }

    public void computeInfoflow(String appPath, String libPath, IEntryPointCreator entryPointCreator, List sources, List sinks)
    {
        computeInfoflow(appPath, libPath, entryPointCreator, ((soot.jimple.infoflow.sourcesSinks.manager.ISourceSinkManager) (new DefaultSourceSinkManager(sources, sinks))));
    }

    public void computeInfoflow(String appPath, String libPath, Collection entryPoints, Collection sources, Collection sinks)
    {
        computeInfoflow(appPath, libPath, ((IEntryPointCreator) (new DefaultEntryPointCreator(entryPoints))), ((soot.jimple.infoflow.sourcesSinks.manager.ISourceSinkManager) (new DefaultSourceSinkManager(sources, sinks))));
    }

    public void computeInfoflow(String libPath, String appPath, String entryPoint, Collection sources, Collection sinks)
    {
        computeInfoflow(appPath, libPath, entryPoint, ((soot.jimple.infoflow.sourcesSinks.manager.ISourceSinkManager) (new DefaultSourceSinkManager(sources, sinks))));
    }

    private String appendClasspath(String appPath, String libPath)
    {
        String s = appPath == null || appPath.isEmpty() ? "" : appPath;
        if(libPath != null && !libPath.isEmpty())
        {
            if(!s.isEmpty())
                s = (new StringBuilder()).append(s).append(File.pathSeparator).toString();
            s = (new StringBuilder()).append(s).append(libPath).toString();
        }
        return s;
    }

    protected void initializeSoot(String appPath, String libPath, Collection classes)
    {
        initializeSoot(appPath, libPath, classes, "");
    }

    protected void initializeSoot(String appPath, String libPath, Collection classes, String extraSeed)
    {
        if(config.getSootIntegrationMode().needsToInitializeSoot())
        {
            logger.info("Resetting Soot...");
            G.reset();
            Options.v().set_no_bodies_for_excluded(true);
            Options.v().set_allow_phantom_refs(true);
            if(config.getWriteOutputFiles())
                Options.v().set_output_format(1);
            else
                Options.v().set_output_format(12);
            if(config.getCallgraphAlgorithm() == InfoflowConfiguration.CallgraphAlgorithm.OnDemand)
            {
                Options.v().set_soot_classpath(libPath);
                if(appPath != null)
                {
                    List processDirs = new LinkedList();
                    String as[] = appPath.split(File.pathSeparator);
                    int i = as.length;
                    for(int j = 0; j < i; j++)
                    {
                        String ap = as[j];
                        processDirs.add(ap);
                    }

                    Options.v().set_process_dir(processDirs);
                }
            } else
            {
                Options.v().set_soot_classpath(appendClasspath(appPath, libPath));
            }
            Options.v().setPhaseOption("jb.ulp", "off");
            setSourcePrec();
        }
        if(config.getSootIntegrationMode().needsToBuildCallgraph())
        {
            static class _cls1
            {

                static final int $SwitchMap$soot$jimple$infoflow$InfoflowConfiguration$CallgraphAlgorithm[];

                static 
                {
                    $SwitchMap$soot$jimple$infoflow$InfoflowConfiguration$CallgraphAlgorithm = new int[InfoflowConfiguration.CallgraphAlgorithm.values().length];
                    try
                    {
                        $SwitchMap$soot$jimple$infoflow$InfoflowConfiguration$CallgraphAlgorithm[InfoflowConfiguration.CallgraphAlgorithm.AutomaticSelection.ordinal()] = 1;
                    }
                    catch(NoSuchFieldError nosuchfielderror) { }
                    try
                    {
                        $SwitchMap$soot$jimple$infoflow$InfoflowConfiguration$CallgraphAlgorithm[InfoflowConfiguration.CallgraphAlgorithm.CHA.ordinal()] = 2;
                    }
                    catch(NoSuchFieldError nosuchfielderror1) { }
                    try
                    {
                        $SwitchMap$soot$jimple$infoflow$InfoflowConfiguration$CallgraphAlgorithm[InfoflowConfiguration.CallgraphAlgorithm.RTA.ordinal()] = 3;
                    }
                    catch(NoSuchFieldError nosuchfielderror2) { }
                    try
                    {
                        $SwitchMap$soot$jimple$infoflow$InfoflowConfiguration$CallgraphAlgorithm[InfoflowConfiguration.CallgraphAlgorithm.VTA.ordinal()] = 4;
                    }
                    catch(NoSuchFieldError nosuchfielderror3) { }
                    try
                    {
                        $SwitchMap$soot$jimple$infoflow$InfoflowConfiguration$CallgraphAlgorithm[InfoflowConfiguration.CallgraphAlgorithm.SPARK.ordinal()] = 5;
                    }
                    catch(NoSuchFieldError nosuchfielderror4) { }
                    try
                    {
                        $SwitchMap$soot$jimple$infoflow$InfoflowConfiguration$CallgraphAlgorithm[InfoflowConfiguration.CallgraphAlgorithm.GEOM.ordinal()] = 6;
                    }
                    catch(NoSuchFieldError nosuchfielderror5) { }
                    try
                    {
                        $SwitchMap$soot$jimple$infoflow$InfoflowConfiguration$CallgraphAlgorithm[InfoflowConfiguration.CallgraphAlgorithm.OnDemand.ordinal()] = 7;
                    }
                    catch(NoSuchFieldError nosuchfielderror6) { }
                }
            }

            switch(_cls1..SwitchMap.soot.jimple.infoflow.InfoflowConfiguration.CallgraphAlgorithm[config.getCallgraphAlgorithm().ordinal()])
            {
            case 1: // '\001'
                if(extraSeed == null || extraSeed.isEmpty())
                    setSparkOptions();
                else
                    setChaOptions();
                break;

            case 2: // '\002'
                setChaOptions();
                break;

            case 3: // '\003'
                Options.v().setPhaseOption("cg.spark", "on");
                Options.v().setPhaseOption("cg.spark", "rta:true");
                Options.v().setPhaseOption("cg.spark", "on-fly-cg:false");
                Options.v().setPhaseOption("cg.spark", "string-constants:true");
                break;

            case 4: // '\004'
                Options.v().setPhaseOption("cg.spark", "on");
                Options.v().setPhaseOption("cg.spark", "vta:true");
                Options.v().setPhaseOption("cg.spark", "string-constants:true");
                break;

            case 5: // '\005'
                setSparkOptions();
                break;

            case 6: // '\006'
                setSparkOptions();
                setGeomPtaSpecificOptions();
                break;

            default:
                throw new RuntimeException("Invalid callgraph algorithm");

            case 7: // '\007'
                break;
            }
            if(config.getCallgraphAlgorithm() != InfoflowConfiguration.CallgraphAlgorithm.OnDemand)
            {
                Options.v().set_whole_program(true);
                Options.v().setPhaseOption("cg", "trim-clinit:false");
                if(config.getEnableReflection())
                    Options.v().setPhaseOption("cg", "types-for-invoke:true");
            }
        }
        if(config.getSootIntegrationMode().needsToInitializeSoot())
        {
            if(sootConfig != null)
                sootConfig.setSootOptions(Options.v(), config);
            String className;
            for(Iterator iterator = classes.iterator(); iterator.hasNext(); Scene.v().addBasicClass(className, 3))
                className = (String)iterator.next();

            Scene.v().loadNecessaryClasses();
            logger.info("Basic class loading done.");
            boolean hasClasses = false;
            Iterator iterator1 = classes.iterator();
            do
            {
                if(!iterator1.hasNext())
                    break;
                String className = (String)iterator1.next();
                SootClass c = Scene.v().forceResolve(className, 3);
                if(c != null)
                {
                    c.setApplicationClass();
                    if(!c.isPhantomClass() && !c.isPhantom())
                        hasClasses = true;
                }
            } while(true);
            if(!hasClasses)
            {
                logger.error("Only phantom classes loaded, skipping analysis...");
                return;
            }
        }
    }

    protected void setSourcePrec()
    {
        if(!androidPath.isEmpty())
        {
            Options.v().set_src_prec(6);
            if(forceAndroidJar)
                Options.v().set_force_android_jar(androidPath);
            else
                Options.v().set_android_jars(androidPath);
        } else
        {
            Options.v().set_src_prec(4);
        }
    }

    private void setChaOptions()
    {
        Options.v().setPhaseOption("cg.cha", "on");
    }

    private void setSparkOptions()
    {
        Options.v().setPhaseOption("cg.spark", "on");
        Options.v().setPhaseOption("cg.spark", "string-constants:true");
    }

    public static void setGeomPtaSpecificOptions()
    {
        Options.v().setPhaseOption("cg.spark", "geom-pta:true");
        Options.v().setPhaseOption("cg.spark", "geom-encoding:Geom");
        Options.v().setPhaseOption("cg.spark", "geom-worklist:PQ");
    }

    public void setSootConfig(IInfoflowConfig config)
    {
        sootConfig = config;
    }

    public void setIPCManager(IIPCManager ipcManager)
    {
        this.ipcManager = ipcManager;
    }

    public void setPathBuilderFactory(IPathBuilderFactory factory)
    {
        pathBuilderFactory = factory;
    }

    protected void constructCallgraph()
    {
        if(config.getSootIntegrationMode().needsToBuildCallgraph())
        {
            if(ipcManager != null)
                ipcManager.updateJimpleForICC();
            PreAnalysisHandler tr;
            for(Iterator iterator = preProcessors.iterator(); iterator.hasNext(); tr.onBeforeCallgraphConstruction())
                tr = (PreAnalysisHandler)iterator.next();

            LibraryClassPatcher patcher = getLibraryClassPatcher();
            patcher.patchLibraries();
            Iterator iterator2 = Scene.v().getClasses().iterator();
            do
            {
                if(!iterator2.hasNext())
                    break;
                SootClass sc = (SootClass)iterator2.next();
                if(sc.resolvingLevel() == 0)
                {
                    sc.setResolvingLevel(3);
                    sc.setPhantomClass();
                }
            } while(true);
            if(config.getCallgraphAlgorithm() != InfoflowConfiguration.CallgraphAlgorithm.OnDemand && !Scene.v().hasCallGraph())
            {
                PackManager.v().getPack("wjpp").apply();
                PackManager.v().getPack("cg").apply();
            }
        }
        hierarchy = Scene.v().getOrMakeFastHierarchy();
        if(config.getSootIntegrationMode().needsToBuildCallgraph())
        {
            PreAnalysisHandler tr;
            for(Iterator iterator1 = preProcessors.iterator(); iterator1.hasNext(); tr.onAfterCallgraphConstruction())
                tr = (PreAnalysisHandler)iterator1.next();

        }
    }

    protected LibraryClassPatcher getLibraryClassPatcher()
    {
        return new LibraryClassPatcher();
    }

    private final Logger logger;
    protected IPathBuilderFactory pathBuilderFactory;
    protected InfoflowConfiguration config;
    protected ITaintPropagationWrapper taintWrapper;
    protected INativeCallHandler nativeCallHandler;
    protected IIPCManager ipcManager;
    protected final BiDirICFGFactory icfgFactory;
    protected Collection preProcessors;
    protected Collection postProcessors;
    protected final String androidPath;
    protected final boolean forceAndroidJar;
    protected IInfoflowConfig sootConfig;
    protected FastHierarchy hierarchy;
}
