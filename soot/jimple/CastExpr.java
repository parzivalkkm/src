// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CastExpr.java

package soot.jimple;

import soot.*;
import soot.util.Switch;

// Referenced classes of package soot.jimple:
//            Expr

public interface CastExpr
    extends Expr
{

    public abstract Value getOp();

    public abstract void setOp(Value value);

    public abstract ValueBox getOpBox();

    public abstract Type getCastType();

    public abstract void setCastType(Type type);

    public abstract Type getType();

    public abstract void apply(Switch switch1);
}
