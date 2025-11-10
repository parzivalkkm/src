// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BinopExpr.java

package soot.jimple;

import soot.Value;
import soot.ValueBox;

// Referenced classes of package soot.jimple:
//            Expr

public interface BinopExpr
    extends Expr
{

    public abstract Value getOp1();

    public abstract Value getOp2();

    public abstract ValueBox getOp1Box();

    public abstract ValueBox getOp2Box();

    public abstract void setOp1(Value value);

    public abstract void setOp2(Value value);

    public abstract String getSymbol();

    public abstract String toString();
}
