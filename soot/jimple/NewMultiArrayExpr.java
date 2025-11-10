// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NewMultiArrayExpr.java

package soot.jimple;

import java.util.List;
import soot.*;
import soot.util.Switch;

// Referenced classes of package soot.jimple:
//            Expr, AnyNewExpr

public interface NewMultiArrayExpr
    extends Expr, AnyNewExpr
{

    public abstract ArrayType getBaseType();

    public abstract void setBaseType(ArrayType arraytype);

    public abstract ValueBox getSizeBox(int i);

    public abstract int getSizeCount();

    public abstract Value getSize(int i);

    public abstract List getSizes();

    public abstract void setSize(int i, Value value);

    public abstract Type getType();

    public abstract void apply(Switch switch1);
}
