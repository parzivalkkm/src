// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ExceptionPropagationRule.java

package soot.jimple.infoflow.problems.rules;

import java.util.Collection;
import java.util.Collections;
import soot.SootMethod;
import soot.jimple.*;
import soot.jimple.infoflow.InfoflowManager;
import soot.jimple.infoflow.aliasing.Aliasing;
import soot.jimple.infoflow.data.*;
import soot.jimple.infoflow.problems.TaintPropagationResults;
import soot.jimple.infoflow.util.ByReferenceBoolean;

// Referenced classes of package soot.jimple.infoflow.problems.rules:
//            AbstractTaintPropagationRule

public class ExceptionPropagationRule extends AbstractTaintPropagationRule
{

    public ExceptionPropagationRule(InfoflowManager manager, Abstraction zeroValue, TaintPropagationResults results)
    {
        super(manager, zeroValue, results);
    }

    public Collection propagateNormalFlow(Abstraction d1, Abstraction source, Stmt stmt, Stmt destStmt, ByReferenceBoolean killSource, ByReferenceBoolean killAll)
    {
        if(source == getZeroValue())
            return null;
        if(source.getExceptionThrown() && (stmt instanceof DefinitionStmt))
        {
            DefinitionStmt def = (DefinitionStmt)stmt;
            if(def.getRightOp() instanceof CaughtExceptionRef)
            {
                killSource.value = true;
                AccessPath ap = getManager().getAccessPathFactory().copyWithNewValue(source.getAccessPath(), def.getLeftOp());
                return ap != null ? Collections.singleton(source.deriveNewAbstractionOnCatch(ap)) : null;
            }
        }
        if(stmt instanceof ThrowStmt)
        {
            ThrowStmt throwStmt = (ThrowStmt)stmt;
            if(getAliasing().mayAlias(throwStmt.getOp(), source.getAccessPath().getPlainValue()))
            {
                killSource.value = true;
                return Collections.singleton(source.deriveNewAbstractionOnThrow(throwStmt));
            }
        }
        return null;
    }

    public Collection propagateCallToReturnFlow(Abstraction d1, Abstraction source, Stmt stmt, ByReferenceBoolean byreferenceboolean, ByReferenceBoolean byreferenceboolean1)
    {
        return null;
    }

    public Collection propagateReturnFlow(Collection callerD1s, Abstraction source, Stmt stmt, Stmt retSite, Stmt callSite, ByReferenceBoolean killAll)
    {
        if((stmt instanceof ThrowStmt) && (retSite instanceof DefinitionStmt))
        {
            DefinitionStmt defRetStmt = (DefinitionStmt)retSite;
            if(defRetStmt.getRightOp() instanceof CaughtExceptionRef)
            {
                ThrowStmt throwStmt = (ThrowStmt)stmt;
                if(getAliasing().mayAlias(throwStmt.getOp(), source.getAccessPath().getPlainValue()))
                    return Collections.singleton(source.deriveNewAbstractionOnThrow(throwStmt));
            }
        }
        return null;
    }

    public Collection propagateCallFlow(Abstraction d1, Abstraction source, Stmt stmt, SootMethod sootmethod, ByReferenceBoolean byreferenceboolean)
    {
        return null;
    }
}
