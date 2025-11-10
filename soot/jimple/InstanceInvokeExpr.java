// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InstanceInvokeExpr.java

package soot.jimple;

import soot.Value;
import soot.ValueBox;

// Referenced classes of package soot.jimple:
//            InvokeExpr

public interface InstanceInvokeExpr
    extends InvokeExpr
{

    public abstract Value getBase();

    public abstract ValueBox getBaseBox();

    public abstract void setBase(Value value);
}
