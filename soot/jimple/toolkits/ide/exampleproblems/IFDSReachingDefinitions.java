// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IFDSReachingDefinitions.java

package soot.jimple.toolkits.ide.exampleproblems;

import heros.*;
import heros.flowfunc.Identity;
import heros.flowfunc.KillAll;
import java.util.*;
import soot.*;
import soot.jimple.*;
import soot.jimple.internal.JimpleLocal;
import soot.jimple.toolkits.ide.DefaultJimpleIFDSTabulationProblem;
import soot.toolkits.scalar.Pair;

public class IFDSReachingDefinitions extends DefaultJimpleIFDSTabulationProblem
{

    public IFDSReachingDefinitions(InterproceduralCFG icfg)
    {
        super(icfg);
    }

    public FlowFunctions createFlowFunctionsFactory()
    {
        return new FlowFunctions() {

            public FlowFunction getNormalFlowFunction(Unit curr, Unit succ)
            {
                if(curr instanceof DefinitionStmt)
                {
                    final DefinitionStmt assignment = (DefinitionStmt)curr;
                    return new FlowFunction() {

                        public Set computeTargets(Pair source)
                        {
                            if(source != zeroValue())
                            {
                                if(((Value)source.getO1()).equivTo(assignment.getLeftOp()))
                                    return Collections.emptySet();
                                else
                                    return Collections.singleton(source);
                            } else
                            {
                                LinkedHashSet res = new LinkedHashSet();
                                res.add(new Pair(assignment.getLeftOp(), Collections.singleton(assignment)));
                                return res;
                            }
                        }

                        public volatile Set computeTargets(Object obj)
                        {
                            return computeTargets((Pair)obj);
                        }

                        final DefinitionStmt val$assignment;
                        final _cls1 this$1;

                    
                    {
                        this.this$1 = _cls1.this;
                        assignment = definitionstmt;
                        super();
                    }
                    }
;
                } else
                {
                    return Identity.v();
                }
            }

            public FlowFunction getCallFlowFunction(Unit callStmt, final SootMethod destinationMethod)
            {
                Stmt stmt = (Stmt)callStmt;
                InvokeExpr invokeExpr = stmt.getInvokeExpr();
                final List args = invokeExpr.getArgs();
                final List localArguments = new ArrayList(args.size());
                for(Iterator iterator = args.iterator(); iterator.hasNext();)
                {
                    Value value = (Value)iterator.next();
                    if(value instanceof Local)
                        localArguments.add((Local)value);
                    else
                        localArguments.add(null);
                }

                return new FlowFunction() {

                    public Set computeTargets(Pair source)
                    {
                        if(!destinationMethod.getName().equals("<clinit>") && !destinationMethod.getSubSignature().equals("void run()") && localArguments.contains(source.getO1()))
                        {
                            int paramIndex = args.indexOf(source.getO1());
                            Pair pair = new Pair(new EquivalentValue(Jimple.v().newParameterRef(destinationMethod.getParameterType(paramIndex), paramIndex)), source.getO2());
                            return Collections.singleton(pair);
                        } else
                        {
                            return Collections.emptySet();
                        }
                    }

                    public volatile Set computeTargets(Object obj)
                    {
                        return computeTargets((Pair)obj);
                    }

                    final SootMethod val$destinationMethod;
                    final List val$localArguments;
                    final List val$args;
                    final _cls1 this$1;

                    
                    {
                        this.this$1 = _cls1.this;
                        destinationMethod = sootmethod;
                        localArguments = list;
                        args = list1;
                        super();
                    }
                }
;
            }

            public FlowFunction getReturnFlowFunction(final Unit callSite, SootMethod calleeMethod, final Unit exitStmt, Unit returnSite)
            {
                if(!(callSite instanceof DefinitionStmt) || (exitStmt instanceof ReturnVoidStmt))
                    return KillAll.v();
                else
                    return new FlowFunction() {

                        public Set computeTargets(Pair source)
                        {
                            if(exitStmt instanceof ReturnStmt)
                            {
                                ReturnStmt returnStmt = (ReturnStmt)exitStmt;
                                if(returnStmt.getOp().equivTo(source.getO1()))
                                {
                                    DefinitionStmt definitionStmt = (DefinitionStmt)callSite;
                                    Pair pair = new Pair(definitionStmt.getLeftOp(), source.getO2());
                                    return Collections.singleton(pair);
                                }
                            }
                            return Collections.emptySet();
                        }

                        public volatile Set computeTargets(Object obj)
                        {
                            return computeTargets((Pair)obj);
                        }

                        final Unit val$exitStmt;
                        final Unit val$callSite;
                        final _cls1 this$1;

                    
                    {
                        this.this$1 = _cls1.this;
                        exitStmt = unit;
                        callSite = unit1;
                        super();
                    }
                    }
;
            }

            public FlowFunction getCallToReturnFlowFunction(Unit callSite, Unit returnSite)
            {
                if(!(callSite instanceof DefinitionStmt))
                {
                    return Identity.v();
                } else
                {
                    final DefinitionStmt definitionStmt = (DefinitionStmt)callSite;
                    return new FlowFunction() {

                        public Set computeTargets(Pair source)
                        {
                            if(((Value)source.getO1()).equivTo(definitionStmt.getLeftOp()))
                                return Collections.emptySet();
                            else
                                return Collections.singleton(source);
                        }

                        public volatile Set computeTargets(Object obj)
                        {
                            return computeTargets((Pair)obj);
                        }

                        final DefinitionStmt val$definitionStmt;
                        final _cls1 this$1;

                    
                    {
                        this.this$1 = _cls1.this;
                        definitionStmt = definitionstmt;
                        super();
                    }
                    }
;
                }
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

            final IFDSReachingDefinitions this$0;

            
            {
                this.this$0 = IFDSReachingDefinitions.this;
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
        return new Pair(new JimpleLocal("<<zero>>", NullType.v()), Collections.emptySet());
    }

    public volatile Object createZeroValue()
    {
        return createZeroValue();
    }
}
