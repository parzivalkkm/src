// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ArrayPropagationRule.java

package soot.jimple.infoflow.problems.rules;

import java.util.*;
import soot.*;
import soot.jimple.*;
import soot.jimple.infoflow.InfoflowConfiguration;
import soot.jimple.infoflow.InfoflowManager;
import soot.jimple.infoflow.aliasing.Aliasing;
import soot.jimple.infoflow.data.*;
import soot.jimple.infoflow.problems.TaintPropagationResults;
import soot.jimple.infoflow.solver.cfg.IInfoflowCFG;
import soot.jimple.infoflow.util.ByReferenceBoolean;

// Referenced classes of package soot.jimple.infoflow.problems.rules:
//            AbstractTaintPropagationRule

public class ArrayPropagationRule extends AbstractTaintPropagationRule
{

    public ArrayPropagationRule(InfoflowManager manager, Abstraction zeroValue, TaintPropagationResults results)
    {
        super(manager, zeroValue, results);
    }

    public Collection propagateNormalFlow(Abstraction d1, Abstraction source, Stmt stmt, Stmt destStmt, ByReferenceBoolean killSource, ByReferenceBoolean killAll)
    {
        if(!(stmt instanceof AssignStmt))
            return null;
        AssignStmt assignStmt = (AssignStmt)stmt;
        Abstraction newAbs = null;
        Value leftVal = assignStmt.getLeftOp();
        Value rightVal = assignStmt.getRightOp();
        if(rightVal instanceof LengthExpr)
        {
            LengthExpr lengthExpr = (LengthExpr)rightVal;
            if(getAliasing().mayAlias(source.getAccessPath().getPlainValue(), lengthExpr.getOp()))
            {
                if(source.getAccessPath().getArrayTaintType() == soot.jimple.infoflow.data.AccessPath.ArrayTaintType.Contents)
                    return null;
                AccessPath ap = getManager().getAccessPathFactory().createAccessPath(leftVal, null, IntType.v(), (Type[])null, true, false, true, soot.jimple.infoflow.data.AccessPath.ArrayTaintType.ContentsAndLength);
                newAbs = source.deriveNewAbstraction(ap, assignStmt);
            }
        } else
        if(rightVal instanceof ArrayRef)
        {
            Value rightBase = ((ArrayRef)rightVal).getBase();
            Value rightIndex = ((ArrayRef)rightVal).getIndex();
            if(source.getAccessPath().getArrayTaintType() != soot.jimple.infoflow.data.AccessPath.ArrayTaintType.Length && getAliasing().mayAlias(rightBase, source.getAccessPath().getPlainValue()))
            {
                Type targetType = source.getAccessPath().getBaseType();
                if(!$assertionsDisabled && !(targetType instanceof ArrayType))
                    throw new AssertionError();
                if(targetType instanceof ArrayType)
                    targetType = ((ArrayType)targetType).getElementType();
                else
                    targetType = null;
                soot.jimple.infoflow.data.AccessPath.ArrayTaintType arrayTaintType = source.getAccessPath().getArrayTaintType();
                AccessPath ap = getManager().getAccessPathFactory().copyWithNewValue(source.getAccessPath(), leftVal, targetType, false, true, arrayTaintType);
                newAbs = source.deriveNewAbstraction(ap, assignStmt);
            } else
            if(source.getAccessPath().getArrayTaintType() != soot.jimple.infoflow.data.AccessPath.ArrayTaintType.Length && rightIndex == source.getAccessPath().getPlainValue() && getManager().getConfig().getImplicitFlowMode().trackArrayAccesses())
            {
                soot.jimple.infoflow.data.AccessPath.ArrayTaintType arrayTaintType = soot.jimple.infoflow.data.AccessPath.ArrayTaintType.ContentsAndLength;
                AccessPath ap = getManager().getAccessPathFactory().copyWithNewValue(source.getAccessPath(), leftVal, null, false, true, arrayTaintType);
                newAbs = source.deriveNewAbstraction(ap, assignStmt);
            }
        } else
        if((rightVal instanceof NewArrayExpr) && getManager().getConfig().getEnableArraySizeTainting())
        {
            NewArrayExpr newArrayExpr = (NewArrayExpr)rightVal;
            if(getAliasing().mayAlias(source.getAccessPath().getPlainValue(), newArrayExpr.getSize()))
            {
                AccessPath ap = getManager().getAccessPathFactory().copyWithNewValue(source.getAccessPath(), leftVal, null, false, true, soot.jimple.infoflow.data.AccessPath.ArrayTaintType.Length);
                newAbs = source.deriveNewAbstraction(ap, assignStmt);
            }
        }
        if(newAbs == null)
            return null;
        Set res = new HashSet();
        res.add(newAbs);
        if(manager.getAliasing().canHaveAliases(assignStmt, leftVal, newAbs))
            getAliasing().computeAliases(d1, assignStmt, leftVal, res, (SootMethod)getManager().getICFG().getMethodOf(assignStmt), newAbs);
        return res;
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

    static final boolean $assertionsDisabled = !soot/jimple/infoflow/problems/rules/ArrayPropagationRule.desiredAssertionStatus();

}
