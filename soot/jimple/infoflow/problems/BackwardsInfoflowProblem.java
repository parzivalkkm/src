// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BackwardsInfoflowProblem.java

package soot.jimple.infoflow.problems;

import heros.FlowFunction;
import heros.FlowFunctions;
import heros.flowfunc.Identity;
import heros.flowfunc.KillAll;
import heros.solver.PathEdge;
import java.util.*;
import soot.*;
import soot.jimple.*;
import soot.jimple.infoflow.InfoflowConfiguration;
import soot.jimple.infoflow.InfoflowManager;
import soot.jimple.infoflow.aliasing.Aliasing;
import soot.jimple.infoflow.collect.MutableTwoElementSet;
import soot.jimple.infoflow.data.*;
import soot.jimple.infoflow.globalTaints.GlobalTaintManager;
import soot.jimple.infoflow.handlers.TaintPropagationHandler;
import soot.jimple.infoflow.solver.IInfoflowSolver;
import soot.jimple.infoflow.solver.cfg.IInfoflowCFG;
import soot.jimple.infoflow.solver.functions.*;
import soot.jimple.infoflow.sourcesSinks.manager.ISourceSinkManager;
import soot.jimple.infoflow.taintWrappers.ITaintPropagationWrapper;
import soot.jimple.infoflow.util.BaseSelector;
import soot.jimple.infoflow.util.TypeUtils;

// Referenced classes of package soot.jimple.infoflow.problems:
//            AbstractInfoflowProblem

public class BackwardsInfoflowProblem extends AbstractInfoflowProblem
{

    public void setTaintWrapper(ITaintPropagationWrapper wrapper)
    {
        taintWrapper = wrapper;
    }

    public BackwardsInfoflowProblem(InfoflowManager manager)
    {
        super(manager);
    }

    public FlowFunctions createFlowFunctionsFactory()
    {
        return new FlowFunctions() {

            private Abstraction checkAbstraction(Abstraction abs)
            {
                if(abs == null)
                    return null;
                if(!abs.getAccessPath().isStaticFieldRef())
                {
                    if(abs.getAccessPath().getBaseType() instanceof PrimType)
                        return null;
                } else
                if(abs.getAccessPath().getFirstFieldType() instanceof PrimType)
                    return null;
                return abs;
            }

            private Set computeAliases(DefinitionStmt defStmt, Value leftValue, Abstraction d1, Abstraction source)
            {
                if(!$assertionsDisabled && source.getAccessPath().isEmpty())
                    throw new AssertionError();
                if(source == getZeroValue())
                    return null;
                Set res = new MutableTwoElementSet();
                boolean leftSideMatches = Aliasing.baseMatches(leftValue, source);
                if(!leftSideMatches)
                {
                    res.add(source);
                } else
                {
                    Unit u;
                    for(Iterator iterator = interproceduralCFG().getPredsOf(defStmt).iterator(); iterator.hasNext(); manager.getForwardSolver().processEdge(new PathEdge(d1, u, source)))
                        u = (Unit)iterator.next();

                }
                if(defStmt instanceof IdentityStmt)
                {
                    res.add(source);
                    return res;
                }
                if(!(defStmt instanceof AssignStmt))
                    return res;
                Value rightValue = BaseSelector.selectBase(defStmt.getRightOp(), false);
                if(leftSideMatches && !(rightValue instanceof Local) && !(rightValue instanceof FieldRef))
                {
                    res.add(source);
                    return res;
                }
                if(rightValue instanceof Constant)
                    return res;
                if(defStmt.getRightOp() instanceof NewArrayExpr)
                    return res;
                if(defStmt.getRightOp() instanceof BinopExpr)
                    return res;
                if(defStmt.getRightOp() instanceof UnopExpr)
                    return res;
                boolean aliasOverwritten = Aliasing.baseMatchesStrict(rightValue, source) && (rightValue.getType() instanceof RefType) && !source.dependsOnCutAP();
                if(!aliasOverwritten && !(rightValue.getType() instanceof PrimType))
                {
                    Abstraction newLeftAbs = null;
                    if(rightValue instanceof InstanceFieldRef)
                    {
                        InstanceFieldRef ref = (InstanceFieldRef)rightValue;
                        if(source.getAccessPath().isInstanceFieldRef() && ref.getBase() == source.getAccessPath().getPlainValue() && source.getAccessPath().firstFieldMatches(ref.getField()))
                        {
                            AccessPath ap = manager.getAccessPathFactory().copyWithNewValue(source.getAccessPath(), leftValue, source.getAccessPath().getFirstFieldType(), true);
                            newLeftAbs = checkAbstraction(source.deriveNewAbstraction(ap, defStmt));
                        }
                    } else
                    if(manager.getConfig().getStaticFieldTrackingMode() != soot.jimple.infoflow.InfoflowConfiguration.StaticFieldTrackingMode.None && (rightValue instanceof StaticFieldRef))
                    {
                        StaticFieldRef ref = (StaticFieldRef)rightValue;
                        if(source.getAccessPath().isStaticFieldRef() && source.getAccessPath().firstFieldMatches(ref.getField()))
                        {
                            AccessPath ap = manager.getAccessPathFactory().copyWithNewValue(source.getAccessPath(), leftValue, source.getAccessPath().getBaseType(), true);
                            newLeftAbs = checkAbstraction(source.deriveNewAbstraction(ap, defStmt));
                        }
                    } else
                    if(rightValue == source.getAccessPath().getPlainValue())
                    {
                        Type newType = source.getAccessPath().getBaseType();
                        if(leftValue instanceof ArrayRef)
                        {
                            ArrayRef arrayRef = (ArrayRef)leftValue;
                            newType = TypeUtils.buildArrayOrAddDimension(newType, arrayRef.getType().getArrayType());
                        } else
                        if(defStmt.getRightOp() instanceof ArrayRef)
                        {
                            if(newType instanceof ArrayType)
                                newType = ((ArrayType)newType).getElementType();
                            else
                                newType = null;
                        } else
                        if(!manager.getTypeUtils().checkCast(source.getAccessPath(), leftValue.getType()))
                            return null;
                        if(defStmt.getRightOp() instanceof CastExpr)
                        {
                            CastExpr ce = (CastExpr)defStmt.getRightOp();
                            if(!manager.getHierarchy().canStoreType(newType, ce.getCastType()))
                                newType = ce.getCastType();
                        } else
                        {
                            if(defStmt.getRightOp() instanceof LengthExpr)
                                return res;
                            if(defStmt.getRightOp() instanceof InstanceOfExpr)
                                return res;
                        }
                        AccessPath ap = manager.getAccessPathFactory().copyWithNewValue(source.getAccessPath(), leftValue, newType, false);
                        newLeftAbs = checkAbstraction(source.deriveNewAbstraction(ap, defStmt));
                    }
                    if(newLeftAbs != null)
                    {
                        if(newLeftAbs.getAccessPath().getLastFieldType() instanceof PrimType)
                            return res;
                        if(!newLeftAbs.getAccessPath().equals(source.getAccessPath()))
                        {
                            res.add(newLeftAbs);
                            Unit u;
                            for(Iterator iterator1 = interproceduralCFG().getPredsOf(defStmt).iterator(); iterator1.hasNext(); manager.getForwardSolver().processEdge(new PathEdge(d1, u, newLeftAbs)))
                                u = (Unit)iterator1.next();

                        }
                    }
                }
                if(((rightValue instanceof Local) || (rightValue instanceof FieldRef)) && !(leftValue.getType() instanceof PrimType))
                {
                    boolean addRightValue = false;
                    boolean cutFirstField = false;
                    Type targetType = null;
                    if(leftValue instanceof InstanceFieldRef)
                    {
                        if(source.getAccessPath().isInstanceFieldRef())
                        {
                            InstanceFieldRef leftRef = (InstanceFieldRef)leftValue;
                            if(leftRef.getBase() == source.getAccessPath().getPlainValue() && source.getAccessPath().firstFieldMatches(leftRef.getField()))
                            {
                                targetType = source.getAccessPath().getFirstFieldType();
                                addRightValue = true;
                                cutFirstField = true;
                            }
                        }
                    } else
                    if((leftValue instanceof Local) && source.getAccessPath().isInstanceFieldRef())
                    {
                        Local base = source.getAccessPath().getPlainValue();
                        if(leftValue == base)
                        {
                            targetType = source.getAccessPath().getBaseType();
                            addRightValue = true;
                        }
                    } else
                    if(leftValue instanceof ArrayRef)
                    {
                        ArrayRef ar = (ArrayRef)leftValue;
                        Local leftBase = (Local)ar.getBase();
                        if(leftBase == source.getAccessPath().getPlainValue())
                        {
                            addRightValue = true;
                            targetType = source.getAccessPath().getBaseType();
                        }
                    } else
                    if(leftValue == source.getAccessPath().getPlainValue())
                    {
                        if(!manager.getTypeUtils().checkCast(source.getAccessPath(), defStmt.getRightOp().getType()))
                            return null;
                        addRightValue = true;
                        targetType = source.getAccessPath().getBaseType();
                    }
                    if(addRightValue)
                    {
                        if(targetType != null)
                            if(defStmt.getRightOp() instanceof ArrayRef)
                            {
                                ArrayRef arrayRef = (ArrayRef)defStmt.getRightOp();
                                targetType = TypeUtils.buildArrayOrAddDimension(targetType, arrayRef.getType().getArrayType());
                            } else
                            if(leftValue instanceof ArrayRef)
                            {
                                if(TypeUtils.isObjectLikeType(targetType))
                                    targetType = rightValue.getType();
                                else
                                if(targetType instanceof ArrayType)
                                    targetType = ((ArrayType)targetType).getElementType();
                                else
                                    targetType = null;
                                if(targetType != null && !manager.getTypeUtils().checkCast(rightValue.getType(), targetType))
                                    addRightValue = false;
                            }
                        if(defStmt.getRightOp() instanceof LengthExpr)
                            targetType = null;
                        if(((targetType instanceof PrimType) || (targetType instanceof ArrayType) && (((ArrayType)targetType).getElementType() instanceof PrimType)) && !source.getAccessPath().isStaticFieldRef() && !source.getAccessPath().isLocal())
                            return null;
                        if(((rightValue.getType() instanceof PrimType) || (rightValue.getType() instanceof ArrayType) && (((ArrayType)rightValue.getType()).getElementType() instanceof PrimType)) && !source.getAccessPath().isStaticFieldRef() && !source.getAccessPath().isLocal())
                            return null;
                        if(addRightValue && !manager.getTypeUtils().checkCast(rightValue.getType(), targetType))
                            addRightValue = false;
                        if(addRightValue && (rightValue instanceof StaticFieldRef) && manager.getConfig().getStaticFieldTrackingMode() == soot.jimple.infoflow.InfoflowConfiguration.StaticFieldTrackingMode.None)
                            addRightValue = false;
                        if(addRightValue)
                        {
                            AccessPath ap = manager.getAccessPathFactory().copyWithNewValue(source.getAccessPath(), rightValue, targetType, cutFirstField);
                            Abstraction newAbs = checkAbstraction(source.deriveNewAbstraction(ap, defStmt));
                            if(newAbs != null && !newAbs.getAccessPath().equals(source.getAccessPath()))
                                if((rightValue instanceof StaticFieldRef) && manager.getConfig().getStaticFieldTrackingMode() == soot.jimple.infoflow.InfoflowConfiguration.StaticFieldTrackingMode.ContextFlowInsensitive)
                                {
                                    manager.getGlobalTaintManager().addToGlobalTaintState(newAbs);
                                } else
                                {
                                    res.add(newAbs);
                                    Unit u;
                                    for(Iterator iterator2 = interproceduralCFG().getPredsOf(defStmt).iterator(); iterator2.hasNext(); manager.getForwardSolver().processEdge(new PathEdge(d1, u, newAbs)))
                                        u = (Unit)iterator2.next();

                                }
                        }
                    }
                }
                return res;
            }

            public FlowFunction getNormalFlowFunction(final Unit src, Unit dest)
            {
                if(src instanceof DefinitionStmt)
                {
                    final DefinitionStmt defStmt = (DefinitionStmt)src;
                    final Value leftValue = BaseSelector.selectBase(defStmt.getLeftOp(), true);
                    final DefinitionStmt destDefStmt = (dest instanceof DefinitionStmt) ? (DefinitionStmt)dest : null;
                    final Value destLeftValue = destDefStmt != null ? BaseSelector.selectBase(destDefStmt.getLeftOp(), true) : null;
                    return new SolverNormalFlowFunction() {

                        public Set computeTargets(Abstraction d1, Abstraction source)
                        {
                            if(source == getZeroValue())
                                return null;
                            if(!$assertionsDisabled && !source.isAbstractionActive() && !manager.getConfig().getFlowSensitiveAliasing())
                                throw new AssertionError();
                            if(taintPropagationHandler != null)
                                taintPropagationHandler.notifyFlowIn(src, source, manager, soot.jimple.infoflow.handlers.TaintPropagationHandler.FlowFunctionType.NormalFlowFunction);
                            Set res = computeAliases(defStmt, leftValue, d1, source);
                            if(destDefStmt != null && res != null && !res.isEmpty() && interproceduralCFG().isExitStmt(destDefStmt))
                            {
                                Abstraction abs;
                                for(Iterator iterator = res.iterator(); iterator.hasNext(); computeAliases(destDefStmt, destLeftValue, d1, abs))
                                    abs = (Abstraction)iterator.next();

                            }
                            return notifyOutFlowHandlers(src, d1, source, res, soot.jimple.infoflow.handlers.TaintPropagationHandler.FlowFunctionType.NormalFlowFunction);
                        }

                        static final boolean $assertionsDisabled = !soot/jimple/infoflow/problems/BackwardsInfoflowProblem.desiredAssertionStatus();
                        final Unit val$src;
                        final DefinitionStmt val$defStmt;
                        final Value val$leftValue;
                        final DefinitionStmt val$destDefStmt;
                        final Value val$destLeftValue;
                        final _cls1 this$1;


                    
                    {
                        this.this$1 = _cls1.this;
                        src = unit;
                        defStmt = definitionstmt;
                        leftValue = value;
                        destDefStmt = definitionstmt1;
                        destLeftValue = value1;
                        super();
                    }
                    }
;
                } else
                {
                    return Identity.v();
                }
            }

            public FlowFunction getCallFlowFunction(final Unit src, final SootMethod dest)
            {
                if(!dest.isConcrete())
                    return KillAll.v();
                final Stmt stmt = (Stmt)src;
                final InvokeExpr ie = stmt == null || !stmt.containsInvokeExpr() ? null : stmt.getInvokeExpr();
                final boolean isReflectiveCallSite = interproceduralCFG().isReflectiveCallSite(ie);
                final Value paramLocals[] = new Value[dest.getParameterCount()];
                for(int i = 0; i < dest.getParameterCount(); i++)
                    paramLocals[i] = dest.getActiveBody().getParameterLocal(i);

                final boolean isSource = manager.getSourceSinkManager() == null ? false : manager.getSourceSinkManager().getSourceInfo((Stmt)src, manager) != null;
                final boolean isSink = manager.getSourceSinkManager() == null ? false : manager.getSourceSinkManager().getSinkInfo(stmt, manager, null) != null;
                final Local thisLocal = dest.isStatic() ? null : dest.getActiveBody().getThisLocal();
                final boolean isExecutorExecute = interproceduralCFG().isExecutorExecute(ie, dest);
                return new SolverCallFlowFunction() {

                    public Set computeTargets(Abstraction d1, Abstraction source)
                    {
                        if(source == getZeroValue())
                            return null;
                        if(!$assertionsDisabled && !source.isAbstractionActive() && !manager.getConfig().getFlowSensitiveAliasing())
                            throw new AssertionError();
                        if(taintPropagationHandler != null)
                            taintPropagationHandler.notifyFlowIn(stmt, source, manager, soot.jimple.infoflow.handlers.TaintPropagationHandler.FlowFunctionType.CallFlowFunction);
                        if(!manager.getConfig().getInspectSources() && isSource)
                            return null;
                        if(!manager.getConfig().getInspectSinks() && isSink)
                            return null;
                        if(isCallSiteActivatingTaint(stmt, source.getActivationUnit()))
                            return null;
                        if(manager.getConfig().getStaticFieldTrackingMode() == soot.jimple.infoflow.InfoflowConfiguration.StaticFieldTrackingMode.None && dest.isStaticInitializer())
                            return null;
                        if(taintWrapper != null && taintWrapper.isExclusive(stmt, source))
                            return null;
                        if(isExcluded(dest))
                            return null;
                        if(manager.getConfig().getStaticFieldTrackingMode() != soot.jimple.infoflow.InfoflowConfiguration.StaticFieldTrackingMode.None && source.getAccessPath().isStaticFieldRef() && !interproceduralCFG().isStaticFieldRead(dest, source.getAccessPath().getFirstField()))
                            return null;
                        Set res = new HashSet();
                        if(src instanceof DefinitionStmt)
                        {
                            DefinitionStmt defnStmt = (DefinitionStmt)src;
                            Value leftOp = defnStmt.getLeftOp();
                            if(leftOp == source.getAccessPath().getPlainValue())
                            {
                                Iterator iterator1 = dest.getActiveBody().getUnits().iterator();
                                do
                                {
                                    if(!iterator1.hasNext())
                                        break;
                                    Unit u = (Unit)iterator1.next();
                                    if(u instanceof ReturnStmt)
                                    {
                                        ReturnStmt rStmt = (ReturnStmt)u;
                                        if(((rStmt.getOp() instanceof Local) || (rStmt.getOp() instanceof FieldRef)) && manager.getTypeUtils().checkCast(source.getAccessPath(), rStmt.getOp().getType()))
                                        {
                                            AccessPath ap = manager.getAccessPathFactory().copyWithNewValue(source.getAccessPath(), rStmt.getOp(), null, false);
                                            Abstraction abs = checkAbstraction(source.deriveNewAbstraction(ap, (Stmt)src));
                                            if(abs != null)
                                                res.add(abs);
                                        }
                                    }
                                } while(true);
                            }
                        }
                        if(manager.getConfig().getStaticFieldTrackingMode() != soot.jimple.infoflow.InfoflowConfiguration.StaticFieldTrackingMode.None && source.getAccessPath().isStaticFieldRef())
                        {
                            Abstraction abs = checkAbstraction(source.deriveNewAbstraction(source.getAccessPath(), stmt));
                            if(abs != null)
                                res.add(abs);
                        }
                        Value sourceBase = source.getAccessPath().getPlainValue();
                        if(!isExecutorExecute && !source.getAccessPath().isStaticFieldRef() && !dest.isStatic())
                        {
                            InstanceInvokeExpr iIExpr = (InstanceInvokeExpr)stmt.getInvokeExpr();
                            Value callBase = isReflectiveCallSite ? iIExpr.getArg(0) : iIExpr.getBase();
                            if(callBase == sourceBase && manager.getTypeUtils().hasCompatibleTypesForCall(source.getAccessPath(), dest.getDeclaringClass()))
                            {
                                boolean param = false;
                                if(!isReflectiveCallSite)
                                {
                                    int i = 0;
                                    do
                                    {
                                        if(i >= dest.getParameterCount())
                                            break;
                                        if(stmt.getInvokeExpr().getArg(i) == sourceBase)
                                        {
                                            param = true;
                                            break;
                                        }
                                        i++;
                                    } while(true);
                                }
                                if(!param)
                                {
                                    AccessPath ap = manager.getAccessPathFactory().copyWithNewValue(source.getAccessPath(), thisLocal);
                                    Abstraction abs = checkAbstraction(source.deriveNewAbstraction(ap, (Stmt)src));
                                    if(abs != null)
                                        res.add(abs);
                                }
                            }
                        }
                        if(isExecutorExecute)
                        {
                            if(ie.getArg(0) == source.getAccessPath().getPlainValue())
                            {
                                AccessPath ap = manager.getAccessPathFactory().copyWithNewValue(source.getAccessPath(), thisLocal);
                                Abstraction abs = checkAbstraction(source.deriveNewAbstraction(ap, stmt));
                                if(abs != null)
                                    res.add(abs);
                            }
                        } else
                        if(ie != null && dest.getParameterCount() > 0)
                        {
                            if(!$assertionsDisabled && dest.getParameterCount() != ie.getArgCount())
                                throw new AssertionError();
label0:
                            for(int i = isReflectiveCallSite ? 1 : 0; i < ie.getArgCount(); i++)
                            {
                                if(ie.getArg(i) != source.getAccessPath().getPlainValue())
                                    continue;
                                if(isReflectiveCallSite)
                                {
                                    int j = 0;
                                    do
                                    {
                                        if(i >= paramLocals.length)
                                            continue label0;
                                        AccessPath ap = manager.getAccessPathFactory().copyWithNewValue(source.getAccessPath(), paramLocals[j], null, false);
                                        Abstraction abs = checkAbstraction(source.deriveNewAbstraction(ap, stmt));
                                        if(abs != null)
                                            res.add(abs);
                                        i++;
                                    } while(true);
                                }
                                AccessPath ap = manager.getAccessPathFactory().copyWithNewValue(source.getAccessPath(), paramLocals[i]);
                                Abstraction abs = checkAbstraction(source.deriveNewAbstraction(ap, stmt));
                                if(abs != null)
                                    res.add(abs);
                            }

                        }
                        if(res != null && !res.isEmpty())
                        {
                            Abstraction d3;
                            for(Iterator iterator = res.iterator(); iterator.hasNext(); manager.getForwardSolver().injectContext(solver, dest, d3, src, source, d1))
                                d3 = (Abstraction)iterator.next();

                        }
                        return notifyOutFlowHandlers(src, d1, source, res, soot.jimple.infoflow.handlers.TaintPropagationHandler.FlowFunctionType.CallFlowFunction);
                    }

                    static final boolean $assertionsDisabled = !soot/jimple/infoflow/problems/BackwardsInfoflowProblem.desiredAssertionStatus();
                    final Stmt val$stmt;
                    final boolean val$isSource;
                    final boolean val$isSink;
                    final SootMethod val$dest;
                    final Unit val$src;
                    final boolean val$isExecutorExecute;
                    final boolean val$isReflectiveCallSite;
                    final Local val$thisLocal;
                    final InvokeExpr val$ie;
                    final Value val$paramLocals[];
                    final _cls1 this$1;


                    
                    {
                        this.this$1 = _cls1.this;
                        stmt = stmt1;
                        isSource = flag;
                        isSink = flag1;
                        dest = sootmethod;
                        src = unit;
                        isExecutorExecute = flag2;
                        isReflectiveCallSite = flag3;
                        thisLocal = local;
                        ie = invokeexpr;
                        paramLocals = avalue;
                        super();
                    }
                }
;
            }

            public FlowFunction getReturnFlowFunction(final Unit callSite, final SootMethod callee, final Unit exitStmt, Unit retSite)
            {
                final Value paramLocals[] = new Value[callee.getParameterCount()];
                for(int i = 0; i < callee.getParameterCount(); i++)
                    paramLocals[i] = callee.getActiveBody().getParameterLocal(i);

                final Stmt stmt = (Stmt)callSite;
                final InvokeExpr ie = stmt == null || !stmt.containsInvokeExpr() ? null : stmt.getInvokeExpr();
                final boolean isReflectiveCallSite = interproceduralCFG().isReflectiveCallSite(ie);
                final Local thisLocal = callee.isStatic() ? null : callee.getActiveBody().getThisLocal();
                final boolean isExecutorExecute = interproceduralCFG().isExecutorExecute(ie, callee);
                return new SolverReturnFlowFunction() {

                    public Set computeTargets(Abstraction source, Abstraction d1, Collection callerD1s)
                    {
                        if(source == getZeroValue())
                            return null;
                        if(!$assertionsDisabled && !source.isAbstractionActive() && !manager.getConfig().getFlowSensitiveAliasing())
                            throw new AssertionError();
                        if(callSite == null)
                            return null;
                        if(taintPropagationHandler != null)
                            taintPropagationHandler.notifyFlowIn(stmt, source, manager, soot.jimple.infoflow.handlers.TaintPropagationHandler.FlowFunctionType.ReturnFlowFunction);
                        if(manager.getConfig().getStaticFieldTrackingMode() != soot.jimple.infoflow.InfoflowConfiguration.StaticFieldTrackingMode.None && source.getAccessPath().isStaticFieldRef())
                        {
                            registerActivationCallSite(callSite, callee, source);
                            return notifyOutFlowHandlers(exitStmt, d1, source, Collections.singleton(source), soot.jimple.infoflow.handlers.TaintPropagationHandler.FlowFunctionType.ReturnFlowFunction);
                        }
                        Value sourceBase = source.getAccessPath().getPlainValue();
                        Set res = new HashSet();
                        if(isExecutorExecute)
                        {
                            if(source.getAccessPath().getPlainValue() == thisLocal)
                            {
                                AccessPath ap = manager.getAccessPathFactory().copyWithNewValue(source.getAccessPath(), ie.getArg(0));
                                Abstraction abs = checkAbstraction(source.deriveNewAbstraction(ap, (Stmt)exitStmt));
                                if(abs != null)
                                {
                                    res.add(abs);
                                    registerActivationCallSite(callSite, callee, abs);
                                }
                            }
                        } else
                        {
                            boolean parameterAliases = false;
                            for(int i = 0; i < paramLocals.length; i++)
                            {
                                if(paramLocals[i] != sourceBase)
                                    continue;
                                parameterAliases = true;
                                if(!(callSite instanceof Stmt))
                                    continue;
                                Value originalCallArg = ie.getArg(isReflectiveCallSite ? 1 : i);
                                if(!AccessPath.canContainValue(originalCallArg) || !isReflectiveCallSite && !manager.getTypeUtils().checkCast(source.getAccessPath(), originalCallArg.getType()) || (source.getAccessPath().getBaseType() instanceof PrimType) || TypeUtils.isStringType(source.getAccessPath().getBaseType()) && !source.getAccessPath().getCanHaveImmutableAliases() || interproceduralCFG().methodWritesValue(callee, paramLocals[i]))
                                    continue;
                                AccessPath ap = manager.getAccessPathFactory().copyWithNewValue(source.getAccessPath(), originalCallArg, isReflectiveCallSite ? null : source.getAccessPath().getBaseType(), false);
                                Abstraction abs = checkAbstraction(source.deriveNewAbstraction(ap, (Stmt)exitStmt));
                                if(abs != null)
                                {
                                    res.add(abs);
                                    registerActivationCallSite(callSite, callee, abs);
                                }
                            }

                            if(!callee.isStatic() && thisLocal == sourceBase && manager.getTypeUtils().hasCompatibleTypesForCall(source.getAccessPath(), callee.getDeclaringClass()) && !parameterAliases && (callSite instanceof Stmt))
                            {
                                Stmt stmt = (Stmt)callSite;
                                if(stmt.getInvokeExpr() instanceof InstanceInvokeExpr)
                                {
                                    InstanceInvokeExpr iIExpr = (InstanceInvokeExpr)stmt.getInvokeExpr();
                                    Value callerBaseLocal = interproceduralCFG().isReflectiveCallSite(iIExpr) ? iIExpr.getArg(0) : iIExpr.getBase();
                                    AccessPath ap = manager.getAccessPathFactory().copyWithNewValue(source.getAccessPath(), callerBaseLocal, isReflectiveCallSite ? null : source.getAccessPath().getBaseType(), false);
                                    Abstraction abs = checkAbstraction(source.deriveNewAbstraction(ap, (Stmt)exitStmt));
                                    if(abs != null)
                                    {
                                        res.add(abs);
                                        registerActivationCallSite(callSite, callee, abs);
                                    }
                                }
                            }
                        }
                        Iterator iterator = res.iterator();
                        do
                        {
                            if(!iterator.hasNext())
                                break;
                            Abstraction abs = (Abstraction)iterator.next();
                            if(abs != source)
                                abs.setCorrespondingCallSite((Stmt)callSite);
                        } while(true);
                        return notifyOutFlowHandlers(exitStmt, d1, source, res, soot.jimple.infoflow.handlers.TaintPropagationHandler.FlowFunctionType.ReturnFlowFunction);
                    }

                    static final boolean $assertionsDisabled = !soot/jimple/infoflow/problems/BackwardsInfoflowProblem.desiredAssertionStatus();
                    final Unit val$callSite;
                    final Stmt val$stmt;
                    final SootMethod val$callee;
                    final Unit val$exitStmt;
                    final boolean val$isExecutorExecute;
                    final Local val$thisLocal;
                    final InvokeExpr val$ie;
                    final Value val$paramLocals[];
                    final boolean val$isReflectiveCallSite;
                    final _cls1 this$1;


                    
                    {
                        this.this$1 = _cls1.this;
                        callSite = unit;
                        stmt = stmt1;
                        callee = sootmethod;
                        exitStmt = unit1;
                        isExecutorExecute = flag;
                        thisLocal = local;
                        ie = invokeexpr;
                        paramLocals = avalue;
                        isReflectiveCallSite = flag1;
                        super();
                    }
                }
;
            }

            public FlowFunction getCallToReturnFlowFunction(final Unit call, Unit returnSite)
            {
                final Stmt iStmt = (Stmt)call;
                InvokeExpr invExpr = iStmt.getInvokeExpr();
                final Value callArgs[] = new Value[iStmt.getInvokeExpr().getArgCount()];
                for(int i = 0; i < iStmt.getInvokeExpr().getArgCount(); i++)
                    callArgs[i] = iStmt.getInvokeExpr().getArg(i);

                final SootMethod callee = invExpr.getMethod();
                final DefinitionStmt defStmt = (iStmt instanceof DefinitionStmt) ? (DefinitionStmt)iStmt : null;
                return new SolverCallToReturnFlowFunction() {

                    public Set computeTargets(Abstraction d1, Abstraction source)
                    {
                        if(source == getZeroValue())
                            return null;
                        if(!$assertionsDisabled && !source.isAbstractionActive() && !manager.getConfig().getFlowSensitiveAliasing())
                            throw new AssertionError();
                        if(taintPropagationHandler != null)
                            taintPropagationHandler.notifyFlowIn(call, source, manager, soot.jimple.infoflow.handlers.TaintPropagationHandler.FlowFunctionType.CallToReturnFlowFunction);
                        if(taintWrapper != null)
                        {
                            Set wrapperAliases = taintWrapper.getAliasesForMethod(iStmt, d1, source);
                            if(wrapperAliases != null && !wrapperAliases.isEmpty())
                            {
                                Set passOnSet = new HashSet(wrapperAliases.size());
                                for(Iterator iterator = wrapperAliases.iterator(); iterator.hasNext();)
                                {
                                    Abstraction abs = (Abstraction)iterator.next();
                                    if(defStmt == null || defStmt.getLeftOp() != abs.getAccessPath().getPlainValue())
                                        passOnSet.add(abs);
                                    Iterator iterator1 = interproceduralCFG().getPredsOf(call).iterator();
                                    while(iterator1.hasNext()) 
                                    {
                                        Unit u = (Unit)iterator1.next();
                                        manager.getForwardSolver().processEdge(new PathEdge(d1, u, abs));
                                    }
                                }

                                return notifyOutFlowHandlers(call, d1, source, passOnSet, soot.jimple.infoflow.handlers.TaintPropagationHandler.FlowFunctionType.CallToReturnFlowFunction);
                            }
                        }
                        boolean mustPropagate = isExcluded(callee);
                        mustPropagate |= interproceduralCFG().getCalleesOfCallAt(call).isEmpty();
                        if(!mustPropagate && manager.getConfig().getStaticFieldTrackingMode() != soot.jimple.infoflow.InfoflowConfiguration.StaticFieldTrackingMode.None && source.getAccessPath().isStaticFieldRef() && interproceduralCFG().isStaticFieldUsed(callee, source.getAccessPath().getFirstField()))
                            return null;
                        if((iStmt instanceof DefinitionStmt) && ((DefinitionStmt)iStmt).getLeftOp() == source.getAccessPath().getPlainValue())
                            return null;
                        if(!mustPropagate && (iStmt.getInvokeExpr() instanceof InstanceInvokeExpr))
                        {
                            InstanceInvokeExpr iinv = (InstanceInvokeExpr)iStmt.getInvokeExpr();
                            if(iinv.getBase() == source.getAccessPath().getPlainValue() && !interproceduralCFG().getCalleesOfCallAt(call).isEmpty())
                                return null;
                        }
                        if(!mustPropagate)
                        {
                            for(int i = 0; i < callArgs.length; i++)
                                if(callArgs[i] == source.getAccessPath().getPlainValue())
                                    return null;

                        }
                        return notifyOutFlowHandlers(call, d1, source, Collections.singleton(source), soot.jimple.infoflow.handlers.TaintPropagationHandler.FlowFunctionType.CallToReturnFlowFunction);
                    }

                    static final boolean $assertionsDisabled = !soot/jimple/infoflow/problems/BackwardsInfoflowProblem.desiredAssertionStatus();
                    final Unit val$call;
                    final Stmt val$iStmt;
                    final DefinitionStmt val$defStmt;
                    final SootMethod val$callee;
                    final Value val$callArgs[];
                    final _cls1 this$1;


                    
                    {
                        this.this$1 = _cls1.this;
                        call = unit;
                        iStmt = stmt;
                        defStmt = definitionstmt;
                        callee = sootmethod;
                        callArgs = avalue;
                        super();
                    }
                }
;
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

            static final boolean $assertionsDisabled = !soot/jimple/infoflow/problems/BackwardsInfoflowProblem.desiredAssertionStatus();
            final BackwardsInfoflowProblem this$0;




            
            {
                this.this$0 = BackwardsInfoflowProblem.this;
                super();
            }
        }
;
    }
}
