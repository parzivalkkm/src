// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IFDSLiveVariables.java

package soot.jimple.toolkits.ide.exampleproblems;

import heros.*;
import heros.flowfunc.Identity;
import java.util.*;
import soot.*;
import soot.jimple.*;
import soot.jimple.internal.JimpleLocal;
import soot.jimple.toolkits.ide.DefaultJimpleIFDSTabulationProblem;

public class IFDSLiveVariables extends DefaultJimpleIFDSTabulationProblem
{

    public IFDSLiveVariables(InterproceduralCFG icfg)
    {
        super(icfg);
    }

    public FlowFunctions createFlowFunctionsFactory()
    {
        return new FlowFunctions() {

            public FlowFunction getNormalFlowFunction(Unit curr, Unit succ)
            {
                if(curr.getUseAndDefBoxes().isEmpty())
                {
                    return Identity.v();
                } else
                {
                    final Stmt s = (Stmt)curr;
                    return new FlowFunction() {

                        public Set computeTargets(Value source)
                        {
                            List defs = s.getDefBoxes();
                            if(!defs.isEmpty() && ((ValueBox)defs.get(0)).getValue().equivTo(source))
                                return Collections.emptySet();
                            if(source.equals(zeroValue()))
                            {
                                Set liveVars = new HashSet();
                                Value value;
                                for(Iterator iterator = s.getUseBoxes().iterator(); iterator.hasNext(); liveVars.add(value))
                                {
                                    ValueBox useBox = (ValueBox)iterator.next();
                                    value = useBox.getValue();
                                }

                                return liveVars;
                            } else
                            {
                                return Collections.singleton(source);
                            }
                        }

                        public volatile Set computeTargets(Object obj)
                        {
                            return computeTargets((Value)obj);
                        }

                        final Stmt val$s;
                        final _cls1 this$1;

                    
                    {
                        this.this$1 = _cls1.this;
                        s = stmt;
                        super();
                    }
                    }
;
                }
            }

            public FlowFunction getCallFlowFunction(Unit callStmt, final SootMethod destinationMethod)
            {
                final Stmt s = (Stmt)callStmt;
                return new FlowFunction() {

                    public Set computeTargets(Value source)
                    {
                        if(!s.getDefBoxes().isEmpty())
                        {
                            Value callerSideReturnValue = ((ValueBox)s.getDefBoxes().get(0)).getValue();
                            if(callerSideReturnValue.equivTo(source))
                            {
                                Set calleeSideReturnValues = new HashSet();
                                Iterator iterator = interproceduralCFG().getStartPointsOf(destinationMethod).iterator();
                                do
                                {
                                    if(!iterator.hasNext())
                                        break;
                                    Unit calleeUnit = (Unit)iterator.next();
                                    if(calleeUnit instanceof ReturnStmt)
                                    {
                                        ReturnStmt returnStmt = (ReturnStmt)calleeUnit;
                                        calleeSideReturnValues.add(returnStmt.getOp());
                                    }
                                } while(true);
                                return calleeSideReturnValues;
                            }
                        }
                        return Collections.emptySet();
                    }

                    public volatile Set computeTargets(Object obj)
                    {
                        return computeTargets((Value)obj);
                    }

                    final Stmt val$s;
                    final SootMethod val$destinationMethod;
                    final _cls1 this$1;

                    
                    {
                        this.this$1 = _cls1.this;
                        s = stmt;
                        destinationMethod = sootmethod;
                        super();
                    }
                }
;
            }

            public FlowFunction getReturnFlowFunction(Unit callSite, SootMethod calleeMethod, Unit exitStmt, Unit returnSite)
            {
                Stmt s = (Stmt)callSite;
                InvokeExpr ie = s.getInvokeExpr();
                final List callArgs = ie.getArgs();
                final List paramLocals = new ArrayList();
                for(int i = 0; i < calleeMethod.getParameterCount(); i++)
                    paramLocals.add(calleeMethod.getActiveBody().getParameterLocal(i));

                return new FlowFunction() {

                    public Set computeTargets(Value source)
                    {
                        Set liveParamsAtCallee = new HashSet();
                        for(int i = 0; i < paramLocals.size(); i++)
                            if(((Local)paramLocals.get(i)).equivTo(source))
                                liveParamsAtCallee.add(callArgs.get(i));

                        return liveParamsAtCallee;
                    }

                    public volatile Set computeTargets(Object obj)
                    {
                        return computeTargets((Value)obj);
                    }

                    final List val$paramLocals;
                    final List val$callArgs;
                    final _cls1 this$1;

                    
                    {
                        this.this$1 = _cls1.this;
                        paramLocals = list;
                        callArgs = list1;
                        super();
                    }
                }
;
            }

            public FlowFunction getCallToReturnFlowFunction(Unit callSite, Unit returnSite)
            {
                if(callSite.getUseAndDefBoxes().isEmpty())
                {
                    return Identity.v();
                } else
                {
                    final Stmt s = (Stmt)callSite;
                    return new FlowFunction() {

                        public Set computeTargets(Value source)
                        {
                            List defs = s.getDefBoxes();
                            if(!defs.isEmpty() && ((ValueBox)defs.get(0)).getValue().equivTo(source))
                                return Collections.emptySet();
                            if(source.equals(zeroValue()))
                            {
                                Set liveVars = new HashSet();
                                List args = s.getInvokeExpr().getArgs();
                                Iterator iterator = s.getUseBoxes().iterator();
                                do
                                {
                                    if(!iterator.hasNext())
                                        break;
                                    ValueBox useBox = (ValueBox)iterator.next();
                                    Value value = useBox.getValue();
                                    if(!args.contains(value))
                                        liveVars.add(value);
                                } while(true);
                                return liveVars;
                            } else
                            {
                                return Collections.singleton(source);
                            }
                        }

                        public volatile Set computeTargets(Object obj)
                        {
                            return computeTargets((Value)obj);
                        }

                        final Stmt val$s;
                        final _cls1 this$1;

                    
                    {
                        this.this$1 = _cls1.this;
                        s = stmt;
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

            final IFDSLiveVariables this$0;

            
            {
                this.this$0 = IFDSLiveVariables.this;
                super();
            }
        }
;
    }

    public Map initialSeeds()
    {
        return DefaultSeeds.make(interproceduralCFG().getStartPointsOf(Scene.v().getMainMethod()), zeroValue());
    }

    public Value createZeroValue()
    {
        return new JimpleLocal("<<zero>>", NullType.v());
    }

    public volatile Object createZeroValue()
    {
        return createZeroValue();
    }
}
