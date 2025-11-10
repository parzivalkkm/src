// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BJSRInst.java

package soot.baf.internal;

import soot.Unit;
import soot.baf.*;
import soot.util.Switch;

// Referenced classes of package soot.baf.internal:
//            AbstractBranchInst

public class BJSRInst extends AbstractBranchInst
    implements JSRInst
{

    public BJSRInst(Unit target)
    {
        super(Baf.v().newInstBox(target));
    }

    public Object clone()
    {
        return new BJSRInst(getTarget());
    }

    public int getInMachineCount()
    {
        return 0;
    }

    public boolean branches()
    {
        return true;
    }

    public int getInCount()
    {
        return 0;
    }

    public int getOutCount()
    {
        return 1;
    }

    public int getOutMachineCount()
    {
        return 1;
    }

    public String getName()
    {
        return "jsr";
    }

    public void apply(Switch sw)
    {
        ((InstSwitch)sw).caseJSRInst(this);
    }

    public boolean fallsThrough()
    {
        return false;
    }
}
