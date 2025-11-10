// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Frontend.java

package soot.JastAddJ;

import java.io.File;
import java.io.PrintStream;
import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

// Referenced classes of package soot.JastAddJ:
//            Program, CompilationUnit, BytecodeReader, JavaParser, 
//            Options

public class Frontend
{

    protected Frontend()
    {
        program = new Program();
        program.state().reset();
    }

    public boolean process(String args[], BytecodeReader reader, JavaParser parser)
    {
        Collection files;
        program.initBytecodeReader(reader);
        program.initJavaParser(parser);
        initOptions();
        processArgs(args);
        files = program.options().files();
        if(program.options().hasOption("-version"))
        {
            printVersion();
            return true;
        }
        if(program.options().hasOption("-help") || files.isEmpty())
        {
            printUsage();
            return true;
        }
        Iterator iter;
        String name;
        for(iter = files.iterator(); iter.hasNext(); program.addSourceFile(name))
        {
            name = (String)iter.next();
            if(!(new File(name)).exists())
                System.err.println((new StringBuilder()).append("WARNING: file \"").append(name).append("\" does not exist").toString());
        }

        iter = program.compilationUnitIterator();
_L1:
        CompilationUnit unit;
        do
        {
            if(!iter.hasNext())
                break MISSING_BLOCK_LABEL_417;
            unit = (CompilationUnit)iter.next();
        } while(!unit.fromSource());
        Collection warnings;
        try
        {
            Collection errors = unit.parseErrors();
            warnings = new LinkedList();
            if(errors.isEmpty() || program.options().hasOption("-recover"))
                unit.errorCheck(errors, warnings);
            if(!errors.isEmpty())
            {
                processErrors(errors, unit);
                return false;
            }
        }
        catch(Throwable t)
        {
            System.err.println("Errors:");
            System.err.println((new StringBuilder()).append("Fatal exception while processing ").append(unit.pathName()).append(":").toString());
            logger.error(t.getMessage(), t);
            return false;
        }
        if(!warnings.isEmpty())
            processWarnings(warnings, unit);
        processNoErrors(unit);
          goto _L1
        Throwable t;
        t;
        System.err.println("Errors:");
        System.err.println("Fatal exception:");
        logger.error(t.getMessage(), t);
        return false;
        return true;
    }

    protected void initOptions()
    {
        Options options = program.options();
        options.initOptions();
        options.addKeyOption("-version");
        options.addKeyOption("-print");
        options.addKeyOption("-g");
        options.addKeyOption("-g:none");
        options.addKeyOption("-g:lines,vars,source");
        options.addKeyOption("-nowarn");
        options.addKeyOption("-verbose");
        options.addKeyOption("-deprecation");
        options.addKeyValueOption("-classpath");
        options.addKeyValueOption("-cp");
        options.addKeyValueOption("-sourcepath");
        options.addKeyValueOption("-bootclasspath");
        options.addKeyValueOption("-extdirs");
        options.addKeyValueOption("-d");
        options.addKeyValueOption("-encoding");
        options.addKeyValueOption("-source");
        options.addKeyValueOption("-target");
        options.addKeyOption("-help");
        options.addKeyOption("-O");
        options.addKeyOption("-J-Xmx128M");
        options.addKeyOption("-recover");
    }

    protected void processArgs(String args[])
    {
        program.options().addOptions(args);
    }

    protected void processErrors(Collection errors, CompilationUnit unit)
    {
        System.err.println("Errors:");
        for(Iterator iter2 = errors.iterator(); iter2.hasNext(); System.err.println(iter2.next()));
    }

    protected void processWarnings(Collection warnings, CompilationUnit unit)
    {
        System.err.println("Warnings:");
        for(Iterator iter2 = warnings.iterator(); iter2.hasNext(); System.err.println(iter2.next()));
    }

    protected void processNoErrors(CompilationUnit compilationunit)
    {
    }

    protected void printUsage()
    {
        printLongVersion();
        System.out.println((new StringBuilder()).append("\n").append(name()).append("\n\nUsage: java ").append(name()).append(" <options> <source files>\n  -verbose                  Output messages about what the compiler is doing\n  -classpath <path>         Specify where to find user class files\n  -sourcepath <path>        Specify where to find input source files\n  -bootclasspath <path>     Override location of bootstrap class files\n  -extdirs <dirs>           Override location of installed extensions\n  -d <directory>            Specify where to place generated class files\n  -help                     Print a synopsis of standard options\n  -version                  Print version information\n").toString());
    }

    protected void printLongVersion()
    {
        System.out.println((new StringBuilder()).append(name()).append(" ").append(url()).append(" Version ").append(version()).toString());
    }

    protected void printVersion()
    {
        System.out.println((new StringBuilder()).append(name()).append(" ").append(version()).toString());
    }

    protected String name()
    {
        return "Java1.4Frontend";
    }

    protected String url()
    {
        return "(http://jastadd.cs.lth.se)";
    }

    protected String version()
    {
        return "R20070504";
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/JastAddJ/Frontend);
    protected Program program;

}
