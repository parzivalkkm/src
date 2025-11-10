// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IGCReferenceProvider.java

package soot.jimple.infoflow.solver.gcSolver;

import java.util.Set;
import soot.SootMethod;
import soot.jimple.infoflow.solver.fastSolver.FastSolverLinkedNode;

public interface IGCReferenceProvider
{

    public abstract Set getMethodReferences(SootMethod sootmethod, FastSolverLinkedNode fastsolverlinkednode);
}
