// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SummaryResolver.java

package soot.jimple.infoflow.methodSummary.taintWrappers.resolvers;

import com.google.common.cache.*;
import heros.solver.IDESolver;
import java.util.*;
import soot.*;
import soot.jimple.infoflow.methodSummary.data.provider.IMethodSummaryProvider;
import soot.jimple.infoflow.methodSummary.data.summary.ClassMethodSummaries;
import soot.jimple.infoflow.methodSummary.data.summary.ClassSummaries;
import soot.util.Chain;

// Referenced classes of package soot.jimple.infoflow.methodSummary.taintWrappers.resolvers:
//            SummaryResponse, SummaryQuery

public class SummaryResolver
{

    public SummaryResolver(IMethodSummaryProvider flows)
    {
        methodToImplFlows = IDESolver.DEFAULT_CACHE_BUILDER.build(new CacheLoader() {

            public SummaryResponse load(SummaryQuery query)
                throws Exception
            {
                SootClass calleeClass = query.calleeClass;
                SootClass declaredClass = query.declaredClass;
                String methodSig = query.subsignature;
                ClassSummaries classSummaries = new ClassSummaries();
                boolean isClassSupported = false;
                if(calleeClass != null)
                    isClassSupported = getSummaries(methodSig, classSummaries, calleeClass);
                if(declaredClass != null && !isClassSupported)
                    isClassSupported = getSummaries(methodSig, classSummaries, declaredClass);
                if(!isClassSupported && calleeClass != null)
                    isClassSupported = getSummariesHierarchy(methodSig, classSummaries, calleeClass);
                if(declaredClass != null && !isClassSupported)
                    isClassSupported = getSummariesHierarchy(methodSig, classSummaries, declaredClass);
                if(isClassSupported)
                {
                    if(classSummaries.isEmpty())
                        return SummaryResponse.EMPTY_BUT_SUPPORTED;
                    else
                        return new SummaryResponse(classSummaries, isClassSupported);
                } else
                {
                    return SummaryResponse.NOT_SUPPORTED;
                }
            }

            private boolean getSummaries(String methodSig, ClassSummaries summaries, SootClass clazz)
            {
label0:
                {
                    if(summaries.merge(flows.getMethodFlows(clazz, methodSig)))
                        return true;
                    if(checkInterfaces(methodSig, summaries, clazz))
                        return true;
                    SootMethod targetMethod = clazz.getMethodUnsafe(methodSig);
                    if(clazz.isConcrete() && targetMethod != null && targetMethod.isConcrete())
                        break label0;
                    Iterator iterator = getAllParentClasses(clazz).iterator();
                    SootClass parentClass;
                    do
                    {
                        if(!iterator.hasNext())
                            break label0;
                        parentClass = (SootClass)iterator.next();
                        if(summaries.merge(flows.getMethodFlows(parentClass, methodSig)))
                            return true;
                    } while(!checkInterfaces(methodSig, summaries, parentClass));
                    return true;
                }
                String curClass = clazz.getName();
                do
                {
                    if(curClass == null)
                        break;
                    ClassMethodSummaries classSummaries = flows.getClassFlows(curClass);
                    if(classSummaries == null)
                        break;
                    if(summaries.merge(flows.getMethodFlows(curClass, methodSig)))
                        return true;
                    if(checkInterfacesFromSummary(methodSig, summaries, curClass))
                        return true;
                    curClass = classSummaries.getSuperClass();
                } while(true);
                return false;
            }

            private boolean getSummariesHierarchy(String methodSig, ClassSummaries summaries, SootClass clazz)
            {
                if(clazz.getName().equals("java.lang.Object"))
                    return false;
                SootMethod targetMethod = clazz.getMethodUnsafe(methodSig);
                if(!clazz.isConcrete() || targetMethod == null || !targetMethod.isConcrete())
                {
                    int found = 0;
                    Set childClasses = getAllChildClasses(clazz);
                    for(Iterator iterator = childClasses.iterator(); iterator.hasNext();)
                    {
                        SootClass childClass = (SootClass)iterator.next();
                        if(summaries.merge(flows.getMethodFlows(childClass, methodSig)))
                            found++;
                        if(checkInterfaces(methodSig, summaries, childClass))
                            found++;
                        if(found > 10)
                            return false;
                    }

                    return found > 0;
                } else
                {
                    return false;
                }
            }

            private boolean checkInterfaces(String methodSig, ClassSummaries summaries, SootClass clazz)
            {
                Iterator iterator = clazz.getInterfaces().iterator();
label0:
                do
                    if(iterator.hasNext())
                    {
                        SootClass intf = (SootClass)iterator.next();
                        if(summaries.merge(flows.getMethodFlows(intf, methodSig)))
                            return true;
                        Iterator iterator1 = getAllParentClasses(intf).iterator();
                        SootClass parent;
                        do
                        {
                            if(!iterator1.hasNext())
                                continue label0;
                            parent = (SootClass)iterator1.next();
                        } while(!summaries.merge(flows.getMethodFlows(parent, methodSig)));
                        break;
                    } else
                    {
                        return checkInterfacesFromSummary(methodSig, summaries, clazz.getName());
                    }
                while(true);
                return true;
            }

            protected boolean checkInterfacesFromSummary(String methodSig, ClassSummaries summaries, String className)
            {
                List interfaces = new ArrayList();
                interfaces.add(className);
                do
                {
                    if(interfaces.isEmpty())
                        break;
                    String intfName = (String)interfaces.remove(0);
                    ClassMethodSummaries classSummaries = flows.getClassFlows(intfName);
                    if(classSummaries != null && classSummaries.hasInterfaces())
                    {
                        Iterator iterator = classSummaries.getInterfaces().iterator();
                        while(iterator.hasNext()) 
                        {
                            String intf = (String)iterator.next();
                            if(summaries.merge(flows.getMethodFlows(intf, methodSig)))
                                return true;
                            interfaces.add(intf);
                        }
                    }
                } while(true);
                return false;
            }

            public volatile Object load(Object obj)
                throws Exception
            {
                return load((SummaryQuery)obj);
            }

            final SummaryResolver this$0;

            
            {
                this.this$0 = SummaryResolver.this;
                super();
            }
        }
);
        this.flows = flows;
    }

    private Set getAllChildClasses(SootClass sc)
    {
        List workList = new ArrayList();
        workList.add(sc);
        Set doneSet = new HashSet();
        Set classes = new HashSet();
        do
        {
            if(workList.isEmpty())
                break;
            SootClass curClass = (SootClass)workList.remove(0);
            if(doneSet.add(curClass))
                if(curClass.isInterface())
                {
                    workList.addAll(hierarchy.getImplementersOf(curClass));
                    workList.addAll(hierarchy.getSubinterfacesOf(curClass));
                } else
                {
                    workList.addAll(hierarchy.getSubclassesOf(curClass));
                    classes.add(curClass);
                }
        } while(true);
        return classes;
    }

    private Set getAllParentClasses(SootClass sc)
    {
        List workList = new ArrayList();
        workList.add(sc);
        Set doneSet = new HashSet();
        Set classes = new HashSet();
        do
        {
            if(workList.isEmpty())
                break;
            SootClass curClass = (SootClass)workList.remove(0);
            if(doneSet.add(curClass))
                if(curClass.isInterface())
                {
                    workList.addAll(hierarchy.getSuperinterfacesOf(curClass));
                } else
                {
                    workList.addAll(hierarchy.getSuperclassesOf(curClass));
                    classes.add(curClass);
                }
        } while(true);
        return classes;
    }

    public SummaryResponse resolve(SummaryQuery query)
    {
        return (SummaryResponse)methodToImplFlows.getUnchecked(query);
    }

    private static final int MAX_HIERARCHY_DEPTH = 10;
    protected final LoadingCache methodToImplFlows;
    protected final IMethodSummaryProvider flows;
    private final Hierarchy hierarchy = Scene.v().getActiveHierarchy();


}
