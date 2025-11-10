// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StaticInvokeExpr.java

package soot.jimple;

import soot.Type;
import soot.util.Switch;

// Referenced classes of package soot.jimple:
//            InvokeExpr

public interface StaticInvokeExpr
    extends InvokeExpr
{

    public abstract Type getType();

    public abstract void apply(Switch switch1);
}
