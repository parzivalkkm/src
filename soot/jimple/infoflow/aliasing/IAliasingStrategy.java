// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IAliasingStrategy.java

package soot.jimple.infoflow.aliasing;

import java.util.Set;
import soot.*;
import soot.jimple.Stmt;
import soot.jimple.infoflow.data.Abstraction;
import soot.jimple.infoflow.data.AccessPath;
import soot.jimple.infoflow.solver.IInfoflowSolver;

public interface IAliasingStrategy
{

    public abstract void computeAliasTaints(Abstraction abstraction, Stmt stmt, Value value, Set set, SootMethod sootmethod, Abstraction abstraction1);

    public abstract boolean isInteractive();

    public abstract boolean mayAlias(AccessPath accesspath, AccessPath accesspath1);

    public abstract void injectCallingContext(Abstraction abstraction, IInfoflowSolver iinfoflowsolver, SootMethod sootmethod, Unit unit, Abstraction abstraction1, Abstraction abstraction2);

    public abstract boolean isFlowSensitive();

    public abstract boolean requiresAnalysisOnReturn();

    public abstract boolean hasProcessedMethod(SootMethod sootmethod);

    public abstract boolean isLazyAnalysis();

    public abstract IInfoflowSolver getSolver();

    public abstract void cleanup();
}
