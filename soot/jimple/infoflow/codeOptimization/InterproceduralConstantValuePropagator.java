// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InterproceduralConstantValuePropagator.java

package soot.jimple.infoflow.codeOptimization;

import heros.solver.Pair;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.dexpler.DalvikThrowAnalysis;
import soot.jimple.*;
import soot.jimple.infoflow.InfoflowManager;
import soot.jimple.infoflow.entryPointCreators.*;
import soot.jimple.infoflow.solver.cfg.IInfoflowCFG;
import soot.jimple.infoflow.sourcesSinks.manager.ISourceSinkManager;
import soot.jimple.infoflow.taintWrappers.ITaintPropagationWrapper;
import soot.jimple.infoflow.util.SystemClassHandler;
import soot.jimple.toolkits.callgraph.*;
import soot.jimple.toolkits.scalar.*;
import soot.options.Options;
import soot.toolkits.exceptions.*;
import soot.toolkits.scalar.UnusedLocalEliminator;
import soot.util.Chain;
import soot.util.queue.QueueReader;

// Referenced classes of package soot.jimple.infoflow.codeOptimization:
//            DeadCodeEliminator

public class InterproceduralConstantValuePropagator extends SceneTransformer
{

    public InterproceduralConstantValuePropagator(InfoflowManager manager)
    {
        logger = LoggerFactory.getLogger(getClass());
        removeSideEffectFreeMethods = true;
        excludeSystemClasses = true;
        methodSideEffects = new ConcurrentHashMap();
        methodSinks = new ConcurrentHashMap();
        methodFieldReads = new ConcurrentHashMap();
        exceptionClass = null;
        exceptionThrowers = new HashMap();
        propagationWorklist = new ArrayList();
        propagatedParameters = new HashSet();
        this.manager = manager;
        excludedMethods = null;
        sourceSinkManager = null;
        taintWrapper = null;
    }

    public InterproceduralConstantValuePropagator(InfoflowManager manager, Collection excludedMethods, ISourceSinkManager sourceSinkManager, ITaintPropagationWrapper taintWrapper)
    {
        logger = LoggerFactory.getLogger(getClass());
        removeSideEffectFreeMethods = true;
        excludeSystemClasses = true;
        methodSideEffects = new ConcurrentHashMap();
        methodSinks = new ConcurrentHashMap();
        methodFieldReads = new ConcurrentHashMap();
        exceptionClass = null;
        exceptionThrowers = new HashMap();
        propagationWorklist = new ArrayList();
        propagatedParameters = new HashSet();
        this.manager = manager;
        this.excludedMethods = new HashSet(excludedMethods);
        this.sourceSinkManager = sourceSinkManager;
        this.taintWrapper = taintWrapper;
    }

    public void setRemoveSideEffectFreeMethods(boolean removeSideEffectFreeMethods)
    {
        this.removeSideEffectFreeMethods = removeSideEffectFreeMethods;
    }

    public void setExcludeSystemClasses(boolean excludeSystemClasses)
    {
        this.excludeSystemClasses = excludeSystemClasses;
    }

    private void checkAndAddMethod(SootMethod sm)
    {
        if(sm == null || !sm.hasActiveBody())
            return;
        if(excludedMethods != null && excludedMethods.contains(sm))
            return;
        if(excludeSystemClasses && SystemClassHandler.v().isClassInSystemPackage(sm.getDeclaringClass()))
            return;
        if((sm.getReturnType() != VoidType.v() || sm.getParameterCount() > 0) && !propagationWorklist.contains(sm))
            propagationWorklist.add(sm);
    }

    protected void internalTransform(String phaseName, Map options)
    {
        logger.info((new StringBuilder()).append("Removing side-effect free methods is ").append(removeSideEffectFreeMethods ? "enabled" : "disabled").toString());
        propagationWorklist.clear();
        propagatedParameters.clear();
        QueueReader rdr;
        SootMethod sm;
        for(rdr = Scene.v().getReachableMethods().listener(); rdr.hasNext(); checkAndAddMethod(sm))
        {
            MethodOrMethodContext mom = (MethodOrMethodContext)rdr.next();
            sm = mom.method();
        }

        do
        {
            if(propagationWorklist.isEmpty())
                break;
            SootMethod sm = (SootMethod)propagationWorklist.remove(0);
            if(sm.getParameterCount() > 0)
                propagateConstantsIntoCallee(sm);
            if(typeSupportsConstants(sm.getReturnType()))
                propagateReturnValueIntoCallers(sm);
        } while(true);
        sm = Scene.v().getReachableMethods().listener();
        do
        {
            if(!sm.hasNext())
                break;
            MethodOrMethodContext mom = (MethodOrMethodContext)sm.next();
            SootMethod sm = mom.method();
            if(sm.hasActiveBody())
            {
                List oldCallSites = DeadCodeEliminator.getCallsInMethod(sm);
                Body body = sm.retrieveActiveBody();
                ConditionalBranchFolder.v().transform(body);
                UnconditionalBranchFolder.v().transform(body);
                DeadAssignmentEliminator.v().transform(body);
                UnreachableCodeEliminator.v().transform(body);
                UnusedLocalEliminator.v().transform(body);
                DeadCodeEliminator.removeDeadCallgraphEdges(sm, oldCallSites);
            }
        } while(true);
        if(removeSideEffectFreeMethods)
        {
            int callEdgesRemoved = 0;
            for(QueueReader rdr = Scene.v().getReachableMethods().listener(); rdr.hasNext();)
            {
                MethodOrMethodContext mom = (MethodOrMethodContext)rdr.next();
                SootMethod sm = mom.method();
                if(sm != null && sm.hasActiveBody() && (excludedMethods == null || !excludedMethods.contains(sm)))
                {
                    Iterator unitIt = sm.getActiveBody().getUnits().snapshotIterator();
                    while(unitIt.hasNext()) 
                    {
                        Stmt s = (Stmt)unitIt.next();
                        if(sm.getActiveBody().getUnits().contains(s) && (s instanceof InvokeStmt) && (exceptionClass == null || s.getInvokeExpr().getMethod().getDeclaringClass() != exceptionClass) && getNonConstParamCount(s) <= 0)
                        {
                            boolean allCalleesRemoved = true;
                            Set exceptions = new HashSet();
                            Iterator edgeIt = Scene.v().getCallGraph().edgesOutOf(s);
                            do
                            {
                                if(!edgeIt.hasNext())
                                    break;
                                Edge edge = (Edge)edgeIt.next();
                                SootMethod callee = edge.tgt();
                                boolean remove = callee.getReturnType() == VoidType.v() && !hasSideEffectsOrReadsThis(callee);
                                remove |= !hasSideEffectsOrCallsSink(callee);
                                if(remove)
                                {
                                    Scene.v().getCallGraph().removeEdge(edge);
                                    callEdgesRemoved++;
                                    fixExceptions(sm, s, exceptions);
                                } else
                                if(!sm.getName().equals("<clinit>"))
                                    allCalleesRemoved = false;
                            } while(true);
                            if(allCalleesRemoved && !isSourceSinkOrTaintWrapped(s))
                                removeCallSite(s, sm);
                        }
                    }
                }
            }

            logger.info("Removed %d call edges", Integer.valueOf(callEdgesRemoved));
        }
        if(exceptionClass != null)
        {
            Scene.v().releaseActiveHierarchy();
            Scene.v().releaseFastHierarchy();
            Scene.v().getOrMakeFastHierarchy();
        }
    }

    private int getNonConstParamCount(Stmt s)
    {
        int cnt = 0;
        Iterator iterator = s.getInvokeExpr().getArgs().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Value val = (Value)iterator.next();
            if(!(val instanceof Constant))
                cnt++;
        } while(true);
        return cnt;
    }

    private boolean isSourceSinkOrTaintWrapped(Stmt callSite)
    {
        if(!callSite.containsInvokeExpr())
            return false;
        SootMethod method = callSite.getInvokeExpr().getMethod();
        if(sourceSinkManager != null && sourceSinkManager.getSourceInfo(callSite, manager) != null)
        {
            methodFieldReads.put(method, Boolean.valueOf(true));
            return true;
        }
        if(sourceSinkManager != null && sourceSinkManager.getSinkInfo(callSite, manager, null) != null)
        {
            methodSinks.put(method, Boolean.valueOf(true));
            return true;
        }
        if(taintWrapper != null && taintWrapper.supportsCallee(method))
        {
            methodSideEffects.put(method, Boolean.valueOf(true));
            return true;
        } else
        {
            return false;
        }
    }

    private void removeCallSite(Stmt callSite, SootMethod caller)
    {
        if(!caller.getActiveBody().getUnits().contains(callSite))
            return;
        if(!callSite.containsInvokeExpr())
            return;
        caller.getActiveBody().getUnits().remove(callSite);
        if(Scene.v().hasCallGraph())
            Scene.v().getCallGraph().removeAllEdgesOutOf(callSite);
    }

    private boolean typeSupportsConstants(Type returnType)
    {
        if(returnType == IntType.v() || returnType == LongType.v() || returnType == FloatType.v() || returnType == DoubleType.v())
            return true;
        return (returnType instanceof RefType) && ((RefType)returnType).getClassName().equals("java.lang.String");
    }

    private void propagateReturnValueIntoCallers(SootMethod sm)
    {
        IInfoflowCFG icfg = manager.getICFG();
        Constant value = null;
        Iterator iterator = icfg.getEndPointsOf(sm).iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Unit retSite = (Unit)iterator.next();
            if(retSite instanceof ReturnStmt)
            {
                ReturnStmt retStmt = (ReturnStmt)retSite;
                if(!(retStmt.getOp() instanceof Constant))
                    return;
                if(value != null && retStmt.getOp() != value)
                    return;
                value = (Constant)retStmt.getOp();
            }
        } while(true);
        if(value != null)
        {
            Iterator iterator1 = icfg.getCallersOf(sm).iterator();
            do
            {
                if(!iterator1.hasNext())
                    break;
                Unit callSite = (Unit)iterator1.next();
                if(callSite instanceof AssignStmt)
                {
                    AssignStmt assign = (AssignStmt)callSite;
                    if((taintWrapper == null || !taintWrapper.supportsCallee(assign)) && (sourceSinkManager == null || sourceSinkManager.getSourceInfo(assign, manager) == null))
                    {
                        SootMethod caller = (SootMethod)icfg.getMethodOf(assign);
                        if(caller != null && caller.getActiveBody().getUnits().contains(assign))
                        {
                            Collection callees = icfg.getCalleesOfCallAt(callSite);
                            if(callees == null || callees.size() <= 1)
                            {
                                Unit assignConst = Jimple.v().newAssignStmt(assign.getLeftOp(), value);
                                if(!hasSideEffectsOrCallsSink(sm))
                                {
                                    fixExceptions(caller, callSite);
                                    caller.getActiveBody().getUnits().swapWith(assign, assignConst);
                                    if(excludedMethods == null || !excludedMethods.contains(caller))
                                    {
                                        ConstantPropagatorAndFolder.v().transform(caller.getActiveBody());
                                        checkAndAddMethod(caller);
                                    }
                                    if(Scene.v().hasCallGraph())
                                        Scene.v().getCallGraph().removeAllEdgesOutOf(assign);
                                } else
                                {
                                    caller.getActiveBody().getUnits().insertAfter(assignConst, assign);
                                    if(excludedMethods == null || !excludedMethods.contains(caller))
                                    {
                                        ConstantPropagatorAndFolder.v().transform(caller.getActiveBody());
                                        checkAndAddMethod(caller);
                                    }
                                    caller.getActiveBody().getUnits().remove(assignConst);
                                    Stmt inv = Jimple.v().newInvokeStmt(assign.getInvokeExpr());
                                    caller.getActiveBody().getUnits().swapWith(assign, inv);
                                    if(Scene.v().hasCallGraph())
                                        Scene.v().getCallGraph().swapEdgesOutOf(assign, inv);
                                }
                            }
                        }
                    }
                }
            } while(true);
        }
    }

    private void fixExceptions(SootMethod caller, Unit callSite)
    {
        fixExceptions(caller, callSite, ((Set) (new HashSet())));
    }

    private void fixExceptions(SootMethod caller, Unit callSite, Set doneSet)
    {
        ThrowAnalysis ta = ((ThrowAnalysis) (Options.v().src_prec() != 5 ? ((ThrowAnalysis) (UnitThrowAnalysis.v())) : ((ThrowAnalysis) (DalvikThrowAnalysis.v()))));
        ThrowableSet throwSet = ta.mightThrow(callSite);
        Iterator iterator = caller.getActiveBody().getTraps().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            final Trap t = (Trap)iterator.next();
            if(doneSet.add(t.getException()) && throwSet.catchableAs(t.getException().getType()))
            {
                SootMethod thrower = (SootMethod)exceptionThrowers.get(t.getException());
                if(thrower == null)
                {
                    if(exceptionClass == null)
                    {
                        exceptionClass = Scene.v().makeSootClass("FLOWDROID_EXCEPTIONS", 1);
                        exceptionClass.setSuperclass(Scene.v().getSootClass("java.lang.Object"));
                        exceptionClass.addTag(SimulatedCodeElementTag.TAG);
                        Scene.v().addClass(exceptionClass);
                    }
                    IEntryPointCreator epc = new BaseEntryPointCreator() {

                        public Collection getRequiredClasses()
                        {
                            return Collections.emptySet();
                        }

                        protected SootMethod createDummyMainInternal()
                        {
                            LocalGenerator generator = Scene.v().createLocalGenerator(body);
                            int conditionCounter = 0;
                            Value intCounter = generator.generateLocal(IntType.v());
                            AssignStmt assignStmt = Jimple.v().newAssignStmt(intCounter, IntConstant.v(conditionCounter));
                            body.getUnits().add(assignStmt);
                            Stmt afterEx = Jimple.v().newReturnVoidStmt();
                            soot.jimple.IfStmt ifStmt = Jimple.v().newIfStmt(Jimple.v().newEqExpr(intCounter, IntConstant.v(conditionCounter)), afterEx);
                            body.getUnits().add(ifStmt);
                            conditionCounter++;
                            Local lcEx = generator.generateLocal(t.getException().getType());
                            AssignStmt assignNewEx = Jimple.v().newAssignStmt(lcEx, Jimple.v().newNewExpr(t.getException().getType()));
                            body.getUnits().add(assignNewEx);
                            InvokeStmt consNewEx = Jimple.v().newInvokeStmt(Jimple.v().newSpecialInvokeExpr(lcEx, Scene.v().makeConstructorRef(exceptionClass, Collections.emptyList())));
                            body.getUnits().add(consNewEx);
                            ThrowStmt throwNewEx = Jimple.v().newThrowStmt(lcEx);
                            body.getUnits().add(throwNewEx);
                            body.getUnits().add(afterEx);
                            mainMethod.addTag(SimulatedCodeElementTag.TAG);
                            return mainMethod;
                        }

                        protected void createEmptyMainMethod()
                        {
                            int methodIdx = exceptionThrowers.size();
                            String baseName = (new StringBuilder()).append("throw_").append(t.getException().getName().replaceAll("\\W+", "_")).append("_").toString();
                            String methodName;
                            do
                                methodName = (new StringBuilder()).append(baseName).append(methodIdx++).toString();
                            while(exceptionClass.declaresMethodByName(methodName));
                            SootMethod thrower = Scene.v().makeSootMethod(methodName, Collections.emptyList(), VoidType.v());
                            thrower.setModifiers(9);
                            Body body = Jimple.v().newBody(thrower);
                            thrower.setActiveBody(body);
                            exceptionThrowers.put(t.getException(), thrower);
                            exceptionClass.addMethod(thrower);
                            mainMethod = thrower;
                        }

                        public Collection getAdditionalMethods()
                        {
                            return null;
                        }

                        public Collection getAdditionalFields()
                        {
                            return null;
                        }

                        final Trap val$t;
                        final InterproceduralConstantValuePropagator this$0;

            
            {
                this.this$0 = InterproceduralConstantValuePropagator.this;
                t = trap;
                super();
            }
                    }
;
                    epc.createDummyMain();
                    thrower = epc.getGeneratedMainMethod();
                }
                Stmt throwCall = Jimple.v().newInvokeStmt(Jimple.v().newStaticInvokeExpr(thrower.makeRef()));
                throwCall.addTag(SimulatedCodeElementTag.TAG);
                caller.getActiveBody().getUnits().insertBefore(throwCall, callSite);
            }
        } while(true);
    }

    private boolean hasSideEffectsOrCallsSink(SootMethod method)
    {
        return hasSideEffectsOrCallsSink(method, ((Set) (new HashSet())));
    }

    private boolean hasSideEffectsOrCallsSink(SootMethod method, Set runList)
    {
        if(!method.hasActiveBody())
            return false;
        Boolean hasSideEffects = (Boolean)methodSideEffects.get(method);
        if(hasSideEffects != null)
            return hasSideEffects.booleanValue();
        Boolean hasSink = (Boolean)methodSinks.get(method);
        if(hasSink != null)
            return hasSink.booleanValue();
        if(!runList.add(method))
            return false;
        if(methodIsAndroidStub(method))
        {
            methodSideEffects.put(method, Boolean.valueOf(false));
            return false;
        }
        Iterator iterator = method.getActiveBody().getUnits().iterator();
label0:
        do
            if(iterator.hasNext())
            {
                Unit u = (Unit)iterator.next();
                if(u instanceof AssignStmt)
                {
                    AssignStmt assign = (AssignStmt)u;
                    if((assign.getLeftOp() instanceof FieldRef) || (assign.getLeftOp() instanceof ArrayRef))
                    {
                        methodSideEffects.put(method, Boolean.valueOf(true));
                        return true;
                    }
                }
                Stmt s = (Stmt)u;
                if(taintWrapper != null && taintWrapper.supportsCallee(s))
                {
                    methodSideEffects.put(method, Boolean.valueOf(true));
                    return true;
                }
                if(!s.containsInvokeExpr())
                    continue;
                if(sourceSinkManager != null && sourceSinkManager.getSinkInfo((Stmt)u, manager, null) != null)
                {
                    methodSinks.put(method, Boolean.valueOf(true));
                    return true;
                }
                Iterator edgeIt = Scene.v().getCallGraph().edgesOutOf(u);
                Edge e;
                do
                {
                    if(!edgeIt.hasNext())
                        continue label0;
                    e = (Edge)edgeIt.next();
                } while(!hasSideEffectsOrCallsSink(e.getTgt().method(), runList));
                break;
            } else
            {
                methodSideEffects.put(method, Boolean.valueOf(false));
                return false;
            }
        while(true);
        return true;
    }

    private boolean hasSideEffectsOrReadsThis(SootMethod method)
    {
        return hasSideEffectsOrReadsThis(method, ((Set) (new HashSet())));
    }

    private boolean hasSideEffectsOrReadsThis(SootMethod method, Set runList)
    {
        if(!method.hasActiveBody())
            return false;
        Boolean hasSideEffects = (Boolean)methodSideEffects.get(method);
        if(hasSideEffects != null)
            return hasSideEffects.booleanValue();
        if(!runList.add(method))
            return false;
        if(methodIsAndroidStub(method))
        {
            methodSideEffects.put(method, Boolean.valueOf(false));
            return false;
        }
        Local thisLocal = method.isStatic() ? null : method.getActiveBody().getThisLocal();
        Iterator iterator = method.getActiveBody().getUnits().iterator();
label0:
        do
        {
            Unit u;
            Stmt s;
            Iterator edgeIt;
            Edge e;
label1:
            do
                if(iterator.hasNext())
                {
                    u = (Unit)iterator.next();
                    if(u instanceof AssignStmt)
                    {
                        AssignStmt assign = (AssignStmt)u;
                        if((assign.getLeftOp() instanceof FieldRef) || (assign.getLeftOp() instanceof ArrayRef))
                        {
                            methodSideEffects.put(method, Boolean.valueOf(true));
                            return true;
                        }
                    }
                    s = (Stmt)u;
                    if(thisLocal == null)
                        continue;
                    Iterator iterator1 = s.getUseBoxes().iterator();
                    ValueBox vb;
                    do
                    {
                        if(!iterator1.hasNext())
                            continue label1;
                        vb = (ValueBox)iterator1.next();
                    } while(vb.getValue() != thisLocal);
                    return true;
                } else
                {
                    methodSideEffects.put(method, Boolean.valueOf(false));
                    return false;
                }
            while(!s.containsInvokeExpr());
            edgeIt = Scene.v().getCallGraph().edgesOutOf(u);
            do
            {
                if(!edgeIt.hasNext())
                    continue label0;
                e = (Edge)edgeIt.next();
            } while(!hasSideEffectsOrReadsThis(e.getTgt().method(), runList));
            break;
        } while(true);
        return true;
    }

    private boolean methodIsAndroidStub(SootMethod method)
    {
label0:
        {
            if(Options.v().src_prec() != 5 || !method.getDeclaringClass().isLibraryClass() || !SystemClassHandler.v().isClassInSystemPackage(method.getDeclaringClass()))
                return false;
            Iterator iterator = method.getActiveBody().getUnits().iterator();
            Unit u;
label1:
            do
            {
                SootMethod callee;
                do
                {
                    do
                    {
                        if(!iterator.hasNext())
                            break label0;
                        u = (Unit)iterator.next();
                        if(!(u instanceof DefinitionStmt))
                            break;
                        DefinitionStmt defStmt = (DefinitionStmt)u;
                        if(!(defStmt.getRightOp() instanceof ThisRef) && !(defStmt.getRightOp() instanceof ParameterRef) && !(defStmt.getRightOp() instanceof NewExpr))
                            return false;
                    } while(true);
                    if(!(u instanceof InvokeStmt))
                        continue label1;
                    InvokeStmt stmt = (InvokeStmt)u;
                    callee = stmt.getInvokeExpr().getMethod();
                } while(callee.getSubSignature().equals("void <init>(java.lang.String)") || method.getDeclaringClass().hasSuperclass() && callee.getDeclaringClass() == method.getDeclaringClass().getSuperclass() && callee.isConstructor());
                return false;
            } while(u instanceof ThrowStmt);
            return false;
        }
        return true;
    }

    private void propagateConstantsIntoCallee(SootMethod sm)
    {
        IInfoflowCFG icfg = manager.getICFG();
        Collection callSites = icfg.getCallersOf(sm);
        if(callSites.isEmpty())
            return;
        boolean isConstant[] = new boolean[sm.getParameterCount()];
        Constant values[] = new Constant[sm.getParameterCount()];
        for(int i = 0; i < isConstant.length; i++)
            isConstant[i] = true;

        boolean hasCallSites = false;
        Iterator iterator = callSites.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Unit callSite = (Unit)iterator.next();
            if(excludedMethods != null && icfg.isReachable(callSite))
            {
                SootMethod caller = (SootMethod)icfg.getMethodOf(callSite);
                if(excludedMethods.contains(caller) || caller.hasTag("SimulatedCodeElementTag"))
                {
                    logger.trace("Ignoring calls from {}", caller);
                    continue;
                }
            }
            InvokeExpr iiExpr = ((Stmt)callSite).getInvokeExpr();
            if(iiExpr.getArgCount() == sm.getParameterCount())
            {
                hasCallSites = true;
                if(icfg.isReflectiveCallSite(callSite))
                {
                    int i = 0;
                    while(i < isConstant.length) 
                    {
                        isConstant[i] = false;
                        i++;
                    }
                } else
                {
                    int i = 0;
                    while(i < iiExpr.getArgCount()) 
                    {
                        if(isConstant[i])
                        {
                            Value argVal = iiExpr.getArg(i);
                            if(argVal instanceof Constant)
                            {
                                if(values[i] != null && !values[i].equals(argVal))
                                    isConstant[i] = false;
                                else
                                    values[i] = (Constant)argVal;
                            } else
                            {
                                isConstant[i] = false;
                            }
                        }
                        i++;
                    }
                }
            }
        } while(true);
        if(hasCallSites)
        {
            List inserted = null;
            for(int i = 0; i < isConstant.length; i++)
            {
                if(!isConstant[i] || values[i] == null || !propagatedParameters.add(new Pair(sm, Integer.valueOf(i))))
                    continue;
                Local paramLocal = sm.getActiveBody().getParameterLocal(i);
                Unit point = getFirstNonIdentityStmt(sm);
                Unit assignConst = Jimple.v().newAssignStmt(paramLocal, values[i]);
                sm.getActiveBody().getUnits().insertBefore(assignConst, point);
                if(inserted == null)
                    inserted = new ArrayList();
                inserted.add(assignConst);
            }

            if(inserted != null)
            {
                ConstantPropagatorAndFolder.v().transform(sm.getActiveBody());
                Unit u;
                for(Iterator iterator1 = inserted.iterator(); iterator1.hasNext(); sm.getActiveBody().getUnits().remove(u))
                    u = (Unit)iterator1.next();

                for(Iterator iterator2 = sm.getActiveBody().getUnits().iterator(); iterator2.hasNext();)
                {
                    Unit u = (Unit)iterator2.next();
                    Iterator iterator3 = icfg.getCalleesOfCallAt(u).iterator();
                    while(iterator3.hasNext()) 
                    {
                        SootMethod callee = (SootMethod)iterator3.next();
                        checkAndAddMethod(callee);
                    }
                }

            }
        }
    }

    private Unit getFirstNonIdentityStmt(SootMethod sm)
    {
        for(Iterator iterator = sm.getActiveBody().getUnits().iterator(); iterator.hasNext();)
        {
            Unit u = (Unit)iterator.next();
            if(!(u instanceof IdentityStmt))
                return u;
            IdentityStmt id = (IdentityStmt)u;
            if(!(id.getRightOp() instanceof ThisRef) && !(id.getRightOp() instanceof ParameterRef))
                return u;
        }

        return null;
    }

    private final Logger logger;
    private final InfoflowManager manager;
    private final Set excludedMethods;
    private final ISourceSinkManager sourceSinkManager;
    private final ITaintPropagationWrapper taintWrapper;
    private boolean removeSideEffectFreeMethods;
    private boolean excludeSystemClasses;
    protected final Map methodSideEffects;
    protected final Map methodSinks;
    protected final Map methodFieldReads;
    protected SootClass exceptionClass;
    protected final Map exceptionThrowers;
    private final List propagationWorklist;
    private final Set propagatedParameters;
}
