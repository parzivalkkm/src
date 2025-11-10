// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SummaryTaintWrapper.java

package soot.jimple.infoflow.methodSummary.taintWrappers;

import heros.solver.Pair;
import heros.solver.PathEdge;
import java.io.PrintStream;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import soot.*;
import soot.jimple.*;
import soot.jimple.infoflow.InfoflowManager;
import soot.jimple.infoflow.data.*;
import soot.jimple.infoflow.methodSummary.data.provider.IMethodSummaryProvider;
import soot.jimple.infoflow.methodSummary.data.sourceSink.*;
import soot.jimple.infoflow.methodSummary.data.summary.*;
import soot.jimple.infoflow.methodSummary.taintWrappers.resolvers.SummaryQuery;
import soot.jimple.infoflow.methodSummary.taintWrappers.resolvers.SummaryResolver;
import soot.jimple.infoflow.methodSummary.taintWrappers.resolvers.SummaryResponse;
import soot.jimple.infoflow.solver.IFollowReturnsPastSeedsHandler;
import soot.jimple.infoflow.solver.IInfoflowSolver;
import soot.jimple.infoflow.solver.cfg.IInfoflowCFG;
import soot.jimple.infoflow.taintWrappers.IReversibleTaintWrapper;
import soot.jimple.infoflow.taintWrappers.ITaintPropagationWrapper;
import soot.jimple.infoflow.util.*;
import soot.util.ConcurrentHashMultiMap;
import soot.util.MultiMap;

// Referenced classes of package soot.jimple.infoflow.methodSummary.taintWrappers:
//            Taint, AccessPathFragment, AccessPathPropagator

public class SummaryTaintWrapper
    implements IReversibleTaintWrapper
{
    private class SummaryFRPSHandler
        implements IFollowReturnsPastSeedsHandler
    {

        public void handleFollowReturnsPastSeeds(Abstraction d1, Unit u, Abstraction d2)
        {
            SootMethod sm = (SootMethod)manager.getICFG().getMethodOf(u);
            Set propagators = getUserCodeTaints(d1, sm);
            if(propagators != null)
            {
                Iterator iterator = propagators.iterator();
                do
                {
                    if(!iterator.hasNext())
                        break;
                    AccessPathPropagator propagator = (AccessPathPropagator)iterator.next();
                    AccessPathPropagator parent = safePopParent(propagator);
                    GapDefinition parentGap = propagator.getParent() != null ? propagator.getParent().getGap() : null;
                    Set returnTaints = createTaintFromAccessPathOnReturn(d2.getAccessPath(), (Stmt)u, propagator.getGap());
                    if(returnTaints != null)
                    {
                        MethodSummaries flowsInTarget = parentGap != null ? getFlowSummariesForGap(parentGap) : getFlowsInOriginalCallee(propagator);
                        Set workSet = new HashSet();
                        AccessPathPropagator newPropagator;
                        for(Iterator iterator1 = returnTaints.iterator(); iterator1.hasNext(); workSet.add(newPropagator))
                        {
                            Taint returnTaint = (Taint)iterator1.next();
                            newPropagator = new AccessPathPropagator(returnTaint, parentGap, parent, propagator.getParent() != null ? propagator.getParent().getStmt() : null, propagator.getParent() != null ? propagator.getParent().getD1() : null, propagator.getParent() != null ? propagator.getParent().getD2() : null);
                        }

                        Set resultAPs = applyFlowsIterative(flowsInTarget, new ArrayList(workSet));
                        if(resultAPs != null && !resultAPs.isEmpty())
                        {
                            AccessPathPropagator rootPropagator = getOriginalCallSite(propagator);
                            Iterator iterator2 = resultAPs.iterator();
                            while(iterator2.hasNext()) 
                            {
                                AccessPath ap = (AccessPath)iterator2.next();
                                Abstraction newAbs = rootPropagator.getD2().deriveNewAbstraction(ap, rootPropagator.getStmt());
                                Iterator iterator3 = manager.getICFG().getSuccsOf(rootPropagator.getStmt()).iterator();
                                while(iterator3.hasNext()) 
                                {
                                    Unit succUnit = (Unit)iterator3.next();
                                    manager.getForwardSolver().processEdge(new PathEdge(rootPropagator.getD1(), succUnit, newAbs));
                                }
                            }
                        }
                    }
                } while(true);
            }
        }

        private MethodSummaries getFlowsInOriginalCallee(AccessPathPropagator propagator)
        {
            Stmt originalCallSite = getOriginalCallSite(propagator).getStmt();
            ClassSummaries flowsInCallee = getFlowSummariesForMethod(originalCallSite, originalCallSite.getInvokeExpr().getMethod(), null);
            String methodSig = originalCallSite.getInvokeExpr().getMethod().getSubSignature();
            return flowsInCallee.getAllSummariesForMethod(methodSig);
        }

        private AccessPathPropagator getOriginalCallSite(AccessPathPropagator propagator)
        {
            for(AccessPathPropagator curProp = propagator; curProp != null; curProp = curProp.getParent())
                if(curProp.getParent() == null)
                    return curProp;

            return null;
        }

        final SummaryTaintWrapper this$0;

        private SummaryFRPSHandler()
        {
            this$0 = SummaryTaintWrapper.this;
            super();
        }

    }


    public SummaryTaintWrapper(IMethodSummaryProvider flows)
    {
        wrapperHits = new AtomicInteger();
        wrapperMisses = new AtomicInteger();
        reportMissingSummaries = false;
        fallbackWrapper = null;
        userCodeTaints = new ConcurrentHashMultiMap();
        this.flows = flows;
    }

    public void initialize(InfoflowManager manager)
    {
        this.manager = manager;
        Set loadableClasses = flows.getAllClassesWithSummaries();
        if(loadableClasses != null)
        {
            String className;
            for(Iterator iterator = loadableClasses.iterator(); iterator.hasNext(); loadClass(className))
                className = (String)iterator.next();

        }
        String className;
        for(Iterator iterator1 = flows.getSupportedClasses().iterator(); iterator1.hasNext(); loadClass(className))
            className = (String)iterator1.next();

        summaryResolver = new SummaryResolver(flows);
        Scene scene = Scene.v();
        hierarchy = scene.getActiveHierarchy();
        fastHierarchy = scene.getOrMakeFastHierarchy();
        manager.getForwardSolver().setFollowReturnsPastSeedsHandler(new SummaryFRPSHandler());
        if(fallbackWrapper != null)
            fallbackWrapper.initialize(manager);
    }

    protected void loadClass(String className)
    {
        SootClass sc = Scene.v().getSootClassUnsafe(className);
        if(sc == null)
        {
            sc = Scene.v().makeSootClass(className);
            sc.setPhantomClass();
            Scene.v().addClass(sc);
        } else
        if(sc.resolvingLevel() < 1)
            Scene.v().forceResolve(className, 1);
    }

    private Set createTaintFromAccessPathOnCall(AccessPath ap, Stmt stmt, boolean matchReturnedValues)
    {
        Value base = getMethodBase(stmt);
        Set newTaints = null;
        if((ap.isLocal() || ap.isInstanceFieldRef()) && base != null && base == ap.getPlainValue())
        {
            if(newTaints == null)
                newTaints = new HashSet();
            newTaints.add(new Taint(SourceSinkType.Field, -1, ap.getBaseType().toString(), new AccessPathFragment(ap.getFields(), ap.getFieldTypes()), ap.getTaintSubFields()));
        }
        int paramIdx = getParameterIndex(stmt, ap);
        if(paramIdx >= 0)
        {
            if(newTaints == null)
                newTaints = new HashSet();
            newTaints.add(new Taint(SourceSinkType.Parameter, paramIdx, ap.getBaseType().toString(), new AccessPathFragment(ap.getFields(), ap.getFieldTypes()), ap.getTaintSubFields()));
        }
        if(matchReturnedValues && (stmt instanceof DefinitionStmt))
        {
            DefinitionStmt defStmt = (DefinitionStmt)stmt;
            if(defStmt.getLeftOp() == ap.getPlainValue())
            {
                if(newTaints == null)
                    newTaints = new HashSet();
                newTaints.add(new Taint(SourceSinkType.Return, -1, ap.getBaseType().toString(), new AccessPathFragment(ap.getFields(), ap.getFieldTypes()), ap.getTaintSubFields()));
            }
        }
        return newTaints;
    }

    private Set createTaintFromAccessPathOnReturn(AccessPath ap, Stmt stmt, GapDefinition gap)
    {
        SootMethod sm = (SootMethod)manager.getICFG().getMethodOf(stmt);
        Set res = null;
        if(!sm.isStatic() && (ap.isLocal() || ap.isInstanceFieldRef()) && ap.getPlainValue() == sm.getActiveBody().getThisLocal())
        {
            if(res == null)
                res = new HashSet();
            res.add(new Taint(SourceSinkType.Field, -1, ap.getBaseType().toString(), new AccessPathFragment(ap.getFields(), ap.getFieldTypes()), ap.getTaintSubFields(), gap));
        }
        int paramIdx = getParameterIndex(sm, ap);
        if(paramIdx >= 0)
        {
            if(res == null)
                res = new HashSet();
            res.add(new Taint(SourceSinkType.Parameter, paramIdx, ap.getBaseType().toString(), new AccessPathFragment(ap.getFields(), ap.getFieldTypes()), ap.getTaintSubFields(), gap));
        }
        if(stmt instanceof ReturnStmt)
        {
            ReturnStmt retStmt = (ReturnStmt)stmt;
            if(retStmt.getOp() == ap.getPlainValue())
            {
                if(res == null)
                    res = new HashSet();
                res.add(new Taint(SourceSinkType.Return, -1, ap.getBaseType().toString(), new AccessPathFragment(ap.getFields(), ap.getFieldTypes()), ap.getTaintSubFields(), gap));
            }
        }
        return res;
    }

    protected AccessPath createAccessPathFromTaint(Taint t, Stmt stmt)
    {
        SootField fields[] = safeGetFields(t.getAccessPath());
        Type types[] = safeGetTypes(t.getAccessPath(), fields);
        Type baseType = TypeUtils.getTypeFromString(t.getBaseType());
        if(t.isReturn())
            if(!(stmt instanceof DefinitionStmt))
            {
                return null;
            } else
            {
                DefinitionStmt defStmt = (DefinitionStmt)stmt;
                return manager.getAccessPathFactory().createAccessPath(defStmt.getLeftOp(), fields, baseType, types, t.taintSubFields(), false, true, soot.jimple.infoflow.data.AccessPath.ArrayTaintType.ContentsAndLength);
            }
        if(t.isParameter() && stmt.containsInvokeExpr())
        {
            InvokeExpr iexpr = stmt.getInvokeExpr();
            Value paramVal = iexpr.getArg(t.getParameterIndex());
            if(!AccessPath.canContainValue(paramVal))
                return null;
            else
                return manager.getAccessPathFactory().createAccessPath(paramVal, fields, baseType, types, t.taintSubFields(), false, true, soot.jimple.infoflow.data.AccessPath.ArrayTaintType.ContentsAndLength);
        }
        if(t.isField() && stmt.containsInvokeExpr())
        {
            InvokeExpr iexpr = stmt.getInvokeExpr();
            if(iexpr instanceof InstanceInvokeExpr)
            {
                InstanceInvokeExpr iiexpr = (InstanceInvokeExpr)iexpr;
                return manager.getAccessPathFactory().createAccessPath(iiexpr.getBase(), fields, baseType, types, t.taintSubFields(), false, true, soot.jimple.infoflow.data.AccessPath.ArrayTaintType.ContentsAndLength);
            }
            if(iexpr instanceof StaticInvokeExpr)
            {
                StaticInvokeExpr siexpr = (StaticInvokeExpr)iexpr;
                if(!(siexpr.getMethodRef().getReturnType() instanceof VoidType))
                    if(stmt instanceof DefinitionStmt)
                    {
                        DefinitionStmt defStmt = (DefinitionStmt)stmt;
                        return manager.getAccessPathFactory().createAccessPath(defStmt.getLeftOp(), fields, baseType, types, t.taintSubFields(), false, true, soot.jimple.infoflow.data.AccessPath.ArrayTaintType.ContentsAndLength);
                    } else
                    {
                        return null;
                    }
            }
        }
        throw new RuntimeException((new StringBuilder()).append("Could not convert taint to access path: ").append(t).append(" at ").append(stmt).toString());
    }

    private AccessPath createAccessPathInMethod(Taint t, SootMethod sm)
    {
        SootField fields[] = safeGetFields(t.getAccessPath());
        Type types[] = safeGetTypes(t.getAccessPath(), fields);
        Type baseType = TypeUtils.getTypeFromString(t.getBaseType());
        if(t.isReturn())
            throw new RuntimeException("Unsupported taint type");
        if(t.isParameter())
        {
            soot.Local l = sm.getActiveBody().getParameterLocal(t.getParameterIndex());
            return manager.getAccessPathFactory().createAccessPath(l, fields, baseType, types, true, false, true, soot.jimple.infoflow.data.AccessPath.ArrayTaintType.ContentsAndLength);
        }
        if(t.isField() || t.isGapBaseObject())
        {
            soot.Local l = sm.getActiveBody().getThisLocal();
            return manager.getAccessPathFactory().createAccessPath(l, fields, baseType, types, true, false, true, soot.jimple.infoflow.data.AccessPath.ArrayTaintType.ContentsAndLength);
        } else
        {
            throw new RuntimeException((new StringBuilder()).append("Failed to convert taint ").append(t).toString());
        }
    }

    public Set getTaintsForMethod(Stmt stmt, Abstraction d1, Abstraction taintedAbs)
    {
        if(!stmt.containsInvokeExpr())
            return Collections.singleton(taintedAbs);
        Set resAbs = null;
        ByReferenceBoolean killIncomingTaint = new ByReferenceBoolean(false);
        ByReferenceBoolean classSupported = new ByReferenceBoolean(false);
        SootMethod callee = stmt.getInvokeExpr().getMethod();
        Set res = computeTaintsForMethod(stmt, d1, taintedAbs, callee, killIncomingTaint, classSupported);
        if(res != null && !res.isEmpty())
        {
            if(resAbs == null)
                resAbs = new HashSet();
            AccessPath ap;
            for(Iterator iterator = res.iterator(); iterator.hasNext(); resAbs.add(taintedAbs.deriveNewAbstraction(ap, stmt)))
                ap = (AccessPath)iterator.next();

        }
        if(!killIncomingTaint.value && (resAbs == null || resAbs.isEmpty()) && !flows.isMethodExcluded(callee.getDeclaringClass().getName(), callee.getSubSignature()))
        {
            wrapperMisses.incrementAndGet();
            if(classSupported.value)
                return Collections.singleton(taintedAbs);
            reportMissingSummary(callee, stmt, taintedAbs);
            if(fallbackWrapper == null)
            {
                return null;
            } else
            {
                Set fallbackTaints = fallbackWrapper.getTaintsForMethod(stmt, d1, taintedAbs);
                return fallbackTaints;
            }
        }
        if(!killIncomingTaint.value)
        {
            if(resAbs == null)
                return Collections.singleton(taintedAbs);
            resAbs.add(taintedAbs);
        }
        return resAbs;
    }

    protected void reportMissingSummary(SootMethod method, Stmt stmt, Abstraction incoming)
    {
        reportMissingMethod(method);
    }

    protected void reportMissingMethod(SootMethod method)
    {
        if(reportMissingSummaries && SystemClassHandler.v().isClassInSystemPackage(method.getDeclaringClass().getName()))
            System.out.println((new StringBuilder()).append("Missing summary for class ").append(method.getDeclaringClass()).toString());
    }

    private Set computeTaintsForMethod(Stmt stmt, Abstraction d1, Abstraction taintedAbs, SootMethod method, ByReferenceBoolean killIncomingTaint, ByReferenceBoolean classSupported)
    {
        wrapperHits.incrementAndGet();
        ClassSummaries flowsInCallees = getFlowSummariesForMethod(stmt, method, taintedAbs, classSupported);
        if(flowsInCallees == null || flowsInCallees.isEmpty())
            return null;
        Set taintsFromAP = createTaintFromAccessPathOnCall(taintedAbs.getAccessPath(), stmt, false);
        if(taintsFromAP == null || taintsFromAP.isEmpty())
            return null;
        Set res = null;
        Iterator iterator = flowsInCallees.getClasses().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            String className = (String)iterator.next();
            ClassMethodSummaries classFlows = flowsInCallees.getClassSummaries(className);
            if(classFlows == null || classFlows.isEmpty())
                continue;
            MethodSummaries flowsInCallee = classFlows.getMethodSummaries();
            if(flowsInCallee == null || flowsInCallee.isEmpty())
                continue;
            List workList = new ArrayList();
            Set resCallee = taintsFromAP.iterator();
label0:
            do
            {
                Taint taint;
                boolean killTaint;
label1:
                {
                    if(!resCallee.hasNext())
                        break label0;
                    taint = (Taint)resCallee.next();
                    killTaint = false;
                    if(killIncomingTaint == null || !flowsInCallee.hasClears())
                        break label1;
                    Iterator iterator1 = flowsInCallee.getAllClears().iterator();
                    MethodClear clear;
                    do
                    {
                        if(!iterator1.hasNext())
                            break label1;
                        clear = (MethodClear)iterator1.next();
                    } while(!flowMatchesTaint(clear.getClearDefinition(), taint));
                    killTaint = true;
                }
                if(killTaint)
                    killIncomingTaint.value = true;
                else
                    workList.add(new AccessPathPropagator(taint, null, null, stmt, d1, taintedAbs));
            } while(true);
            resCallee = applyFlowsIterative(flowsInCallee, workList);
            if(resCallee != null && !resCallee.isEmpty())
            {
                if(res == null)
                    res = new HashSet();
                res.addAll(resCallee);
            }
        } while(true);
        return res;
    }

    private Set applyFlowsIterative(MethodSummaries flowsInCallee, List workList)
    {
        Set res;
label0:
        {
            res = null;
            Set doneSet = new HashSet(workList);
            do
            {
                AccessPathPropagator curPropagator;
                MethodSummaries flowsInTarget;
                do
                {
                    if(workList.isEmpty())
                        break label0;
                    curPropagator = (AccessPathPropagator)workList.remove(0);
                    GapDefinition curGap = curPropagator.getGap();
                    if(curGap != null && curPropagator.getParent() == null)
                        throw new RuntimeException("Gap flow without parent detected");
                    flowsInTarget = curGap != null ? getFlowSummariesForGap(curGap) : flowsInCallee;
                    if((flowsInTarget == null || flowsInTarget.isEmpty()) && curGap != null)
                    {
                        SootMethod callee = Scene.v().grabMethod(curGap.getSignature());
                        if(callee != null)
                        {
                            Iterator iterator1 = getAllImplementors(callee).iterator();
                            do
                            {
                                if(!iterator1.hasNext())
                                    break;
                                SootMethod implementor = (SootMethod)iterator1.next();
                                if(implementor.getDeclaringClass().isConcrete() && !implementor.getDeclaringClass().isPhantom() && implementor.isConcrete())
                                {
                                    Set implementorPropagators = spawnAnalysisIntoClientCode(implementor, curPropagator);
                                    if(implementorPropagators != null)
                                        workList.addAll(implementorPropagators);
                                }
                            } while(true);
                        }
                    }
                } while(flowsInTarget == null || flowsInTarget.isEmpty());
                Iterator iterator = flowsInTarget.iterator();
                do
                {
                    if(!iterator.hasNext())
                        break;
                    MethodFlow flow = (MethodFlow)iterator.next();
                    AccessPathPropagator newPropagator = applyFlow(flow, curPropagator);
                    if(newPropagator == null)
                    {
                        flow = getReverseFlowForAlias(flow);
                        if(flow == null)
                            continue;
                        newPropagator = applyFlow(flow, curPropagator);
                        if(newPropagator == null)
                            continue;
                    }
                    if(newPropagator.getParent() == null && newPropagator.getTaint().getGap() == null)
                    {
                        AccessPath ap = createAccessPathFromTaint(newPropagator.getTaint(), newPropagator.getStmt());
                        if(ap == null)
                            continue;
                        if(res == null)
                            res = new HashSet();
                        res.add(ap);
                    }
                    if(doneSet.add(newPropagator))
                        workList.add(newPropagator);
                    if(newPropagator.getTaint().hasAccessPath())
                    {
                        AccessPathPropagator backwardsPropagator = newPropagator.deriveInversePropagator();
                        if(doneSet.add(backwardsPropagator))
                            workList.add(backwardsPropagator);
                    }
                } while(true);
            } while(true);
        }
        return res;
    }

    private MethodFlow getReverseFlowForAlias(MethodFlow flow)
    {
        if(!flow.isAlias())
            return null;
        if(!canTypeAlias(flow.source().getLastFieldType()))
            return null;
        if(!canTypeAlias(flow.sink().getLastFieldType()))
            return null;
        if(flow.source().getGap() != null && flow.source().getType() == SourceSinkType.Return)
            return null;
        else
            return flow.reverse();
    }

    private boolean canTypeAlias(String type)
    {
        Type tp = TypeUtils.getTypeFromString(type);
        if(tp instanceof PrimType)
            return false;
        return !(tp instanceof RefType) || !((RefType)tp).getClassName().equals("java.lang.String");
    }

    private Set spawnAnalysisIntoClientCode(SootMethod implementor, AccessPathPropagator propagator)
    {
        if(!implementor.hasActiveBody())
            synchronized(implementor)
            {
                if(!implementor.hasActiveBody())
                {
                    implementor.retrieveActiveBody();
                    manager.getICFG().notifyMethodChanged(implementor);
                }
            }
        AccessPath ap = createAccessPathInMethod(propagator.getTaint(), implementor);
        Abstraction abs = new Abstraction(null, ap, null, null, false, false);
        AccessPathPropagator parent = safePopParent(propagator);
        GapDefinition gap = propagator.getParent() != null ? propagator.getParent().getGap() : null;
        Set outgoingTaints = null;
        Set endSummary = manager.getForwardSolver().endSummary(implementor, abs);
        if(endSummary != null && !endSummary.isEmpty())
        {
            Iterator iterator = endSummary.iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                Pair pair = (Pair)iterator.next();
                if(outgoingTaints == null)
                    outgoingTaints = new HashSet();
                Set newTaints = createTaintFromAccessPathOnReturn(((Abstraction)pair.getO2()).getAccessPath(), (Stmt)pair.getO1(), propagator.getGap());
                if(newTaints != null)
                {
                    Iterator iterator2 = newTaints.iterator();
                    while(iterator2.hasNext()) 
                    {
                        Taint newTaint = (Taint)iterator2.next();
                        AccessPathPropagator newPropagator = new AccessPathPropagator(newTaint, gap, parent, propagator.getParent() != null ? propagator.getParent().getStmt() : null, propagator.getParent() != null ? propagator.getParent().getD1() : null, propagator.getParent() != null ? propagator.getParent().getD2() : null);
                        outgoingTaints.add(newPropagator);
                    }
                }
            } while(true);
            return outgoingTaints;
        }
        PathEdge edge;
        for(Iterator iterator1 = manager.getICFG().getStartPointsOf(implementor).iterator(); iterator1.hasNext(); manager.getForwardSolver().processEdge(edge))
        {
            Unit sP = (Unit)iterator1.next();
            edge = new PathEdge(abs, sP, abs);
        }

        userCodeTaints.put(new Pair(abs, implementor), propagator);
        return null;
    }

    private AccessPathPropagator safePopParent(AccessPathPropagator curPropagator)
    {
        if(curPropagator.getParent() == null)
            return null;
        else
            return curPropagator.getParent().getParent();
    }

    private MethodSummaries getFlowSummariesForGap(GapDefinition gap)
    {
        if(Scene.v().containsMethod(gap.getSignature()))
        {
            SootMethod gapMethod = Scene.v().getMethod(gap.getSignature());
            ClassSummaries flows = getFlowSummariesForMethod(null, gapMethod, null);
            if(flows != null && !flows.isEmpty())
            {
                MethodSummaries summaries = new MethodSummaries();
                summaries.mergeSummaries(flows.getAllMethodSummaries());
                return summaries;
            }
        }
        SootMethodAndClass smac = SootMethodRepresentationParser.v().parseSootMethodString(gap.getSignature());
        ClassMethodSummaries cms = this.flows.getMethodFlows(smac.getClassName(), smac.getSubSignature());
        return cms != null ? cms.getMethodSummaries() : null;
    }

    private ClassSummaries getFlowSummariesForMethod(Stmt stmt, SootMethod method, ByReferenceBoolean classSupported)
    {
        return getFlowSummariesForMethod(stmt, method, null, classSupported);
    }

    protected ClassSummaries getFlowSummariesForMethod(Stmt stmt, SootMethod method, Abstraction taintedAbs, ByReferenceBoolean classSupported)
    {
        String subsig = method.getSubSignature();
        if(!this.flows.mayHaveSummaryForMethod(subsig))
            return ClassSummaries.EMPTY_SUMMARIES;
        ClassSummaries classSummaries = null;
        if(!method.isConstructor() && !method.isStaticInitializer() && !method.isStatic() && stmt != null)
        {
            Iterator iterator = manager.getICFG().getCalleesOfCallAt(stmt).iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                SootMethod callee = (SootMethod)iterator.next();
                ClassMethodSummaries flows = this.flows.getMethodFlows(callee.getDeclaringClass(), subsig);
                if(flows != null && !flows.isEmpty())
                {
                    if(classSupported != null)
                        classSupported.value = true;
                    if(classSummaries == null)
                        classSummaries = new ClassSummaries();
                    classSummaries.merge("<dummy>", flows.getMethodSummaries());
                }
            } while(true);
        }
        if(classSummaries == null || classSummaries.isEmpty())
        {
            SootClass declaredClass = getSummaryDeclaringClass(stmt);
            SummaryResponse response = summaryResolver.resolve(new SummaryQuery(method.getDeclaringClass(), declaredClass, subsig));
            if(response != null)
            {
                if(classSupported != null)
                    classSupported.value = response.isClassSupported();
                classSummaries = new ClassSummaries();
                classSummaries.merge(response.getClassSummaries());
            }
        }
        return classSummaries;
    }

    protected SootClass getSummaryDeclaringClass(Stmt stmt)
    {
        SootClass declaredClass = null;
        if(stmt != null && (stmt.getInvokeExpr() instanceof InstanceInvokeExpr))
        {
            InstanceInvokeExpr iinv = (InstanceInvokeExpr)stmt.getInvokeExpr();
            Type baseType = iinv.getBase().getType();
            if(baseType instanceof RefType)
                declaredClass = ((RefType)baseType).getSootClass();
        }
        return declaredClass;
    }

    private Collection getAllImplementors(SootMethod method)
    {
        String subSig = method.getSubSignature();
        Set implementors = new HashSet();
        List workList = new ArrayList();
        workList.add(method.getDeclaringClass());
        Set doneSet = new HashSet();
        do
        {
            if(workList.isEmpty())
                break;
            SootClass curClass = (SootClass)workList.remove(0);
            if(doneSet.add(curClass))
            {
                if(curClass.isInterface())
                {
                    workList.addAll(hierarchy.getImplementersOf(curClass));
                    workList.addAll(hierarchy.getSubinterfacesOf(curClass));
                } else
                {
                    workList.addAll(hierarchy.getSubclassesOf(curClass));
                }
                SootMethod ifm = curClass.getMethodUnsafe(subSig);
                if(ifm != null)
                    implementors.add(ifm);
            }
        } while(true);
        return implementors;
    }

    private AccessPathPropagator applyFlow(MethodFlow flow, AccessPathPropagator propagator)
    {
        AbstractFlowSinkSource flowSource = flow.source();
        AbstractFlowSinkSource flowSink = flow.sink();
        Taint taint = propagator.getTaint();
        boolean typesCompatible = flowSource.getBaseType() == null || isCastCompatible(TypeUtils.getTypeFromString(taint.getBaseType()), TypeUtils.getTypeFromString(flowSource.getBaseType()));
        if(!typesCompatible)
            return null;
        if(taint.getGap() != flow.source().getGap())
            return null;
        AccessPathPropagator parent;
        GapDefinition gap;
        GapDefinition taintGap;
        Stmt stmt;
        Abstraction d1;
        Abstraction d2;
        if(flowSink.getGap() != null)
        {
            parent = propagator;
            gap = flowSink.getGap();
            stmt = null;
            d1 = null;
            d2 = null;
            taintGap = null;
        } else
        {
            parent = safePopParent(propagator);
            gap = propagator.getParent() != null ? propagator.getParent().getGap() : null;
            stmt = propagator.getParent() != null ? propagator.getParent().getStmt() : propagator.getStmt();
            d1 = propagator.getParent() != null ? propagator.getParent().getD1() : propagator.getD1();
            d2 = propagator.getParent() != null ? propagator.getParent().getD2() : propagator.getD2();
            taintGap = propagator.getGap();
        }
        boolean addTaint = flowMatchesTaint(flowSource, taint);
        if(!addTaint)
            return null;
        Taint newTaint = null;
        if(flow.isCustom())
            newTaint = addCustomSinkTaint(flow, taint, taintGap);
        else
            newTaint = addSinkTaint(flow, taint, taintGap);
        if(newTaint == null)
        {
            return null;
        } else
        {
            AccessPathPropagator newPropagator = new AccessPathPropagator(newTaint, gap, parent, stmt, d1, d2);
            return newPropagator;
        }
    }

    private boolean flowMatchesTaint(AbstractFlowSinkSource flowSource, Taint taint)
    {
        if(flowSource.isParameter() && taint.isParameter())
        {
            if(taint.getParameterIndex() == flowSource.getParameterIndex() && compareFields(taint, flowSource))
                return true;
        } else
        if(flowSource.isField())
        {
            boolean doTaint = taint.isGapBaseObject() || taint.isField();
            if(doTaint && compareFields(taint, flowSource))
                return true;
        } else
        {
            if(flowSource.isThis() && taint.isField())
                return true;
            if(flowSource.isReturn() && flowSource.getGap() != null && taint.getGap() != null && compareFields(taint, flowSource))
                return true;
            if(flowSource.isReturn() && flowSource.getGap() == null && taint.getGap() == null && taint.isReturn() && compareFields(taint, flowSource))
                return true;
        }
        return false;
    }

    private boolean isCastCompatible(Type baseType, Type checkType)
    {
        if(baseType == null || checkType == null)
            return false;
        if(baseType == Scene.v().getObjectType())
            return checkType instanceof RefType;
        if(checkType == Scene.v().getObjectType())
            return baseType instanceof RefType;
        else
            return baseType == checkType || fastHierarchy.canStoreType(baseType, checkType) || fastHierarchy.canStoreType(checkType, baseType);
    }

    private int getParameterIndex(Stmt stmt, AccessPath curAP)
    {
        if(!stmt.containsInvokeExpr())
            return -1;
        if(curAP.isStaticFieldRef())
            return -1;
        InvokeExpr iexpr = stmt.getInvokeExpr();
        for(int i = 0; i < iexpr.getArgCount(); i++)
            if(iexpr.getArg(i) == curAP.getPlainValue())
                return i;

        return -1;
    }

    private int getParameterIndex(SootMethod sm, AccessPath curAP)
    {
        if(curAP.isStaticFieldRef())
            return -1;
        for(int i = 0; i < sm.getParameterCount(); i++)
            if(curAP.getPlainValue() == sm.getActiveBody().getParameterLocal(i))
                return i;

        return -1;
    }

    private boolean compareFields(Taint taintedPath, AbstractFlowSinkSource flowSource)
    {
        if(taintedPath.getAccessPathLength() < flowSource.getAccessPathLength() && (!taintedPath.taintSubFields() || flowSource.isMatchStrict()))
            return false;
        for(int i = 0; i < taintedPath.getAccessPathLength() && i < flowSource.getAccessPathLength(); i++)
        {
            String taintField = taintedPath.getAccessPath().getField(i);
            String sourceField = flowSource.getAccessPath().getField(i);
            if(!sourceField.equals(taintField))
                return false;
        }

        return true;
    }

    private SootField safeGetField(String fieldSig)
    {
        if(fieldSig == null || fieldSig.equals(""))
            return null;
        SootField sf = Scene.v().grabField(fieldSig);
        if(sf != null)
            return sf;
        String className = fieldSig.substring(1);
        className = className.substring(0, className.indexOf(":"));
        SootClass sc = Scene.v().getSootClassUnsafe(className, true);
        if(sc.resolvingLevel() < 2 && !sc.isPhantom())
        {
            System.err.println((new StringBuilder()).append("WARNING: Class not loaded: ").append(sc).toString());
            return null;
        } else
        {
            String type = fieldSig.substring(fieldSig.indexOf(": ") + 2);
            type = type.substring(0, type.indexOf(" "));
            String fieldName = fieldSig.substring(fieldSig.lastIndexOf(" ") + 1);
            fieldName = fieldName.substring(0, fieldName.length() - 1);
            return Scene.v().makeFieldRef(sc, fieldName, TypeUtils.getTypeFromString(type), false).resolve();
        }
    }

    private SootField[] safeGetFields(AccessPathFragment accessPath)
    {
        if(accessPath == null || accessPath.isEmpty())
            return null;
        else
            return safeGetFields(accessPath.getFields());
    }

    private SootField[] safeGetFields(String fieldSigs[])
    {
        if(fieldSigs == null || fieldSigs.length == 0)
            return null;
        SootField fields[] = new SootField[fieldSigs.length];
        for(int i = 0; i < fieldSigs.length; i++)
        {
            fields[i] = safeGetField(fieldSigs[i]);
            if(fields[i] == null)
                return null;
        }

        return fields;
    }

    private Type[] safeGetTypes(AccessPathFragment accessPath, SootField fields[])
    {
        if(accessPath == null || accessPath.isEmpty())
            return null;
        else
            return safeGetTypes(accessPath.getFieldTypes(), fields);
    }

    private Type[] safeGetTypes(String fieldTypes[], SootField fields[])
    {
        Type types[];
        if(fieldTypes == null || fieldTypes.length == 0)
            if(fields != null && fields.length > 0)
            {
                types = new Type[fields.length];
                for(int i = 0; i < fields.length; i++)
                    types[i] = fields[i].getType();

                return types;
            } else
            {
                return null;
            }
        types = new Type[fieldTypes.length];
        for(int i = 0; i < fieldTypes.length; i++)
            types[i] = TypeUtils.getTypeFromString(fieldTypes[i]);

        return types;
    }

    protected Taint addCustomSinkTaint(MethodFlow flow, Taint taint, GapDefinition gap)
    {
        return null;
    }

    private Taint addSinkTaint(MethodFlow flow, Taint taint, GapDefinition gap)
    {
        AbstractFlowSinkSource flowSource = flow.source();
        AbstractFlowSinkSource flowSink = flow.sink();
        boolean taintSubFields = flow.sink().taintSubFields();
        Boolean checkTypes = flow.getTypeChecking();
        AccessPathFragment remainingFields = cutSubFields(flow, getRemainingFields(flowSource, taint));
        AccessPathFragment appendedFields = AccessPathFragment.append(flowSink.getAccessPath(), remainingFields);
        int lastCommonAPIdx = Math.min(flowSource.getAccessPathLength(), taint.getAccessPathLength());
        Type sinkType = TypeUtils.getTypeFromString(getAssignmentType(flowSink));
        Type taintType = TypeUtils.getTypeFromString(getAssignmentType(taint, lastCommonAPIdx - 1));
        if((checkTypes == null || checkTypes.booleanValue()) && sinkType != null && taintType != null && !(sinkType instanceof PrimType) && !isCastCompatible(taintType, sinkType) && flowSink.getType() == SourceSinkType.Field)
        {
            boolean found = false;
            do
            {
                if(!(sinkType instanceof ArrayType))
                    break;
                sinkType = ((ArrayType)sinkType).getElementType();
                if(!isCastCompatible(taintType, sinkType))
                    continue;
                found = true;
                break;
            } while(true);
            do
            {
                if(!(taintType instanceof ArrayType))
                    break;
                taintType = ((ArrayType)taintType).getElementType();
                if(!isCastCompatible(taintType, sinkType))
                    continue;
                found = true;
                break;
            } while(true);
            if(!found)
                return null;
        }
        SourceSinkType sourceSinkType = flowSink.getType();
        if(flowSink.getType() == SourceSinkType.GapBaseObject && remainingFields != null && !remainingFields.isEmpty())
            sourceSinkType = SourceSinkType.Field;
        String sBaseType = sinkType != null ? (new StringBuilder()).append("").append(sinkType).toString() : null;
        if(!flow.getIgnoreTypes())
        {
            Type newBaseType = TypeUtils.getMorePreciseType(taintType, sinkType);
            if(newBaseType == null)
                newBaseType = sinkType;
            if(flowSink.hasAccessPath())
            {
                if(appendedFields != null)
                    appendedFields = appendedFields.updateFieldType(flowSink.getAccessPathLength() - 1, String.valueOf(newBaseType));
                sBaseType = flowSink.getBaseType();
            }
        }
        return new Taint(sourceSinkType, flowSink.getParameterIndex(), sBaseType, appendedFields, taintSubFields || taint.taintSubFields(), gap);
    }

    protected AccessPathFragment cutSubFields(MethodFlow flow, AccessPathFragment accessPath)
    {
        if(isCutSubFields(flow))
            return null;
        else
            return accessPath;
    }

    protected boolean isCutSubFields(MethodFlow flow)
    {
        Boolean cut = flow.getCutSubFields();
        Boolean typeChecking = flow.getTypeChecking();
        if(cut == null)
        {
            if(typeChecking != null)
                return !typeChecking.booleanValue();
            else
                return false;
        } else
        {
            return cut.booleanValue();
        }
    }

    private String getAssignmentType(Taint taint, int idx)
    {
        if(idx < 0)
            return taint.getBaseType();
        AccessPathFragment accessPath = taint.getAccessPath();
        if(accessPath == null)
        {
            return null;
        } else
        {
            String fieldTypes[] = accessPath.getFieldTypes();
            return fieldTypes != null ? fieldTypes[idx] : null;
        }
    }

    private String getAssignmentType(AbstractFlowSinkSource srcSink)
    {
        if(!srcSink.hasAccessPath())
            return srcSink.getBaseType();
        AccessPathFragment accessPath = srcSink.getAccessPath();
        if(accessPath.getFieldTypes() == null && accessPath.getFields() != null)
        {
            String ap[] = accessPath.getFields();
            String apElement = ap[srcSink.getAccessPathLength() - 1];
            Pattern pattern = Pattern.compile("^\\s*<(.*?):\\s*(.*?)>\\s*$");
            Matcher matcher = pattern.matcher(apElement);
            if(matcher.find())
                return matcher.group(1);
        }
        return accessPath.getFieldTypes() != null ? accessPath.getFieldTypes()[srcSink.getAccessPathLength() - 1] : null;
    }

    private AccessPathFragment getRemainingFields(AbstractFlowSinkSource flowSource, Taint taintedPath)
    {
        if(!flowSource.hasAccessPath())
            return taintedPath.getAccessPath();
        int fieldCnt = taintedPath.getAccessPathLength() - flowSource.getAccessPathLength();
        if(fieldCnt <= 0)
        {
            return null;
        } else
        {
            AccessPathFragment taintedAP = taintedPath.getAccessPath();
            String oldFields[] = taintedAP.getFields();
            String oldFieldTypes[] = taintedAP.getFieldTypes();
            String fields[] = new String[fieldCnt];
            String fieldTypes[] = new String[fieldCnt];
            System.arraycopy(oldFields, flowSource.getAccessPathLength(), fields, 0, fieldCnt);
            System.arraycopy(oldFieldTypes, flowSource.getAccessPathLength(), fieldTypes, 0, fieldCnt);
            return new AccessPathFragment(fields, fieldTypes);
        }
    }

    private Value getMethodBase(Stmt stmt)
    {
        if(!stmt.containsInvokeExpr())
            throw new RuntimeException((new StringBuilder()).append("Statement is not a method call: ").append(stmt).toString());
        InvokeExpr invExpr = stmt.getInvokeExpr();
        if(invExpr instanceof InstanceInvokeExpr)
            return ((InstanceInvokeExpr)invExpr).getBase();
        else
            return null;
    }

    public boolean isExclusive(Stmt stmt, Abstraction taintedPath)
    {
        if(supportsCallee(stmt))
            return true;
        if(fallbackWrapper != null && fallbackWrapper.isExclusive(stmt, taintedPath))
            return true;
        if(stmt.containsInvokeExpr())
        {
            SootClass targetClass = stmt.getInvokeExpr().getMethod().getDeclaringClass();
            if(targetClass != null)
            {
                String targetClassName = targetClass.getName();
                ClassMethodSummaries cms = flows.getClassFlows(targetClassName);
                if(cms != null && cms.isExclusiveForClass())
                    return true;
                ClassSummaries summaries = flows.getSummaries();
                SummaryMetaData metaData = summaries.getMetaData();
                if(metaData != null && metaData.isClassExclusive(targetClassName))
                    return true;
            }
        }
        return false;
    }

    public boolean supportsCallee(SootMethod method)
    {
        SootClass declClass = method.getDeclaringClass();
        return declClass != null && flows.supportsClass(declClass.getName());
    }

    public boolean supportsCallee(Stmt callSite)
    {
label0:
        {
            if(!callSite.containsInvokeExpr())
                return false;
            if(manager == null)
            {
                SootMethod method = callSite.getInvokeExpr().getMethod();
                if(supportsCallee(method))
                    return true;
                break label0;
            }
            Iterator iterator = manager.getICFG().getCalleesOfCallAt(callSite).iterator();
            SootMethod callee;
            do
            {
                if(!iterator.hasNext())
                    break label0;
                callee = (SootMethod)iterator.next();
            } while(callee.isStaticInitializer() || !supportsCallee(callee));
            return true;
        }
        return false;
    }

    Set getUserCodeTaints(Abstraction abs, SootMethod callee)
    {
        return userCodeTaints.get(new Pair(abs, callee));
    }

    public int getWrapperHits()
    {
        return wrapperHits.get();
    }

    public int getWrapperMisses()
    {
        return wrapperMisses.get();
    }

    public Set getAliasesForMethod(Stmt stmt, Abstraction d1, Abstraction taintedAbs)
    {
        if(!stmt.containsInvokeExpr())
            return Collections.singleton(taintedAbs);
        SootMethod method = stmt.getInvokeExpr().getMethod();
        ClassSummaries flowsInCallees = getFlowSummariesForMethod(stmt, method, null);
        if(flowsInCallees == null || flowsInCallees.isEmpty())
            if(fallbackWrapper == null)
                return null;
            else
                return fallbackWrapper.getAliasesForMethod(stmt, d1, taintedAbs);
        Set taintsFromAP = createTaintFromAccessPathOnCall(taintedAbs.getAccessPath(), stmt, true);
        if(taintsFromAP == null || taintsFromAP.isEmpty())
            return Collections.emptySet();
        Set res = null;
        Set resAbs = flowsInCallees.getClasses().iterator();
        do
        {
            if(!resAbs.hasNext())
                break;
            String className = (String)resAbs.next();
            List workList = new ArrayList();
            Taint taint;
            for(Iterator iterator1 = taintsFromAP.iterator(); iterator1.hasNext(); workList.add(new AccessPathPropagator(taint, null, null, stmt, d1, taintedAbs, true)))
                taint = (Taint)iterator1.next();

            ClassMethodSummaries classFlows = flowsInCallees.getClassSummaries(className);
            if(classFlows != null)
            {
                MethodSummaries flowsInCallee = classFlows.getMethodSummaries();
                if(flowsInCallee != null && !flowsInCallee.isEmpty())
                {
                    Set resCallee = applyFlowsIterative(flowsInCallee, workList);
                    if(resCallee != null && !resCallee.isEmpty())
                    {
                        if(res == null)
                            res = new HashSet();
                        res.addAll(resCallee);
                    }
                }
            }
        } while(true);
        if(res == null || res.isEmpty())
            return Collections.singleton(taintedAbs);
        resAbs = new HashSet(res.size() + 1);
        resAbs.add(taintedAbs);
        Abstraction newAbs;
        for(Iterator iterator = res.iterator(); iterator.hasNext(); resAbs.add(newAbs))
        {
            AccessPath ap = (AccessPath)iterator.next();
            newAbs = taintedAbs.deriveNewAbstraction(ap, stmt);
            newAbs.setCorrespondingCallSite(stmt);
        }

        return resAbs;
    }

    public void setReportMissingDummaries(boolean report)
    {
        reportMissingSummaries = report;
    }

    public void setFallbackTaintWrapper(ITaintPropagationWrapper fallbackWrapper)
    {
        this.fallbackWrapper = fallbackWrapper;
    }

    public IMethodSummaryProvider getProvider()
    {
        return flows;
    }

    public Set getInverseTaintsForMethod(Stmt stmt, Abstraction d1, Abstraction taintedAbs)
    {
        if(!stmt.containsInvokeExpr())
            return Collections.singleton(taintedAbs);
        SootMethod method = stmt.getInvokeExpr().getMethod();
        ClassSummaries flowsInCallees = getFlowSummariesForMethod(stmt, method, null);
        if(flowsInCallees.isEmpty())
            if(fallbackWrapper != null && (fallbackWrapper instanceof IReversibleTaintWrapper))
                return ((IReversibleTaintWrapper)fallbackWrapper).getInverseTaintsForMethod(stmt, d1, taintedAbs);
            else
                return null;
        Set taintsFromAP = createTaintFromAccessPathOnCall(taintedAbs.getAccessPath(), stmt, true);
        if(taintsFromAP == null || taintsFromAP.isEmpty())
            return Collections.emptySet();
        Set res = null;
        Set resAbs = flowsInCallees.getClasses().iterator();
        do
        {
            if(!resAbs.hasNext())
                break;
            String className = (String)resAbs.next();
            List workList = new ArrayList();
            Taint taint;
            for(Iterator iterator1 = taintsFromAP.iterator(); iterator1.hasNext(); workList.add(new AccessPathPropagator(taint, null, null, stmt, d1, taintedAbs, true)))
                taint = (Taint)iterator1.next();

            ClassMethodSummaries classFlows = flowsInCallees.getClassSummaries(className);
            if(classFlows != null)
            {
                MethodSummaries flowsInCallee = classFlows.getMethodSummaries();
                if(flowsInCallee != null && !flowsInCallee.isEmpty())
                {
                    flowsInCallee = flowsInCallee.reverse();
                    Set resCallee = applyFlowsIterative(flowsInCallee, workList);
                    if(resCallee != null && !resCallee.isEmpty())
                    {
                        if(res == null)
                            res = new HashSet();
                        res.addAll(resCallee);
                    }
                }
            }
        } while(true);
        if(res == null || res.isEmpty())
            return Collections.singleton(taintedAbs);
        resAbs = new HashSet(res.size() + 1);
        resAbs.add(taintedAbs);
        Abstraction newAbs;
        for(Iterator iterator = res.iterator(); iterator.hasNext(); resAbs.add(newAbs))
        {
            AccessPath ap = (AccessPath)iterator.next();
            newAbs = taintedAbs.deriveNewAbstraction(ap, stmt);
            newAbs.setCorrespondingCallSite(stmt);
        }

        return resAbs;
    }

    private InfoflowManager manager;
    private AtomicInteger wrapperHits;
    private AtomicInteger wrapperMisses;
    private boolean reportMissingSummaries;
    private ITaintPropagationWrapper fallbackWrapper;
    protected IMethodSummaryProvider flows;
    private Hierarchy hierarchy;
    private FastHierarchy fastHierarchy;
    private SummaryResolver summaryResolver;
    private MultiMap userCodeTaints;






}
