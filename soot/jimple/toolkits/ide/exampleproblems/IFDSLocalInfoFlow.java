// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IFDSLocalInfoFlow.java

package soot.jimple.toolkits.ide.exampleproblems;

import heros.*;
import heros.flowfunc.*;
import java.util.*;
import soot.*;
import soot.jimple.*;
import soot.jimple.internal.JimpleLocal;
import soot.jimple.toolkits.ide.DefaultJimpleIFDSTabulationProblem;

public class IFDSLocalInfoFlow extends DefaultJimpleIFDSTabulationProblem
{

    public IFDSLocalInfoFlow(InterproceduralCFG icfg)
    {
        super(icfg);
    }

    public FlowFunctions createFlowFunctionsFactory()
    {
        return new FlowFunctions() {

            public FlowFunction getNormalFlowFunction(Unit src, Unit dest)
            {
                if((src instanceof IdentityStmt) && interproceduralCFG().getMethodOf(src) == Scene.v().getMainMethod())
                {
                    IdentityStmt is = (IdentityStmt)src;
                    Local leftLocal = (Local)is.getLeftOp();
                    Value right = is.getRightOp();
                    if(right instanceof ParameterRef)
                        return new Gen(leftLocal, zeroValue());
                }
                if(src instanceof AssignStmt)
                {
                    AssignStmt assignStmt = (AssignStmt)src;
                    Value right = assignStmt.getRightOp();
                    if(assignStmt.getLeftOp() instanceof Local)
                    {
                        Local leftLocal = (Local)assignStmt.getLeftOp();
                        if(right instanceof Local)
                        {
                            Local rightLocal = (Local)right;
                            return new Transfer(leftLocal, rightLocal);
                        } else
                        {
                            return new Kill(leftLocal);
                        }
                    }
                }
                return Identity.v();
            }

            public FlowFunction getCallFlowFunction(Unit src, final SootMethod dest)
            {
                Stmt s = (Stmt)src;
                InvokeExpr ie = s.getInvokeExpr();
                final List callArgs = ie.getArgs();
                final List paramLocals = new ArrayList();
                for(int i = 0; i < dest.getParameterCount(); i++)
                    paramLocals.add(dest.getActiveBody().getParameterLocal(i));

                return new FlowFunction() {

                    public Set computeTargets(Local source)
                    {
                        if(dest.getName().equals("<clinit>") && dest.getParameterCount() == 0)
                            return Collections.emptySet();
                        Set taintsInCaller = new HashSet();
                        for(int i = 0; i < callArgs.size(); i++)
                            if(((Value)callArgs.get(i)).equivTo(source))
                                taintsInCaller.add(paramLocals.get(i));

                        return taintsInCaller;
                    }

                    public volatile Set computeTargets(Object obj)
                    {
                        return computeTargets((Local)obj);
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

                                public Set computeTargets(Local source)
                                {
                                    if(source == retLocal)
                                        return Collections.singleton(tgtLocal);
                                    else
                                        return Collections.emptySet();
                                }

                                public volatile Set computeTargets(Object obj)
                                {
                                    return computeTargets((Local)obj);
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

            final IFDSLocalInfoFlow this$0;

            
            {
                this.this$0 = IFDSLocalInfoFlow.this;
                super();
            }
        }
;
    }

    public Local createZeroValue()
    {
        return new JimpleLocal("zero", NullType.v());
    }

    public Map initialSeeds()
    {
        return DefaultSeeds.make(Collections.singleton(Scene.v().getMainMethod().getActiveBody().getUnits().getFirst()), zeroValue());
    }

    public volatile Object createZeroValue()
    {
        return createZeroValue();
    }
}
