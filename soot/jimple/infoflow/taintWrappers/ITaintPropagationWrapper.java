// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ITaintPropagationWrapper.java

package soot.jimple.infoflow.taintWrappers;

import java.util.Set;
import soot.SootMethod;
import soot.jimple.Stmt;
import soot.jimple.infoflow.InfoflowManager;
import soot.jimple.infoflow.data.Abstraction;

public interface ITaintPropagationWrapper
{

    public abstract void initialize(InfoflowManager infoflowmanager);

    public abstract Set getTaintsForMethod(Stmt stmt, Abstraction abstraction, Abstraction abstraction1);

    public abstract boolean isExclusive(Stmt stmt, Abstraction abstraction);

    public abstract Set getAliasesForMethod(Stmt stmt, Abstraction abstraction, Abstraction abstraction1);

    public abstract boolean supportsCallee(SootMethod sootmethod);

    public abstract boolean supportsCallee(Stmt stmt);

    public abstract int getWrapperHits();

    public abstract int getWrapperMisses();
}
