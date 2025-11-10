// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LocalObjectsAnalysis.java

package soot.jimple.toolkits.infoflow;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.jimple.*;
import soot.jimple.toolkits.callgraph.*;
import soot.toolkits.graph.MutableDirectedGraph;
import soot.toolkits.scalar.Pair;

// Referenced classes of package soot.jimple.toolkits.infoflow:
//            UseFinder, ClassLocalObjectsAnalysis, CallChain, CallLocalityContext, 
//            InfoFlowAnalysis, SmartMethodLocalObjectsAnalysis

public class LocalObjectsAnalysis
{

    public LocalObjectsAnalysis(InfoFlowAnalysis dfa)
    {
        rmCache = new HashMap();
        callChainsCache = new HashMap();
        this.dfa = dfa;
        uf = new UseFinder();
        cg = Scene.v().getCallGraph();
        classToClassLocalObjectsAnalysis = new HashMap();
        mloaCache = new HashMap();
    }

    public ClassLocalObjectsAnalysis getClassLocalObjectsAnalysis(SootClass sc)
    {
        if(!classToClassLocalObjectsAnalysis.containsKey(sc))
        {
            ClassLocalObjectsAnalysis cloa = newClassLocalObjectsAnalysis(this, dfa, uf, sc);
            classToClassLocalObjectsAnalysis.put(sc, cloa);
        }
        return (ClassLocalObjectsAnalysis)classToClassLocalObjectsAnalysis.get(sc);
    }

    protected ClassLocalObjectsAnalysis newClassLocalObjectsAnalysis(LocalObjectsAnalysis loa, InfoFlowAnalysis dfa, UseFinder uf, SootClass sc)
    {
        return new ClassLocalObjectsAnalysis(loa, dfa, uf, sc);
    }

    public boolean isObjectLocalToParent(Value localOrRef, SootMethod sm)
    {
        if(localOrRef instanceof StaticFieldRef)
        {
            return false;
        } else
        {
            ClassLocalObjectsAnalysis cloa = getClassLocalObjectsAnalysis(sm.getDeclaringClass());
            return cloa.isObjectLocal(localOrRef, sm);
        }
    }

    public boolean isFieldLocalToParent(SootField sf)
    {
        if(sf.isStatic())
        {
            return false;
        } else
        {
            ClassLocalObjectsAnalysis cloa = getClassLocalObjectsAnalysis(sf.getDeclaringClass());
            return cloa.isFieldLocal(sf);
        }
    }

    public boolean isObjectLocalToContext(Value localOrRef, SootMethod sm, SootMethod context)
    {
        if(sm == context)
        {
            boolean isLocal = isObjectLocalToParent(localOrRef, sm);
            if(dfa.printDebug())
                logger.debug((new StringBuilder()).append("    ").append(isLocal ? (new StringBuilder()).append("LOCAL  (Directly Reachable from ").append(context.getDeclaringClass().getShortName()).append(".").append(context.getName()).append(")").toString() : (new StringBuilder()).append("SHARED (Directly Reachable from ").append(context.getDeclaringClass().getShortName()).append(".").append(context.getName()).append(")").toString()).toString());
            return isLocal;
        }
        if(localOrRef instanceof StaticFieldRef)
        {
            if(dfa.printDebug())
                logger.debug((new StringBuilder()).append("    SHARED (Static             from ").append(context.getDeclaringClass().getShortName()).append(".").append(context.getName()).append(")").toString());
            return false;
        }
        if(!sm.isConcrete())
            throw new RuntimeException("Attempted to check if a local variable in a non-concrete method is shared/local.");
        Body b = sm.retrieveActiveBody();
        CallLocalityContext mergedContext = getClassLocalObjectsAnalysis(context.getDeclaringClass()).getMergedContext(sm);
        if(mergedContext == null)
        {
            if(dfa.printDebug())
                logger.debug((new StringBuilder()).append("      ------ (Unreachable        from ").append(context.getDeclaringClass().getShortName()).append(".").append(context.getName()).append(")").toString());
            return true;
        }
        if(localOrRef instanceof InstanceFieldRef)
        {
            InstanceFieldRef ifr = (InstanceFieldRef)localOrRef;
            Local thisLocal = null;
            try
            {
                thisLocal = b.getThisLocal();
            }
            catch(RuntimeException runtimeexception) { }
            boolean isLocal;
            if(ifr.getBase() == thisLocal)
            {
                isLocal = mergedContext.isFieldLocal(InfoFlowAnalysis.getNodeForFieldRef(sm, ifr.getField()));
                if(dfa.printDebug())
                    if(isLocal)
                        logger.debug((new StringBuilder()).append("      LOCAL  (this  .localField  from ").append(context.getDeclaringClass().getShortName()).append(".").append(context.getName()).append(")").toString());
                    else
                        logger.debug((new StringBuilder()).append("      SHARED (this  .sharedField from ").append(context.getDeclaringClass().getShortName()).append(".").append(context.getName()).append(")").toString());
                return isLocal;
            }
            isLocal = SmartMethodLocalObjectsAnalysis.isObjectLocal(dfa, sm, mergedContext, ifr.getBase());
            if(isLocal)
            {
                ClassLocalObjectsAnalysis cloa = getClassLocalObjectsAnalysis(context.getDeclaringClass());
                isLocal = !cloa.getInnerSharedFields().contains(ifr.getField());
                if(dfa.printDebug())
                    if(isLocal)
                        logger.debug((new StringBuilder()).append("      LOCAL  (local .localField  from ").append(context.getDeclaringClass().getShortName()).append(".").append(context.getName()).append(")").toString());
                    else
                        logger.debug((new StringBuilder()).append("      SHARED (local .sharedField from ").append(context.getDeclaringClass().getShortName()).append(".").append(context.getName()).append(")").toString());
                return isLocal;
            }
            if(dfa.printDebug())
                logger.debug((new StringBuilder()).append("      SHARED (shared.someField   from ").append(context.getDeclaringClass().getShortName()).append(".").append(context.getName()).append(")").toString());
            return isLocal;
        }
        boolean isLocal = SmartMethodLocalObjectsAnalysis.isObjectLocal(dfa, sm, mergedContext, localOrRef);
        if(dfa.printDebug())
            if(isLocal)
                logger.debug((new StringBuilder()).append("      LOCAL  ( local             from ").append(context.getDeclaringClass().getShortName()).append(".").append(context.getName()).append(")").toString());
            else
                logger.debug((new StringBuilder()).append("      SHARED (shared             from ").append(context.getDeclaringClass().getShortName()).append(".").append(context.getName()).append(")").toString());
        return isLocal;
    }

    public CallChain getNextCallChainBetween(SootMethod start, SootMethod goal, List previouslyFound)
    {
        ReachableMethods rm = null;
        if(rmCache.containsKey(start))
        {
            rm = (ReachableMethods)rmCache.get(start);
        } else
        {
            List entryPoints = new ArrayList();
            entryPoints.add(start);
            rm = new ReachableMethods(cg, entryPoints);
            rm.update();
            rmCache.put(start, rm);
        }
        if(rm.contains(goal))
            return getNextCallChainBetween(rm, start, goal, null, null, previouslyFound);
        else
            return null;
    }

    public CallChain getNextCallChainBetween(ReachableMethods rm, SootMethod start, SootMethod end, Edge endToPath, CallChain path, List previouslyFound)
    {
        Pair cacheKey = new Pair(start, end);
        if(callChainsCache.containsKey(cacheKey))
            return null;
        path = new CallChain(endToPath, path);
        if(start == end)
            return path;
        if(!rm.contains(end))
            return null;
        for(Iterator edgeIt = cg.edgesInto(end); edgeIt.hasNext();)
        {
            Edge e = (Edge)edgeIt.next();
            SootMethod node = e.src();
            if(!path.containsMethod(node) && e.isExplicit() && e.srcStmt().containsInvokeExpr())
            {
                CallChain newpath = getNextCallChainBetween(rm, start, node, e, path, previouslyFound);
                if(newpath != null && !previouslyFound.contains(newpath))
                    return newpath;
            }
        }

        if(previouslyFound.size() == 0)
            callChainsCache.put(cacheKey, null);
        return null;
    }

    public List getAllMethodsForClass(SootClass sootClass)
    {
        ReachableMethods rm = Scene.v().getReachableMethods();
        List scopeMethods = new ArrayList();
        Iterator scopeMethodsIt = sootClass.methodIterator();
        do
        {
            if(!scopeMethodsIt.hasNext())
                break;
            SootMethod scopeMethod = (SootMethod)scopeMethodsIt.next();
            if(rm.contains(scopeMethod))
                scopeMethods.add(scopeMethod);
        } while(true);
        SootClass superclass = sootClass;
        if(superclass.hasSuperclass())
            superclass = sootClass.getSuperclass();
label0:
        for(; superclass.hasSuperclass(); superclass = superclass.getSuperclass())
        {
            Iterator scMethodsIt = superclass.methodIterator();
            do
            {
                if(!scMethodsIt.hasNext())
                    continue label0;
                SootMethod scMethod = (SootMethod)scMethodsIt.next();
                if(rm.contains(scMethod))
                    scopeMethods.add(scMethod);
            } while(true);
        }

        return scopeMethods;
    }

    public boolean hasNonLocalEffects(SootMethod containingMethod, InvokeExpr ie, SootMethod context)
    {
label0:
        {
            SootMethod target = ie.getMethodRef().resolve();
            MutableDirectedGraph dataFlowGraph = dfa.getMethodInfoFlowSummary(target);
            if(ie instanceof StaticInvokeExpr)
            {
                Iterator graphIt = dataFlowGraph.iterator();
                ParameterRef pr;
                do
                {
                    EquivalentValue nodeEqVal;
                    Ref node;
label1:
                    do
                    {
                        do
                        {
                            if(!graphIt.hasNext())
                                break label0;
                            nodeEqVal = (EquivalentValue)graphIt.next();
                            node = (Ref)nodeEqVal.getValue();
                            if(!(node instanceof FieldRef))
                                continue label1;
                        } while(dataFlowGraph.getPredsOf(nodeEqVal).size() <= 0 && dataFlowGraph.getSuccsOf(nodeEqVal).size() <= 0);
                        return true;
                    } while(!(node instanceof ParameterRef) || dataFlowGraph.getPredsOf(nodeEqVal).size() <= 0 && dataFlowGraph.getSuccsOf(nodeEqVal).size() <= 0);
                    pr = (ParameterRef)node;
                } while(pr.getIndex() == -1 || isObjectLocalToContext(ie.getArg(pr.getIndex()), containingMethod, context));
                return true;
            }
            if(!(ie instanceof InstanceInvokeExpr))
                break label0;
            InstanceInvokeExpr iie = (InstanceInvokeExpr)ie;
            Iterator graphIt;
            ParameterRef pr;
            if(isObjectLocalToContext(iie.getBase(), containingMethod, context))
            {
                graphIt = dataFlowGraph.iterator();
                do
                {
                    EquivalentValue nodeEqVal;
                    Ref node;
label2:
                    do
                    {
                        do
                        {
                            if(!graphIt.hasNext())
                                break label0;
                            nodeEqVal = (EquivalentValue)graphIt.next();
                            node = (Ref)nodeEqVal.getValue();
                            if(!(node instanceof StaticFieldRef))
                                continue label2;
                        } while(dataFlowGraph.getPredsOf(nodeEqVal).size() <= 0 && dataFlowGraph.getSuccsOf(nodeEqVal).size() <= 0);
                        return true;
                    } while(!(node instanceof ParameterRef) || dataFlowGraph.getPredsOf(nodeEqVal).size() <= 0 && dataFlowGraph.getSuccsOf(nodeEqVal).size() <= 0);
                    pr = (ParameterRef)node;
                } while(pr.getIndex() == -1 || isObjectLocalToContext(ie.getArg(pr.getIndex()), containingMethod, context));
                return true;
            }
            graphIt = dataFlowGraph.iterator();
            do
            {
                EquivalentValue nodeEqVal;
                Ref node;
label3:
                do
                {
                    do
                    {
                        if(!graphIt.hasNext())
                            break label0;
                        nodeEqVal = (EquivalentValue)graphIt.next();
                        node = (Ref)nodeEqVal.getValue();
                        if(!(node instanceof FieldRef))
                            continue label3;
                    } while(dataFlowGraph.getPredsOf(nodeEqVal).size() <= 0 && dataFlowGraph.getSuccsOf(nodeEqVal).size() <= 0);
                    return true;
                } while(!(node instanceof ParameterRef) || dataFlowGraph.getPredsOf(nodeEqVal).size() <= 0 && dataFlowGraph.getSuccsOf(nodeEqVal).size() <= 0);
                pr = (ParameterRef)node;
            } while(pr.getIndex() == -1 || isObjectLocalToContext(ie.getArg(pr.getIndex()), containingMethod, context));
            return true;
        }
        return false;
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/toolkits/infoflow/LocalObjectsAnalysis);
    public InfoFlowAnalysis dfa;
    UseFinder uf;
    CallGraph cg;
    Map classToClassLocalObjectsAnalysis;
    Map mloaCache;
    Map rmCache;
    Map callChainsCache;

}
