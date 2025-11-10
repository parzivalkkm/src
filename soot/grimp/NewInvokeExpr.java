// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NewInvokeExpr.java

package soot.grimp;

import soot.RefType;
import soot.jimple.StaticInvokeExpr;

public interface NewInvokeExpr
    extends StaticInvokeExpr
{

    public abstract RefType getBaseType();

    public abstract void setBaseType(RefType reftype);
}
