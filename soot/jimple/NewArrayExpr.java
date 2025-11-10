// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NewArrayExpr.java

package soot.jimple;

import soot.*;
import soot.util.Switch;

// Referenced classes of package soot.jimple:
//            Expr, AnyNewExpr

public interface NewArrayExpr
    extends Expr, AnyNewExpr
{

    public abstract Type getBaseType();

    public abstract void setBaseType(Type type);

    public abstract ValueBox getSizeBox();

    public abstract Value getSize();

    public abstract void setSize(Value value);

    public abstract Type getType();

    public abstract void apply(Switch switch1);
}
