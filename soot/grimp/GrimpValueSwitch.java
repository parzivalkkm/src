// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GrimpValueSwitch.java

package soot.grimp;

import soot.jimple.JimpleValueSwitch;

// Referenced classes of package soot.grimp:
//            NewInvokeExpr

public interface GrimpValueSwitch
    extends JimpleValueSwitch
{

    public abstract void caseNewInvokeExpr(NewInvokeExpr newinvokeexpr);
}
