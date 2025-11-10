// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InfoflowProblem.java

package soot.jimple.infoflow.problems;

import heros.FlowFunction;
import heros.FlowFunctions;
import heros.flowfunc.KillAll;
import java.util.*;
import org.slf4j.Logger;
import soot.*;
import soot.jimple.*;
import soot.jimple.infoflow.InfoflowConfiguration;
import soot.jimple.infoflow.InfoflowManager;
import soot.jimple.infoflow.aliasing.Aliasing;
import soot.jimple.infoflow.aliasing.IAliasingStrategy;
import soot.jimple.infoflow.data.*;
import soot.jimple.infoflow.globalTaints.GlobalTaintManager;
import soot.jimple.infoflow.handlers.TaintPropagationHandler;
import soot.jimple.infoflow.nativeCallHandler.INativeCallHandler;
import soot.jimple.infoflow.problems.rules.IPropagationRuleManagerFactory;
import soot.jimple.infoflow.problems.rules.PropagationRuleManager;
import soot.jimple.infoflow.solver.cfg.IInfoflowCFG;
import soot.jimple.infoflow.solver.functions.*;
import soot.jimple.infoflow.sourcesSinks.manager.ISourceSinkManager;
import soot.jimple.infoflow.taintWrappers.ITaintPropagationWrapper;
import soot.jimple.infoflow.util.*;

// Referenced classes of package soot.jimple.infoflow.problems:
//            AbstractInfoflowProblem, TaintPropagationResults

public class InfoflowProblem extends AbstractInfoflowProblem
{

    public InfoflowProblem(InfoflowManager manager, Abstraction zeroValue, IPropagationRuleManagerFactory ruleManagerFactory)
    {
        super(manager);
        this.zeroValue = zeroValue != null ? zeroValue : createZeroValue();
        results = new TaintPropagationResults(manager);
        propagationRules = ruleManagerFactory.createRuleManager(manager, this.zeroValue, results);
    }

    public FlowFunctions createFlowFunctionsFactory()
    {
        return new FlowFunctions() {
        abstract class NotifyingNormalFlowFunction extends SolverNormalFlowFunction
        {

            public Set computeTargets(Abstraction d1, Abstraction source)
            {
                if(taintPropagationHandler != null)
                    taintPropagationHandler.notifyFlowIn(stmt, source, manager, soot.jimple.infoflow.handlers.TaintPropagationHandler.FlowFunctionType.NormalFlowFunction);
                Set res = computeTargetsInternal(d1, source);
                return notifyOutFlowHandlers(stmt, d1, source, res, soot.jimple.infoflow.handlers.TaintPropagationHandler.FlowFunctionType.NormalFlowFunction);
            }

            public abstract Set computeTargetsInternal(Abstraction abstraction, Abstraction abstraction1);

            protected final Stmt stmt;
            final _cls1 this$1;

            public NotifyingNormalFlowFunction(Stmt stmt)
            {
                this.this$1 = _cls1.this;
                super();
                this.stmt = stmt;
            }
        }


            private void addTaintViaStmt(Abstraction d1, AssignStmt assignStmt, Abstraction source, Set taintSet, boolean cutFirstField, SootMethod method, Type targetType)
            {
                Value leftValue = assignStmt.getLeftOp();
                Value rightValue = assignStmt.getRightOp();
                if((leftValue instanceof StaticFieldRef) && manager.getConfig().getStaticFieldTrackingMode() == soot.jimple.infoflow.InfoflowConfiguration.StaticFieldTrackingMode.None)
                    return;
                Abstraction newAbs = null;
                if(!source.getAccessPath().isEmpty())
                {
                    if((leftValue instanceof ArrayRef) && targetType != null)
                    {
                        ArrayRef arrayRef = (ArrayRef)leftValue;
                        targetType = TypeUtils.buildArrayOrAddDimension(targetType, arrayRef.getType().getArrayType());
                    }
                    if(rightValue instanceof CastExpr)
                    {
                        CastExpr cast = (CastExpr)assignStmt.getRightOp();
                        targetType = cast.getType();
                    } else
                    if(rightValue instanceof InstanceOfExpr)
                        newAbs = source.deriveNewAbstraction(manager.getAccessPathFactory().createAccessPath(leftValue, BooleanType.v(), true, soot.jimple.infoflow.data.AccessPath.ArrayTaintType.ContentsAndLength), assignStmt);
                } else
                if(!$assertionsDisabled && targetType != null)
                    throw new AssertionError();
                soot.jimple.infoflow.data.AccessPath.ArrayTaintType arrayTaintType = source.getAccessPath().getArrayTaintType();
                if((leftValue instanceof ArrayRef) && manager.getConfig().getEnableArraySizeTainting())
                    arrayTaintType = soot.jimple.infoflow.data.AccessPath.ArrayTaintType.Contents;
                if(newAbs == null)
                    if(source.getAccessPath().isEmpty())
                    {
                        newAbs = source.deriveNewAbstraction(manager.getAccessPathFactory().createAccessPath(leftValue, true), assignStmt, true);
                    } else
                    {
                        AccessPath ap = manager.getAccessPathFactory().copyWithNewValue(source.getAccessPath(), leftValue, targetType, cutFirstField, true, arrayTaintType);
                        newAbs = source.deriveNewAbstraction(ap, assignStmt);
                    }
                if(newAbs != null)
                    if((leftValue instanceof StaticFieldRef) && manager.getConfig().getStaticFieldTrackingMode() == soot.jimple.infoflow.InfoflowConfiguration.StaticFieldTrackingMode.ContextFlowInsensitive)
                    {
                        manager.getGlobalTaintManager().addToGlobalTaintState(newAbs);
                    } else
                    {
                        taintSet.add(newAbs);
                        Aliasing aliasing = manager.getAliasing();
                        if(aliasing != null && aliasing.canHaveAliases(assignStmt, leftValue, newAbs))
                            aliasing.computeAliases(d1, assignStmt, leftValue, taintSet, method, newAbs);
                    }
            }

            private boolean hasValidCallees(Unit call)
            {
                Collection callees = interproceduralCFG().getCalleesOfCallAt(call);
                for(Iterator iterator = callees.iterator(); iterator.hasNext();)
                {
                    SootMethod callee = (SootMethod)iterator.next();
                    if(callee.isConcrete())
                        return true;
                }

                return false;
            }

            private Set createNewTaintOnAssignment(AssignStmt assignStmt, Value rightVals[], Abstraction d1, Abstraction newSource)
            {
                Value leftValue = assignStmt.getLeftOp();
                Value rightValue = assignStmt.getRightOp();
                boolean addLeftValue = false;
                if(rightValue instanceof LengthExpr)
                    return Collections.singleton(newSource);
                boolean implicitTaint = newSource.getTopPostdominator() != null && newSource.getTopPostdominator().getUnit() != null;
                implicitTaint |= newSource.getAccessPath().isEmpty();
                if(implicitTaint)
                {
                    if((d1 == null || d1.getAccessPath().isEmpty()) && !(leftValue instanceof FieldRef))
                        return Collections.singleton(newSource);
                    if(newSource.getAccessPath().isEmpty())
                        addLeftValue = true;
                }
                boolean aliasOverwritten = !addLeftValue && !newSource.isAbstractionActive() && Aliasing.baseMatchesStrict(rightValue, newSource) && (rightValue.getType() instanceof RefType) && !newSource.dependsOnCutAP();
                Aliasing aliasing = manager.getAliasing();
                if(aliasing == null)
                    return null;
                boolean cutFirstField = false;
                AccessPath mappedAP = newSource.getAccessPath();
                Type targetType = null;
                if(!addLeftValue && !aliasOverwritten)
                {
                    Value avalue[] = rightVals;
                    int i = avalue.length;
                    int j = 0;
                    do
                    {
                        if(j >= i)
                            break;
                        Value rightVal = avalue[j];
                        if(rightVal instanceof FieldRef)
                        {
                            FieldRef rightRef = (FieldRef)rightVal;
                            if((rightRef instanceof InstanceFieldRef) && (((InstanceFieldRef)rightRef).getBase().getType() instanceof NullType))
                                return null;
                            mappedAP = aliasing.mayAlias(newSource.getAccessPath(), rightRef);
                            if(rightVal instanceof StaticFieldRef)
                            {
                                if(manager.getConfig().getStaticFieldTrackingMode() != soot.jimple.infoflow.InfoflowConfiguration.StaticFieldTrackingMode.None && mappedAP != null)
                                {
                                    addLeftValue = true;
                                    cutFirstField = true;
                                }
                            } else
                            if(rightVal instanceof InstanceFieldRef)
                            {
                                Local rightBase = (Local)((InstanceFieldRef)rightRef).getBase();
                                Local sourceBase = newSource.getAccessPath().getPlainValue();
                                SootField rightField = rightRef.getField();
                                if(mappedAP != null)
                                {
                                    addLeftValue = true;
                                    cutFirstField = mappedAP.getFieldCount() > 0 && mappedAP.getFirstField() == rightField;
                                } else
                                if(aliasing.mayAlias(rightBase, sourceBase) && newSource.getAccessPath().getFieldCount() == 0 && newSource.getAccessPath().getTaintSubFields())
                                {
                                    addLeftValue = true;
                                    targetType = rightField.getType();
                                    if(mappedAP == null)
                                        mappedAP = manager.getAccessPathFactory().createAccessPath(rightBase, true);
                                }
                            }
                        } else
                        if((rightVal instanceof Local) && newSource.getAccessPath().isInstanceFieldRef())
                        {
                            Local base = newSource.getAccessPath().getPlainValue();
                            if(aliasing.mayAlias(rightVal, base))
                            {
                                addLeftValue = true;
                                targetType = newSource.getAccessPath().getBaseType();
                            }
                        } else
                        if(aliasing.mayAlias(rightVal, newSource.getAccessPath().getPlainValue()) && !(assignStmt.getRightOp() instanceof NewArrayExpr) && (manager.getConfig().getEnableArraySizeTainting() || !(rightValue instanceof NewArrayExpr)))
                        {
                            addLeftValue = true;
                            targetType = newSource.getAccessPath().getBaseType();
                        }
                        if(addLeftValue)
                            break;
                        j++;
                    } while(true);
                }
                if(!addLeftValue)
                    return null;
                if(!newSource.isAbstractionActive() && ((assignStmt.getLeftOp().getType() instanceof PrimType) || TypeUtils.isStringType(assignStmt.getLeftOp().getType()) && !newSource.getAccessPath().getCanHaveImmutableAliases()))
                {
                    return Collections.singleton(newSource);
                } else
                {
                    Set res = new HashSet();
                    Abstraction targetAB = mappedAP.equals(newSource.getAccessPath()) ? newSource : newSource.deriveNewAbstraction(mappedAP, null);
                    addTaintViaStmt(d1, assignStmt, targetAB, res, cutFirstField, (SootMethod)interproceduralCFG().getMethodOf(assignStmt), targetType);
                    res.add(newSource);
                    return res;
                }
            }

            public FlowFunction getNormalFlowFunction(Unit src, Unit dest)
            {
                if(!(src instanceof Stmt))
                    return KillAll.v();
                else
                    return new NotifyingNormalFlowFunction(dest) {

                        public Set computeTargetsInternal(Abstraction d1, Abstraction source)
                        {
                            Abstraction newSource;
                            if(!source.isAbstractionActive() && src == source.getActivationUnit())
                                newSource = source.getActiveCopy();
                            else
                                newSource = source;
                            ByReferenceBoolean killSource = new ByReferenceBoolean();
                            ByReferenceBoolean killAll = new ByReferenceBoolean();
                            Set res = propagationRules.applyNormalFlowFunction(d1, newSource, stmt, (Stmt)dest, killSource, killAll);
                            if(killAll.value)
                                return Collections.emptySet();
                            if(src instanceof AssignStmt)
                            {
                                AssignStmt assignStmt = (AssignStmt)src;
                                Value right = assignStmt.getRightOp();
                                Value rightVals[] = BaseSelector.selectBaseList(right, true);
                                Set resAssign = createNewTaintOnAssignment(assignStmt, rightVals, d1, newSource);
                                if(resAssign != null && !resAssign.isEmpty())
                                {
                                    if(res != null)
                                    {
                                        res.addAll(resAssign);
                                        return res;
                                    }
                                    res = resAssign;
                                }
                            }
                            return res != null && !res.isEmpty() ? res : Collections.emptySet();
                        }

                        final Unit val$src;
                        final Unit val$dest;
                        final _cls1 this$1;

                    
                    {
                        this.this$1 = _cls1.this;
                        src = unit;
                        dest = unit1;
                        super(stmt);
                    }
                    }
;
            }

            public FlowFunction getCallFlowFunction(final Unit src, final SootMethod dest)
            {
                if(!dest.isConcrete())
                {
                    logger.debug("Call skipped because target has no body: {} -> {}", src, dest);
                    return KillAll.v();
                }
                final Stmt stmt = (Stmt)src;
                final InvokeExpr ie = stmt == null || !stmt.containsInvokeExpr() ? null : stmt.getInvokeExpr();
                final Local paramLocals[] = (Local[])dest.getActiveBody().getParameterLocals().toArray(new Local[0]);
                final Local thisLocal = dest.isStatic() ? null : dest.getActiveBody().getThisLocal();
                final Aliasing aliasing = manager.getAliasing();
                if(aliasing == null)
                    return KillAll.v();
                else
                    return new SolverCallFlowFunction() {

                        public Set computeTargets(Abstraction d1, Abstraction source)
                        {
                            Set res = computeTargetsInternal(d1, source);
                            if(res != null && !res.isEmpty() && d1 != null)
                            {
                                Abstraction abs;
                                for(Iterator iterator = res.iterator(); iterator.hasNext(); aliasing.getAliasingStrategy().injectCallingContext(abs, solver, dest, src, source, d1))
                                    abs = (Abstraction)iterator.next();

                            }
                            return notifyOutFlowHandlers(stmt, d1, source, res, soot.jimple.infoflow.handlers.TaintPropagationHandler.FlowFunctionType.CallFlowFunction);
                        }

                        private Set computeTargetsInternal(Abstraction d1, Abstraction source)
                        {
                            if(manager.getConfig().getStopAfterFirstFlow() && !results.isEmpty())
                                return null;
                            if(source == getZeroValue())
                                return null;
                            if(isExcluded(dest))
                                return null;
                            if(taintPropagationHandler != null)
                                taintPropagationHandler.notifyFlowIn(stmt, source, manager, soot.jimple.infoflow.handlers.TaintPropagationHandler.FlowFunctionType.CallFlowFunction);
                            if(!source.isAbstractionActive() && source.getActivationUnit() == src)
                                source = source.getActiveCopy();
                            ByReferenceBoolean killAll = new ByReferenceBoolean();
                            Set res = propagationRules.applyCallFlowFunction(d1, source, stmt, dest, killAll);
                            if(killAll.value)
                                return null;
                            Set resMapping = mapAccessPathToCallee(dest, ie, paramLocals, thisLocal, source.getAccessPath());
                            if(resMapping == null)
                                return res;
                            Set resAbs = new HashSet(resMapping.size());
                            if(res != null && !res.isEmpty())
                                resAbs.addAll(res);
                            Iterator iterator = resMapping.iterator();
                            do
                            {
                                if(!iterator.hasNext())
                                    break;
                                AccessPath ap = (AccessPath)iterator.next();
                                if(ap != null && (aliasing.getAliasingStrategy().isLazyAnalysis() || source.isImplicit() || interproceduralCFG().methodReadsValue(dest, ap.getPlainValue())))
                                {
                                    Abstraction newAbs = source.deriveNewAbstraction(ap, stmt);
                                    if(newAbs != null)
                                        resAbs.add(newAbs);
                                }
                            } while(true);
                            return resAbs;
                        }

                        final Aliasing val$aliasing;
                        final SootMethod val$dest;
                        final Unit val$src;
                        final Stmt val$stmt;
                        final InvokeExpr val$ie;
                        final Local val$paramLocals[];
                        final Local val$thisLocal;
                        final _cls1 this$1;

                    
                    {
                        this.this$1 = _cls1.this;
                        aliasing = aliasing1;
                        dest = sootmethod;
                        src = unit;
                        stmt = stmt1;
                        ie = invokeexpr;
                        paramLocals = alocal;
                        thisLocal = local;
                        super();
                    }
                    }
;
            }

            public FlowFunction getReturnFlowFunction(final Unit callSite, final SootMethod callee, final Unit exitStmt, final Unit retSite)
            {
                if(callSite != null && !(callSite instanceof Stmt))
                    return KillAll.v();
                final Stmt iCallStmt = (Stmt)callSite;
                final boolean isReflectiveCallSite = callSite != null && interproceduralCFG().isReflectiveCallSite(callSite);
                final ReturnStmt returnStmt = (exitStmt instanceof ReturnStmt) ? (ReturnStmt)exitStmt : null;
                final Local paramLocals[] = (Local[])callee.getActiveBody().getParameterLocals().toArray(new Local[0]);
                final Aliasing aliasing = manager.getAliasing();
                if(aliasing == null)
                {
                    return KillAll.v();
                } else
                {
                    final Local thisLocal = callee.isStatic() ? null : callee.getActiveBody().getThisLocal();
                    return new SolverReturnFlowFunction() {

                        public Set computeTargets(Abstraction source, Abstraction d1, Collection callerD1s)
                        {
                            Set res = computeTargetsInternal(source, callerD1s);
                            return notifyOutFlowHandlers(exitStmt, d1, source, res, soot.jimple.infoflow.handlers.TaintPropagationHandler.FlowFunctionType.ReturnFlowFunction);
                        }

                        private Set computeTargetsInternal(Abstraction source, Collection callerD1s)
                        {
                            if(manager.getConfig().getStopAfterFirstFlow() && !results.isEmpty())
                                return null;
                            if(source == getZeroValue())
                                return null;
                            if(taintPropagationHandler != null)
                                taintPropagationHandler.notifyFlowIn(exitStmt, source, manager, soot.jimple.infoflow.handlers.TaintPropagationHandler.FlowFunctionType.ReturnFlowFunction);
                            boolean callerD1sConditional = false;
                            Abstraction newSource = callerD1s.iterator();
                            do
                            {
                                if(!newSource.hasNext())
                                    break;
                                Abstraction d1 = (Abstraction)newSource.next();
                                if(!d1.getAccessPath().isEmpty())
                                    continue;
                                callerD1sConditional = true;
                                break;
                            } while(true);
                            newSource = source;
                            if(!source.isAbstractionActive() && callSite != null && (callSite == source.getActivationUnit() || isCallSiteActivatingTaint(callSite, source.getActivationUnit())))
                                newSource = source.getActiveCopy();
                            if(!newSource.isAbstractionActive() && newSource.getActivationUnit() != null && interproceduralCFG().getMethodOf(newSource.getActivationUnit()) == callee)
                                return null;
                            ByReferenceBoolean killAll = new ByReferenceBoolean();
                            Set res = propagationRules.applyReturnFlowFunction(callerD1s, newSource, (Stmt)exitStmt, (Stmt)retSite, (Stmt)callSite, killAll);
                            if(killAll.value)
                                return null;
                            if(res == null)
                                res = new HashSet();
                            if(callSite == null)
                                return null;
                            if(aliasing.getAliasingStrategy().isLazyAnalysis() && Aliasing.canHaveAliases(newSource.getAccessPath()))
                                res.add(newSource);
                            if(!newSource.getAccessPath().isStaticFieldRef() && !callee.isStaticInitializer())
                            {
                                if(returnStmt != null && (callSite instanceof DefinitionStmt))
                                {
                                    Value retLocal = returnStmt.getOp();
                                    DefinitionStmt defnStmt = (DefinitionStmt)callSite;
                                    Value leftOp = defnStmt.getLeftOp();
                                    if(aliasing.mayAlias(retLocal, newSource.getAccessPath().getPlainValue()) && !isExceptionHandler(retSite))
                                    {
                                        AccessPath ap = manager.getAccessPathFactory().copyWithNewValue(newSource.getAccessPath(), leftOp);
                                        Abstraction abs = newSource.deriveNewAbstraction(ap, (Stmt)exitStmt);
                                        if(abs != null)
                                        {
                                            res.add(abs);
                                            if(aliasing.getAliasingStrategy().requiresAnalysisOnReturn())
                                            {
                                                Abstraction d1;
                                                for(Iterator iterator2 = callerD1s.iterator(); iterator2.hasNext(); aliasing.computeAliases(d1, iCallStmt, leftOp, res, (SootMethod)interproceduralCFG().getMethodOf(callSite), abs))
                                                    d1 = (Abstraction)iterator2.next();

                                            }
                                        }
                                    }
                                }
                                Value sourceBase = newSource.getAccessPath().getPlainValue();
                                boolean parameterAliases = false;
                                Value originalCallArg = null;
                                for(int i = 0; i < callee.getParameterCount(); i++)
                                {
                                    if((callSite instanceof DefinitionStmt) && !isExceptionHandler(retSite))
                                    {
                                        DefinitionStmt defnStmt = (DefinitionStmt)callSite;
                                        Value leftOp = defnStmt.getLeftOp();
                                        originalCallArg = defnStmt.getInvokeExpr().getArg(i);
                                        if(originalCallArg == leftOp)
                                            continue;
                                    }
                                    if(!aliasing.mayAlias(paramLocals[i], sourceBase))
                                        continue;
                                    parameterAliases = true;
                                    originalCallArg = iCallStmt.getInvokeExpr().getArg(isReflectiveCallSite ? 1 : i);
                                    if(!AccessPath.canContainValue(originalCallArg) || !isReflectiveCallSite && !manager.getTypeUtils().checkCast(source.getAccessPath(), originalCallArg.getType()) || (source.getAccessPath().getBaseType() instanceof PrimType) || TypeUtils.isStringType(source.getAccessPath().getBaseType()) && !source.getAccessPath().getCanHaveImmutableAliases() || !source.getAccessPath().getTaintSubFields() || interproceduralCFG().methodWritesValue(callee, paramLocals[i]))
                                        continue;
                                    AccessPath ap = manager.getAccessPathFactory().copyWithNewValue(newSource.getAccessPath(), originalCallArg, isReflectiveCallSite ? null : newSource.getAccessPath().getBaseType(), false);
                                    Abstraction abs = newSource.deriveNewAbstraction(ap, (Stmt)exitStmt);
                                    if(abs != null)
                                        res.add(abs);
                                }

                                boolean thisAliases = false;
                                if((callSite instanceof DefinitionStmt) && !isExceptionHandler(retSite))
                                {
                                    DefinitionStmt defnStmt = (DefinitionStmt)callSite;
                                    Value leftOp = defnStmt.getLeftOp();
                                    if(thisLocal == leftOp)
                                        thisAliases = true;
                                }
                                if(!parameterAliases && !thisAliases && source.getAccessPath().getTaintSubFields() && (iCallStmt.getInvokeExpr() instanceof InstanceInvokeExpr) && aliasing.mayAlias(thisLocal, sourceBase) && manager.getTypeUtils().checkCast(source.getAccessPath(), thisLocal.getType()))
                                {
                                    InstanceInvokeExpr iIExpr = (InstanceInvokeExpr)iCallStmt.getInvokeExpr();
                                    Value callerBaseLocal = interproceduralCFG().isReflectiveCallSite(iIExpr) ? iIExpr.getArg(0) : iIExpr.getBase();
                                    AccessPath ap = manager.getAccessPathFactory().copyWithNewValue(newSource.getAccessPath(), callerBaseLocal, isReflectiveCallSite ? null : newSource.getAccessPath().getBaseType(), false);
                                    Abstraction abs = newSource.deriveNewAbstraction(ap, (Stmt)exitStmt);
                                    if(abs != null)
                                        res.add(abs);
                                }
                            }
                            Iterator iterator = res.iterator();
                            do
                            {
                                if(!iterator.hasNext())
                                    break;
                                Abstraction abs = (Abstraction)iterator.next();
                                if(abs.isImplicit() && !callerD1sConditional || aliasing.getAliasingStrategy().requiresAnalysisOnReturn())
                                {
                                    Abstraction d1;
                                    for(Iterator iterator1 = callerD1s.iterator(); iterator1.hasNext(); aliasing.computeAliases(d1, iCallStmt, null, res, (SootMethod)interproceduralCFG().getMethodOf(callSite), abs))
                                        d1 = (Abstraction)iterator1.next();

                                }
                                if(abs != newSource)
                                    abs.setCorrespondingCallSite(iCallStmt);
                            } while(true);
                            return res;
                        }

                        final Unit val$exitStmt;
                        final Unit val$callSite;
                        final SootMethod val$callee;
                        final Unit val$retSite;
                        final Aliasing val$aliasing;
                        final ReturnStmt val$returnStmt;
                        final Stmt val$iCallStmt;
                        final Local val$paramLocals[];
                        final boolean val$isReflectiveCallSite;
                        final Local val$thisLocal;
                        final _cls1 this$1;

                    
                    {
                        this.this$1 = _cls1.this;
                        exitStmt = unit;
                        callSite = unit1;
                        callee = sootmethod;
                        retSite = unit2;
                        aliasing = aliasing1;
                        returnStmt = returnstmt;
                        iCallStmt = stmt;
                        paramLocals = alocal;
                        isReflectiveCallSite = flag;
                        thisLocal = local;
                        super();
                    }
                    }
;
                }
            }

            public FlowFunction getCallToReturnFlowFunction(final Unit call, Unit returnSite)
            {
                if(!(call instanceof Stmt))
                    return KillAll.v();
                final Stmt iCallStmt = (Stmt)call;
                final InvokeExpr invExpr = iCallStmt.getInvokeExpr();
                final Aliasing aliasing = manager.getAliasing();
                if(aliasing == null)
                    return KillAll.v();
                final Value callArgs[] = new Value[invExpr.getArgCount()];
                for(int i = 0; i < invExpr.getArgCount(); i++)
                    callArgs[i] = invExpr.getArg(i);

                final boolean isSink = manager.getSourceSinkManager() == null ? false : manager.getSourceSinkManager().getSinkInfo(iCallStmt, manager, null) != null;
                final boolean isSource = manager.getSourceSinkManager() == null ? false : manager.getSourceSinkManager().getSourceInfo(iCallStmt, manager) != null;
                final SootMethod callee = invExpr.getMethod();
                final boolean hasValidCallees = hasValidCallees(call);
                return new SolverCallToReturnFlowFunction() {

                    public Set computeTargets(Abstraction d1, Abstraction source)
                    {
                        Set res = computeTargetsInternal(d1, source);
                        return notifyOutFlowHandlers(call, d1, source, res, soot.jimple.infoflow.handlers.TaintPropagationHandler.FlowFunctionType.CallToReturnFlowFunction);
                    }

                    private Set computeTargetsInternal(Abstraction d1, Abstraction source)
                    {
                        Abstraction newSource;
                        Set res;
                        boolean passOn;
label0:
                        {
                            if(manager.getConfig().getStopAfterFirstFlow() && !results.isEmpty())
                                return null;
                            if(taintPropagationHandler != null)
                                taintPropagationHandler.notifyFlowIn(call, source, manager, soot.jimple.infoflow.handlers.TaintPropagationHandler.FlowFunctionType.CallToReturnFlowFunction);
                            if(!source.isAbstractionActive() && (call == source.getActivationUnit() || isCallSiteActivatingTaint(call, source.getActivationUnit())))
                                newSource = source.getActiveCopy();
                            else
                                newSource = source;
                            ByReferenceBoolean killSource = new ByReferenceBoolean();
                            ByReferenceBoolean killAll = new ByReferenceBoolean();
                            res = propagationRules.applyCallToReturnFlowFunction(d1, newSource, iCallStmt, killSource, killAll, true);
                            if(killAll.value)
                                return null;
                            passOn = !killSource.value;
                            if(source == getZeroValue())
                                return res != null && !res.isEmpty() ? res : Collections.emptySet();
                            if(res == null)
                                res = new HashSet();
                            if(newSource.getTopPostdominator() != null && newSource.getTopPostdominator().getUnit() == null)
                                return Collections.singleton(newSource);
                            if(newSource.getAccessPath().isStaticFieldRef())
                                passOn = false;
                            if(!passOn || !(invExpr instanceof InstanceInvokeExpr) || !manager.getConfig().getInspectSources() && isSource || !manager.getConfig().getInspectSinks() && isSink || !newSource.getAccessPath().isInstanceFieldRef() || !hasValidCallees && (taintWrapper == null || !taintWrapper.isExclusive(iCallStmt, newSource)))
                                break label0;
                            Collection callees = interproceduralCFG().getCalleesOfCallAt(call);
                            boolean allCalleesRead = !callees.isEmpty();
                            Iterator iterator1 = callees.iterator();
label1:
                            do
                            {
                                SootMethod callee;
label2:
                                {
                                    if(!iterator1.hasNext())
                                        break label1;
                                    callee = (SootMethod)iterator1.next();
                                    if(!callee.isConcrete() || !callee.hasActiveBody())
                                        break label2;
                                    Set calleeAPs = mapAccessPathToCallee(callee, invExpr, null, null, source.getAccessPath());
                                    if(calleeAPs == null)
                                        break label2;
                                    Iterator iterator2 = calleeAPs.iterator();
                                    AccessPath ap;
                                    do
                                    {
                                        if(!iterator2.hasNext())
                                            break label2;
                                        ap = (AccessPath)iterator2.next();
                                    } while(ap == null || interproceduralCFG().methodReadsValue(callee, ap.getPlainValue()));
                                    allCalleesRead = false;
                                    break label1;
                                }
                                if(!isExcluded(callee))
                                    continue;
                                allCalleesRead = false;
                                break;
                            } while(true);
                            if(allCalleesRead)
                            {
                                if(aliasing.mayAlias(((InstanceInvokeExpr)invExpr).getBase(), newSource.getAccessPath().getPlainValue()))
                                    passOn = false;
                                if(passOn)
                                {
                                    int i = 0;
                                    do
                                    {
                                        if(i >= callArgs.length)
                                            break;
                                        if(aliasing.mayAlias(callArgs[i], newSource.getAccessPath().getPlainValue()))
                                        {
                                            passOn = false;
                                            break;
                                        }
                                        i++;
                                    } while(true);
                                }
                                if(newSource.getAccessPath().isStaticFieldRef())
                                    passOn = false;
                            }
                        }
                        if(source.getAccessPath().isStaticFieldRef() && !interproceduralCFG().isStaticFieldUsed(callee, source.getAccessPath().getFirstField()))
                            passOn = true;
                        passOn |= source.getTopPostdominator() != null || source.getAccessPath().isEmpty();
                        if(passOn && newSource != getZeroValue())
                            res.add(newSource);
                        if(callee.isNative())
                        {
                            Value avalue[] = callArgs;
                            int j = avalue.length;
                            int k = 0;
                            do
                            {
                                if(k >= j)
                                    break;
                                Value callVal = avalue[k];
                                if(callVal == newSource.getAccessPath().getPlainValue())
                                {
                                    Set nativeAbs = ncHandler.getTaintedValues(iCallStmt, newSource, callArgs);
                                    if(nativeAbs != null)
                                    {
                                        res.addAll(nativeAbs);
                                        Iterator iterator3 = nativeAbs.iterator();
                                        do
                                        {
                                            if(!iterator3.hasNext())
                                                break;
                                            Abstraction abs = (Abstraction)iterator3.next();
                                            if(abs.getAccessPath().isStaticFieldRef() || aliasing.canHaveAliases(iCallStmt, abs.getAccessPath().getCompleteValue(), abs))
                                                aliasing.computeAliases(d1, iCallStmt, abs.getAccessPath().getPlainValue(), res, (SootMethod)interproceduralCFG().getMethodOf(call), abs);
                                        } while(true);
                                    }
                                    break;
                                }
                                k++;
                            } while(true);
                        }
                        Iterator iterator = res.iterator();
                        do
                        {
                            if(!iterator.hasNext())
                                break;
                            Abstraction abs = (Abstraction)iterator.next();
                            if(abs != newSource)
                                abs.setCorrespondingCallSite(iCallStmt);
                        } while(true);
                        return res;
                    }

                    final Unit val$call;
                    final Stmt val$iCallStmt;
                    final InvokeExpr val$invExpr;
                    final boolean val$isSource;
                    final boolean val$isSink;
                    final boolean val$hasValidCallees;
                    final Aliasing val$aliasing;
                    final Value val$callArgs[];
                    final SootMethod val$callee;
                    final _cls1 this$1;

                    
                    {
                        this.this$1 = _cls1.this;
                        call = unit;
                        iCallStmt = stmt;
                        invExpr = invokeexpr;
                        isSource = flag;
                        isSink = flag1;
                        hasValidCallees = flag2;
                        aliasing = aliasing1;
                        callArgs = avalue;
                        callee = sootmethod;
                        super();
                    }
                }
;
            }

            private Set mapAccessPathToCallee(SootMethod callee, InvokeExpr ie, Value paramLocals[], Local thisLocal, AccessPath ap)
            {
                if(ap.isEmpty())
                    return null;
                boolean isExecutorExecute = interproceduralCFG().isExecutorExecute(ie, callee);
                Set res = null;
                Aliasing aliasing = manager.getAliasing();
                if(aliasing == null)
                    return null;
                if(aliasing.getAliasingStrategy().isLazyAnalysis() && Aliasing.canHaveAliases(ap))
                {
                    res = new HashSet();
                    res.add(ap);
                }
                Value baseLocal = null;
                if(!isExecutorExecute && !ap.isStaticFieldRef() && !callee.isStatic())
                    if(interproceduralCFG().isReflectiveCallSite(ie))
                    {
                        baseLocal = ie.getArg(0);
                    } else
                    {
                        if(!$assertionsDisabled && !(ie instanceof InstanceInvokeExpr))
                            throw new AssertionError();
                        InstanceInvokeExpr vie = (InstanceInvokeExpr)ie;
                        baseLocal = vie.getBase();
                    }
                if(baseLocal != null && aliasing.mayAlias(baseLocal, ap.getPlainValue()) && manager.getTypeUtils().hasCompatibleTypesForCall(ap, callee.getDeclaringClass()))
                {
                    if(res == null)
                        res = new HashSet();
                    if(thisLocal == null)
                        thisLocal = callee.getActiveBody().getThisLocal();
                    res.add(manager.getAccessPathFactory().copyWithNewValue(ap, thisLocal));
                }
                if(isExecutorExecute)
                {
                    if(aliasing.mayAlias(ie.getArg(0), ap.getPlainValue()))
                    {
                        if(res == null)
                            res = new HashSet();
                        res.add(manager.getAccessPathFactory().copyWithNewValue(ap, callee.getActiveBody().getThisLocal()));
                    }
                } else
                if(callee.getParameterCount() > 0)
                {
                    boolean isReflectiveCallSite = interproceduralCFG().isReflectiveCallSite(ie);
label0:
                    for(int i = isReflectiveCallSite ? 1 : 0; i < ie.getArgCount(); i++)
                    {
                        if(!aliasing.mayAlias(ie.getArg(i), ap.getPlainValue()))
                            continue;
                        if(res == null)
                            res = new HashSet();
                        if(paramLocals == null)
                            paramLocals = (Value[])callee.getActiveBody().getParameterLocals().toArray(new Local[callee.getParameterCount()]);
                        if(isReflectiveCallSite)
                        {
                            int j = 0;
                            do
                            {
                                if(j >= paramLocals.length)
                                    continue label0;
                                AccessPath newAP = manager.getAccessPathFactory().copyWithNewValue(ap, paramLocals[j], null, false);
                                if(newAP != null)
                                    res.add(newAP);
                                j++;
                            } while(true);
                        }
                        AccessPath newAP = manager.getAccessPathFactory().copyWithNewValue(ap, paramLocals[i]);
                        if(newAP != null)
                            res.add(newAP);
                    }

                }
                return res;
            }

            public volatile FlowFunction getCallToReturnFlowFunction(Object obj, Object obj1)
            {
                return getCallToReturnFlowFunction((Unit)obj, (Unit)obj1);
            }

            public volatile FlowFunction getReturnFlowFunction(Object obj, Object obj1, Object obj2, Object obj3)
            {
                return getReturnFlowFunction((Unit)obj, (SootMethod)obj1, (Unit)obj2, (Unit)obj3);
            }

            public volatile FlowFunction getCallFlowFunction(Object obj, Object obj1)
            {
                return getCallFlowFunction((Unit)obj, (SootMethod)obj1);
            }

            public volatile FlowFunction getNormalFlowFunction(Object obj, Object obj1)
            {
                return getNormalFlowFunction((Unit)obj, (Unit)obj1);
            }

            static final boolean $assertionsDisabled = !soot/jimple/infoflow/problems/InfoflowProblem.desiredAssertionStatus();
            final InfoflowProblem this$0;




            
            {
                this.this$0 = InfoflowProblem.this;
                super();
            }
        }
;
    }

    public boolean autoAddZero()
    {
        return false;
    }

    public TaintPropagationResults getResults()
    {
        return results;
    }

    public PropagationRuleManager getPropagationRules()
    {
        return propagationRules;
    }

    private final PropagationRuleManager propagationRules;
    protected final TaintPropagationResults results;

}
