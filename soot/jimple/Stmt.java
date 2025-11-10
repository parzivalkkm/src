// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Stmt.java

package soot.jimple;

import soot.Unit;
import soot.ValueBox;

// Referenced classes of package soot.jimple:
//            InvokeExpr, ArrayRef, FieldRef

public interface Stmt
    extends Unit
{

    public abstract boolean containsInvokeExpr();

    public abstract InvokeExpr getInvokeExpr();

    public abstract ValueBox getInvokeExprBox();

    public abstract boolean containsArrayRef();

    public abstract ArrayRef getArrayRef();

    public abstract ValueBox getArrayRefBox();

    public abstract boolean containsFieldRef();

    public abstract FieldRef getFieldRef();

    public abstract ValueBox getFieldRefBox();
}
