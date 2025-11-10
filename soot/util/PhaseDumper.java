// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PhaseDumper.java

package soot.util;

import java.io.*;
import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.options.Options;
import soot.toolkits.graph.DirectedGraph;
import soot.toolkits.graph.ExceptionalGraph;
import soot.util.cfgcmd.CFGToDotGraph;
import soot.util.dot.DotGraph;

public class PhaseDumper
{
    private class PhaseStack extends ArrayList
    {

        String currentPhase()
        {
            if(isEmpty())
                return "NOPHASE";
            else
                return (String)get(size() - 1);
        }

        String pop()
        {
            return (String)remove(size() - 1);
        }

        String push(String phaseName)
        {
            add(phaseName);
            return phaseName;
        }

        private static final int initialCapacity = 4;
        private static final String EMPTY_STACK_PHASE_NAME = "NOPHASE";
        final PhaseDumper this$0;

        PhaseStack()
        {
            this$0 = PhaseDumper.this;
            super(4);
        }
    }


    public PhaseDumper(soot.Singletons.Global g)
    {
        bodyDumpingPhases = null;
        cfgDumpingPhases = null;
        alreadyDumping = false;
        List bodyPhases = Options.v().dump_body();
        if(!bodyPhases.isEmpty())
            bodyDumpingPhases = bodyPhases;
        List cfgPhases = Options.v().dump_cfg();
        if(!cfgPhases.isEmpty())
            cfgDumpingPhases = cfgPhases;
    }

    public static PhaseDumper v()
    {
        return G.v().soot_util_PhaseDumper();
    }

    private boolean isBodyDumpingPhase(String phaseName)
    {
        return bodyDumpingPhases != null && (bodyDumpingPhases.contains(phaseName) || bodyDumpingPhases.contains("ALL"));
    }

    private boolean isCFGDumpingPhase(String phaseName)
    {
        if(cfgDumpingPhases == null)
            return false;
        if(cfgDumpingPhases.contains("ALL"))
            return true;
        do
        {
            if(cfgDumpingPhases.contains(phaseName))
                return true;
            int lastDot = phaseName.lastIndexOf('.');
            if(lastDot >= 0)
                phaseName = phaseName.substring(0, lastDot);
            else
                return false;
        } while(true);
    }

    private static File makeDirectoryIfMissing(Body b)
        throws IOException
    {
        StringBuilder buf = new StringBuilder(SourceLocator.v().getOutputDir());
        buf.append(File.separatorChar);
        buf.append(b.getMethod().getDeclaringClass().getName());
        buf.append(File.separatorChar);
        buf.append(b.getMethod().getSubSignature().replace('<', '[').replace('>', ']'));
        File dir = new File(buf.toString());
        if(dir.exists())
        {
            if(!dir.isDirectory())
                throw new IOException((new StringBuilder()).append(dir.getPath()).append(" exists but is not a directory.").toString());
        } else
        if(!dir.mkdirs())
            throw new IOException((new StringBuilder()).append("Unable to mkdirs ").append(dir.getPath()).toString());
        return dir;
    }

    private static PrintWriter openBodyFile(Body b, String baseName)
        throws IOException
    {
        File dir = makeDirectoryIfMissing(b);
        String filePath = (new StringBuilder()).append(dir.toString()).append(File.separatorChar).append(baseName).toString();
        return new PrintWriter(new FileOutputStream(filePath));
    }

    private static String nextGraphFileName(Body b, String baseName)
        throws IOException
    {
        File dir = makeDirectoryIfMissing(b);
        String prefix = (new StringBuilder()).append(dir.toString()).append(File.separatorChar).append(baseName).toString();
        File file = null;
        int fileNumber = 0;
        do
        {
            file = new File((new StringBuilder()).append(prefix).append(fileNumber).append(".dot").toString());
            fileNumber++;
        } while(file.exists());
        return file.toString();
    }

    private static void deleteOldGraphFiles(Body b, String phaseName)
    {
        try
        {
            File dir = makeDirectoryIfMissing(b);
            File toDelete[] = dir.listFiles(new FilenameFilter(phaseName) {

                public boolean accept(File dir, String name)
                {
                    return name.startsWith(phaseName) && name.endsWith(".dot");
                }

                final String val$phaseName;

            
            {
                phaseName = s;
                super();
            }
            }
);
            if(toDelete != null)
            {
                File afile[] = toDelete;
                int i = afile.length;
                for(int j = 0; j < i; j++)
                {
                    File element = afile[j];
                    element.delete();
                }

            }
        }
        catch(IOException e)
        {
            logger.debug((new StringBuilder()).append("PhaseDumper.dumpBody() caught: ").append(e.toString()).toString());
            logger.error(e.getMessage(), e);
        }
    }

    public void dumpBody(Body b, String baseName)
    {
        Printer printer;
        printer = Printer.v();
        alreadyDumping = true;
        PrintWriter out;
        Throwable throwable;
        out = openBodyFile(b, baseName);
        throwable = null;
        try
        {
            printer.setOption(1);
            printer.printTo(b, out);
        }
        catch(Throwable throwable2)
        {
            throwable = throwable2;
            throw throwable2;
        }
        if(out != null)
            if(throwable != null)
                try
                {
                    out.close();
                }
                catch(Throwable throwable1)
                {
                    throwable.addSuppressed(throwable1);
                }
            else
                out.close();
        break MISSING_BLOCK_LABEL_118;
        Exception exception;
        exception;
        if(out != null)
            if(throwable != null)
                try
                {
                    out.close();
                }
                catch(Throwable throwable3)
                {
                    throwable.addSuppressed(throwable3);
                }
            else
                out.close();
        throw exception;
        alreadyDumping = false;
        break MISSING_BLOCK_LABEL_192;
        IOException e;
        e;
        logger.debug((new StringBuilder()).append("PhaseDumper.dumpBody() caught: ").append(e.toString()).toString());
        logger.error(e.getMessage(), e);
        alreadyDumping = false;
        break MISSING_BLOCK_LABEL_192;
        Exception exception1;
        exception1;
        alreadyDumping = false;
        throw exception1;
    }

    private void dumpAllBodies(String baseName, boolean deleteGraphFiles)
    {
        for(Iterator iterator = Scene.v().getClasses(3).iterator(); iterator.hasNext();)
        {
            SootClass cls = (SootClass)iterator.next();
            Iterator iterator1 = cls.getMethods().iterator();
            while(iterator1.hasNext()) 
            {
                SootMethod method = (SootMethod)iterator1.next();
                if(method.hasActiveBody())
                {
                    Body body = method.getActiveBody();
                    if(deleteGraphFiles)
                        deleteOldGraphFiles(body, baseName);
                    dumpBody(body, baseName);
                }
            }
        }

    }

    public void dumpBefore(Body b, String phaseName)
    {
        phaseStack.push(phaseName);
        if(isBodyDumpingPhase(phaseName))
        {
            deleteOldGraphFiles(b, phaseName);
            dumpBody(b, (new StringBuilder()).append(phaseName).append(".in").toString());
        }
    }

    public void dumpAfter(Body b, String phaseName)
    {
        String poppedPhaseName = phaseStack.pop();
        if(poppedPhaseName != phaseName)
            throw new IllegalArgumentException((new StringBuilder()).append("dumpAfter(").append(phaseName).append(") when poppedPhaseName == ").append(poppedPhaseName).toString());
        if(isBodyDumpingPhase(phaseName))
            dumpBody(b, (new StringBuilder()).append(phaseName).append(".out").toString());
    }

    public void dumpBefore(String phaseName)
    {
        phaseStack.push(phaseName);
        if(isBodyDumpingPhase(phaseName))
            dumpAllBodies((new StringBuilder()).append(phaseName).append(".in").toString(), true);
    }

    public void dumpAfter(String phaseName)
    {
        String poppedPhaseName = phaseStack.pop();
        if(poppedPhaseName != phaseName)
            throw new IllegalArgumentException((new StringBuilder()).append("dumpAfter(").append(phaseName).append(") when poppedPhaseName == ").append(poppedPhaseName).toString());
        if(isBodyDumpingPhase(phaseName))
            dumpAllBodies((new StringBuilder()).append(phaseName).append(".out").toString(), false);
    }

    public void dumpGraph(DirectedGraph g, Body b)
    {
        dumpGraph(g, b, false);
    }

    public void dumpGraph(DirectedGraph g, Body b, boolean skipPhaseCheck)
    {
        if(alreadyDumping)
            break MISSING_BLOCK_LABEL_163;
        alreadyDumping = true;
        String phaseName = phaseStack.currentPhase();
        if(skipPhaseCheck || isCFGDumpingPhase(phaseName))
            try
            {
                String outputFile = nextGraphFileName(b, (new StringBuilder()).append(phaseName).append('-').append(getClassIdent(g)).append('-').toString());
                CFGToDotGraph drawer = new CFGToDotGraph();
                drawer.drawCFG(g, b).plot(outputFile);
            }
            catch(IOException e)
            {
                logger.debug((new StringBuilder()).append("PhaseDumper.dumpBody() caught: ").append(e.toString()).toString());
                logger.error(e.getMessage(), e);
            }
        alreadyDumping = false;
        break MISSING_BLOCK_LABEL_163;
        Exception exception;
        exception;
        alreadyDumping = false;
        throw exception;
    }

    public void dumpGraph(ExceptionalGraph g)
    {
        dumpGraph(g, false);
    }

    public void dumpGraph(ExceptionalGraph g, boolean skipPhaseCheck)
    {
        if(alreadyDumping)
            break MISSING_BLOCK_LABEL_175;
        alreadyDumping = true;
        String phaseName = phaseStack.currentPhase();
        if(skipPhaseCheck || isCFGDumpingPhase(phaseName))
            try
            {
                String outputFile = nextGraphFileName(g.getBody(), (new StringBuilder()).append(phaseName).append('-').append(getClassIdent(g)).append('-').toString());
                CFGToDotGraph drawer = new CFGToDotGraph();
                drawer.setShowExceptions(Options.v().show_exception_dests());
                drawer.drawCFG(g).plot(outputFile);
            }
            catch(IOException e)
            {
                logger.debug((new StringBuilder()).append("PhaseDumper.dumpBody() caught: ").append(e.toString()).toString());
                logger.error(e.getMessage(), e);
            }
        alreadyDumping = false;
        break MISSING_BLOCK_LABEL_175;
        Exception exception;
        exception;
        alreadyDumping = false;
        throw exception;
    }

    private String getClassIdent(Object obj)
    {
        String qualifiedName = obj.getClass().getName();
        return qualifiedName.substring(qualifiedName.lastIndexOf('.') + 1);
    }

    public void printCurrentStackTrace()
    {
        IOException e = new IOException("FAKE");
        logger.error(e.getMessage(), e);
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/util/PhaseDumper);
    private static final String ALL_WILDCARD = "ALL";
    private final PhaseStack phaseStack = new PhaseStack();
    private List bodyDumpingPhases;
    private List cfgDumpingPhases;
    private boolean alreadyDumping;

}
