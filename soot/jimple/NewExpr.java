// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NewExpr.java

package soot.jimple;

import soot.RefType;
import soot.Type;
import soot.util.Switch;

// Referenced classes of package soot.jimple:
//            Expr, AnyNewExpr

public interface NewExpr
    extends Expr, AnyNewExpr
{

    public abstract RefType getBaseType();

    public abstract void setBaseType(RefType reftype);

    public abstract Type getType();

    public abstract void apply(Switch switch1);
}
