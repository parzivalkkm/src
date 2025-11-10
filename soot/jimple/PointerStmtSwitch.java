// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PointerStmtSwitch.java

package soot.jimple;

import soot.*;

// Referenced classes of package soot.jimple:
//            AbstractStmtSwitch, InvokeExpr, InstanceFieldRef, ArrayRef, 
//            StaticFieldRef, NewExpr, NewArrayExpr, NewMultiArrayExpr, 
//            CastExpr, Constant, CaughtExceptionRef, IdentityRef, 
//            AssignStmt, ReturnStmt, InvokeStmt, IdentityStmt, 
//            ThrowStmt, Stmt, Expr, ReturnVoidStmt

public abstract class PointerStmtSwitch extends AbstractStmtSwitch
{

    public PointerStmtSwitch()
    {
    }

    protected abstract void caseAssignConstStmt(Value value, Constant constant);

    protected abstract void caseCopyStmt(Local local, Local local1);

    protected void caseCastStmt(Local dest, Local src, CastExpr c)
    {
        caseCopyStmt(dest, src);
    }

    protected abstract void caseIdentityStmt(Local local, IdentityRef identityref);

    protected abstract void caseLoadStmt(Local local, InstanceFieldRef instancefieldref);

    protected abstract void caseStoreStmt(InstanceFieldRef instancefieldref, Local local);

    protected abstract void caseArrayLoadStmt(Local local, ArrayRef arrayref);

    protected abstract void caseArrayStoreStmt(ArrayRef arrayref, Local local);

    protected abstract void caseGlobalLoadStmt(Local local, StaticFieldRef staticfieldref);

    protected abstract void caseGlobalStoreStmt(StaticFieldRef staticfieldref, Local local);

    protected abstract void caseReturnStmt(Local local);

    protected void caseReturnConstStmt(Constant val)
    {
        caseUninterestingStmt(statement);
    }

    protected abstract void caseAnyNewStmt(Local local, Expr expr);

    protected void caseNewStmt(Local dest, NewExpr e)
    {
        caseAnyNewStmt(dest, e);
    }

    protected void caseNewArrayStmt(Local dest, NewArrayExpr e)
    {
        caseAnyNewStmt(dest, e);
    }

    protected void caseNewMultiArrayStmt(Local dest, NewMultiArrayExpr e)
    {
        caseAnyNewStmt(dest, e);
    }

    protected abstract void caseInvokeStmt(Local local, InvokeExpr invokeexpr);

    protected void caseThrowStmt(Local thrownException)
    {
        caseUninterestingStmt(statement);
    }

    protected void caseCatchStmt(Local dest, CaughtExceptionRef cer)
    {
        caseUninterestingStmt(statement);
    }

    protected void caseUninterestingStmt(Stmt stmt)
    {
    }

    public final void caseAssignStmt(AssignStmt s)
    {
        statement = s;
        Value lhs = s.getLeftOp();
        Value rhs = s.getRightOp();
        if(!(lhs.getType() instanceof RefType) && !(lhs.getType() instanceof ArrayType))
            if(rhs instanceof InvokeExpr)
            {
                caseInvokeStmt(null, (InvokeExpr)rhs);
                return;
            } else
            {
                caseUninterestingStmt(s);
                return;
            }
        if(rhs instanceof InvokeExpr)
        {
            caseInvokeStmt((Local)lhs, (InvokeExpr)rhs);
            return;
        }
        if(lhs instanceof Local)
        {
            if(rhs instanceof Local)
                caseCopyStmt((Local)lhs, (Local)rhs);
            else
            if(rhs instanceof InstanceFieldRef)
                caseLoadStmt((Local)lhs, (InstanceFieldRef)rhs);
            else
            if(rhs instanceof ArrayRef)
                caseArrayLoadStmt((Local)lhs, (ArrayRef)rhs);
            else
            if(rhs instanceof StaticFieldRef)
                caseGlobalLoadStmt((Local)lhs, (StaticFieldRef)rhs);
            else
            if(rhs instanceof NewExpr)
                caseNewStmt((Local)lhs, (NewExpr)rhs);
            else
            if(rhs instanceof NewArrayExpr)
                caseNewArrayStmt((Local)lhs, (NewArrayExpr)rhs);
            else
            if(rhs instanceof NewMultiArrayExpr)
                caseNewMultiArrayStmt((Local)lhs, (NewMultiArrayExpr)rhs);
            else
            if(rhs instanceof CastExpr)
            {
                CastExpr r = (CastExpr)rhs;
                Value rv = r.getOp();
                if(rv instanceof Constant)
                    caseAssignConstStmt(lhs, (Constant)rv);
                else
                    caseCastStmt((Local)lhs, (Local)rv, r);
            } else
            if(rhs instanceof Constant)
                caseAssignConstStmt(lhs, (Constant)rhs);
            else
                throw new RuntimeException((new StringBuilder()).append("unhandled stmt ").append(s).toString());
        } else
        if(lhs instanceof InstanceFieldRef)
        {
            if(rhs instanceof Local)
                caseStoreStmt((InstanceFieldRef)lhs, (Local)rhs);
            else
            if(rhs instanceof Constant)
                caseAssignConstStmt(lhs, (Constant)rhs);
            else
                throw new RuntimeException((new StringBuilder()).append("unhandled stmt ").append(s).toString());
        } else
        if(lhs instanceof ArrayRef)
        {
            if(rhs instanceof Local)
                caseArrayStoreStmt((ArrayRef)lhs, (Local)rhs);
            else
            if(rhs instanceof Constant)
                caseAssignConstStmt(lhs, (Constant)rhs);
            else
                throw new RuntimeException((new StringBuilder()).append("unhandled stmt ").append(s).toString());
        } else
        if(lhs instanceof StaticFieldRef)
        {
            if(rhs instanceof Local)
                caseGlobalStoreStmt((StaticFieldRef)lhs, (Local)rhs);
            else
            if(rhs instanceof Constant)
                caseAssignConstStmt(lhs, (Constant)rhs);
            else
                throw new RuntimeException((new StringBuilder()).append("unhandled stmt ").append(s).toString());
        } else
        if(rhs instanceof Constant)
            caseAssignConstStmt(lhs, (Constant)rhs);
        else
            throw new RuntimeException((new StringBuilder()).append("unhandled stmt ").append(s).toString());
    }

    public final void caseReturnStmt(ReturnStmt s)
    {
        statement = s;
        Value op = s.getOp();
        if((op.getType() instanceof RefType) || (op.getType() instanceof ArrayType))
        {
            if(op instanceof Constant)
                caseReturnConstStmt((Constant)op);
            else
                caseReturnStmt((Local)op);
        } else
        {
            caseReturnStmt((Local)null);
        }
    }

    public final void caseReturnVoidStmt(ReturnVoidStmt s)
    {
        statement = s;
        caseReturnStmt((Local)null);
    }

    public final void caseInvokeStmt(InvokeStmt s)
    {
        statement = s;
        caseInvokeStmt(null, s.getInvokeExpr());
    }

    public final void caseIdentityStmt(IdentityStmt s)
    {
        statement = s;
        Value lhs = s.getLeftOp();
        Value rhs = s.getRightOp();
        if(!(lhs.getType() instanceof RefType) && !(lhs.getType() instanceof ArrayType))
        {
            caseUninterestingStmt(s);
            return;
        }
        Local llhs = (Local)lhs;
        if(rhs instanceof CaughtExceptionRef)
        {
            caseCatchStmt(llhs, (CaughtExceptionRef)rhs);
        } else
        {
            IdentityRef rrhs = (IdentityRef)rhs;
            caseIdentityStmt(llhs, rrhs);
        }
    }

    public final void caseThrowStmt(ThrowStmt s)
    {
        statement = s;
        caseThrowStmt((Local)s.getOp());
    }

    Stmt statement;
}
