// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GrimpExprSwitch.java

package soot.grimp;

import soot.jimple.ExprSwitch;

// Referenced classes of package soot.grimp:
//            NewInvokeExpr

public interface GrimpExprSwitch
    extends ExprSwitch
{

    public abstract void caseNewInvokeExpr(NewInvokeExpr newinvokeexpr);
}
