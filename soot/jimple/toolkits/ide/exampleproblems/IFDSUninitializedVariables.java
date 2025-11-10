// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IFDSUninitializedVariables.java

package soot.jimple.toolkits.ide.exampleproblems;

import heros.*;
import heros.flowfunc.*;
import java.util.*;
import soot.*;
import soot.jimple.*;
import soot.jimple.internal.JimpleLocal;
import soot.jimple.toolkits.ide.DefaultJimpleIFDSTabulationProblem;

public class IFDSUninitializedVariables extends DefaultJimpleIFDSTabulationProblem
{

    public IFDSUninitializedVariables(InterproceduralCFG icfg)
    {
        super(icfg);
    }

    public FlowFunctions createFlowFunctionsFactory()
    {
        return new FlowFunctions() {

            public FlowFunction getNormalFlowFunction(Unit curr, Unit succ)
            {
                final SootMethod m = (SootMethod)interproceduralCFG().getMethodOf(curr);
                if(Scene.v().getEntryPoints().contains(m) && interproceduralCFG().isStartPoint(curr))
                    return new FlowFunction() {

                        public Set computeTargets(Local source)
                        {
                            if(source == zeroValue())
                            {
                                Set res = new LinkedHashSet();
                                res.addAll(m.getActiveBody().getLocals());
                                for(int i = 0; i < m.getParameterCount(); i++)
                                    res.remove(m.getActiveBody().getParameterLocal(i));

                                return res;
                            } else
                            {
                                return Collections.emptySet();
                            }
                        }

                        public volatile Set computeTargets(Object obj)
                        {
                            return computeTargets((Local)obj);
                        }

                        final SootMethod val$m;
                        final _cls1 this$1;

                    
                    {
                        this.this$1 = _cls1.this;
                        m = sootmethod;
                        super();
                    }
                    }
;
                if(curr instanceof DefinitionStmt)
                {
                    final DefinitionStmt definition = (DefinitionStmt)curr;
                    final Value leftOp = definition.getLeftOp();
                    if(leftOp instanceof Local)
                    {
                        final Local leftOpLocal = (Local)leftOp;
                        return new FlowFunction() {

                            public Set computeTargets(Local source)
                            {
                                List useBoxes = definition.getUseBoxes();
                                for(Iterator iterator = useBoxes.iterator(); iterator.hasNext();)
                                {
                                    ValueBox valueBox = (ValueBox)iterator.next();
                                    if(valueBox.getValue().equivTo(source))
                                    {
                                        LinkedHashSet res = new LinkedHashSet();
                                        res.add(source);
                                        res.add(leftOpLocal);
                                        return res;
                                    }
                                }

                                if(leftOp.equivTo(source))
                                    return Collections.emptySet();
                                else
                                    return Collections.singleton(source);
                            }

                            public volatile Set computeTargets(Object obj)
                            {
                                return computeTargets((Local)obj);
                            }

                            final DefinitionStmt val$definition;
                            final Local val$leftOpLocal;
                            final Value val$leftOp;
                            final _cls1 this$1;

                    
                    {
                        this.this$1 = _cls1.this;
                        definition = definitionstmt;
                        leftOpLocal = local;
                        leftOp = value;
                        super();
                    }
                        }
;
                    }
                }
                return Identity.v();
            }

            public FlowFunction getCallFlowFunction(Unit callStmt, final SootMethod destinationMethod)
            {
                Stmt stmt = (Stmt)callStmt;
                InvokeExpr invokeExpr = stmt.getInvokeExpr();
                final List args = invokeExpr.getArgs();
                final List localArguments = new ArrayList();
                Iterator iterator = args.iterator();
                do
                {
                    if(!iterator.hasNext())
                        break;
                    Value value = (Value)iterator.next();
                    if(value instanceof Local)
                        localArguments.add((Local)value);
                } while(true);
                return new FlowFunction() {

                    public Set computeTargets(Local source)
                    {
                        if(destinationMethod.getName().equals("<clinit>") || destinationMethod.getSubSignature().equals("void run()"))
                            return Collections.emptySet();
                        for(Iterator iterator1 = localArguments.iterator(); iterator1.hasNext();)
                        {
                            Local localArgument = (Local)iterator1.next();
                            if(source.equivTo(localArgument))
                                return Collections.singleton(destinationMethod.getActiveBody().getParameterLocal(args.indexOf(localArgument)));
                        }

                        if(source == zeroValue())
                        {
                            Collection locals = destinationMethod.getActiveBody().getLocals();
                            LinkedHashSet uninitializedLocals = new LinkedHashSet(locals);
                            for(int i = 0; i < destinationMethod.getParameterCount(); i++)
                                uninitializedLocals.remove(destinationMethod.getActiveBody().getParameterLocal(i));

                            return uninitializedLocals;
                        } else
                        {
                            return Collections.emptySet();
                        }
                    }

                    public volatile Set computeTargets(Object obj)
                    {
                        return computeTargets((Local)obj);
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

            public FlowFunction getReturnFlowFunction(Unit callSite, SootMethod calleeMethod, Unit exitStmt, Unit returnSite)
            {
                if(callSite instanceof DefinitionStmt)
                {
                    DefinitionStmt definition = (DefinitionStmt)callSite;
                    if(definition.getLeftOp() instanceof Local)
                    {
                        final Local leftOpLocal = (Local)definition.getLeftOp();
                        if(exitStmt instanceof ReturnStmt)
                        {
                            final ReturnStmt returnStmt = (ReturnStmt)exitStmt;
                            return new FlowFunction() {

                                public Set computeTargets(Local source)
                                {
                                    if(returnStmt.getOp().equivTo(source))
                                        return Collections.singleton(leftOpLocal);
                                    else
                                        return Collections.emptySet();
                                }

                                public volatile Set computeTargets(Object obj)
                                {
                                    return computeTargets((Local)obj);
                                }

                                final ReturnStmt val$returnStmt;
                                final Local val$leftOpLocal;
                                final _cls1 this$1;

                    
                    {
                        this.this$1 = _cls1.this;
                        returnStmt = returnstmt;
                        leftOpLocal = local;
                        super();
                    }
                            }
;
                        }
                        if(exitStmt instanceof ThrowStmt)
                            return new FlowFunction() {

                                public Set computeTargets(Local source)
                                {
                                    if(source == zeroValue())
                                        return Collections.singleton(leftOpLocal);
                                    else
                                        return Collections.emptySet();
                                }

                                public volatile Set computeTargets(Object obj)
                                {
                                    return computeTargets((Local)obj);
                                }

                                final Local val$leftOpLocal;
                                final _cls1 this$1;

                    
                    {
                        this.this$1 = _cls1.this;
                        leftOpLocal = local;
                        super();
                    }
                            }
;
                    }
                }
                return KillAll.v();
            }

            public FlowFunction getCallToReturnFlowFunction(Unit callSite, Unit returnSite)
            {
                if(callSite instanceof DefinitionStmt)
                {
                    DefinitionStmt definition = (DefinitionStmt)callSite;
                    if(definition.getLeftOp() instanceof Local)
                    {
                        Local leftOpLocal = (Local)definition.getLeftOp();
                        return new Kill(leftOpLocal);
                    }
                }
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

            final IFDSUninitializedVariables this$0;

            
            {
                this.this$0 = IFDSUninitializedVariables.this;
                super();
            }
        }
;
    }

    public Map initialSeeds()
    {
        return DefaultSeeds.make(Collections.singleton(Scene.v().getMainMethod().getActiveBody().getUnits().getFirst()), zeroValue());
    }

    public Local createZeroValue()
    {
        return new JimpleLocal("<<zero>>", NullType.v());
    }

    public volatile Object createZeroValue()
    {
        return createZeroValue();
    }
}
