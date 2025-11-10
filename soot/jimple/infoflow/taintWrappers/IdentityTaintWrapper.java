// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IdentityTaintWrapper.java

package soot.jimple.infoflow.taintWrappers;

import java.util.*;
import soot.*;
import soot.jimple.*;
import soot.jimple.infoflow.InfoflowManager;
import soot.jimple.infoflow.data.*;

// Referenced classes of package soot.jimple.infoflow.taintWrappers:
//            AbstractTaintWrapper

public class IdentityTaintWrapper extends AbstractTaintWrapper
{

    public IdentityTaintWrapper()
    {
    }

    public Set getTaintsForMethodInternal(Stmt stmt, AccessPath taintedPath)
    {
        if(!$assertionsDisabled && !stmt.containsInvokeExpr())
            throw new AssertionError();
        if(!stmt.getInvokeExpr().getMethod().getDeclaringClass().isLibraryClass())
            return null;
        if(taintedPath.isStaticFieldRef())
            return Collections.singleton(taintedPath);
        Set taints = new HashSet();
        taints.add(taintedPath);
        if(stmt.getInvokeExpr() instanceof InstanceInvokeExpr)
        {
            InstanceInvokeExpr iiExpr = (InstanceInvokeExpr)stmt.getInvokeExpr();
            if(taintedPath.getPlainValue().equals(iiExpr.getBase()) && (stmt instanceof AssignStmt))
            {
                taints.add(manager.getAccessPathFactory().createAccessPath(((AssignStmt)stmt).getLeftOp(), taintedPath.getTaintSubFields()));
                return taints;
            }
        }
        for(Iterator iterator = stmt.getInvokeExpr().getArgs().iterator(); iterator.hasNext();)
        {
            Value param = (Value)iterator.next();
            if(taintedPath.getPlainValue().equals(param) && (stmt instanceof AssignStmt))
            {
                taints.add(manager.getAccessPathFactory().createAccessPath(((AssignStmt)stmt).getLeftOp(), taintedPath.getTaintSubFields()));
                return taints;
            }
        }

        return taints;
    }

    public boolean isExclusiveInternal(Stmt stmt, AccessPath taintedPath)
    {
        if(!$assertionsDisabled && !stmt.containsInvokeExpr())
            throw new AssertionError();
        if(stmt.getInvokeExpr() instanceof InstanceInvokeExpr)
        {
            InstanceInvokeExpr iiExpr = (InstanceInvokeExpr)stmt.getInvokeExpr();
            if(taintedPath.getPlainValue().equals(iiExpr.getBase()))
                return true;
        }
        for(Iterator iterator = stmt.getInvokeExpr().getArgs().iterator(); iterator.hasNext();)
        {
            Value param = (Value)iterator.next();
            if(taintedPath.getPlainValue().equals(param))
                return true;
        }

        return false;
    }

    public boolean supportsCallee(SootMethod method)
    {
        return true;
    }

    public boolean supportsCallee(Stmt callSite)
    {
        return true;
    }

    public Set getAliasesForMethod(Stmt stmt, Abstraction d1, Abstraction taintedPath)
    {
        return null;
    }

    static final boolean $assertionsDisabled = !soot/jimple/infoflow/taintWrappers/IdentityTaintWrapper.desiredAssertionStatus();

}
