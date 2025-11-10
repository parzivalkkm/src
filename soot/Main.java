// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Main.java

package soot;

import java.io.*;
import java.net.URLEncoder;
import java.util.*;
import soot.options.CGOptions;
import soot.options.Options;
import soot.toolkits.astmetrics.ClassData;

// Referenced classes of package soot:
//            OptionsParseException, Pack, Transform, CompilationDeathException, 
//            G, PackManager, PhaseOptions, Timers, 
//            Timer, Scene, Singletons

public class Main
{

    public Main(Singletons.Global g)
    {
        cmdLineArgs = new String[0];
    }

    public static Main v()
    {
        return G.v().soot_Main();
    }

    private void printVersion()
    {
        System.out.println((new StringBuilder()).append("Soot version ").append(versionString).toString());
        System.out.println("Copyright (C) 1997-2010 Raja Vallee-Rai and others.");
        System.out.println("All rights reserved.");
        System.out.println();
        System.out.println("Contributions are copyright (C) 1997-2010 by their respective contributors.");
        System.out.println("See the file 'credits' for a list of contributors.");
        System.out.println("See individual source files for details.");
        System.out.println();
        System.out.println("Soot comes with ABSOLUTELY NO WARRANTY.  Soot is free software,");
        System.out.println("and you are welcome to redistribute it under certain conditions.");
        System.out.println("See the accompanying file 'COPYING-LESSER.txt' for details.");
        System.out.println("Visit the Soot website:");
        System.out.println("  http://www.sable.mcgill.ca/soot/");
        System.out.println("For a list of command line options, enter:");
        System.out.println("  java soot.Main --help");
    }

    private void processCmdLine(String args[])
    {
        Options opts = Options.v();
        if(!opts.parse(args))
            throw new OptionsParseException("Option parse error");
        if(PackManager.v().onlyStandardPacks())
        {
            for(Iterator iterator = PackManager.v().allPacks().iterator(); iterator.hasNext();)
            {
                Pack pack = (Pack)iterator.next();
                opts.warnForeignPhase(pack.getPhaseName());
                Iterator iterator2 = pack.iterator();
                while(iterator2.hasNext()) 
                {
                    Transform tr = (Transform)iterator2.next();
                    opts.warnForeignPhase(tr.getPhaseName());
                }
            }

        }
        opts.warnNonexistentPhase();
        if(opts.help())
        {
            System.out.println(opts.getUsage());
            throw new CompilationDeathException(1);
        }
        if(opts.phase_list())
        {
            System.out.println(opts.getPhaseList());
            throw new CompilationDeathException(1);
        }
        if(!opts.phase_help().isEmpty())
        {
            String phase;
            for(Iterator iterator1 = opts.phase_help().iterator(); iterator1.hasNext(); System.out.println(opts.getPhaseHelp(phase)))
                phase = (String)iterator1.next();

            throw new CompilationDeathException(1);
        }
        if(!opts.unfriendly_mode() && args.length == 0 || opts.version())
        {
            printVersion();
            throw new CompilationDeathException(1);
        }
        if(opts.on_the_fly())
        {
            opts.set_whole_program(true);
            PhaseOptions.v().setPhaseOption("cg", "off");
        }
        postCmdLineCheck();
    }

    private void postCmdLineCheck()
    {
        if(Options.v().classes().isEmpty() && Options.v().process_dir().isEmpty())
            throw new CompilationDeathException(0, "No input classes specified!");
        else
            return;
    }

    public static void main(String args[])
    {
        try
        {
            v().run(args);
        }
        catch(OptionsParseException optionsparseexception) { }
        catch(StackOverflowError e)
        {
            System.err.println("Soot has run out of stack memory.");
            System.err.println("To allocate more stack memory to Soot, use the -Xss switch to Java.");
            System.err.println("For example (for 2MB): java -Xss2m soot.Main ...");
            throw e;
        }
        catch(OutOfMemoryError e)
        {
            System.err.println("Soot has run out of the memory allocated to it by the Java VM.");
            System.err.println("To allocate more memory to Soot, use the -Xmx switch to Java.");
            System.err.println("For example (for 2GB): java -Xmx2g soot.Main ...");
            throw e;
        }
        catch(RuntimeException e)
        {
            e.printStackTrace();
            ByteArrayOutputStream bos = new ByteArrayOutputStream();
            e.printStackTrace(new PrintStream(bos));
            String stackStraceString = bos.toString();
            String TRACKER_URL = "https://github.com/soot-oss/soot/issues/new?";
            String body = (new StringBuilder()).append("Steps to reproduce:\n1.) ...\n\nFiles used to reproduce: \n...\n\nSoot version: <pre>").append(escape(versionString)).append("</pre>\n\nCommand line:\n<pre>").append(escape(String.join(" ", args))).append("</pre>\n\nMax Memory:\n<pre>").append(escape((new StringBuilder()).append(Runtime.getRuntime().maxMemory() / 0x100000L).append("MB").toString())).append("</pre>\n\nStack trace:\n<pre>").append(escape(stackStraceString)).append("</pre>").toString();
            String title = (new StringBuilder()).append(e.getClass().getName()).append(" when ...").toString();
            try
            {
                StringBuilder sb = new StringBuilder();
                sb.append("\n\nOuuups... something went wrong! Sorry about that.\n");
                sb.append("Follow these steps to fix the problem:\n");
                sb.append("1.) Are you sure you used the right command line?\n");
                sb.append("    Click here to double-check:\n");
                sb.append("    https://github.com/soot-oss/soot/wiki/Options-and-JavaDoc\n");
                sb.append('\n');
                sb.append("2.) Not sure whether it's a bug? Feel free to discuss\n");
                sb.append("    the issue on the Soot mailing list:\n");
                sb.append("    https://github.com/soot-oss/soot/wiki/Getting-help\n");
                sb.append('\n');
                sb.append("3.) Sure it's a bug? Click this link to report it.\n");
                sb.append("    https://github.com/soot-oss/soot/issues/new?title=").append(URLEncoder.encode(title, "UTF-8"));
                sb.append("&body=").append(URLEncoder.encode(body, "UTF-8")).append('\n');
                sb.append("    Please be as precise as possible when giving us\n");
                sb.append("    information on how to reproduce the problem. Thanks!");
                System.err.println(sb);
                System.exit(1);
            }
            catch(UnsupportedEncodingException e1)
            {
                System.exit(1);
            }
        }
    }

    private static CharSequence escape(CharSequence s)
    {
        int end = s.length();
        int start = 0;
        StringBuilder sb = new StringBuilder(32 + (end - start));
        int i = start;
        do
        {
            if(i >= end)
                break;
            int c = s.charAt(i);
            switch(c)
            {
            case 34: // '"'
            case 38: // '&'
            case 39: // '\''
            case 60: // '<'
            case 62: // '>'
                sb.append(s, start, i);
                sb.append("&#");
                sb.append(c);
                sb.append(';');
                start = i + 1;
                break;
            }
            i++;
        } while(true);
        return sb.append(s, start, end);
    }

    public void run(String args[])
    {
        cmdLineArgs = args;
        start = new Date();
        startNano = System.nanoTime();
        Timers.v().totalTimer.start();
        processCmdLine(cmdLineArgs);
        autoSetOptions();
        System.out.println((new StringBuilder()).append("Soot started on ").append(start).toString());
        Scene.v().loadNecessaryClasses();
        if(!Options.v().ast_metrics())
            break MISSING_BLOCK_LABEL_277;
        OutputStream streamOut;
        Throwable throwable;
        streamOut = new FileOutputStream("../astMetrics.xml");
        throwable = null;
        try
        {
            PrintWriter writerOut = new PrintWriter(new OutputStreamWriter(streamOut));
            writerOut.println("<?xml version='1.0'?>");
            writerOut.println("<ASTMetrics>");
            ClassData cData;
            for(Iterator iterator = G.v().ASTMetricsData.iterator(); iterator.hasNext(); writerOut.println(cData))
                cData = (ClassData)iterator.next();

            writerOut.println("</ASTMetrics>");
            writerOut.flush();
        }
        catch(Throwable throwable2)
        {
            throwable = throwable2;
            throw throwable2;
        }
        if(streamOut != null)
            if(throwable != null)
                try
                {
                    streamOut.close();
                }
                catch(Throwable throwable1)
                {
                    throwable.addSuppressed(throwable1);
                }
            else
                streamOut.close();
        break MISSING_BLOCK_LABEL_276;
        Exception exception;
        exception;
        if(streamOut != null)
            if(throwable != null)
                try
                {
                    streamOut.close();
                }
                catch(Throwable throwable3)
                {
                    throwable.addSuppressed(throwable3);
                }
            else
                streamOut.close();
        throw exception;
        IOException e;
        e;
        throw new CompilationDeathException("Cannot output file astMetrics", e);
        return;
        try
        {
            PackManager.v().runPacks();
            if(!Options.v().oaat())
                PackManager.v().writeOutput();
            Timers.v().totalTimer.end();
            if(Options.v().time())
                Timers.v().printProfilingInformation();
        }
        // Misplaced declaration of an exception variable
        catch(IOException e)
        {
            Timers.v().totalTimer.end();
            if(e.getStatus() != 1)
                throw e;
            else
                return;
        }
        finishNano = System.nanoTime();
        System.out.println((new StringBuilder()).append("Soot finished on ").append(new Date()).toString());
        long runtime = (finishNano - startNano) / 0xf4240L;
        System.out.println((new StringBuilder()).append("Soot has run for ").append(runtime / 60000L).append(" min. ").append((runtime % 60000L) / 1000L).append(" sec.").toString());
        return;
    }

    public void autoSetOptions()
    {
        Options opts = Options.v();
        if(opts.no_bodies_for_excluded())
            opts.set_allow_phantom_refs(true);
        CGOptions cgOptions = new CGOptions(PhaseOptions.v().getPhaseOptions("cg"));
        String log = cgOptions.reflection_log();
        if(log != null && !log.isEmpty())
            opts.set_allow_phantom_refs(true);
        if(opts.allow_phantom_refs())
            opts.set_wrong_staticness(3);
        if(opts.java_version() != 1)
            opts.set_derive_java_version(false);
    }

    public static final String versionString = soot/Main.getPackage().getImplementationVersion() != null ? soot/Main.getPackage().getImplementationVersion() : "trunk";
    private Date start;
    private long startNano;
    private long finishNano;
    public String cmdLineArgs[];

}
