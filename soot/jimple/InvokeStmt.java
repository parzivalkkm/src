// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InvokeStmt.java

package soot.jimple;

import soot.Value;
import soot.ValueBox;

// Referenced classes of package soot.jimple:
//            Stmt, InvokeExpr

public interface InvokeStmt
    extends Stmt
{

    public abstract void setInvokeExpr(Value value);

    public abstract InvokeExpr getInvokeExpr();

    public abstract ValueBox getInvokeExprBox();
}
