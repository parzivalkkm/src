// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IFDSPossibleTypes.java

package soot.jimple.toolkits.ide.exampleproblems;

import heros.*;
import heros.flowfunc.Identity;
import heros.flowfunc.KillAll;
import java.util.*;
import soot.*;
import soot.jimple.*;
import soot.jimple.toolkits.ide.DefaultJimpleIFDSTabulationProblem;
import soot.toolkits.scalar.Pair;

public class IFDSPossibleTypes extends DefaultJimpleIFDSTabulationProblem
{

    public IFDSPossibleTypes(InterproceduralCFG icfg)
    {
        super(icfg);
    }

    public FlowFunctions createFlowFunctionsFactory()
    {
        return new FlowFunctions() {

            public FlowFunction getNormalFlowFunction(Unit src, Unit dest)
            {
                if(src instanceof DefinitionStmt)
                {
                    DefinitionStmt defnStmt = (DefinitionStmt)src;
                    if(defnStmt.containsInvokeExpr())
                        return Identity.v();
                    final Value right = defnStmt.getRightOp();
                    final Value left = defnStmt.getLeftOp();
                    if(right.getType() instanceof PrimType)
                        return Identity.v();
                    if((right instanceof Constant) || (right instanceof NewExpr))
                        return new FlowFunction() {

                            public Set computeTargets(Pair source)
                            {
                                if(source == zeroValue())
                                {
                                    Set res = new LinkedHashSet();
                                    res.add(new Pair(left, right.getType()));
                                    res.add(zeroValue());
                                    return res;
                                }
                                if((source.getO1() instanceof Local) && ((Value)source.getO1()).equivTo(left))
                                    return Collections.emptySet();
                                else
                                    return Collections.singleton(source);
                            }

                            public volatile Set computeTargets(Object obj)
                            {
                                return computeTargets((Pair)obj);
                            }

                            final Value val$left;
                            final Value val$right;
                            final _cls1 this$1;

                    
                    {
                        this.this$1 = _cls1.this;
                        left = value;
                        right = value1;
                        super();
                    }
                        }
;
                    if((right instanceof Ref) || (right instanceof Local))
                        return new FlowFunction() {

                            public Set computeTargets(final Pair source)
                            {
                                Value value = (Value)source.getO1();
                                if((source.getO1() instanceof Local) && ((Value)source.getO1()).equivTo(left))
                                    return Collections.emptySet();
                                if(maybeSameLocation(value, right))
                                    return new LinkedHashSet() {

                                        final Pair val$source;
                                        final _cls2 this$2;

                        
                        {
                            this.this$2 = _cls2.this;
                            source = pair;
                            super();
                            add(new Pair(left, source.getO2()));
                            add(source);
                        }
                                    }
;
                                else
                                    return Collections.singleton(source);
                            }

                            private boolean maybeSameLocation(Value v1, Value v2)
                            {
                                if((!(v1 instanceof InstanceFieldRef) || !(v2 instanceof InstanceFieldRef)) && (!(v1 instanceof ArrayRef) || !(v2 instanceof ArrayRef)))
                                    return v1.equivTo(v2);
                                if((v1 instanceof InstanceFieldRef) && (v2 instanceof InstanceFieldRef))
                                {
                                    InstanceFieldRef ifr1 = (InstanceFieldRef)v1;
                                    InstanceFieldRef ifr2 = (InstanceFieldRef)v2;
                                    if(!ifr1.getField().getName().equals(ifr2.getField().getName()))
                                    {
                                        return false;
                                    } else
                                    {
                                        Local base1 = (Local)ifr1.getBase();
                                        Local base2 = (Local)ifr2.getBase();
                                        PointsToAnalysis pta = Scene.v().getPointsToAnalysis();
                                        PointsToSet pts1 = pta.reachingObjects(base1);
                                        PointsToSet pts2 = pta.reachingObjects(base2);
                                        return pts1.hasNonEmptyIntersection(pts2);
                                    }
                                } else
                                {
                                    ArrayRef ar1 = (ArrayRef)v1;
                                    ArrayRef ar2 = (ArrayRef)v2;
                                    Local base1 = (Local)ar1.getBase();
                                    Local base2 = (Local)ar2.getBase();
                                    PointsToAnalysis pta = Scene.v().getPointsToAnalysis();
                                    PointsToSet pts1 = pta.reachingObjects(base1);
                                    PointsToSet pts2 = pta.reachingObjects(base2);
                                    return pts1.hasNonEmptyIntersection(pts2);
                                }
                            }

                            public volatile Set computeTargets(Object obj)
                            {
                                return computeTargets((Pair)obj);
                            }

                            final Value val$left;
                            final Value val$right;
                            final _cls1 this$1;

                    
                    {
                        this.this$1 = _cls1.this;
                        left = value;
                        right = value1;
                        super();
                    }
                        }
;
                }
                return Identity.v();
            }

            public FlowFunction getCallFlowFunction(Unit src, final SootMethod dest)
            {
                Stmt stmt = (Stmt)src;
                InvokeExpr ie = stmt.getInvokeExpr();
                final List callArgs = ie.getArgs();
                final List paramLocals = new ArrayList();
                for(int i = 0; i < dest.getParameterCount(); i++)
                    paramLocals.add(dest.getActiveBody().getParameterLocal(i));

                return new FlowFunction() {

                    public Set computeTargets(Pair source)
                    {
                        if(!dest.getName().equals("<clinit>") && !dest.getSubSignature().equals("void run()"))
                        {
                            Value value = (Value)source.getO1();
                            int argIndex = callArgs.indexOf(value);
                            if(argIndex > -1)
                                return Collections.singleton(new Pair(paramLocals.get(argIndex), source.getO2()));
                        }
                        return Collections.emptySet();
                    }

                    public volatile Set computeTargets(Object obj)
                    {
                        return computeTargets((Pair)obj);
                    }

                    final SootMethod val$dest;
                    final List val$callArgs;
                    final List val$paramLocals;
                    final _cls1 this$1;

                    
                    {
                        this.this$1 = _cls1.this;
                        dest = sootmethod;
                        callArgs = list;
                        paramLocals = list1;
                        super();
                    }
                }
;
            }

            public FlowFunction getReturnFlowFunction(Unit callSite, SootMethod callee, Unit exitStmt, Unit retSite)
            {
                if(exitStmt instanceof ReturnStmt)
                {
                    ReturnStmt returnStmt = (ReturnStmt)exitStmt;
                    Value op = returnStmt.getOp();
                    if((op instanceof Local) && (callSite instanceof DefinitionStmt))
                    {
                        DefinitionStmt defnStmt = (DefinitionStmt)callSite;
                        Value leftOp = defnStmt.getLeftOp();
                        if(leftOp instanceof Local)
                        {
                            final Local tgtLocal = (Local)leftOp;
                            final Local retLocal = (Local)op;
                            return new FlowFunction() {

                                public Set computeTargets(Pair source)
                                {
                                    if(source.getO1() == retLocal)
                                        return Collections.singleton(new Pair(tgtLocal, source.getO2()));
                                    else
                                        return Collections.emptySet();
                                }

                                public volatile Set computeTargets(Object obj)
                                {
                                    return computeTargets((Pair)obj);
                                }

                                final Local val$retLocal;
                                final Local val$tgtLocal;
                                final _cls1 this$1;

                    
                    {
                        this.this$1 = _cls1.this;
                        retLocal = local;
                        tgtLocal = local1;
                        super();
                    }
                            }
;
                        }
                    }
                }
                return KillAll.v();
            }

            public FlowFunction getCallToReturnFlowFunction(Unit call, Unit returnSite)
            {
                return Identity.v();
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

            final IFDSPossibleTypes this$0;

            
            {
                this.this$0 = IFDSPossibleTypes.this;
                super();
            }
        }
;
    }

    public Map initialSeeds()
    {
        return DefaultSeeds.make(Collections.singleton(Scene.v().getMainMethod().getActiveBody().getUnits().getFirst()), zeroValue());
    }

    public Pair createZeroValue()
    {
        return new Pair(Jimple.v().newLocal("<dummy>", UnknownType.v()), UnknownType.v());
    }

    public volatile Object createZeroValue()
    {
        return createZeroValue();
    }
}
