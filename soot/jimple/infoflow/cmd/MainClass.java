// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MainClass.java

package soot.jimple.infoflow.cmd;

import java.io.*;
import java.util.*;
import org.apache.commons.cli.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.jimple.infoflow.InfoflowConfiguration;
import soot.jimple.infoflow.android.InfoflowAndroidConfiguration;
import soot.jimple.infoflow.android.SetupApplication;
import soot.jimple.infoflow.android.config.XMLConfigurationParser;
import soot.jimple.infoflow.handlers.PreAnalysisHandler;
import soot.jimple.infoflow.methodSummary.data.provider.IMethodSummaryProvider;
import soot.jimple.infoflow.methodSummary.data.provider.LazySummaryProvider;
import soot.jimple.infoflow.methodSummary.data.summary.ClassMethodSummaries;
import soot.jimple.infoflow.methodSummary.taintWrappers.*;
import soot.jimple.infoflow.taintWrappers.*;
import soot.util.HashMultiMap;
import soot.util.MultiMap;

// Referenced classes of package soot.jimple.infoflow.cmd:
//            AbortAnalysisException

public class MainClass
{

    protected MainClass()
    {
        analyzer = null;
        filesToSkip = new HashSet();
        initializeCommandLineOptions();
    }

    private void initializeCommandLineOptions()
    {
        options.addOption("?", "help", false, "Print this help message");
        options.addOption("c", "configfile", true, "Use the given configuration file");
        options.addOption("a", "apkfile", true, "APK file to analyze");
        options.addOption("p", "platformsdir", true, "Path to the platforms directory from the Android SDK");
        options.addOption("s", "sourcessinksfile", true, "Definition file for sources and sinks");
        options.addOption("o", "outputfile", true, "Output XML file for the discovered data flows");
        options.addOption("ac", "additionalclasspath", true, "Additional JAR file that shal be put on the classpath");
        options.addOption("si", "skipapkfile", true, "APK file to skip when processing a directory of input files");
        options.addOption("wj", "writejimplefiles", true, "Write out the Jimple files");
        options.addOption("dt", "timeout", true, "Timeout for the main data flow analysis");
        options.addOption("ct", "callbacktimeout", true, "Timeout for the callback collection phase");
        options.addOption("rt", "resulttimeout", true, "Timeout for the result collection phase");
        options.addOption("ns", "nostatic", false, "Do not track static data flows");
        options.addOption("nc", "nocallbacks", false, "Do not analyze Android callbacks");
        options.addOption("ne", "noexceptions", false, "Do not track taints across exceptional control flow edges");
        options.addOption("nt", "notypechecking", false, "Disable type checking during taint propagation");
        options.addOption("r", "enablereflection", false, "Enable support for reflective method calls");
        options.addOption("ms", "missingsummariesoutputfile", true, "Outputs a file with information about which summaries are missing");
        options.addOption("ol", "outputlinenumbers", false, "Enable the output of bytecode line numbers associated with sources and sinks in XML results");
        options.addOption("on", "originalnames", false, "Enable the usage of original variablenames if available");
        options.addOption("tw", "taintwrapper", true, "Use the specified taint wrapper algorithm (NONE, EASY, STUBDROID, MULTI)");
        options.addOption("t", "taintwrapperfile", true, "Definition file for the taint wrapper");
        options.addOption("al", "aplength", true, "Maximum access path length");
        options.addOption("nr", "nothischainreduction", false, "Disable reduction of inner class chains");
        options.addOption("af", "aliasflowins", false, "Use a flow-insensitive alias analysis");
        options.addOption("cp", "paths", false, "Compute the taint propagation paths and not just source-to-sink connections. This is a shorthand notation for -pr fast.");
        options.addOption("ls", "logsourcesandsinks", false, "Write the discovered sources and sinks to the log output");
        options.addOption("mt", "maxthreadnum", true, "Limit the maximum number of threads to the given value");
        options.addOption("ot", "onecomponentatatime", false, "Analyze one Android component at a time");
        options.addOption("os", "onesourceatatime", false, "Analyze one source at a time");
        options.addOption("sp", "sequentialpathprocessing", false, "Process the result paths sequentially instead of in parallel");
        options.addOption("sa", "singlejoinpointabstraction", false, "Only use a single abstraction at join points, i.e., do not support multiple sources for one value");
        options.addOption("mc", "maxcallbackspercomponent", true, "Eliminate Android components that have more than the given number of callbacks");
        options.addOption("md", "maxcallbacksdepth", true, "Only analyze callback chains up to the given depth");
        options.addOption("d", "mergedexfiles", false, "Merge all dex files in the given APK file into one analysis target");
        options.addOption("ps", "pathspecificresults", false, "Report different results for same source/sink pairs if they differ in their propagation paths");
        options.addOption("im", "iccmodel", true, "File containing the inter-component data flow model (ICC model)");
        options.addOption("np", "noiccresultspurify", false, "Do not purify the ICC results, i.e., do not remove simple flows that also have a corresponding ICC flow");
        options.addOption("cg", "cgalgo", true, "Callgraph algorithm to use (AUTO, CHA, VTA, RTA, SPARK, GEOM)");
        options.addOption("l", "layoutmode", true, "Mode for considerung layout controls as sources (NONE, PWD, ALL)");
        options.addOption("pa", "pathalgo", true, "Use the specified algorithm for computing result paths (CONTEXTSENSITIVE, CONTEXTINSENSITIVE, SOURCESONLY)");
        options.addOption("ca", "callbackanalyzer", true, "Use the specified callback analyzer (DEFAULT, FAST)");
        options.addOption("ds", "dataflowsolver", true, "Use the specified data flow solver (CONTEXTFLOWSENSITIVE, FLOWINSENSITIVE)");
        options.addOption("aa", "aliasalgo", true, "Use the specified aliasing algorithm (NONE, FLOWSENSITIVE, PTSBASED, LAZY)");
        options.addOption("ce", "codeelimination", true, "Use the specified code elimination algorithm (NONE, PROPAGATECONSTS, REMOVECODE)");
        options.addOption("cs", "callbacksourcemode", true, "Use the specified mode for defining which callbacks introduce which sources (NONE, ALL, SOURCELIST)");
        options.addOption("pr", "pathreconstructionmode", true, "Use the specified mode for reconstructing taint propagation paths (NONE, FAST, PRECISE).");
        options.addOption("i", "implicit", true, "Use the specified mode when processing implicit data flows (NONE, ARRAYONLY, ALL)");
        options.addOption("sf", "staticmode", true, "Use the specified mode when tracking static data flows (CONTEXTFLOWSENSITIVE, CONTEXTFLOWINSENSITIVE, NONE)");
        options.addOption("ff", "analyzeframeworks", false, "Analyze the full frameworks together with the app without any optimizations");
        options.addOption("cf", "callgraphdir", true, "The file in which to store and from which to read serialized callgraphs");
        options.addOption("x", "callgraphonly", false, "Only compute the callgraph and terminate");
    }

    public static void main(String args[])
        throws Exception
    {
        MainClass main = new MainClass();
        main.run(args);
    }

    protected void run(String args[])
        throws Exception
    {
        HelpFormatter formatter;
        CommandLineParser parser;
        formatter = new HelpFormatter();
        if(args.length == 0)
        {
            formatter.printHelp("soot-infoflow-cmd [OPTIONS]", options);
            return;
        }
        parser = new DefaultParser();
        CommandLine cmd;
        cmd = parser.parse(options, args);
        if(cmd.hasOption("?") || cmd.hasOption("help"))
        {
            formatter.printHelp("soot-infoflow-cmd [OPTIONS]", options);
            return;
        }
        InfoflowAndroidConfiguration config;
        String configFile = cmd.getOptionValue("c");
        config = configFile != null && !configFile.isEmpty() ? loadConfigurationFile(configFile) : new InfoflowAndroidConfiguration();
        if(config == null)
            return;
        File targetFile;
        parseCommandLineOptions(cmd, config);
        targetFile = new File(config.getAnalysisFileConfig().getTargetAPKFile());
        if(!targetFile.exists())
        {
            System.err.println(String.format("Target APK file %s does not exist", new Object[] {
                targetFile.getCanonicalPath()
            }));
            return;
        }
        List apksToAnalyze;
        File outputFile;
        if(targetFile.isDirectory())
            apksToAnalyze = Arrays.asList(targetFile.listFiles(new FilenameFilter() {

                public boolean accept(File dir, String name)
                {
                    return name.toLowerCase().endsWith(".apk");
                }

                final MainClass this$0;

            
            {
                this.this$0 = MainClass.this;
                super();
            }
            }
));
        else
            apksToAnalyze = Collections.singletonList(targetFile);
        String outputFileStr = config.getAnalysisFileConfig().getOutputFile();
        outputFile = null;
        if(outputFileStr == null || outputFileStr.isEmpty())
            break MISSING_BLOCK_LABEL_305;
        outputFile = new File(outputFileStr);
        if(outputFile.exists())
        {
            if(apksToAnalyze.size() > 1 && outputFile.isFile())
            {
                System.err.println("The output file must be a directory when analyzing multiple APKs");
                return;
            }
            break MISSING_BLOCK_LABEL_305;
        }
        if(apksToAnalyze.size() > 1)
            outputFile.mkdirs();
        ITaintPropagationWrapper taintWrapper = initializeTaintWrapper(cmd);
        int curAppIdx = 1;
        Iterator iterator = apksToAnalyze.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            File apkFile = (File)iterator.next();
            if(filesToSkip.contains(apkFile.getName()))
            {
                logger.info(String.format("Skipping app %s (%d of %d)...", new Object[] {
                    apkFile.getCanonicalPath(), Integer.valueOf(curAppIdx++), Integer.valueOf(apksToAnalyze.size())
                }));
                continue;
            }
            logger.info(String.format("Analyzing app %s (%d of %d)...", new Object[] {
                apkFile.getCanonicalPath(), Integer.valueOf(curAppIdx++), Integer.valueOf(apksToAnalyze.size())
            }));
            config.getAnalysisFileConfig().setTargetAPKFile(apkFile.getCanonicalPath());
            if(outputFile != null && (apksToAnalyze.size() > 1 || outputFile.exists() && outputFile.isDirectory()))
            {
                String outputFileName = apkFile.getName().replace(".apk", ".xml");
                File curOutputFile = new File(outputFile, outputFileName);
                config.getAnalysisFileConfig().setOutputFile(curOutputFile.getCanonicalPath());
                if(curOutputFile.exists())
                    continue;
            }
            analyzer = createFlowDroidInstance(config);
            analyzer.setTaintWrapper(taintWrapper);
            if(taintWrapper instanceof SummaryTaintWrapper)
                injectStubDroidHierarchy((SummaryTaintWrapper)taintWrapper);
            analyzer.runInfoflow();
            if(reportMissingSummaryWrapper != null)
            {
                String file = cmd.getOptionValue("ms");
                reportMissingSummaryWrapper.writeResults(new File(file));
            }
        } while(true);
        break MISSING_BLOCK_LABEL_693;
        ParseException e;
        e;
        break MISSING_BLOCK_LABEL_693;
        e;
        formatter.printHelp("soot-infoflow-cmd [OPTIONS]", options);
        return;
        e;
        System.err.println(String.format("The data flow analysis has failed. Error message: %s", new Object[] {
            e.getMessage()
        }));
        e.printStackTrace();
    }

    private void injectStubDroidHierarchy(SummaryTaintWrapper taintWrapper)
    {
        final IMethodSummaryProvider provider = taintWrapper.getProvider();
        analyzer.addPreprocessor(new PreAnalysisHandler() {

            public void onBeforeCallgraphConstruction()
            {
                for(Iterator iterator = provider.getAllClassesWithSummaries().iterator(); iterator.hasNext();)
                {
                    String className = (String)iterator.next();
                    SootClass sc = Scene.v().forceResolve(className, 2);
                    if(sc.isPhantom())
                    {
                        ClassMethodSummaries summaries = provider.getClassFlows(className);
                        if(summaries != null)
                        {
                            if(summaries.hasInterfaceInfo())
                                if(summaries.isInterface())
                                    sc.setModifiers(sc.getModifiers() | 0x200);
                                else
                                    sc.setModifiers(sc.getModifiers() & 0xfffffdff);
                            if(summaries.hasSuperclass())
                            {
                                String superclassName = summaries.getSuperClass();
                                SootClass scSuperclass = Scene.v().forceResolve(superclassName, 2);
                                sc.setSuperclass(scSuperclass);
                            }
                            if(summaries.hasInterfaces())
                            {
                                Iterator iterator1 = summaries.getInterfaces().iterator();
                                while(iterator1.hasNext()) 
                                {
                                    String intfName = (String)iterator1.next();
                                    SootClass scIntf = Scene.v().forceResolve(intfName, 2);
                                    if(!sc.implementsInterface(intfName))
                                        sc.addInterface(scIntf);
                                }
                            }
                        }
                    }
                }

            }

            public void onAfterCallgraphConstruction()
            {
            }

            final IMethodSummaryProvider val$provider;
            final MainClass this$0;

            
            {
                this.this$0 = MainClass.this;
                provider = imethodsummaryprovider;
                super();
            }
        }
);
    }

    protected SetupApplication createFlowDroidInstance(InfoflowAndroidConfiguration config)
    {
        return new SetupApplication(config);
    }

    private ITaintPropagationWrapper initializeTaintWrapper(CommandLine cmd)
        throws Exception
    {
        if(cmd.hasOption("ff"))
            return null;
        String definitionFiles[] = cmd.getOptionValues("t");
        String taintWrapper = cmd.getOptionValue("tw");
        if(taintWrapper == null || taintWrapper.isEmpty())
            if(definitionFiles != null && definitionFiles.length > 0)
                taintWrapper = "multi";
            else
                taintWrapper = "default";
        ITaintPropagationWrapper result = null;
        String s = taintWrapper.toLowerCase();
        byte byte0 = -1;
        switch(s.hashCode())
        {
        case 1544803905: 
            if(s.equals("default"))
                byte0 = 0;
            break;

        case -1600279517: 
            if(s.equals("defaultfallback"))
                byte0 = 1;
            break;

        case 3387192: 
            if(s.equals("none"))
                byte0 = 2;
            break;

        case 3105794: 
            if(s.equals("easy"))
                byte0 = 3;
            break;

        case -2031033714: 
            if(s.equals("stubdroid"))
                byte0 = 4;
            break;

        case 104256825: 
            if(s.equals("multi"))
                byte0 = 5;
            break;
        }
        switch(byte0)
        {
        case 0: // '\0'
            result = createSummaryTaintWrapper(cmd, new LazySummaryProvider("summariesManual"));
            break;

        case 2: // '\002'
            break;

        case 1: // '\001'
            SummaryTaintWrapper summaryWrapper = createSummaryTaintWrapper(cmd, new LazySummaryProvider("summariesManual"));
            summaryWrapper.setFallbackTaintWrapper(EasyTaintWrapper.getDefault());
            result = summaryWrapper;
            break;

        case 3: // '\003'
            String defFile = null;
            if(definitionFiles == null || definitionFiles.length == 0)
            {
                File defaultFile = EasyTaintWrapper.locateDefaultDefinitionFile();
                if(defaultFile == null)
                {
                    try
                    {
                        return new EasyTaintWrapper(defFile);
                    }
                    catch(Exception e)
                    {
                        e.printStackTrace();
                    }
                    System.err.println("No definition file for the easy taint wrapper specified and could not find the default file");
                    throw new AbortAnalysisException();
                }
                defFile = defaultFile.getCanonicalPath();
            } else
            {
                if(definitionFiles == null || definitionFiles.length != 1)
                {
                    System.err.println("Must specify exactly one definition file for the easy taint wrapper");
                    throw new AbortAnalysisException();
                }
                defFile = definitionFiles[0];
            }
            result = new EasyTaintWrapper(defFile);
            break;

        case 4: // '\004'
            if(definitionFiles == null || definitionFiles.length == 0)
            {
                System.err.println("Must specify at least one definition file for StubDroid");
                throw new AbortAnalysisException();
            }
            result = TaintWrapperFactory.createTaintWrapper(Arrays.asList(definitionFiles));
            break;

        case 5: // '\005'
            if(definitionFiles == null || definitionFiles.length == 0)
            {
                System.err.println("Must explicitly specify the definition files for the multi mode");
                throw new AbortAnalysisException();
            }
            MultiMap extensionToFile = new HashMultiMap(definitionFiles.length);
            String as[] = definitionFiles;
            int i = as.length;
            for(int j = 0; j < i; j++)
            {
                String str = as[j];
                File f = new File(str);
                if(f.isFile())
                {
                    String fileName = f.getName();
                    extensionToFile.put(fileName.substring(fileName.lastIndexOf(".")), f.getCanonicalPath());
                    continue;
                }
                if(f.isDirectory())
                    extensionToFile.put(".xml", f.getCanonicalPath());
            }

            TaintWrapperSet wrapperSet = new TaintWrapperSet();
            SummaryTaintWrapper stubDroidWrapper = null;
            if(extensionToFile.containsKey(".xml"))
            {
                stubDroidWrapper = TaintWrapperFactory.createTaintWrapper(extensionToFile.get(".xml"));
                wrapperSet.addWrapper(stubDroidWrapper);
            }
            Set easyDefinitions = extensionToFile.get(".txt");
            if(!easyDefinitions.isEmpty())
            {
                if(easyDefinitions.size() > 1)
                {
                    System.err.println("Must specify exactly one definition file for the easy taint wrapper");
                    throw new AbortAnalysisException();
                }
                EasyTaintWrapper easyWrapper = new EasyTaintWrapper((String)easyDefinitions.iterator().next());
                if(stubDroidWrapper == null)
                    wrapperSet.addWrapper(easyWrapper);
                else
                    stubDroidWrapper.setFallbackTaintWrapper(easyWrapper);
            }
            result = wrapperSet;
            break;

        default:
            System.err.println("Invalid taint propagation wrapper specified, ignoring.");
            throw new AbortAnalysisException();
        }
        return result;
    }

    private SummaryTaintWrapper createSummaryTaintWrapper(CommandLine cmd, LazySummaryProvider lazySummaryProvider)
    {
        if(cmd.hasOption("ms"))
        {
            reportMissingSummaryWrapper = new ReportMissingSummaryWrapper(lazySummaryProvider);
            return reportMissingSummaryWrapper;
        } else
        {
            return new SummaryTaintWrapper(lazySummaryProvider);
        }
    }

    private static soot.jimple.infoflow.InfoflowConfiguration.CallgraphAlgorithm parseCallgraphAlgorithm(String algo)
    {
        if(algo.equalsIgnoreCase("AUTO"))
            return soot.jimple.infoflow.InfoflowConfiguration.CallgraphAlgorithm.AutomaticSelection;
        if(algo.equalsIgnoreCase("CHA"))
            return soot.jimple.infoflow.InfoflowConfiguration.CallgraphAlgorithm.CHA;
        if(algo.equalsIgnoreCase("VTA"))
            return soot.jimple.infoflow.InfoflowConfiguration.CallgraphAlgorithm.VTA;
        if(algo.equalsIgnoreCase("RTA"))
            return soot.jimple.infoflow.InfoflowConfiguration.CallgraphAlgorithm.RTA;
        if(algo.equalsIgnoreCase("SPARK"))
            return soot.jimple.infoflow.InfoflowConfiguration.CallgraphAlgorithm.SPARK;
        if(algo.equalsIgnoreCase("GEOM"))
        {
            return soot.jimple.infoflow.InfoflowConfiguration.CallgraphAlgorithm.GEOM;
        } else
        {
            System.err.println(String.format("Invalid callgraph algorithm: %s", new Object[] {
                algo
            }));
            throw new AbortAnalysisException();
        }
    }

    private static soot.jimple.infoflow.InfoflowConfiguration.LayoutMatchingMode parseLayoutMatchingMode(String layoutMode)
    {
        if(layoutMode.equalsIgnoreCase("NONE"))
            return soot.jimple.infoflow.InfoflowConfiguration.LayoutMatchingMode.NoMatch;
        if(layoutMode.equalsIgnoreCase("PWD"))
            return soot.jimple.infoflow.InfoflowConfiguration.LayoutMatchingMode.MatchSensitiveOnly;
        if(layoutMode.equalsIgnoreCase("ALL"))
        {
            return soot.jimple.infoflow.InfoflowConfiguration.LayoutMatchingMode.MatchAll;
        } else
        {
            System.err.println(String.format("Invalid layout matching mode: %s", new Object[] {
                layoutMode
            }));
            throw new AbortAnalysisException();
        }
    }

    private static soot.jimple.infoflow.InfoflowConfiguration.PathBuildingAlgorithm parsePathReconstructionAlgo(String pathAlgo)
    {
        if(pathAlgo.equalsIgnoreCase("CONTEXTSENSITIVE"))
            return soot.jimple.infoflow.InfoflowConfiguration.PathBuildingAlgorithm.ContextSensitive;
        if(pathAlgo.equalsIgnoreCase("CONTEXTINSENSITIVE"))
            return soot.jimple.infoflow.InfoflowConfiguration.PathBuildingAlgorithm.ContextInsensitive;
        if(pathAlgo.equalsIgnoreCase("SOURCESONLY"))
            return soot.jimple.infoflow.InfoflowConfiguration.PathBuildingAlgorithm.ContextInsensitiveSourceFinder;
        if(pathAlgo.equalsIgnoreCase("RECURSIVE"))
        {
            return soot.jimple.infoflow.InfoflowConfiguration.PathBuildingAlgorithm.Recursive;
        } else
        {
            System.err.println(String.format("Invalid path reconstruction algorithm: %s", new Object[] {
                pathAlgo
            }));
            throw new AbortAnalysisException();
        }
    }

    private static soot.jimple.infoflow.android.InfoflowAndroidConfiguration.CallbackAnalyzer parseCallbackAnalyzer(String callbackAnalyzer)
    {
        if(callbackAnalyzer.equalsIgnoreCase("DEFAULT"))
            return soot.jimple.infoflow.android.InfoflowAndroidConfiguration.CallbackAnalyzer.Default;
        if(callbackAnalyzer.equalsIgnoreCase("FAST"))
        {
            return soot.jimple.infoflow.android.InfoflowAndroidConfiguration.CallbackAnalyzer.Fast;
        } else
        {
            System.err.println(String.format("Invalid callback analysis algorithm: %s", new Object[] {
                callbackAnalyzer
            }));
            throw new AbortAnalysisException();
        }
    }

    private static soot.jimple.infoflow.InfoflowConfiguration.DataFlowSolver parseDataFlowSolver(String solver)
    {
        if(solver.equalsIgnoreCase("CONTEXTFLOWSENSITIVE"))
            return soot.jimple.infoflow.InfoflowConfiguration.DataFlowSolver.ContextFlowSensitive;
        if(solver.equalsIgnoreCase("FLOWINSENSITIVE"))
            return soot.jimple.infoflow.InfoflowConfiguration.DataFlowSolver.FlowInsensitive;
        if(solver.equalsIgnoreCase("GC"))
        {
            return soot.jimple.infoflow.InfoflowConfiguration.DataFlowSolver.GarbageCollecting;
        } else
        {
            System.err.println(String.format("Invalid data flow solver: %s", new Object[] {
                solver
            }));
            throw new AbortAnalysisException();
        }
    }

    private static soot.jimple.infoflow.InfoflowConfiguration.AliasingAlgorithm parseAliasAlgorithm(String aliasAlgo)
    {
        if(aliasAlgo.equalsIgnoreCase("NONE"))
            return soot.jimple.infoflow.InfoflowConfiguration.AliasingAlgorithm.None;
        if(aliasAlgo.equalsIgnoreCase("FLOWSENSITIVE"))
            return soot.jimple.infoflow.InfoflowConfiguration.AliasingAlgorithm.FlowSensitive;
        if(aliasAlgo.equalsIgnoreCase("PTSBASED"))
            return soot.jimple.infoflow.InfoflowConfiguration.AliasingAlgorithm.PtsBased;
        if(aliasAlgo.equalsIgnoreCase("LAZY"))
        {
            return soot.jimple.infoflow.InfoflowConfiguration.AliasingAlgorithm.Lazy;
        } else
        {
            System.err.println(String.format("Invalid aliasing algorithm: %s", new Object[] {
                aliasAlgo
            }));
            throw new AbortAnalysisException();
        }
    }

    private static soot.jimple.infoflow.InfoflowConfiguration.CodeEliminationMode parseCodeEliminationMode(String eliminationMode)
    {
        if(eliminationMode.equalsIgnoreCase("NONE"))
            return soot.jimple.infoflow.InfoflowConfiguration.CodeEliminationMode.NoCodeElimination;
        if(eliminationMode.equalsIgnoreCase("PROPAGATECONSTS"))
            return soot.jimple.infoflow.InfoflowConfiguration.CodeEliminationMode.PropagateConstants;
        if(eliminationMode.equalsIgnoreCase("REMOVECODE"))
        {
            return soot.jimple.infoflow.InfoflowConfiguration.CodeEliminationMode.RemoveSideEffectFreeCode;
        } else
        {
            System.err.println(String.format("Invalid code elimination mode: %s", new Object[] {
                eliminationMode
            }));
            throw new AbortAnalysisException();
        }
    }

    private static soot.jimple.infoflow.InfoflowConfiguration.CallbackSourceMode parseCallbackSourceMode(String callbackMode)
    {
        if(callbackMode.equalsIgnoreCase("NONE"))
            return soot.jimple.infoflow.InfoflowConfiguration.CallbackSourceMode.NoParametersAsSources;
        if(callbackMode.equalsIgnoreCase("ALL"))
            return soot.jimple.infoflow.InfoflowConfiguration.CallbackSourceMode.AllParametersAsSources;
        if(callbackMode.equalsIgnoreCase("SOURCELIST"))
        {
            return soot.jimple.infoflow.InfoflowConfiguration.CallbackSourceMode.SourceListOnly;
        } else
        {
            System.err.println(String.format("Invalid callback source mode: %s", new Object[] {
                callbackMode
            }));
            throw new AbortAnalysisException();
        }
    }

    private static soot.jimple.infoflow.InfoflowConfiguration.PathReconstructionMode parsePathReconstructionMode(String pathReconstructionMode)
    {
        if(pathReconstructionMode.equalsIgnoreCase("NONE"))
            return soot.jimple.infoflow.InfoflowConfiguration.PathReconstructionMode.NoPaths;
        if(pathReconstructionMode.equalsIgnoreCase("FAST"))
            return soot.jimple.infoflow.InfoflowConfiguration.PathReconstructionMode.Fast;
        if(pathReconstructionMode.equalsIgnoreCase("PRECISE"))
        {
            return soot.jimple.infoflow.InfoflowConfiguration.PathReconstructionMode.Precise;
        } else
        {
            System.err.println(String.format("Invalid path reconstruction mode: %s", new Object[] {
                pathReconstructionMode
            }));
            throw new AbortAnalysisException();
        }
    }

    private static soot.jimple.infoflow.InfoflowConfiguration.ImplicitFlowMode parseImplicitFlowMode(String implicitFlowMode)
    {
        if(implicitFlowMode.equalsIgnoreCase("NONE"))
            return soot.jimple.infoflow.InfoflowConfiguration.ImplicitFlowMode.NoImplicitFlows;
        if(implicitFlowMode.equalsIgnoreCase("ARRAYONLY"))
            return soot.jimple.infoflow.InfoflowConfiguration.ImplicitFlowMode.ArrayAccesses;
        if(implicitFlowMode.equalsIgnoreCase("ALL"))
        {
            return soot.jimple.infoflow.InfoflowConfiguration.ImplicitFlowMode.AllImplicitFlows;
        } else
        {
            System.err.println(String.format("Invalid implicit flow mode: %s", new Object[] {
                implicitFlowMode
            }));
            throw new AbortAnalysisException();
        }
    }

    private static soot.jimple.infoflow.InfoflowConfiguration.StaticFieldTrackingMode parseStaticFlowMode(String staticFlowMode)
    {
        if(staticFlowMode.equalsIgnoreCase("NONE"))
            return soot.jimple.infoflow.InfoflowConfiguration.StaticFieldTrackingMode.None;
        if(staticFlowMode.equalsIgnoreCase("CONTEXTFLOWSENSITIVE"))
            return soot.jimple.infoflow.InfoflowConfiguration.StaticFieldTrackingMode.ContextFlowSensitive;
        if(staticFlowMode.equalsIgnoreCase("CONTEXTFLOWINSENSITIVE"))
        {
            return soot.jimple.infoflow.InfoflowConfiguration.StaticFieldTrackingMode.ContextFlowInsensitive;
        } else
        {
            System.err.println(String.format("Invalid static flow tracking mode: %s", new Object[] {
                staticFlowMode
            }));
            throw new AbortAnalysisException();
        }
    }

    private void parseCommandLineOptions(CommandLine cmd, InfoflowAndroidConfiguration config)
    {
        String apkFile = cmd.getOptionValue("a");
        if(apkFile != null && !apkFile.isEmpty())
            config.getAnalysisFileConfig().setTargetAPKFile(apkFile);
        String platformsDir = cmd.getOptionValue("p");
        if(platformsDir != null && !platformsDir.isEmpty())
            config.getAnalysisFileConfig().setAndroidPlatformDir(platformsDir);
        String sourcesSinks = cmd.getOptionValue("s");
        if(sourcesSinks != null && !sourcesSinks.isEmpty())
            config.getAnalysisFileConfig().setSourceSinkFile(sourcesSinks);
        String outputFile = cmd.getOptionValue("o");
        if(outputFile != null && !outputFile.isEmpty())
            config.getAnalysisFileConfig().setOutputFile(outputFile);
        String additionalClasspath = cmd.getOptionValue("ac");
        if(additionalClasspath != null && !additionalClasspath.isEmpty())
            config.getAnalysisFileConfig().setAdditionalClasspath(additionalClasspath);
        if(cmd.hasOption("wj"))
            config.setWriteOutputFiles(true);
        Integer timeout = getIntOption(cmd, "dt");
        if(timeout != null)
            config.setDataFlowTimeout(timeout.intValue());
        timeout = getIntOption(cmd, "ct");
        if(timeout != null)
            config.getCallbackConfig().setCallbackAnalysisTimeout(timeout.intValue());
        timeout = getIntOption(cmd, "rt");
        if(timeout != null)
            config.getPathConfiguration().setPathReconstructionTimeout(timeout.intValue());
        if(cmd.hasOption("ns"))
            config.setStaticFieldTrackingMode(soot.jimple.infoflow.InfoflowConfiguration.StaticFieldTrackingMode.None);
        if(cmd.hasOption("nc"))
            config.getCallbackConfig().setEnableCallbacks(false);
        if(cmd.hasOption("ne"))
            config.setEnableExceptionTracking(false);
        if(cmd.hasOption("nt"))
            config.setEnableTypeChecking(false);
        if(cmd.hasOption("r"))
            config.setEnableReflection(true);
        if(cmd.hasOption("ol"))
            config.setEnableLineNumbers(true);
        if(cmd.hasOption("on"))
            config.setEnableOriginalNames(true);
        Integer aplength = getIntOption(cmd, "al");
        if(aplength != null)
            config.getAccessPathConfiguration().setAccessPathLength(aplength.intValue());
        if(cmd.hasOption("nr"))
            config.getAccessPathConfiguration().setUseThisChainReduction(false);
        if(cmd.hasOption("af"))
            config.setFlowSensitiveAliasing(false);
        if(cmd.hasOption("cp"))
            config.getPathConfiguration().setPathReconstructionMode(soot.jimple.infoflow.InfoflowConfiguration.PathReconstructionMode.Fast);
        if(cmd.hasOption("os"))
            config.setOneSourceAtATime(true);
        if(cmd.hasOption("ot"))
            config.setOneComponentAtATime(true);
        if(cmd.hasOption("sp"))
            config.getPathConfiguration().setSequentialPathProcessing(true);
        if(cmd.hasOption("ls"))
            config.setLogSourcesAndSinks(true);
        if(cmd.hasOption("d"))
            config.setMergeDexFiles(true);
        if(cmd.hasOption("ps"))
            InfoflowConfiguration.setPathAgnosticResults(false);
        if(cmd.hasOption("sa"))
            config.getSolverConfiguration().setSingleJoinPointAbstraction(true);
        Integer maxCallbacks = getIntOption(cmd, "mc");
        if(maxCallbacks != null)
            config.getCallbackConfig().setMaxCallbacksPerComponent(maxCallbacks.intValue());
        Integer maxDepth = getIntOption(cmd, "md");
        if(maxDepth != null)
            config.getCallbackConfig().setMaxAnalysisCallbackDepth(maxDepth.intValue());
        if(cmd.hasOption("np"))
            config.getIccConfig().setIccResultsPurify(false);
        String iccModel = cmd.getOptionValue("im");
        if(iccModel != null && !iccModel.isEmpty())
            config.getIccConfig().setIccModel(iccModel);
        String cgalgo = cmd.getOptionValue("cg");
        if(cgalgo != null && !cgalgo.isEmpty())
            config.setCallgraphAlgorithm(parseCallgraphAlgorithm(cgalgo));
        String layoutMode = cmd.getOptionValue("l");
        if(layoutMode != null && !layoutMode.isEmpty())
            config.getSourceSinkConfig().setLayoutMatchingMode(parseLayoutMatchingMode(layoutMode));
        String pathAlgo = cmd.getOptionValue("pa");
        if(pathAlgo != null && !pathAlgo.isEmpty())
            config.getPathConfiguration().setPathBuildingAlgorithm(parsePathReconstructionAlgo(pathAlgo));
        String callbackAnalyzer = cmd.getOptionValue("ca");
        if(callbackAnalyzer != null && !callbackAnalyzer.isEmpty())
            config.getCallbackConfig().setCallbackAnalyzer(parseCallbackAnalyzer(callbackAnalyzer));
        String solver = cmd.getOptionValue("ds");
        if(solver != null && !solver.isEmpty())
            config.getSolverConfiguration().setDataFlowSolver(parseDataFlowSolver(solver));
        String aliasAlgo = cmd.getOptionValue("aa");
        if(aliasAlgo != null && !aliasAlgo.isEmpty())
            config.setAliasingAlgorithm(parseAliasAlgorithm(aliasAlgo));
        String eliminationMode = cmd.getOptionValue("ce");
        if(eliminationMode != null && !eliminationMode.isEmpty())
            config.setCodeEliminationMode(parseCodeEliminationMode(eliminationMode));
        String callbackMode = cmd.getOptionValue("cs");
        if(callbackMode != null && !callbackMode.isEmpty())
            config.getSourceSinkConfig().setCallbackSourceMode(parseCallbackSourceMode(callbackMode));
        String pathMode = cmd.getOptionValue("pr");
        if(pathMode != null && !pathMode.isEmpty())
            config.getPathConfiguration().setPathReconstructionMode(parsePathReconstructionMode(pathMode));
        String implicitMode = cmd.getOptionValue("i");
        if(implicitMode != null && !implicitMode.isEmpty())
            config.setImplicitFlowMode(parseImplicitFlowMode(implicitMode));
        String staticFlowMode = cmd.getOptionValue("sf");
        if(staticFlowMode != null && !staticFlowMode.isEmpty())
            config.setStaticFieldTrackingMode(parseStaticFlowMode(staticFlowMode));
        String toSkip[] = cmd.getOptionValues("si");
        if(toSkip != null && toSkip.length > 0)
        {
            String as[] = toSkip;
            int i = as.length;
            for(int j = 0; j < i; j++)
            {
                String skipAPK = as[j];
                filesToSkip.add(skipAPK);
            }

        }
        if(cmd.hasOption("ff"))
        {
            config.setExcludeSootLibraryClasses(false);
            config.setIgnoreFlowsInSystemPackages(false);
        }
        if(cmd.hasOption("x"))
            config.setTaintAnalysisEnabled(false);
        String callgraphFile = cmd.getOptionValue("cf");
        if(callgraphFile != null && !callgraphFile.isEmpty())
        {
            config.getCallbackConfig().setSerializeCallbacks(true);
            config.getCallbackConfig().setCallbacksFile(callgraphFile);
        }
    }

    private Integer getIntOption(CommandLine cmd, String option)
    {
        String str = cmd.getOptionValue(option);
        if(str == null || str.isEmpty())
            return null;
        else
            return Integer.valueOf(Integer.parseInt(str));
    }

    private InfoflowAndroidConfiguration loadConfigurationFile(String configFile)
    {
        try
        {
            InfoflowAndroidConfiguration config = new InfoflowAndroidConfiguration();
            XMLConfigurationParser.fromFile(configFile).parse(config);
            return config;
        }
        catch(IOException e)
        {
            System.err.println((new StringBuilder()).append("Could not parse configuration file: ").append(e.getMessage()).toString());
        }
        return null;
    }

    private final Logger logger = LoggerFactory.getLogger(getClass());
    protected final Options options = new Options();
    protected SetupApplication analyzer;
    protected ReportMissingSummaryWrapper reportMissingSummaryWrapper;
    protected Set filesToSkip;
    private static final String OPTION_CONFIG_FILE = "c";
    private static final String OPTION_APK_FILE = "a";
    private static final String OPTION_PLATFORMS_DIR = "p";
    private static final String OPTION_SOURCES_SINKS_FILE = "s";
    private static final String OPTION_OUTPUT_FILE = "o";
    private static final String OPTION_ADDITIONAL_CLASSPATH = "ac";
    private static final String OPTION_SKIP_APK_FILE = "si";
    private static final String OPTION_WRITE_JIMPLE_FILES = "wj";
    private static final String OPTION_TIMEOUT = "dt";
    private static final String OPTION_CALLBACK_TIMEOUT = "ct";
    private static final String OPTION_RESULT_TIMEOUT = "rt";
    private static final String OPTION_NO_STATIC_FLOWS = "ns";
    private static final String OPTION_NO_CALLBACK_ANALYSIS = "nc";
    private static final String OPTION_NO_EXCEPTIONAL_FLOWS = "ne";
    private static final String OPTION_NO_TYPE_CHECKING = "nt";
    private static final String OPTION_REFLECTION = "r";
    private static final String OPTION_MISSING_SUMMARIES_FILE = "ms";
    private static final String OPTION_OUTPUT_LINENUMBERS = "ol";
    private static final String OPTION_ORIGINAL_NAMES = "on";
    private static final String OPTION_TAINT_WRAPPER = "tw";
    private static final String OPTION_TAINT_WRAPPER_FILE = "t";
    private static final String OPTION_ACCESS_PATH_LENGTH = "al";
    private static final String OPTION_NO_THIS_CHAIN_REDUCTION = "nr";
    private static final String OPTION_FLOW_INSENSITIVE_ALIASING = "af";
    private static final String OPTION_COMPUTE_PATHS = "cp";
    private static final String OPTION_ONE_SOURCE = "os";
    private static final String OPTION_ONE_COMPONENT = "ot";
    private static final String OPTION_SEQUENTIAL_PATHS = "sp";
    private static final String OPTION_LOG_SOURCES_SINKS = "ls";
    private static final String OPTION_MERGE_DEX_FILES = "d";
    private static final String OPTION_SINGLE_JOIN_POINT = "sa";
    private static final String OPTION_MAX_CALLBACKS_COMPONENT = "mc";
    private static final String OPTION_MAX_CALLBACKS_DEPTH = "md";
    private static final String OPTION_PATH_SPECIFIC_RESULTS = "ps";
    private static final String OPTION_ICC_MODEL = "im";
    private static final String OPTION_ICC_NO_PURIFY = "np";
    private static final String OPTION_CALLGRAPH_ALGO = "cg";
    private static final String OPTION_LAYOUT_MODE = "l";
    private static final String OPTION_PATH_RECONSTRUCTION_ALGO = "pa";
    private static final String OPTION_CALLBACK_ANALYZER = "ca";
    private static final String OPTION_DATA_FLOW_SOLVER = "ds";
    private static final String OPTION_ALIAS_ALGO = "aa";
    private static final String OPTION_CODE_ELIMINATION_MODE = "ce";
    private static final String OPTION_CALLBACK_SOURCE_MODE = "cs";
    private static final String OPTION_PATH_RECONSTRUCTION_MODE = "pr";
    private static final String OPTION_IMPLICIT_FLOW_MODE = "i";
    private static final String OPTION_STATIC_FLOW_TRACKING_MODE = "sf";
    private static final String OPTION_ANALYZE_FRAMEWORKS = "ff";
    private static final String OPTION_CALLGRAPH_FILE = "cf";
    private static final String OPTION_CALLGRAPH_ONLY = "x";
}
