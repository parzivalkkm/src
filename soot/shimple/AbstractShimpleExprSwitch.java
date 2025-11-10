// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractShimpleExprSwitch.java

package soot.shimple;

import soot.jimple.AbstractExprSwitch;

// Referenced classes of package soot.shimple:
//            ShimpleExprSwitch, PhiExpr

public abstract class AbstractShimpleExprSwitch extends AbstractExprSwitch
    implements ShimpleExprSwitch
{

    public AbstractShimpleExprSwitch()
    {
    }

    public void casePhiExpr(PhiExpr v)
    {
        defaultCase(v);
    }
}
