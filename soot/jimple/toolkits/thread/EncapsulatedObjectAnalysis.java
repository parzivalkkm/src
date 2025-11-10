// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EncapsulatedObjectAnalysis.java

package soot.jimple.toolkits.thread;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.SootClass;
import soot.SootMethod;
import soot.toolkits.graph.ExceptionalUnitGraphFactory;

// Referenced classes of package soot.jimple.toolkits.thread:
//            EncapsulatedMethodAnalysis

public class EncapsulatedObjectAnalysis
{

    public EncapsulatedObjectAnalysis()
    {
        cachedClasses = new ArrayList();
        objectPureMethods = new ArrayList();
        objectPureInitMethods = new ArrayList();
    }

    public boolean isMethodPureOnObject(SootMethod sm)
    {
        if(!cachedClasses.contains(sm.getDeclaringClass()) && sm.isConcrete())
        {
            SootMethod initMethod = null;
            Collection methods = sm.getDeclaringClass().getMethods();
            Iterator methodsIt = methods.iterator();
            List mayBePureMethods = new ArrayList(methods.size());
            do
            {
                if(!methodsIt.hasNext())
                    break;
                SootMethod method = (SootMethod)methodsIt.next();
                if(method.isConcrete())
                {
                    if(method.getSubSignature().startsWith("void <init>"))
                        initMethod = method;
                    soot.Body b = method.retrieveActiveBody();
                    EncapsulatedMethodAnalysis ema = new EncapsulatedMethodAnalysis(ExceptionalUnitGraphFactory.createExceptionalUnitGraph(b));
                    if(ema.isPure())
                        mayBePureMethods.add(method);
                }
            } while(true);
            if(mayBePureMethods.size() == methods.size())
                objectPureMethods.addAll(mayBePureMethods);
            else
            if(initMethod != null)
                objectPureMethods.add(initMethod);
            if(initMethod != null)
                objectPureInitMethods.add(initMethod);
        }
        return objectPureMethods.contains(sm);
    }

    public boolean isInitMethodPureOnObject(SootMethod sm)
    {
        if(isMethodPureOnObject(sm))
        {
            boolean ret = objectPureInitMethods.contains(sm);
            return ret;
        } else
        {
            return false;
        }
    }

    public List getObjectPureMethodsSoFar()
    {
        return objectPureMethods;
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/toolkits/thread/EncapsulatedObjectAnalysis);
    List cachedClasses;
    List objectPureMethods;
    List objectPureInitMethods;

}
