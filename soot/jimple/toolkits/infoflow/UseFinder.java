// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UseFinder.java

package soot.jimple.toolkits.infoflow;

import java.util.*;
import soot.*;
import soot.jimple.*;
import soot.jimple.toolkits.callgraph.ReachableMethods;
import soot.toolkits.scalar.Pair;
import soot.util.Chain;

public class UseFinder
{

    public UseFinder()
    {
        classToExtFieldAccesses = new HashMap();
        classToIntFieldAccesses = new HashMap();
        classToExtCalls = new HashMap();
        classToIntCalls = new HashMap();
        rm = Scene.v().getReachableMethods();
        doAnalysis();
    }

    public UseFinder(ReachableMethods rm)
    {
        classToExtFieldAccesses = new HashMap();
        classToIntFieldAccesses = new HashMap();
        classToExtCalls = new HashMap();
        classToIntCalls = new HashMap();
        this.rm = rm;
        doAnalysis();
    }

    public List getExtFieldAccesses(SootClass sc)
    {
        if(classToExtFieldAccesses.containsKey(sc))
            return (List)classToExtFieldAccesses.get(sc);
        else
            throw new RuntimeException((new StringBuilder()).append("UseFinder does not search non-application classes: ").append(sc).toString());
    }

    public List getIntFieldAccesses(SootClass sc)
    {
        if(classToIntFieldAccesses.containsKey(sc))
            return (List)classToIntFieldAccesses.get(sc);
        else
            throw new RuntimeException((new StringBuilder()).append("UseFinder does not search non-application classes: ").append(sc).toString());
    }

    public List getExtCalls(SootClass sc)
    {
        if(classToExtCalls.containsKey(sc))
            return (List)classToExtCalls.get(sc);
        else
            throw new RuntimeException((new StringBuilder()).append("UseFinder does not search non-application classes: ").append(sc).toString());
    }

    public List getIntCalls(SootClass sc)
    {
        if(classToIntCalls.containsKey(sc))
            return (List)classToIntCalls.get(sc);
        else
            throw new RuntimeException((new StringBuilder()).append("UseFinder does not search non-application classes: ").append(sc).toString());
    }

    public List getExtMethods(SootClass sc)
    {
        if(classToExtCalls.containsKey(sc))
        {
            List extCalls = (List)classToExtCalls.get(sc);
            List extMethods = new ArrayList();
            Iterator callIt = extCalls.iterator();
            do
            {
                if(!callIt.hasNext())
                    break;
                Pair call = (Pair)callIt.next();
                SootMethod calledMethod = ((Stmt)call.getO2()).getInvokeExpr().getMethod();
                if(!extMethods.contains(calledMethod))
                    extMethods.add(calledMethod);
            } while(true);
            return extMethods;
        } else
        {
            throw new RuntimeException((new StringBuilder()).append("UseFinder does not search non-application classes: ").append(sc).toString());
        }
    }

    public List getExtFields(SootClass sc)
    {
        if(classToExtFieldAccesses.containsKey(sc))
        {
            List extAccesses = (List)classToExtFieldAccesses.get(sc);
            List extFields = new ArrayList();
            Iterator accessIt = extAccesses.iterator();
            do
            {
                if(!accessIt.hasNext())
                    break;
                Pair access = (Pair)accessIt.next();
                SootField accessedField = ((Stmt)access.getO2()).getFieldRef().getField();
                if(!extFields.contains(accessedField))
                    extFields.add(accessedField);
            } while(true);
            return extFields;
        } else
        {
            throw new RuntimeException((new StringBuilder()).append("UseFinder does not search non-application classes: ").append(sc).toString());
        }
    }

    private void doAnalysis()
    {
        Chain appClasses = Scene.v().getApplicationClasses();
        SootClass appClass;
        for(Iterator appClassesIt = appClasses.iterator(); appClassesIt.hasNext(); classToExtCalls.put(appClass, new ArrayList()))
        {
            appClass = (SootClass)appClassesIt.next();
            classToIntFieldAccesses.put(appClass, new ArrayList());
            classToExtFieldAccesses.put(appClass, new ArrayList());
            classToIntCalls.put(appClass, new ArrayList());
        }

        for(Iterator appClassesIt = appClasses.iterator(); appClassesIt.hasNext();)
        {
            SootClass appClass = (SootClass)appClassesIt.next();
            Iterator methodsIt = appClass.getMethods().iterator();
            while(methodsIt.hasNext()) 
            {
                SootMethod method = (SootMethod)methodsIt.next();
                if(method.isConcrete() && rm.contains(method))
                {
                    Body b = method.retrieveActiveBody();
                    Iterator unitsIt = b.getUnits().iterator();
                    while(unitsIt.hasNext()) 
                    {
                        Stmt s = (Stmt)unitsIt.next();
                        if(s.containsFieldRef())
                        {
                            FieldRef fr = s.getFieldRef();
                            if(fr.getFieldRef().resolve().getDeclaringClass() == appClass)
                            {
                                if(fr instanceof StaticFieldRef)
                                    ((ArrayList)classToIntFieldAccesses.get(appClass)).add(new Pair(method, s));
                                else
                                if(fr instanceof InstanceFieldRef)
                                {
                                    InstanceFieldRef ifr = (InstanceFieldRef)fr;
                                    if(!method.isStatic() && ifr.getBase().equivTo(b.getThisLocal()))
                                        ((ArrayList)classToIntFieldAccesses.get(appClass)).add(new Pair(method, s));
                                    else
                                        ((List)classToExtFieldAccesses.get(appClass)).add(new Pair(method, s));
                                }
                            } else
                            {
                                List otherClassList = (List)classToExtFieldAccesses.get(fr.getFieldRef().resolve().getDeclaringClass());
                                if(otherClassList == null)
                                {
                                    otherClassList = new ArrayList();
                                    classToExtFieldAccesses.put(fr.getFieldRef().resolve().getDeclaringClass(), otherClassList);
                                }
                                otherClassList.add(new Pair(method, s));
                            }
                        }
                        if(s.containsInvokeExpr())
                        {
                            InvokeExpr ie = s.getInvokeExpr();
                            if(ie.getMethodRef().resolve().getDeclaringClass() == appClass)
                            {
                                if(ie instanceof StaticInvokeExpr)
                                    ((ArrayList)classToIntCalls.get(appClass)).add(new Pair(method, s));
                                else
                                if(ie instanceof InstanceInvokeExpr)
                                {
                                    InstanceInvokeExpr iie = (InstanceInvokeExpr)ie;
                                    if(!method.isStatic() && iie.getBase().equivTo(b.getThisLocal()))
                                        ((ArrayList)classToIntCalls.get(appClass)).add(new Pair(method, s));
                                    else
                                        ((List)classToExtCalls.get(appClass)).add(new Pair(method, s));
                                }
                            } else
                            {
                                List otherClassList = (List)classToExtCalls.get(ie.getMethodRef().resolve().getDeclaringClass());
                                if(otherClassList == null)
                                {
                                    otherClassList = new ArrayList();
                                    classToExtCalls.put(ie.getMethodRef().resolve().getDeclaringClass(), otherClassList);
                                }
                                otherClassList.add(new Pair(method, s));
                            }
                        }
                    }
                }
            }
        }

    }

    ReachableMethods rm;
    Map classToExtFieldAccesses;
    Map classToIntFieldAccesses;
    Map classToExtCalls;
    Map classToIntCalls;
}
