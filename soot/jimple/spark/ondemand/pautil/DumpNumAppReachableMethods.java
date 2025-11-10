// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DumpNumAppReachableMethods.java

package soot.jimple.spark.ondemand.pautil;

import java.util.Iterator;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.jimple.toolkits.callgraph.ReachableMethods;

// Referenced classes of package soot.jimple.spark.ondemand.pautil:
//            SootUtil

public class DumpNumAppReachableMethods extends SceneTransformer
{

    public DumpNumAppReachableMethods()
    {
    }

    protected void internalTransform(String phaseName, Map options)
    {
        int numAppMethods = 0;
        Iterator mIt = Scene.v().getReachableMethods().listener();
        do
        {
            if(!mIt.hasNext())
                break;
            SootMethod m = (SootMethod)mIt.next();
            if(isAppMethod(m))
                numAppMethods++;
        } while(true);
        logger.debug((new StringBuilder()).append("Number of reachable methods in application: ").append(numAppMethods).toString());
    }

    private boolean isAppMethod(SootMethod m)
    {
        return !SootUtil.inLibrary(m.getDeclaringClass().getName());
    }

    public static void main(String args[])
    {
        PackManager.v().getPack("wjtp").add(new Transform("wjtp.narm", new DumpNumAppReachableMethods()));
        Main.main(args);
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/spark/ondemand/pautil/DumpNumAppReachableMethods);

}
