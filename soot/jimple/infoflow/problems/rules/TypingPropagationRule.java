// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TypingPropagationRule.java

package soot.jimple.infoflow.problems.rules;

import java.util.Collection;
import soot.SootMethod;
import soot.jimple.*;
import soot.jimple.infoflow.InfoflowManager;
import soot.jimple.infoflow.data.Abstraction;
import soot.jimple.infoflow.data.AccessPath;
import soot.jimple.infoflow.problems.TaintPropagationResults;
import soot.jimple.infoflow.util.ByReferenceBoolean;
import soot.jimple.infoflow.util.TypeUtils;

// Referenced classes of package soot.jimple.infoflow.problems.rules:
//            AbstractTaintPropagationRule

public class TypingPropagationRule extends AbstractTaintPropagationRule
{

    public TypingPropagationRule(InfoflowManager manager, Abstraction zeroValue, TaintPropagationResults results)
    {
        super(manager, zeroValue, results);
    }

    public Collection propagateNormalFlow(Abstraction d1, Abstraction source, Stmt stmt, Stmt destStmt, ByReferenceBoolean killSource, ByReferenceBoolean killAll)
    {
        if(!source.getAccessPath().isStaticFieldRef() && (stmt instanceof DefinitionStmt))
        {
            DefinitionStmt defStmt = (DefinitionStmt)stmt;
            if(defStmt.getRightOp() instanceof CastExpr)
            {
                CastExpr ce = (CastExpr)defStmt.getRightOp();
                if(ce.getOp() == source.getAccessPath().getPlainValue() && !getManager().getTypeUtils().checkCast(source.getAccessPath(), ce.getCastType()))
                    killAll.value = true;
            }
        }
        return null;
    }

    public Collection propagateCallFlow(Abstraction d1, Abstraction source, Stmt stmt, SootMethod sootmethod, ByReferenceBoolean byreferenceboolean)
    {
        return null;
    }

    public Collection propagateCallToReturnFlow(Abstraction d1, Abstraction source, Stmt stmt, ByReferenceBoolean byreferenceboolean, ByReferenceBoolean byreferenceboolean1)
    {
        return null;
    }

    public Collection propagateReturnFlow(Collection callerD1s, Abstraction source, Stmt stmt, Stmt stmt1, Stmt stmt2, ByReferenceBoolean byreferenceboolean)
    {
        return null;
    }
}
