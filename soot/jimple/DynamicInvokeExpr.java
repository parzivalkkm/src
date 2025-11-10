// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DynamicInvokeExpr.java

package soot.jimple;

import java.util.List;
import soot.SootMethodRef;
import soot.Value;

// Referenced classes of package soot.jimple:
//            InvokeExpr

public interface DynamicInvokeExpr
    extends InvokeExpr
{

    public abstract SootMethodRef getBootstrapMethodRef();

    public abstract List getBootstrapArgs();

    public abstract Value getBootstrapArg(int i);

    public abstract int getBootstrapArgCount();

    public abstract int getHandleTag();
}
