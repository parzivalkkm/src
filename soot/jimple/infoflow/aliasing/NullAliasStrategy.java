// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NullAliasStrategy.java

package soot.jimple.infoflow.aliasing;

import java.util.Set;
import soot.*;
import soot.jimple.Stmt;
import soot.jimple.infoflow.data.Abstraction;
import soot.jimple.infoflow.data.AccessPath;
import soot.jimple.infoflow.solver.IInfoflowSolver;

// Referenced classes of package soot.jimple.infoflow.aliasing:
//            IAliasingStrategy

public class NullAliasStrategy
    implements IAliasingStrategy
{

    public NullAliasStrategy()
    {
    }

    public void computeAliasTaints(Abstraction abstraction, Stmt stmt, Value value, Set set, SootMethod sootmethod, Abstraction abstraction1)
    {
    }

    public boolean isInteractive()
    {
        return false;
    }

    public boolean mayAlias(AccessPath ap1, AccessPath ap2)
    {
        return ap1.equals(ap2);
    }

    public void injectCallingContext(Abstraction abstraction, IInfoflowSolver iinfoflowsolver, SootMethod sootmethod, Unit unit, Abstraction abstraction1, Abstraction abstraction2)
    {
    }

    public boolean isFlowSensitive()
    {
        return false;
    }

    public boolean requiresAnalysisOnReturn()
    {
        return false;
    }

    public boolean hasProcessedMethod(SootMethod method)
    {
        return false;
    }

    public boolean isLazyAnalysis()
    {
        return false;
    }

    public IInfoflowSolver getSolver()
    {
        return null;
    }

    public void cleanup()
    {
    }
}
