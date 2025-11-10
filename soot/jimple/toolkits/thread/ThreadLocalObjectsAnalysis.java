// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ThreadLocalObjectsAnalysis.java

package soot.jimple.toolkits.thread;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.jimple.*;
import soot.jimple.toolkits.infoflow.*;
import soot.jimple.toolkits.thread.mhp.MhpTester;

// Referenced classes of package soot.jimple.toolkits.thread:
//            AbstractRuntimeThread, IThreadLocalObjectsAnalysis

public class ThreadLocalObjectsAnalysis extends LocalObjectsAnalysis
    implements IThreadLocalObjectsAnalysis
{

    public ThreadLocalObjectsAnalysis(MhpTester mhp)
    {
        super(new InfoFlowAnalysis(false, true, printDebug));
        this.mhp = mhp;
        threads = mhp.getThreads();
        primitiveDfa = new InfoFlowAnalysis(true, true, printDebug);
        valueCache = new HashMap();
        fieldCache = new HashMap();
        invokeCache = new HashMap();
    }

    public void precompute()
    {
        for(Iterator iterator = threads.iterator(); iterator.hasNext();)
        {
            AbstractRuntimeThread thread = (AbstractRuntimeThread)iterator.next();
            Iterator iterator1 = thread.getRunMethods().iterator();
            while(iterator1.hasNext()) 
            {
                Object item = iterator1.next();
                SootMethod runMethod = (SootMethod)item;
                if(runMethod.getDeclaringClass().isApplicationClass())
                    getClassLocalObjectsAnalysis(runMethod.getDeclaringClass());
            }
        }

    }

    protected ClassLocalObjectsAnalysis newClassLocalObjectsAnalysis(LocalObjectsAnalysis loa, InfoFlowAnalysis dfa, UseFinder uf, SootClass sc)
    {
        List runMethods = new ArrayList();
        for(Iterator threadsIt = threads.iterator(); threadsIt.hasNext();)
        {
            AbstractRuntimeThread thread = (AbstractRuntimeThread)threadsIt.next();
            Iterator runMethodsIt = thread.getRunMethods().iterator();
            while(runMethodsIt.hasNext()) 
            {
                SootMethod runMethod = (SootMethod)runMethodsIt.next();
                if(runMethod.getDeclaringClass() == sc)
                    runMethods.add(runMethod);
            }
        }

        return new ClassLocalObjectsAnalysis(loa, dfa, primitiveDfa, uf, sc, runMethods);
    }

    public boolean isObjectThreadLocal(Value localOrRef, SootMethod sm)
    {
label0:
        {
            if(threads.size() <= 1)
                return true;
            if(printDebug)
                logger.debug((new StringBuilder()).append("- ").append(localOrRef).append(" in ").append(sm).append(" is...").toString());
            Collection mhpThreads = mhp.getThreads();
            if(mhpThreads == null)
                break label0;
            Iterator iterator = mhpThreads.iterator();
label1:
            do
            {
                if(iterator.hasNext())
                {
                    AbstractRuntimeThread thread = (AbstractRuntimeThread)iterator.next();
                    Iterator iterator1 = thread.getRunMethods().iterator();
                    SootMethod runMethod;
                    do
                    {
                        if(!iterator1.hasNext())
                            continue label1;
                        Object meth = iterator1.next();
                        runMethod = (SootMethod)meth;
                    } while(!runMethod.getDeclaringClass().isApplicationClass() || isObjectLocalToContext(localOrRef, sm, runMethod));
                    break;
                }
                break label0;
            } while(true);
            if(printDebug)
                logger.debug((new StringBuilder()).append("  THREAD-SHARED (simpledfa ").append(ClassInfoFlowAnalysis.methodCount).append(" smartdfa ").append(SmartMethodInfoFlowAnalysis.counter).append(" smartloa ").append(SmartMethodLocalObjectsAnalysis.counter).append(")").toString());
            return false;
        }
        if(printDebug)
            logger.debug((new StringBuilder()).append("  THREAD-LOCAL (simpledfa ").append(ClassInfoFlowAnalysis.methodCount).append(" smartdfa ").append(SmartMethodInfoFlowAnalysis.counter).append(" smartloa ").append(SmartMethodLocalObjectsAnalysis.counter).append(")").toString());
        return true;
    }

    public boolean hasNonThreadLocalEffects(SootMethod containingMethod, InvokeExpr ie)
    {
        return threads.size() > 1 ? true : true;
    }

    public List escapesThrough(Value sharedValue, SootMethod containingMethod)
    {
        List ret = new ArrayList();
        for(Iterator iterator = mhp.getThreads().iterator(); iterator.hasNext();)
        {
            AbstractRuntimeThread thread = (AbstractRuntimeThread)iterator.next();
            Iterator iterator1 = thread.getRunMethods().iterator();
            while(iterator1.hasNext()) 
            {
                Object meth = iterator1.next();
                SootMethod runMethod = (SootMethod)meth;
                if(runMethod.getDeclaringClass().isApplicationClass() && !isObjectLocalToContext(sharedValue, containingMethod, runMethod))
                {
                    ClassLocalObjectsAnalysis cloa = getClassLocalObjectsAnalysis(containingMethod.getDeclaringClass());
                    CallLocalityContext clc = cloa.getMergedContext(containingMethod);
                    SmartMethodInfoFlowAnalysis smifa = dfa.getMethodInfoFlowAnalysis(containingMethod);
                    EquivalentValue sharedValueEqVal;
                    if(sharedValue instanceof InstanceFieldRef)
                        sharedValueEqVal = InfoFlowAnalysis.getNodeForFieldRef(containingMethod, ((FieldRef)sharedValue).getField());
                    else
                        sharedValueEqVal = new EquivalentValue(sharedValue);
                    List sources = smifa.sourcesOf(sharedValueEqVal);
                    Iterator iterator2 = sources.iterator();
                    while(iterator2.hasNext()) 
                    {
                        EquivalentValue source = (EquivalentValue)iterator2.next();
                        if((source.getValue() instanceof Ref) && clc != null && !clc.isFieldLocal(source))
                            ret.add(source);
                    }
                }
            }
        }

        return ret;
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/toolkits/thread/ThreadLocalObjectsAnalysis);
    MhpTester mhp;
    List threads;
    InfoFlowAnalysis primitiveDfa;
    static boolean printDebug = false;
    Map valueCache;
    Map fieldCache;
    Map invokeCache;

}
