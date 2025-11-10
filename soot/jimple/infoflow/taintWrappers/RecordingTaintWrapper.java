// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RecordingTaintWrapper.java

package soot.jimple.infoflow.taintWrappers;

import java.util.HashSet;
import java.util.Set;
import soot.SootMethod;
import soot.jimple.InvokeExpr;
import soot.jimple.Stmt;
import soot.jimple.infoflow.data.Abstraction;
import soot.jimple.infoflow.data.AccessPath;

// Referenced classes of package soot.jimple.infoflow.taintWrappers:
//            AbstractTaintWrapper

public class RecordingTaintWrapper extends AbstractTaintWrapper
{

    public RecordingTaintWrapper()
    {
    }

    public Set getAliasesForMethod(Stmt stmt, Abstraction d1, Abstraction taintedPath)
    {
        return null;
    }

    public boolean supportsCallee(SootMethod method)
    {
        return false;
    }

    public boolean supportsCallee(Stmt callSite)
    {
        return false;
    }

    protected boolean isExclusiveInternal(Stmt stmt, AccessPath taintedPath)
    {
        return false;
    }

    public Set getTaintsForMethodInternal(Stmt stmt, AccessPath taintedPath)
    {
        if(stmt.containsInvokeExpr())
            targetMethods.add(stmt.getInvokeExpr().getMethod());
        return null;
    }

    public Set getCallees()
    {
        return targetMethods;
    }

    private final Set targetMethods = new HashSet();
}
