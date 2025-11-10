// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ThrowFinder.java

package soot.dava.toolkits.base.misc;

import java.io.PrintStream;
import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.jimple.Stmt;
import soot.jimple.ThrowStmt;
import soot.jimple.internal.JExitMonitorStmt;
import soot.jimple.toolkits.callgraph.*;
import soot.util.Chain;
import soot.util.IterableSet;

public class ThrowFinder
{

    public ThrowFinder(soot.Singletons.Global g)
    {
    }

    public static ThrowFinder v()
    {
        return G.v().soot_dava_toolkits_base_misc_ThrowFinder();
    }

    public void find()
    {
        logger.debug("Verifying exception handling.. ");
        registeredMethods = new HashSet();
        protectionSet = new HashMap();
        CallGraph cg;
        if(Scene.v().hasCallGraph())
        {
            cg = Scene.v().getCallGraph();
        } else
        {
            (new CallGraphBuilder()).build();
            cg = Scene.v().getCallGraph();
            Scene.v().releaseCallGraph();
        }
        IterableSet worklist = new IterableSet();
        logger.debug("\b. ");
        for(Iterator classIt = Scene.v().getApplicationClasses().iterator(); classIt.hasNext();)
        {
            Iterator methodIt = ((SootClass)classIt.next()).methodIterator();
            while(methodIt.hasNext()) 
            {
                SootMethod m = (SootMethod)methodIt.next();
                register_AreasOfProtection(m);
                worklist.add(m);
            }
        }

        HashMap subClassSet = new HashMap();
        HashMap superClassSet = new HashMap();
        HashSet applicationClasses = new HashSet();
        applicationClasses.addAll(Scene.v().getApplicationClasses());
        for(Iterator classIt = Scene.v().getApplicationClasses().iterator(); classIt.hasNext();)
        {
            SootClass c = (SootClass)classIt.next();
            IterableSet superClasses = (IterableSet)superClassSet.get(c);
            if(superClasses == null)
            {
                superClasses = new IterableSet();
                superClassSet.put(c, superClasses);
            }
            IterableSet subClasses = (IterableSet)subClassSet.get(c);
            if(subClasses == null)
            {
                subClasses = new IterableSet();
                subClassSet.put(c, subClasses);
            }
            if(c.hasSuperclass())
            {
                SootClass superClass = c.getSuperclass();
                IterableSet superClassSubClasses = (IterableSet)subClassSet.get(superClass);
                if(superClassSubClasses == null)
                {
                    superClassSubClasses = new IterableSet();
                    subClassSet.put(superClass, superClassSubClasses);
                }
                superClassSubClasses.add(c);
                superClasses.add(superClass);
            }
            Iterator interfaceIt = c.getInterfaces().iterator();
            while(interfaceIt.hasNext()) 
            {
                SootClass interfaceClass = (SootClass)interfaceIt.next();
                IterableSet interfaceClassSubClasses = (IterableSet)subClassSet.get(interfaceClass);
                if(interfaceClassSubClasses == null)
                {
                    interfaceClassSubClasses = new IterableSet();
                    subClassSet.put(interfaceClass, interfaceClassSubClasses);
                }
                interfaceClassSubClasses.add(c);
                superClasses.add(interfaceClass);
            }
        }

        HashMap agreementMethodSet = new HashMap();
        SootMethod m;
        for(Iterator worklistIt = worklist.iterator(); worklistIt.hasNext(); find_OtherMethods(m, agreementMethodSet, superClassSet, applicationClasses))
        {
            m = (SootMethod)worklistIt.next();
            if(!m.isAbstract() && !m.isNative())
            {
                List exceptionList = m.getExceptions();
                IterableSet exceptionSet = new IterableSet(exceptionList);
                boolean changed = false;
                Iterator it = m.retrieveActiveBody().getUnits().iterator();
                do
                {
                    if(!it.hasNext())
                        break;
                    Unit u = (Unit)it.next();
                    HashSet handled = (HashSet)protectionSet.get(u);
                    if(u instanceof ThrowStmt)
                    {
                        Type t = ((ThrowStmt)u).getOp().getType();
                        if(t instanceof RefType)
                        {
                            SootClass c = ((RefType)t).getSootClass();
                            if(!handled_Exception(handled, c) && !exceptionSet.contains(c))
                            {
                                PatchingChain list = m.retrieveActiveBody().getUnits();
                                Unit pred = list.getPredOf(u);
                                if(!(pred instanceof JExitMonitorStmt))
                                {
                                    exceptionSet.add(c);
                                    changed = true;
                                    if(DEBUG)
                                        System.out.println((new StringBuilder()).append("Added exception which is explicitly thrown").append(c.getName()).toString());
                                } else
                                if(DEBUG)
                                    System.out.println((new StringBuilder()).append("Found monitor exit").append(pred).append(" hence not adding").toString());
                            }
                        }
                    }
                } while(true);
                for(it = cg.edgesOutOf(m); it.hasNext();)
                {
                    Edge e = (Edge)it.next();
                    Stmt callSite = e.srcStmt();
                    if(callSite != null)
                    {
                        HashSet handled = (HashSet)protectionSet.get(callSite);
                        SootMethod target = e.tgt();
                        Iterator exceptionIt = target.getExceptions().iterator();
                        while(exceptionIt.hasNext()) 
                        {
                            SootClass exception = (SootClass)exceptionIt.next();
                            if(!handled_Exception(handled, exception) && !exceptionSet.contains(exception))
                            {
                                exceptionSet.add(exception);
                                changed = true;
                            }
                        }
                    }
                }

                if(changed)
                {
                    exceptionList.clear();
                    exceptionList.addAll(exceptionSet);
                }
            }
            find_OtherMethods(m, agreementMethodSet, subClassSet, applicationClasses);
        }

        while(!worklist.isEmpty()) 
        {
            SootMethod m = (SootMethod)worklist.getFirst();
            worklist.removeFirst();
            IterableSet agreementMethods = (IterableSet)agreementMethodSet.get(m);
            if(agreementMethods != null)
            {
                Iterator amit = agreementMethods.iterator();
                do
                {
                    if(!amit.hasNext())
                        break;
                    SootMethod otherMethod = (SootMethod)amit.next();
                    List otherExceptionsList = otherMethod.getExceptions();
                    IterableSet otherExceptionSet = new IterableSet(otherExceptionsList);
                    boolean changed = false;
                    Iterator exceptionIt = m.getExceptions().iterator();
                    do
                    {
                        if(!exceptionIt.hasNext())
                            break;
                        SootClass exception = (SootClass)exceptionIt.next();
                        if(!otherExceptionSet.contains(exception))
                        {
                            otherExceptionSet.add(exception);
                            changed = true;
                        }
                    } while(true);
                    if(changed)
                    {
                        otherExceptionsList.clear();
                        otherExceptionsList.addAll(otherExceptionSet);
                        if(!worklist.contains(otherMethod))
                            worklist.addLast(otherMethod);
                    }
                } while(true);
            }
            Iterator it = cg.edgesOutOf(m);
            while(it.hasNext()) 
            {
                Edge e = (Edge)it.next();
                Stmt callingSite = e.srcStmt();
                if(callingSite != null)
                {
                    SootMethod callingMethod = e.src();
                    List exceptionList = callingMethod.getExceptions();
                    IterableSet exceptionSet = new IterableSet(exceptionList);
                    HashSet handled = (HashSet)protectionSet.get(callingSite);
                    boolean changed = false;
                    Iterator exceptionIt = m.getExceptions().iterator();
                    do
                    {
                        if(!exceptionIt.hasNext())
                            break;
                        SootClass exception = (SootClass)exceptionIt.next();
                        if(!handled_Exception(handled, exception) && !exceptionSet.contains(exception))
                        {
                            exceptionSet.add(exception);
                            changed = true;
                        }
                    } while(true);
                    if(changed)
                    {
                        exceptionList.clear();
                        exceptionList.addAll(exceptionSet);
                        if(!worklist.contains(callingMethod))
                            worklist.addLast(callingMethod);
                    }
                }
            }
        }
    }

    private void find_OtherMethods(SootMethod startingMethod, HashMap methodMapping, HashMap classMapping, HashSet applicationClasses)
    {
        IterableSet worklist = (IterableSet)((IterableSet)classMapping.get(startingMethod.getDeclaringClass())).clone();
        HashSet touchSet = new HashSet();
        touchSet.addAll(worklist);
        String signature = startingMethod.getSubSignature();
        while(!worklist.isEmpty()) 
        {
            SootClass currentClass = (SootClass)worklist.getFirst();
            worklist.removeFirst();
            if(applicationClasses.contains(currentClass))
                if(currentClass.declaresMethod(signature))
                {
                    IterableSet otherMethods = (IterableSet)methodMapping.get(startingMethod);
                    if(otherMethods == null)
                    {
                        otherMethods = new IterableSet();
                        methodMapping.put(startingMethod, otherMethods);
                    }
                    otherMethods.add(currentClass.getMethod(signature));
                } else
                {
                    IterableSet otherClasses = (IterableSet)classMapping.get(currentClass);
                    if(otherClasses != null)
                    {
                        Iterator ocit = otherClasses.iterator();
                        while(ocit.hasNext()) 
                        {
                            SootClass otherClass = (SootClass)ocit.next();
                            if(!touchSet.contains(otherClass))
                            {
                                worklist.addLast(otherClass);
                                touchSet.add(otherClass);
                            }
                        }
                    }
                }
        }
    }

    private void register_AreasOfProtection(SootMethod m)
    {
        if(registeredMethods.contains(m))
            return;
        registeredMethods.add(m);
        if(!m.hasActiveBody())
            return;
        Body b = m.getActiveBody();
        Chain stmts = b.getUnits();
        for(Iterator trapIt = b.getTraps().iterator(); trapIt.hasNext();)
        {
            Trap t = (Trap)trapIt.next();
            SootClass exception = t.getException();
            Iterator sit = stmts.iterator(t.getBeginUnit(), stmts.getPredOf(t.getEndUnit()));
            while(sit.hasNext()) 
            {
                Stmt s = (Stmt)sit.next();
                HashSet handled = null;
                if((handled = (HashSet)protectionSet.get(s)) == null)
                {
                    handled = new HashSet();
                    protectionSet.put(s, handled);
                }
                if(!handled.contains(exception))
                    handled.add(exception);
            }
        }

    }

    private boolean handled_Exception(HashSet handledExceptions, SootClass c)
    {
        SootClass thrownException = c;
        if(is_HandledByRuntime(thrownException))
            return true;
        if(handledExceptions == null)
            return false;
        do
        {
            if(handledExceptions.contains(thrownException))
                return true;
            if(!thrownException.hasSuperclass())
                return false;
            thrownException = thrownException.getSuperclass();
        } while(true);
    }

    private boolean is_HandledByRuntime(SootClass c)
    {
        SootClass thrownException = c;
        SootClass runtimeException = Scene.v().getSootClass("java.lang.RuntimeException");
        SootClass error = Scene.v().getSootClass("java.lang.Error");
        do
        {
            if(thrownException == runtimeException || thrownException == error)
                return true;
            if(!thrownException.hasSuperclass())
                return false;
            thrownException = thrownException.getSuperclass();
        } while(true);
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/dava/toolkits/base/misc/ThrowFinder);
    private HashSet registeredMethods;
    private HashMap protectionSet;
    public static boolean DEBUG = false;

}
