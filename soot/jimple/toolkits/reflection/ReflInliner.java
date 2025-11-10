// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ReflInliner.java

package soot.jimple.toolkits.reflection;

import java.util.ArrayList;
import java.util.Arrays;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.options.Options;
import soot.rtlib.tamiflex.*;

// Referenced classes of package soot.jimple.toolkits.reflection:
//            ReflectiveCallsInliner

public class ReflInliner
{

    public ReflInliner()
    {
    }

    public static void main(String args[])
    {
        PackManager.v().getPack("wjpp").add(new Transform("wjpp.inlineReflCalls", new ReflectiveCallsInliner()));
        Scene scene = Scene.v();
        scene.addBasicClass(java/lang/Object.getName());
        scene.addBasicClass(soot/rtlib/tamiflex/SootSig.getName(), 3);
        scene.addBasicClass(soot/rtlib/tamiflex/UnexpectedReflectiveCall.getName(), 3);
        scene.addBasicClass(soot/rtlib/tamiflex/IUnexpectedReflectiveCallHandler.getName(), 3);
        scene.addBasicClass(soot/rtlib/tamiflex/DefaultHandler.getName(), 3);
        scene.addBasicClass(soot/rtlib/tamiflex/OpaquePredicate.getName(), 3);
        scene.addBasicClass(soot/rtlib/tamiflex/ReflectiveCalls.getName(), 3);
        ArrayList argList = new ArrayList(Arrays.asList(args));
        argList.add("-w");
        argList.add("-p");
        argList.add("cg");
        argList.add("enabled:false");
        argList.add("-app");
        Options.v().set_keep_line_number(true);
        logger.debug((new StringBuilder()).append("TamiFlex Booster Version ").append(soot/jimple/toolkits/reflection/ReflInliner.getPackage().getImplementationVersion()).toString());
        try
        {
            Main.main((String[])argList.toArray(new String[0]));
        }
        catch(CompilationDeathException e)
        {
            logger.debug((new StringBuilder()).append("\nERROR: ").append(e.getMessage()).append("\n").toString());
            logger.debug("The command-line options are described at:\nhttp://www.sable.mcgill.ca/soot/tutorial/usage/index.html");
            if(Options.v().verbose())
                throw e;
            logger.debug("Use -verbose to see stack trace.");
            usage();
        }
    }

    private static void usage()
    {
        logger.debug(Options.v().getUsage());
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/toolkits/reflection/ReflInliner);

}
