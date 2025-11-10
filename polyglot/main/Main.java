// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Main.java

package polyglot.main;

import java.io.*;
import java.util.*;
import polyglot.frontend.Compiler;
import polyglot.frontend.ExtensionInfo;
import polyglot.util.ErrorQueue;
import polyglot.util.StdErrorQueue;

// Referenced classes of package polyglot.main:
//            UsageError, Options, Report

public class Main
{
    public static class TerminationException extends RuntimeException
    {

        public final int exitCode;

        public TerminationException(String msg)
        {
            this(msg, 1);
        }

        public TerminationException(int exit)
        {
            exitCode = exit;
        }

        public TerminationException(String msg, int exit)
        {
            super(msg);
            exitCode = exit;
        }
    }


    public Main()
    {
    }

    protected ExtensionInfo getExtensionInfo(List args)
        throws TerminationException
    {
        ExtensionInfo ext = null;
        Iterator i = args.iterator();
        do
        {
            if(!i.hasNext())
                break;
            String s = (String)i.next();
            if(s.equals("-ext") || s.equals("-extension"))
            {
                if(ext != null)
                    throw new TerminationException("only one extension can be specified");
                i.remove();
                if(!i.hasNext())
                    throw new TerminationException("missing argument");
                String extName = (String)i.next();
                i.remove();
                ext = loadExtension("polyglot.ext." + extName + ".ExtensionInfo");
            } else
            if(s.equals("-extclass"))
            {
                if(ext != null)
                    throw new TerminationException("only one extension can be specified");
                i.remove();
                if(!i.hasNext())
                    throw new TerminationException("missing argument");
                String extClass = (String)i.next();
                i.remove();
                ext = loadExtension(extClass);
            }
        } while(true);
        if(ext != null)
            return ext;
        else
            return loadExtension("polyglot.ext.jl.ExtensionInfo");
    }

    public void start(String argv[])
        throws TerminationException
    {
        start(argv, null);
    }

    public void start(String argv[], ErrorQueue eq)
        throws TerminationException
    {
        source = new HashSet();
        List args = explodeOptions(argv);
        ExtensionInfo ext = getExtensionInfo(args);
        Options options = ext.getOptions();
        Options.global = options;
        try
        {
            argv = (String[])args.toArray(new String[0]);
            options.parseCommandLine(argv, source);
        }
        catch(UsageError ue)
        {
            PrintStream out = ue.exitCode != 0 ? System.err : System.out;
            if(ue.getMessage() != null && ue.getMessage().length() > 0)
                out.println(ext.compilerName() + ": " + ue.getMessage());
            options.usage(out);
            throw new TerminationException(ue.exitCode);
        }
        if(eq == null)
            eq = new StdErrorQueue(System.err, options.error_count, ext.compilerName());
        Compiler compiler = new Compiler(ext, eq);
        long time0 = System.currentTimeMillis();
        if(!compiler.compile(source))
            throw new TerminationException(1);
        if(Report.should_report("verbose", 1))
            Report.report(1, "Output files: " + compiler.outputFiles());
        long start_time = System.currentTimeMillis();
        if(!invokePostCompiler(options, compiler, eq))
            throw new TerminationException(1);
        if(Report.should_report("verbose", 1))
        {
            reportTime("Finished compiling Java output files. time=" + (System.currentTimeMillis() - start_time), 1);
            reportTime("Total time=" + (System.currentTimeMillis() - time0), 1);
        }
    }

    protected boolean invokePostCompiler(Options options, Compiler compiler, ErrorQueue eq)
    {
        Runtime runtime;
        StringBuffer outputFiles;
        String command;
        if(options.post_compiler == null || options.output_stdout)
            break MISSING_BLOCK_LABEL_370;
        runtime = Runtime.getRuntime();
        Iterator iter = compiler.outputFiles().iterator();
        outputFiles = new StringBuffer();
        for(; iter.hasNext(); outputFiles.append(" "))
            outputFiles.append((String)iter.next());

        command = options.post_compiler + " -classpath " + options.constructPostCompilerClasspath() + " " + outputFiles.toString();
        if(Report.should_report("verbose", 1))
            Report.report(1, "Executing post-compiler " + command);
        Process proc;
        InputStreamReader err;
        proc = runtime.exec(command);
        err = null;
        err = new InputStreamReader(proc.getErrorStream());
        char c[] = new char[72];
        StringBuffer sb = new StringBuffer();
        int len;
        while((len = err.read(c)) > 0) 
            sb.append(String.valueOf(c, 0, len));
        if(sb.length() != 0)
            eq.enqueue(6, sb.toString());
        err.close();
        break MISSING_BLOCK_LABEL_263;
        Exception exception;
        exception;
        err.close();
        throw exception;
        proc.waitFor();
        if(!options.keep_output_files)
        {
            String command2 = "rm " + outputFiles.toString();
            runtime.exec(command2);
        }
        if(proc.exitValue() <= 0)
            break MISSING_BLOCK_LABEL_370;
        eq.enqueue(6, "Non-zero return code: " + proc.exitValue());
        return false;
        Exception e;
        e;
        eq.enqueue(6, e.getMessage());
        return false;
        return true;
    }

    private List explodeOptions(String args[])
        throws TerminationException
    {
        LinkedList ll = new LinkedList();
        for(int i = 0; i < args.length; i++)
            if(args[i].startsWith("@"))
            {
                String fn = args[i].substring(1);
                try
                {
                    BufferedReader lr = new BufferedReader(new FileReader(fn));
                    LinkedList newArgs = new LinkedList();
                    do
                    {
                        String l = lr.readLine();
                        if(l == null)
                            break;
                        StringTokenizer st = new StringTokenizer(l, " ");
                        while(st.hasMoreTokens()) 
                            newArgs.add(st.nextToken());
                    } while(true);
                    lr.close();
                    ll.addAll(newArgs);
                }
                catch(IOException e)
                {
                    throw new TerminationException("cmdline parser: couldn't read args file " + fn);
                }
            } else
            {
                ll.add(args[i]);
            }

        return ll;
    }

    public static final void main(String args[])
    {
        try
        {
            (new Main()).start(args);
        }
        catch(TerminationException te)
        {
            if(te.getMessage() != null)
                (te.exitCode != 0 ? System.err : System.out).println(te.getMessage());
            System.exit(te.exitCode);
        }
    }

    static final ExtensionInfo loadExtension(String ext)
        throws TerminationException
    {
        Class extClass;
        ClassCastException e;
        if(ext == null || ext.equals(""))
            break MISSING_BLOCK_LABEL_164;
        extClass = null;
        try
        {
            extClass = Class.forName(ext);
        }
        // Misplaced declaration of an exception variable
        catch(ClassCastException e)
        {
            throw new TerminationException("Extension " + ext + " not found: could not find class " + ext + "." + e.getMessage());
        }
        return (ExtensionInfo)extClass.newInstance();
        e;
        throw new TerminationException(ext + " is not a valid polyglot extension:" + " extension class " + ext + " exists but is not a subclass of ExtensionInfo");
        e;
        throw new TerminationException("Extension " + ext + " could not be loaded: could not instantiate " + ext + ".");
        return null;
    }

    private static void reportTime(String msg, int level)
    {
        Report.report(level, msg);
    }

    private Set source;
    public static final String verbose = "verbose";
    private static Collection timeTopics;

    static 
    {
        timeTopics = new ArrayList(1);
        timeTopics.add("time");
    }
}
