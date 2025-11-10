// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IGapManager.java

package soot.jimple.infoflow.methodSummary.generator.gaps;

import java.util.Collection;
import java.util.Set;
import soot.Local;
import soot.jimple.Stmt;
import soot.jimple.infoflow.data.Abstraction;
import soot.jimple.infoflow.methodSummary.data.summary.GapDefinition;
import soot.jimple.infoflow.methodSummary.data.summary.MethodSummaries;
import soot.jimple.infoflow.solver.cfg.IInfoflowCFG;

public interface IGapManager
{

    public abstract GapDefinition getOrCreateGapForCall(MethodSummaries methodsummaries, Stmt stmt);

    public abstract GapDefinition getGapForCall(Stmt stmt);

    public abstract boolean isLocalReferencedInGap(Local local);

    public abstract Set getGapDefinitionsForLocalUse(Local local);

    public abstract Set getGapDefinitionsForLocalDef(Local local);

    public abstract boolean needsGapConstruction(Stmt stmt, Abstraction abstraction, IInfoflowCFG iinfoflowcfg);

    public abstract Collection getAllGapStmts();
}
