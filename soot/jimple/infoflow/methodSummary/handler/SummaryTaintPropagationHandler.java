// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SummaryTaintPropagationHandler.java

package soot.jimple.infoflow.methodSummary.handler;

import java.util.*;
import soot.*;
import soot.jimple.*;
import soot.jimple.infoflow.InfoflowManager;
import soot.jimple.infoflow.data.Abstraction;
import soot.jimple.infoflow.data.AccessPath;
import soot.jimple.infoflow.handlers.TaintPropagationHandler;
import soot.jimple.infoflow.methodSummary.generator.gaps.GapManager;
import soot.jimple.infoflow.methodSummary.generator.gaps.IGapManager;
import soot.jimple.infoflow.solver.cfg.IInfoflowCFG;
import soot.util.ConcurrentHashMultiMap;
import soot.util.MultiMap;

public class SummaryTaintPropagationHandler
    implements TaintPropagationHandler
{

    public SummaryTaintPropagationHandler(String m, String parentClass, IGapManager gapManager)
    {
        excludedMethods = new HashSet();
        method = null;
        followReturnsPastSeeds = false;
        result = new ConcurrentHashMultiMap();
        methodSig = m;
        this.parentClass = parentClass;
        this.gapManager = gapManager;
    }

    public SummaryTaintPropagationHandler(SootMethod m, GapManager gapManager)
    {
        excludedMethods = new HashSet();
        method = null;
        followReturnsPastSeeds = false;
        result = new ConcurrentHashMultiMap();
        method = m;
        methodSig = null;
        parentClass = null;
        this.gapManager = gapManager;
    }

    private boolean isMethodToSummarize(SootMethod currentMethod)
    {
        if(currentMethod == method)
            return true;
        else
            return parentClass != null && currentMethod.getDeclaringClass().getName().equals(parentClass) && currentMethod.getSubSignature().equals(method.getSubSignature());
    }

    public void notifyFlowIn(Unit stmt, Abstraction result, InfoflowManager manager, soot.jimple.infoflow.handlers.TaintPropagationHandler.FlowFunctionType type)
    {
        if(method == null)
            method = Scene.v().getMethod(methodSig);
        IInfoflowCFG cfg = manager.getICFG();
        if(type.equals(soot.jimple.infoflow.handlers.TaintPropagationHandler.FlowFunctionType.ReturnFlowFunction))
        {
            SootMethod m = (SootMethod)cfg.getMethodOf(stmt);
            if(!isMethodToSummarize(m))
                return;
            handleReturnFlow((Stmt)stmt, result, cfg);
        } else
        if(type.equals(soot.jimple.infoflow.handlers.TaintPropagationHandler.FlowFunctionType.CallToReturnFlowFunction))
            handleCallToReturnFlow((Stmt)stmt, result, cfg);
    }

    protected void handleReturnFlow(Stmt stmt, Abstraction abs, IInfoflowCFG cfg)
    {
        if(!abs.isAbstractionActive())
        {
            return;
        } else
        {
            addResult(abs, stmt);
            return;
        }
    }

    private void purgeResults()
    {
        Iterator absIt = result.keySet().iterator();
        do
        {
            if(!absIt.hasNext())
                break;
            Abstraction abs = (Abstraction)absIt.next();
            boolean isGapField = gapManager.isLocalReferencedInGap(abs.getAccessPath().getPlainValue());
            if(isGapField)
                continue;
            boolean isReturned = false;
            Iterator iterator = result.get(abs).iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                Stmt stmt = (Stmt)iterator.next();
                if(!isValueReturnedFromCall(stmt, abs))
                    continue;
                isReturned = true;
                break;
            } while(true);
            if(!isReturned)
                absIt.remove();
        } while(true);
    }

    private boolean isValueReturnedFromCall(Unit stmt, Abstraction abs)
    {
        if(stmt instanceof ReturnStmt)
        {
            ReturnStmt retStmt = (ReturnStmt)stmt;
            if(retStmt.getOp() == abs.getAccessPath().getPlainValue())
                return true;
        }
        if(stmt instanceof ThrowStmt)
        {
            ThrowStmt throwStmt = (ThrowStmt)stmt;
            if(throwStmt.getOp() == abs.getAccessPath().getPlainValue())
                return true;
        }
        for(Iterator iterator = method.getActiveBody().getParameterLocals().iterator(); iterator.hasNext();)
        {
            Value param = (Value)iterator.next();
            if(abs.getAccessPath().getPlainValue() == param)
                return true;
        }

        return !method.isStatic() && abs.getAccessPath().getPlainValue() == method.getActiveBody().getThisLocal();
    }

    protected void handleCallToReturnFlow(Stmt stmt, Abstraction abs, IInfoflowCFG cfg)
    {
        if(gapManager.needsGapConstruction(stmt, abs, cfg))
            addResult(abs, stmt);
    }

    protected void addResult(Abstraction abs, Stmt stmt)
    {
label0:
        {
            if(result.put(abs, stmt))
                break label0;
            Iterator iterator = result.keySet().iterator();
            Abstraction abs2;
            do
            {
                if(!iterator.hasNext())
                    break label0;
                abs2 = (Abstraction)iterator.next();
            } while(!abs.equals(abs2));
            abs2.addNeighbor(abs);
        }
    }

    public Set notifyFlowOut(Unit u, Abstraction d1, Abstraction incoming, Set outgoing, InfoflowManager manager, soot.jimple.infoflow.handlers.TaintPropagationHandler.FlowFunctionType type)
    {
        SootMethod sm = (SootMethod)manager.getICFG().getMethodOf(u);
        if(excludedMethods.contains(sm))
            return Collections.emptySet();
        if(type == soot.jimple.infoflow.handlers.TaintPropagationHandler.FlowFunctionType.ReturnFlowFunction && !followReturnsPastSeeds && sm == method)
            return Collections.emptySet();
        else
            return outgoing;
    }

    public MultiMap getResult()
    {
        purgeResults();
        return result;
    }

    public IGapManager getGapManager()
    {
        return gapManager;
    }

    public void addExcludedMethod(SootMethod excluded)
    {
        excludedMethods.add(excluded);
    }

    public void setFollowReturnsPastSeeds(boolean follow)
    {
        followReturnsPastSeeds = follow;
    }

    private final String methodSig;
    private final String parentClass;
    private final Set excludedMethods;
    private final IGapManager gapManager;
    private SootMethod method;
    private boolean followReturnsPastSeeds;
    private ConcurrentHashMultiMap result;
}
