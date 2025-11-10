// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InstanceOfExpr.java

package soot.jimple;

import soot.*;

// Referenced classes of package soot.jimple:
//            Expr

public interface InstanceOfExpr
    extends Expr
{

    public abstract Value getOp();

    public abstract void setOp(Value value);

    public abstract ValueBox getOpBox();

    public abstract Type getCheckType();

    public abstract void setCheckType(Type type);
}
