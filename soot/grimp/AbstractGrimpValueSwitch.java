// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractGrimpValueSwitch.java

package soot.grimp;

import soot.jimple.AbstractJimpleValueSwitch;

// Referenced classes of package soot.grimp:
//            GrimpValueSwitch, NewInvokeExpr

public abstract class AbstractGrimpValueSwitch extends AbstractJimpleValueSwitch
    implements GrimpValueSwitch
{

    public AbstractGrimpValueSwitch()
    {
    }

    public void caseNewInvokeExpr(NewInvokeExpr e)
    {
        defaultCase(e);
    }
}
