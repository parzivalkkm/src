// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SummaryGenerationTaintWrapper.java

package soot.jimple.infoflow.methodSummary.generator;

import java.util.*;
import soot.*;
import soot.jimple.*;
import soot.jimple.infoflow.InfoflowConfiguration;
import soot.jimple.infoflow.InfoflowManager;
import soot.jimple.infoflow.data.*;
import soot.jimple.infoflow.methodSummary.data.sourceSink.FlowSource;
import soot.jimple.infoflow.methodSummary.data.summary.*;
import soot.jimple.infoflow.methodSummary.generator.gaps.IGapManager;
import soot.jimple.infoflow.methodSummary.util.AliasUtils;
import soot.jimple.infoflow.solver.cfg.IInfoflowCFG;
import soot.jimple.infoflow.taintWrappers.ITaintPropagationWrapper;
import soot.jimple.toolkits.callgraph.CallGraph;

// Referenced classes of package soot.jimple.infoflow.methodSummary.generator:
//            SummaryGeneratorConfiguration

public class SummaryGenerationTaintWrapper
    implements ITaintPropagationWrapper
{

    public SummaryGenerationTaintWrapper(MethodSummaries summaries, IGapManager gapManager)
    {
        this.summaries = summaries;
        this.gapManager = gapManager;
    }

    public void initialize(InfoflowManager manager)
    {
        this.manager = manager;
    }

    public Set getTaintsForMethod(Stmt stmt, Abstraction d1, Abstraction taintedPath)
    {
        if(!stmt.containsInvokeExpr())
            return Collections.singleton(taintedPath);
        if(!gapManager.needsGapConstruction(stmt, taintedPath, manager.getICFG()))
            return Collections.singleton(taintedPath);
        if(!taintedPath.isAbstractionActive())
            return Collections.singleton(taintedPath);
        if(((SootMethod)manager.getICFG().getMethodOf(stmt)).getDeclaringClass().getName().equals("java.lang.System"))
            return Collections.singleton(taintedPath);
        Set res = getTaintsForHashCodeEquals(stmt, taintedPath);
        if(res != null)
            return res;
        GapDefinition gap = gapManager.getOrCreateGapForCall(summaries, stmt);
        if(gap == null)
            return Collections.singleton(taintedPath);
        res = new HashSet();
        InvokeExpr iexpr = stmt.getInvokeExpr();
        if(iexpr instanceof InstanceInvokeExpr)
        {
            AccessPath ap = manager.getAccessPathFactory().createAccessPath(((InstanceInvokeExpr)stmt.getInvokeExpr()).getBase(), true);
            res.add(getContinuation(taintedPath, ap, gap, stmt));
        }
        Iterator iterator = stmt.getInvokeExpr().getArgs().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Value paramVal = (Value)iterator.next();
            if(AccessPath.canContainValue(paramVal))
            {
                AccessPath ap = manager.getAccessPathFactory().createAccessPath(paramVal, true);
                if(AliasUtils.canAccessPathHaveAliases(ap))
                    res.add(getContinuation(taintedPath, ap, gap, stmt));
            }
        } while(true);
        if(stmt instanceof DefinitionStmt)
        {
            AccessPath ap = manager.getAccessPathFactory().createAccessPath(((DefinitionStmt)stmt).getLeftOp(), true);
            res.add(getContinuation(taintedPath, ap, gap, stmt));
        }
        return res;
    }

    protected Set getTaintsForHashCodeEquals(Stmt stmt, Abstraction taintedPath)
    {
        InvokeExpr iexpr = stmt.getInvokeExpr();
        SummaryGeneratorConfiguration config = (SummaryGeneratorConfiguration)manager.getConfig();
        if((iexpr instanceof InstanceInvokeExpr) && !config.getSummarizeHashCodeEquals())
        {
            SootMethodRef ref = iexpr.getMethodRef();
            InstanceInvokeExpr iiexpr = (InstanceInvokeExpr)iexpr;
            AccessPath ap = taintedPath.getAccessPath();
            Set taints = new HashSet();
            taints.add(taintedPath);
            if(ref.getName().equals("hashCode") && ref.getParameterTypes().isEmpty() && (ref.getReturnType() instanceof IntType) && ap.getPlainValue() == iiexpr.getBase())
            {
                if(stmt instanceof DefinitionStmt)
                {
                    DefinitionStmt defStmt = (DefinitionStmt)stmt;
                    taints.add(taintedPath.deriveNewAbstraction(manager.getAccessPathFactory().createAccessPath(defStmt.getLeftOp(), false), stmt));
                }
                return taints;
            }
            List params = ref.getParameterTypes();
            if(ref.getName().equals("equals") && params.size() == 1 && ((Type)params.get(0)).equals(Scene.v().getObjectType()) && ref.getReturnType() == BooleanType.v())
            {
                if(config.getImplicitFlowMode().trackControlFlowDependencies() && (stmt instanceof DefinitionStmt))
                {
                    DefinitionStmt defStmt = (DefinitionStmt)stmt;
                    taints.add(taintedPath.deriveNewAbstraction(manager.getAccessPathFactory().createAccessPath(defStmt.getLeftOp(), false), stmt));
                }
                return taints;
            }
        }
        return null;
    }

    private Abstraction getContinuation(Abstraction source, AccessPath accessPath, GapDefinition gap, Stmt stmt)
    {
        Abstraction newOutAbs = source.clone().deriveNewAbstraction(accessPath, stmt);
        newOutAbs.setPredecessor(null);
        newOutAbs.setSourceContext(new SourceContext(null, accessPath, stmt, getFlowSource(accessPath, stmt, gap)));
        return newOutAbs;
    }

    private Set getFlowSource(AccessPath accessPath, Stmt stmt, GapDefinition gap)
    {
        Set res = new HashSet();
        if((stmt.getInvokeExpr() instanceof InstanceInvokeExpr) && ((InstanceInvokeExpr)stmt.getInvokeExpr()).getBase() == accessPath.getPlainValue())
            res.add(new FlowSource(SourceSinkType.Field, accessPath.getBaseType().toString(), gap));
        for(int i = 0; i < stmt.getInvokeExpr().getArgCount(); i++)
            if(stmt.getInvokeExpr().getArg(i) == accessPath.getPlainValue())
                res.add(new FlowSource(SourceSinkType.Parameter, i, accessPath.getBaseType().toString(), gap));

        if((stmt instanceof DefinitionStmt) && ((DefinitionStmt)stmt).getLeftOp() == accessPath.getPlainValue())
            res.add(new FlowSource(SourceSinkType.Return, accessPath.getBaseType().toString(), gap));
        return res;
    }

    public boolean isExclusive(Stmt stmt, Abstraction taintedPath)
    {
        return gapManager.needsGapConstruction(stmt, taintedPath, manager.getICFG());
    }

    public boolean supportsCallee(SootMethod method)
    {
        return true;
    }

    public boolean supportsCallee(Stmt callSite)
    {
        Iterator edgeIt = Scene.v().getCallGraph().edgesOutOf(callSite);
        return !edgeIt.hasNext();
    }

    public int getWrapperHits()
    {
        return -1;
    }

    public int getWrapperMisses()
    {
        return -1;
    }

    public Set getAliasesForMethod(Stmt stmt, Abstraction d1, Abstraction taintedPath)
    {
        return null;
    }

    protected InfoflowManager manager;
    protected final MethodSummaries summaries;
    protected final IGapManager gapManager;
}
