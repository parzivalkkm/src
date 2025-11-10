// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SootFilter.java

package soot.jimple.toolkits.scalar.pre;

import soot.*;
import soot.jimple.*;

public class SootFilter
{

    public SootFilter()
    {
    }

    public static EquivalentValue equiVal(Value val)
    {
        return val == null ? null : new EquivalentValue(val);
    }

    public static Value rhs(Unit unit)
    {
        return (unit instanceof AssignStmt) ? ((AssignStmt)unit).getRightOp() : null;
    }

    public static Value binop(Value val)
    {
        return (val instanceof BinopExpr) ? val : null;
    }

    public static Value binopRhs(Unit unit)
    {
        return binop(rhs(unit));
    }

    public static Value concreteRef(Value val)
    {
        return (val instanceof ConcreteRef) ? val : null;
    }

    public static Value noExceptionThrowing(Value val)
    {
        return val == null || throwsException(val) ? null : val;
    }

    public static Value noExceptionThrowingRhs(Unit unit)
    {
        return noExceptionThrowing(rhs(unit));
    }

    public static Value noInvokeRhs(Unit unit)
    {
        return noInvoke(rhs(unit));
    }

    public static boolean isInvoke(Value val)
    {
        val = getEquivalentValueRoot(val);
        return val instanceof InvokeExpr;
    }

    public static Value noInvoke(Value val)
    {
        return val == null || isInvoke(val) ? null : val;
    }

    public static Value local(Value val)
    {
        return val == null || !isLocal(val) ? null : val;
    }

    public static Value noLocal(Value val)
    {
        return val == null || isLocal(val) ? null : val;
    }

    public static boolean isLocal(Value val)
    {
        return getEquivalentValueRoot(val) instanceof Local;
    }

    public static Value getEquivalentValueRoot(Value val)
    {
        for(; val instanceof EquivalentValue; val = ((EquivalentValue)val).getValue());
        return val;
    }

    public static boolean throwsException(Value val)
    {
        val = getEquivalentValueRoot(val);
        return (val instanceof DivExpr) || (val instanceof RemExpr) || (val instanceof LengthExpr);
    }
}
