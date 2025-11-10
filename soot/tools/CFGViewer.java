// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CFGViewer.java

package soot.tools;

import java.io.File;
import java.io.PrintStream;
import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.jimple.JimpleBody;
import soot.options.Options;
import soot.util.cfgcmd.*;
import soot.util.dot.DotGraph;

public class CFGViewer extends BodyTransformer
{

    public CFGViewer()
    {
    }

    protected void internalTransform(Body b, String phaseName, Map options)
    {
        initialize(options);
        SootMethod meth = b.getMethod();
        if(methodsToPrint == null || meth.getDeclaringClass().getName() == methodsToPrint.get(meth.getName()))
        {
            Body body = ir.getBody((JimpleBody)b);
            print_cfg(body);
        }
    }

    public static void main(String args[])
    {
        CFGViewer viewer = new CFGViewer();
        Transform printTransform = new Transform("jtp.printcfg", viewer);
        printTransform.setDeclaredOptions("enabled alt-class-path graph-type ir multipages brief ");
        printTransform.setDefaultOptions("enabled alt-class-path: graph-type:BriefUnitGraph ir:jimple multipages:false  brief:false ");
        PackManager.v().getPack("jtp").add(printTransform);
        args = viewer.parse_options(args);
        if(args.length == 0)
            usage();
        else
            Main.main(args);
    }

    private static void usage()
    {
        System.out.println((new StringBuilder()).append("Usage:\n   java soot.util.CFGViewer [soot options] [CFGViewer options] [class[:method]]...\n\n   CFGViewer options:\n      (When specifying the value for an '=' option, you only\n       need to type enough characters to specify the choice\n       unambiguously, and case is ignored.)\n\n       --alt-classpath PATH :\n                specifies the classpath from which to load classes\n                that implement graph types whose names begin with 'Alt'.\n       --graph={").append(CFGGraphType.help(0, 70, "                ".length())).append("} :\n                show the specified type of graph.\n                Defaults to ").append("BriefUnitGraph").append(".\n       --ir={").append(CFGIntermediateRep.help(0, 70, "                ".length())).append("} :\n                create the CFG from the specified intermediate\n                representation. Defaults to ").append("jimple").append(".\n       --brief :\n                label nodes with the unit or block index,\n                instead of the text of their statements.\n       --multipages :\n                produce dot file output for multiple 8.5x11\" pages.\n                By default, a single page is produced.\n       --help :\n                print this message.\n\n   Particularly relevant soot options (see \"soot --help\" for details):\n       --soot-class-path PATH\n       --show-exception-dests\n       --throw-analysis {pedantic|unit}\n       --omit-excepting-unit-edges\n       --trim-cfgs\n").toString());
    }

    private String[] parse_options(String args[])
    {
        List sootArgs = new ArrayList(args.length);
        int i = 0;
        for(int n = args.length; i < n; i++)
        {
            if(args[i].equals("--alt-classpath") || args[i].equals("--alt-class-path"))
            {
                sootArgs.add("-p");
                sootArgs.add("jtp.printcfg");
                sootArgs.add((new StringBuilder()).append("alt-class-path:").append(args[++i]).toString());
                continue;
            }
            if(args[i].startsWith("--graph="))
            {
                sootArgs.add("-p");
                sootArgs.add("jtp.printcfg");
                sootArgs.add((new StringBuilder()).append("graph-type:").append(args[i].substring("--graph=".length())).toString());
                continue;
            }
            if(args[i].startsWith("--ir="))
            {
                sootArgs.add("-p");
                sootArgs.add("jtp.printcfg");
                sootArgs.add((new StringBuilder()).append("ir:").append(args[i].substring("--ir=".length())).toString());
                continue;
            }
            if(args[i].equals("--brief"))
            {
                sootArgs.add("-p");
                sootArgs.add("jtp.printcfg");
                sootArgs.add("brief:true");
                continue;
            }
            if(args[i].equals("--multipages"))
            {
                sootArgs.add("-p");
                sootArgs.add("jtp.printcfg");
                sootArgs.add("multipages:true");
                continue;
            }
            if(args[i].equals("--help"))
                return new String[0];
            if(args[i].equals("--soot-class-path") || args[i].equals("-soot-class-path") || args[i].equals("--soot-classpath") || args[i].equals("-soot-classpath") || args[i].equals("--process-dir") || args[i].equals("-process-dir") || args[i].equals("--android-jars") || args[i].equals("-android-jars") || args[i].equals("--force-android-jar") || args[i].equals("-force-android-jar"))
            {
                sootArgs.add(args[i]);
                sootArgs.add(args[++i]);
                continue;
            }
            if(args[i].equals("-p") || args[i].equals("--phase-option") || args[i].equals("-phase-option"))
            {
                sootArgs.add(args[i]);
                sootArgs.add(args[++i]);
                sootArgs.add(args[++i]);
                continue;
            }
            int smpos = args[i].indexOf(':');
            if(smpos == -1)
            {
                sootArgs.add(args[i]);
                continue;
            }
            String clsname = args[i].substring(0, smpos);
            sootArgs.add(clsname);
            String methname = args[i].substring(smpos + 1);
            if(methodsToPrint == null)
                methodsToPrint = new HashMap();
            methodsToPrint.put(methname, clsname);
        }

        String sootArgsArray[] = new String[sootArgs.size()];
        return (String[])(String[])sootArgs.toArray(sootArgsArray);
    }

    private void initialize(Map options)
    {
        if(drawer == null)
        {
            drawer = new CFGToDotGraph();
            drawer.setBriefLabels(PhaseOptions.getBoolean(options, "brief"));
            drawer.setOnePage(!PhaseOptions.getBoolean(options, "multipages"));
            drawer.setUnexceptionalControlFlowAttr("color", "black");
            drawer.setExceptionalControlFlowAttr("color", "red");
            drawer.setExceptionEdgeAttr("color", "lightgray");
            drawer.setShowExceptions(Options.v().show_exception_dests());
            ir = CFGIntermediateRep.getIR(PhaseOptions.getString(options, "ir"));
            graphtype = CFGGraphType.getGraphType(PhaseOptions.getString(options, "graph-type"));
            AltClassLoader.v().setAltClassPath(PhaseOptions.getString(options, "alt-class-path"));
            AltClassLoader.v().setAltClasses(new String[] {
                "soot.toolkits.graph.ArrayRefBlockGraph", "soot.toolkits.graph.Block", "soot.toolkits.graph.Block$AllMapTo", "soot.toolkits.graph.BlockGraph", "soot.toolkits.graph.BriefBlockGraph", "soot.toolkits.graph.BriefUnitGraph", "soot.toolkits.graph.CompleteBlockGraph", "soot.toolkits.graph.CompleteUnitGraph", "soot.toolkits.graph.TrapUnitGraph", "soot.toolkits.graph.UnitGraph", 
                "soot.toolkits.graph.ZonedBlockGraph"
            });
        }
    }

    protected void print_cfg(Body body)
    {
        String filename = SourceLocator.v().getOutputDir();
        if(!filename.isEmpty())
            filename = (new StringBuilder()).append(filename).append(File.separator).toString();
        String methodname = body.getMethod().getSubSignature();
        String classname = body.getMethod().getDeclaringClass().getName().replaceAll("\\$", "\\.");
        filename = (new StringBuilder()).append(filename).append(classname).append(" ").append(methodname.replace(File.separatorChar, '.')).append(".dot").toString();
        logger.debug((new StringBuilder()).append("Generate dot file in ").append(filename).toString());
        soot.toolkits.graph.DirectedGraph graph = graphtype.buildGraph(body);
        DotGraph canvas = graphtype.drawGraph(drawer, graph, body);
        canvas.plot(filename);
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/tools/CFGViewer);
    private static final String packToJoin = "jtp";
    private static final String phaseSubname = "printcfg";
    private static final String phaseFullname = "jtp.printcfg";
    private static final String altClassPathOptionName = "alt-class-path";
    private static final String graphTypeOptionName = "graph-type";
    private static final String defaultGraph = "BriefUnitGraph";
    private static final String irOptionName = "ir";
    private static final String defaultIR = "jimple";
    private static final String multipageOptionName = "multipages";
    private static final String briefLabelOptionName = "brief";
    private CFGGraphType graphtype;
    private CFGIntermediateRep ir;
    private CFGToDotGraph drawer;
    private Map methodsToPrint;

}
