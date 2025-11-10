// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Main.java

package soot.jimple.infoflow.methodSummary;

import java.io.*;
import java.util.*;
import javax.xml.stream.XMLStreamException;
import org.apache.commons.cli.*;
import soot.jimple.infoflow.methodSummary.data.summary.ClassMethodSummaries;
import soot.jimple.infoflow.methodSummary.data.summary.ClassSummaries;
import soot.jimple.infoflow.methodSummary.data.summary.MethodSummaries;
import soot.jimple.infoflow.methodSummary.generator.IClassSummaryHandler;
import soot.jimple.infoflow.methodSummary.generator.SummaryGenerator;
import soot.jimple.infoflow.methodSummary.generator.SummaryGeneratorConfiguration;
import soot.jimple.infoflow.methodSummary.generator.SummaryGeneratorFactory;
import soot.jimple.infoflow.methodSummary.xml.SummaryWriter;

class Main
{

    public static void main(String args[])
        throws FileNotFoundException, XMLStreamException
    {
        Main main = new Main();
        main.run(args);
    }

    public Main()
    {
        initializeCommandLineOptions();
    }

    private void initializeCommandLineOptions()
    {
        options.addOption("?", "help", false, "Print this help message");
        options.addOption("fo", "forceoverwrite", false, "Silently overwrite summary files in output directory");
        options.addOption("lf", "loadfulljar", false, "Loads all classes from the given JAR file");
        options.addOption("sf", "summarizefulljar", false, "Summarizes all classes from the given JAR file");
        options.addOption("e", "exclude", true, "Excludes the given class(es)");
        options.addOption("r", "repeat", true, "Repeats the summary generation multiple times. Useful for performance measurements.");
        options.addOption("ft", "flowtimeout", true, "Aborts the per-method data flow analysis after the given number of seconds");
        options.addOption("ct", "classtimeout", true, "Aborts the summary generation for the current class after the given number of seconds");
        options.addOption("he", "analyzehashcodeequals", false, "Also analyze hashCode() and equals() methods");
        options.addOption("p", "platformsdir", true, "Path to the platforms directory from the Android SDK");
        options.addOption("is", "ignoresummaries", false, "Existing summaries from the default summary directory are ignored");
        options.addOption("wj", "writejimplefiles", false, "Write out the Jimple files");
    }

    public void run(String args[])
        throws FileNotFoundException, XMLStreamException
    {
        CommandLineParser parser = new DefaultParser();
        CommandLine cmd;
        boolean forceOverwrite;
        boolean loadFullJAR;
        boolean summarizeFullJAR;
        String extraArgs[];
        Set excludes;
        SummaryGenerator generator;
        String toAnalyze;
        File outputFolder;
        List filesToAnalyze;
        List classesToAnalyze;
        String fileStr;
        int i;
        File file;
        File files[];
        int c;
        File f;
        try
        {
            cmd = parser.parse(options, args);
            forceOverwrite = cmd.hasOption("fo");
            loadFullJAR = cmd.hasOption("lf");
            summarizeFullJAR = cmd.hasOption("sf");
            extraArgs = cmd.getArgs();
            if(extraArgs.length < 2 || extraArgs.length < 3 && !summarizeFullJAR)
            {
                printHelpMessage();
                return;
            }
        }
        catch(ParseException e)
        {
            printHelpMessage();
            return;
        }
        excludes = parseExcludes(cmd);
        generator = (new SummaryGeneratorFactory()).initSummaryGenerator();
        toAnalyze = extraArgs[0];
        outputFolder = new File(extraArgs[1]);
        filesToAnalyze = Arrays.asList(toAnalyze.split(File.pathSeparator));
        classesToAnalyze = filesToAnalyze.iterator();
_L2:
        if(!classesToAnalyze.hasNext())
            break MISSING_BLOCK_LABEL_287;
        fileStr = (String)classesToAnalyze.next();
        file = new File(fileStr);
        if(!file.exists())
        {
            System.err.println((new StringBuilder()).append("File not found: ").append(file).toString());
            System.exit(1);
            return;
        }
        if(file.isDirectory())
        {
            files = file.listFiles(new FilenameFilter() {

                public boolean accept(File dir, String name)
                {
                    return name.toLowerCase().endsWith(".jar");
                }

                final Main this$0;

            
            {
                this.this$0 = Main.this;
                super();
            }
            }
);
            c = 0;
            while(c < files.length) 
            {
                f = files[c];
                toAnalyze = (new StringBuilder()).append(toAnalyze).append(File.pathSeparator).append(f.getPath()).toString();
                c++;
            }
        }
        if(true) goto _L2; else goto _L1
_L1:
        classesToAnalyze = new ArrayList();
        if(summarizeFullJAR)
            break MISSING_BLOCK_LABEL_364;
        i = 2;
_L4:
        if(i >= extraArgs.length)
            break MISSING_BLOCK_LABEL_349;
        if(extraArgs[i].startsWith("-"))
        {
            printHelpMessage();
            return;
        }
        classesToAnalyze.add(extraArgs[i]);
        i++;
        if(true) goto _L4; else goto _L3
_L3:
        if(classesToAnalyze.isEmpty())
        {
            printHelpMessage();
            return;
        }
        generator.getConfig().setLoadFullJAR(loadFullJAR);
        generator.getConfig().setSummarizeFullJAR(summarizeFullJAR);
        generator.getConfig().setExcludes(excludes);
        configureOptionalSettings(cmd, generator);
        generator.getConfig().addAdditionalSummaryDirectory(outputFolder.getAbsolutePath());
        createSummaries(generator, classesToAnalyze, forceOverwrite, toAnalyze, outputFolder);
        System.out.println("Done.");
    }

    protected void configureOptionalSettings(CommandLine cmd, SummaryGenerator generator)
    {
        int repeatCount = Integer.parseInt(cmd.getOptionValue("r", "-1"));
        if(repeatCount > 0)
            generator.getConfig().setRepeatCount(repeatCount);
        long flowTimeout = Long.parseLong(cmd.getOptionValue("ft", "-1"));
        if(flowTimeout > 0L)
            generator.getConfig().setDataFlowTimeout(flowTimeout);
        long classTimeout = Long.parseLong(cmd.getOptionValue("ct", "-1"));
        if(classTimeout > 0L)
            generator.getConfig().setClassSummaryTimeout(classTimeout);
        boolean analyzeHashCodeEquals = cmd.hasOption("he");
        if(analyzeHashCodeEquals)
            generator.getConfig().setSummarizeHashCodeEquals(analyzeHashCodeEquals);
        String platformsDir = cmd.getOptionValue("p");
        generator.getConfig().setAndroidPlatformDir(platformsDir);
        boolean ignoreDefaultSummaries = cmd.hasOption("is");
        if(ignoreDefaultSummaries)
            generator.getConfig().setUseDefaultSummaries(false);
        boolean writeJimpleFiles = cmd.hasOption("wj");
        if(writeJimpleFiles)
            generator.getConfig().setWriteOutputFiles(true);
    }

    private Set parseExcludes(CommandLine cmd)
    {
        String excludes[] = cmd.getOptionValues("e");
        if(excludes == null || excludes.length == 0)
            return Collections.emptySet();
        HashSet excludeSet = new HashSet(excludes.length);
        String as[] = excludes;
        int i = as.length;
        for(int j = 0; j < i; j++)
        {
            String exclude = as[j];
            excludeSet.add(exclude);
        }

        return excludeSet;
    }

    private void printHelpMessage()
    {
        System.out.println("FlowDroid Summary Generator (c) Secure Software Engineering Group");
        System.out.println();
        HelpFormatter formatter = new HelpFormatter();
        formatter.printHelp("soot-infoflow-summaries <JAR File> <Output Directory> <Classes...> [OPTIONS]", options);
    }

    private static void createSummaries(SummaryGenerator generator, List classesToAnalyze, boolean doForceOverwrite, String toAnalyze, File outputFolder)
    {
        ClassSummaries summaries = generator.createMethodSummaries(toAnalyze, classesToAnalyze, new IClassSummaryHandler(doForceOverwrite, outputFolder) {

            public boolean onBeforeAnalyzeClass(String className)
            {
                if(doForceOverwrite)
                {
                    return true;
                } else
                {
                    String summaryFile = (new StringBuilder()).append(className).append(".xml").toString();
                    return !(new File(outputFolder, summaryFile)).exists();
                }
            }

            public void onMethodFinished(String methodSignature, MethodSummaries summaries)
            {
                System.out.println((new StringBuilder()).append("Method ").append(methodSignature).append(" done.").toString());
            }

            public void onClassFinished(ClassMethodSummaries summaries)
            {
                String className = summaries.getClassName();
                String summaryFile = (new StringBuilder()).append(className).append(".xml").toString();
                Main.write(summaries, summaryFile, outputFolder.getPath());
                System.out.println((new StringBuilder()).append("Class ").append(className).append(" done.").toString());
            }

            final boolean val$doForceOverwrite;
            final File val$outputFolder;

            
            {
                doForceOverwrite = flag;
                outputFolder = file;
                super();
            }
        }
);
        if(summaries != null && !summaries.getDependencies().isEmpty())
        {
            System.out.println("Dependencies:");
            String className;
            for(Iterator iterator = summaries.getDependencies().iterator(); iterator.hasNext(); System.out.println((new StringBuilder()).append("\t").append(className).toString()))
                className = (String)iterator.next();

        }
    }

    private static void write(ClassMethodSummaries flows, String fileName, String folder)
    {
        File f = new File(folder);
        if(!f.exists())
            f.mkdir();
        SummaryWriter writer = new SummaryWriter();
        try
        {
            writer.write(new File(f, fileName), flows);
        }
        catch(XMLStreamException e)
        {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
        catch(IOException e)
        {
            throw new RuntimeException(e);
        }
    }

    private final Options options = new Options();
    private static final String OPTION_FORCE_OVERWRITE = "fo";
    private static final String OPTION_LOAD_FULL_JAR = "lf";
    private static final String OPTION_SUMMARIZE_FULL_JAR = "sf";
    private static final String OPTION_EXCLUDE = "e";
    private static final String OPTION_REPEAT = "r";
    private static final String OPTION_FLOW_TIMEOUT = "ft";
    private static final String OPTION_CLASS_TIMEOUT = "ct";
    private static final String OPTION_ANALYZE_HASHCODE_EQUALS = "he";
    private static final String OPTION_ANDROID_PLATFORMS = "p";
    private static final String OPTION_IGNORE_DEFAULT_SUMMARIES = "is";
    private static final String OPTION_WRITE_JIMPLE_FILES = "wj";

}
