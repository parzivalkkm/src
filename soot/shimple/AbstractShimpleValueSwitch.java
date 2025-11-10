// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractShimpleValueSwitch.java

package soot.shimple;

import soot.jimple.AbstractJimpleValueSwitch;

// Referenced classes of package soot.shimple:
//            ShimpleValueSwitch, PhiExpr

public abstract class AbstractShimpleValueSwitch extends AbstractJimpleValueSwitch
    implements ShimpleValueSwitch
{

    public AbstractShimpleValueSwitch()
    {
    }

    public void casePhiExpr(PhiExpr e)
    {
        defaultCase(e);
    }
}
