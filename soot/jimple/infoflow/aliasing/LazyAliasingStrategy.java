// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LazyAliasingStrategy.java

package soot.jimple.infoflow.aliasing;

import soot.*;
import soot.jimple.infoflow.InfoflowManager;
import soot.jimple.infoflow.data.Abstraction;
import soot.jimple.infoflow.data.AccessPath;
import soot.jimple.infoflow.solver.IInfoflowSolver;

// Referenced classes of package soot.jimple.infoflow.aliasing:
//            AbstractInteractiveAliasStrategy

public class LazyAliasingStrategy extends AbstractInteractiveAliasStrategy
{

    public LazyAliasingStrategy(InfoflowManager manager)
    {
        super(manager);
    }

    public boolean isInteractive()
    {
        return true;
    }

    public boolean mayAlias(AccessPath ap1, AccessPath ap2)
    {
        if(ap1 == ap2 || ap1.equals(ap2))
            return true;
        PointsToSet ptaAP1 = getPointsToSet(ap1);
        PointsToSet ptaAP2 = getPointsToSet(ap2);
        return ptaAP1.hasNonEmptyIntersection(ptaAP2);
    }

    private PointsToSet getPointsToSet(AccessPath accessPath)
    {
        if(accessPath.isLocal())
            return Scene.v().getPointsToAnalysis().reachingObjects(accessPath.getPlainValue());
        if(accessPath.isInstanceFieldRef())
            return Scene.v().getPointsToAnalysis().reachingObjects(accessPath.getPlainValue(), accessPath.getFirstField());
        if(accessPath.isStaticFieldRef())
            return Scene.v().getPointsToAnalysis().reachingObjects(accessPath.getFirstField());
        else
            throw new RuntimeException("Unexepected access path type");
    }

    public void injectCallingContext(Abstraction abstraction, IInfoflowSolver iinfoflowsolver, SootMethod sootmethod, Unit unit, Abstraction abstraction1, Abstraction abstraction2)
    {
    }

    public boolean isFlowSensitive()
    {
        return true;
    }

    public boolean requiresAnalysisOnReturn()
    {
        return false;
    }

    public boolean hasProcessedMethod(SootMethod method)
    {
        return true;
    }

    public boolean isLazyAnalysis()
    {
        return true;
    }

    public IInfoflowSolver getSolver()
    {
        return null;
    }

    public void cleanup()
    {
    }
}
