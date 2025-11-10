// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StrongUpdatePropagationRule.java

package soot.jimple.infoflow.problems.rules;

import java.util.*;
import soot.*;
import soot.jimple.*;
import soot.jimple.infoflow.InfoflowManager;
import soot.jimple.infoflow.aliasing.Aliasing;
import soot.jimple.infoflow.data.Abstraction;
import soot.jimple.infoflow.data.AccessPath;
import soot.jimple.infoflow.problems.TaintPropagationResults;
import soot.jimple.infoflow.util.ByReferenceBoolean;

// Referenced classes of package soot.jimple.infoflow.problems.rules:
//            AbstractTaintPropagationRule

public class StrongUpdatePropagationRule extends AbstractTaintPropagationRule
{

    public StrongUpdatePropagationRule(InfoflowManager manager, Abstraction zeroValue, TaintPropagationResults results)
    {
        super(manager, zeroValue, results);
    }

    public Collection propagateNormalFlow(Abstraction d1, Abstraction source, Stmt stmt, Stmt destStmt, ByReferenceBoolean killSource, ByReferenceBoolean killAll)
    {
        if(!(stmt instanceof AssignStmt))
            return null;
        AssignStmt assignStmt = (AssignStmt)stmt;
        if(assignStmt.getLeftOp() instanceof ArrayRef)
            return null;
        if(!source.isAbstractionActive() && source.getCurrentStmt() == stmt)
            return null;
        if(source.getPredecessor() != null && !source.getPredecessor().isAbstractionActive() && source.isAbstractionActive() && source.getPredecessor().getActivationUnit() == stmt && source.getAccessPath().equals(source.getPredecessor().getAccessPath()))
            return null;
        if(source.getAccessPath().isInstanceFieldRef())
        {
            if(assignStmt.getLeftOp() instanceof InstanceFieldRef)
            {
                InstanceFieldRef leftRef = (InstanceFieldRef)assignStmt.getLeftOp();
                boolean baseAliases;
                if(source.isAbstractionActive())
                    baseAliases = getAliasing().mustAlias((Local)leftRef.getBase(), source.getAccessPath().getPlainValue(), assignStmt);
                else
                    baseAliases = leftRef.getBase() == source.getAccessPath().getPlainValue();
                if(baseAliases && getAliasing().mustAlias(leftRef.getField(), source.getAccessPath().getFirstField()))
                {
                    killAll.value = true;
                    return null;
                }
            } else
            if((assignStmt.getLeftOp() instanceof Local) && getAliasing().mustAlias((Local)assignStmt.getLeftOp(), source.getAccessPath().getPlainValue(), stmt))
            {
                killAll.value = true;
                return null;
            }
        } else
        if(source.getAccessPath().isStaticFieldRef())
        {
            if((assignStmt.getLeftOp() instanceof StaticFieldRef) && getAliasing().mustAlias(((StaticFieldRef)assignStmt.getLeftOp()).getField(), source.getAccessPath().getFirstField()))
            {
                killAll.value = true;
                return null;
            }
        } else
        if(source.getAccessPath().isLocal() && (assignStmt.getLeftOp() instanceof Local) && assignStmt.getLeftOp() == source.getAccessPath().getPlainValue())
        {
            boolean found = false;
            Iterator iterator = assignStmt.getRightOp().getUseBoxes().iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                ValueBox vb = (ValueBox)iterator.next();
                if(vb.getValue() != source.getAccessPath().getPlainValue())
                    continue;
                found = true;
                break;
            } while(true);
            killAll.value = !found;
            killSource.value = true;
            return null;
        }
        return null;
    }

    public Collection propagateCallFlow(Abstraction d1, Abstraction source, Stmt stmt, SootMethod sootmethod, ByReferenceBoolean byreferenceboolean)
    {
        return null;
    }

    public Collection propagateCallToReturnFlow(Abstraction d1, Abstraction source, Stmt stmt, ByReferenceBoolean killSource, ByReferenceBoolean killAll)
    {
        if(stmt instanceof AssignStmt)
        {
            AccessPath ap = source.getAccessPath();
            if(ap != null)
            {
                AssignStmt assignStmt = (AssignStmt)stmt;
                Aliasing aliasing = getAliasing();
                if(aliasing != null && !ap.isStaticFieldRef() && (assignStmt.getLeftOp() instanceof Local) && aliasing.mayAlias(assignStmt.getLeftOp(), ap.getPlainValue()))
                    killSource.value = true;
            }
        }
        return null;
    }

    public Collection propagateReturnFlow(Collection callerD1s, Abstraction source, Stmt stmt, Stmt stmt1, Stmt stmt2, ByReferenceBoolean byreferenceboolean)
    {
        return null;
    }
}
